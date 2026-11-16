package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.DTO.FilaComparativaDTO;
import com.prueba.pruebatp.DTO.ReporteComparativoDTO;

import java.awt.Desktop;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/**
 * Reporte imprimible del comparativo: tabla y gráfico de barras (SVG). Genera una página HTML en la carpeta
 * CapitalHumano-Reportes del usuario y la abre en el navegador, que muestra directamente el diálogo de impresión
 * (se puede imprimir en papel o guardar como PDF).
 */
public class ReporteComparativo implements Reportable {

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String COLOR_REQUERIDO = "#7a7f87";
    private static final String COLOR_OBTENIDO = "#1f6feb";

    private final ReporteComparativoDTO reporte;
    private Path archivoGenerado;

    public ReporteComparativo(ReporteComparativoDTO reporte) {
        this.reporte = reporte;
    }

    @Override
    public void emitirReporte() {
        try {
            Path carpeta = Path.of(System.getProperty("user.home"), "CapitalHumano-Reportes");
            Files.createDirectories(carpeta);
            String nombre = "ReporteComparativo_" + reporte.getNombreCandidato().replaceAll("[^A-Za-z0-9]+", "") + "_"
                    + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".html";
            archivoGenerado = carpeta.resolve(nombre);
            Files.writeString(archivoGenerado, construirHtml(), StandardCharsets.UTF_8);

            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(archivoGenerado.toUri());
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo generar el reporte", e);
        }
    }

    public Path getArchivoGenerado() {
        return archivoGenerado;
    }

    // ---------- HTML ----------

    private String construirHtml() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html><html lang=\"es\"><head><meta charset=\"UTF-8\">")
                .append("<title>Reporte Comparativo - ").append(esc(reporte.getNombreCandidato())).append("</title>")
                .append("<style>")
                .append("body{font-family:Arial,sans-serif;margin:32px;color:#111}")
                .append("h1{font-size:22px;margin:0 0 4px}h2{font-size:15px;margin:22px 0 6px}")
                .append(".meta{color:#444;font-size:13px;margin-bottom:4px}")
                .append("table{border-collapse:collapse;width:100%;font-size:13px}")
                .append("th,td{border:1px solid #999;padding:6px 8px;text-align:left}")
                .append("th{background:#e8e8e8}td.num{text-align:right}")
                .append(".ok{color:#116611;font-weight:bold}.no{color:#a11;font-weight:bold}")
                .append(".leyenda{font-size:12px;margin-top:4px}.leyenda span{display:inline-block;width:12px;height:12px;margin:0 4px 0 14px;vertical-align:middle}")
                .append("@media print{body{margin:12px}}")
                .append("</style></head><body>");

        sb.append("<h1>Reporte Comparativo</h1>");
        sb.append("<div class=\"meta\"><b>Emitido:</b> ").append(reporte.getEmitidoFecha().format(FECHA)).append(" ")
                .append(reporte.getEmitidoHora()).append(" &nbsp; <b>Emitido por:</b> ")
                .append(esc(reporte.getNombreUsuarioEmision())).append(" (DNI ").append(esc(reporte.getDniUsuarioEmision()))
                .append(")</div>");
        sb.append("<div class=\"meta\"><b>Función:</b> ").append(esc(reporte.getNombreFuncion()))
                .append(" &nbsp; <b>Empresa:</b> ").append(esc(reporte.getNombreEmpresa())).append("</div>");
        sb.append("<div class=\"meta\"><b>Candidato:</b> ").append(esc(reporte.getNombreCandidato()))
                .append(" &nbsp; <b>DNI:</b> ").append(esc(reporte.getDniCandidato())).append("</div>");
        sb.append("<div class=\"meta\"><b>Resultado:</b> <span class=\"").append(reporte.isAprobado() ? "ok" : "no").append("\">")
                .append(reporte.isAprobado() ? "Cumple lo requerido en todas las competencias"
                        : "No cumple lo requerido en alguna competencia").append("</span></div>");

        sb.append("<h2>Requerido vs. obtenido por competencia</h2>");
        sb.append(graficoSvg(reporte.getFilasCompetencias()));
        sb.append("<div class=\"leyenda\"><span style=\"background:").append(COLOR_REQUERIDO).append("\"></span>Requerido")
                .append("<span style=\"background:").append(COLOR_OBTENIDO).append("\"></span>Obtenido</div>");

        sb.append("<h2>Tabla de valores</h2>");
        sb.append("<table><tr><th>Competencia</th><th>Requerido</th><th>Obtenido</th><th>Estado</th></tr>");
        for (FilaComparativaDTO f : reporte.getFilasCompetencias()) {
            sb.append("<tr><td>").append(esc(f.getNombreCompetencia())).append("</td><td class=\"num\">")
                    .append(num(f.getPuntajeRequerido())).append("</td><td class=\"num\">").append(num(f.getPuntajeObtenido()))
                    .append("</td><td class=\"").append(f.isCumple() ? "ok" : "no").append("\">")
                    .append(f.isCumple() ? "Cumple" : "No cumple").append("</td></tr>");
        }
        sb.append("</table>");

        sb.append("<script>window.onload=function(){window.print();};</script></body></html>");
        return sb.toString();
    }

    // Gráfico de barras agrupadas (requerido / obtenido) por competencia, en SVG con coordenadas fijas
    private String graficoSvg(List<FilaComparativaDTO> filas) {
        final int ancho = 720, alto = 320, izq = 44, der = 12, arriba = 16, abajo = 70;
        double max = 10;
        for (FilaComparativaDTO f : filas) {
            max = Math.max(max, Math.max(f.getPuntajeRequerido(), f.getPuntajeObtenido()));
        }
        max = Math.ceil(max);

        double areaAlto = alto - arriba - abajo;
        double areaAncho = ancho - izq - der;
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT,
                "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"%d\" height=\"%d\" viewBox=\"0 0 %d %d\" font-family=\"Arial\" font-size=\"11\">",
                ancho, alto, ancho, alto));

        // líneas horizontales y escala del eje Y
        for (int v = 0; v <= max; v++) {
            double y = arriba + areaAlto - areaAlto * v / max;
            sb.append(String.format(Locale.ROOT,
                    "<line x1=\"%d\" y1=\"%.1f\" x2=\"%d\" y2=\"%.1f\" stroke=\"#ccc\"/>", izq, y, ancho - der, y));
            sb.append(String.format(Locale.ROOT,
                    "<text x=\"%d\" y=\"%.1f\" text-anchor=\"end\" fill=\"#444\">%d</text>", izq - 6, y + 4, v));
        }

        int n = Math.max(filas.size(), 1);
        double grupo = areaAncho / n;
        double barra = Math.min(grupo * 0.32, 46);
        for (int i = 0; i < filas.size(); i++) {
            FilaComparativaDTO f = filas.get(i);
            double centro = izq + grupo * i + grupo / 2;
            barra(sb, centro - barra - 1, barra, f.getPuntajeRequerido(), max, areaAlto, arriba, COLOR_REQUERIDO);
            barra(sb, centro + 1, barra, f.getPuntajeObtenido(), max, areaAlto, arriba, COLOR_OBTENIDO);

            String etiqueta = f.getNombreCompetencia().length() > 22
                    ? f.getNombreCompetencia().substring(0, 21) + "…" : f.getNombreCompetencia();
            sb.append(String.format(Locale.ROOT,
                    "<text x=\"%.1f\" y=\"%d\" text-anchor=\"middle\" fill=\"#111\">%s</text>",
                    centro, alto - abajo + 18, esc(etiqueta)));
        }
        sb.append("</svg>");
        return sb.toString();
    }

    private void barra(StringBuilder sb, double x, double ancho, double valor, double max, double areaAlto,
                       double arriba, String color) {
        double h = areaAlto * valor / max;
        double y = arriba + areaAlto - h;
        sb.append(String.format(Locale.ROOT,
                "<rect x=\"%.1f\" y=\"%.1f\" width=\"%.1f\" height=\"%.1f\" fill=\"%s\"/>", x, y, ancho, h, color));
        sb.append(String.format(Locale.ROOT,
                "<text x=\"%.1f\" y=\"%.1f\" text-anchor=\"middle\" fill=\"#111\">%s</text>",
                x + ancho / 2, y - 3, num(valor)));
    }

    private String num(double valor) {
        return String.format(Locale.forLanguageTag("es-AR"), "%.2f", valor);
    }

    private String esc(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
