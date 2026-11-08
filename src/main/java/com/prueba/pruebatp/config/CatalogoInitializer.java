package com.prueba.pruebatp.config;

import com.prueba.pruebatp.DAO.*;
import com.prueba.pruebatp.domain.*;
import com.prueba.pruebatp.enums.TipoCompetencia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Catálogo de demostración: configuración del sistema, conjuntos de opciones de respuesta,
 * competencias con sus factores y preguntas, y puestos. Cada bloque se
 * carga solo si todavía no existe. Se desactiva con app.seed.enabled=false.
 * Incluye a propósito la competencia "Comunicación" con un factor de una sola pregunta,
 * asignada al puesto "Analista Funcional", para mostrar el MSG025_03 (competencia no evaluable).
 */
@Component
@Order(2)
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class CatalogoInitializer implements CommandLineRunner {
    private final IConfiguracionDAO configuracionDAO;
    private final IOpcionDeRespuestaDAO opcionDeRespuestaDAO;
    private final ICompetenciaDAO competenciaDAO;
    private final IPreguntaDAO preguntaDAO;
    private final IPuestoDAO puestoDAO;

    @Autowired
    public CatalogoInitializer(IConfiguracionDAO configuracionDAO,
                               IOpcionDeRespuestaDAO opcionDeRespuestaDAO,
                               ICompetenciaDAO competenciaDAO,
                               IPreguntaDAO preguntaDAO,
                               IPuestoDAO puestoDAO) {
        this.configuracionDAO = configuracionDAO;
        this.opcionDeRespuestaDAO = opcionDeRespuestaDAO;
        this.competenciaDAO = competenciaDAO;
        this.preguntaDAO = preguntaDAO;
        this.puestoDAO = puestoDAO;
    }

    @Override
    @Transactional
    public void run(String... args) {
        sembrarConfiguracion();
        OpcionDeRespuesta escala = sembrarOpciones();
        if (competenciaDAO.count() == 0) {
            sembrarCompetenciasYPuestos(escala);
        }
    }

    private void sembrarConfiguracion() {
        if (configuracionDAO.count() > 0) return;
        ConfiguracionSistema c = new ConfiguracionSistema();
        c.setTiempoMaximoCuestionarioMinutos(30);
        c.setAccesosPermitidos(3);
        c.setTiempoMaximoActivoHoras(72);
        c.setPreguntasPorBloque(4);
        c.setTextoInstrucciones("Lea con atención cada pregunta y elija la opción que mejor lo represente. "
                + "No hay respuestas correctas o incorrectas. Debe responder todas las preguntas de un bloque "
                + "para continuar con el siguiente.");
        configuracionDAO.save(c);
    }

    /** Devuelve la escala de acuerdo (la que usan las preguntas de demostración). */
    private OpcionDeRespuesta sembrarOpciones() {
        List<OpcionDeRespuesta> existentes = opcionDeRespuestaDAO.buscarPorNombre("Escala de acuerdo");
        if (!existentes.isEmpty()) return existentes.get(0);

        OpcionDeRespuesta escala = new OpcionDeRespuesta("Escala de acuerdo",
                "Grado de acuerdo con una afirmación, de 1 a 5");
        String[] niveles = {"Totalmente en desacuerdo", "En desacuerdo", "Neutral", "De acuerdo", "Totalmente de acuerdo"};
        for (int i = 0; i < niveles.length; i++) {
            escala.agregarItem(new ItemOpcion(i + 1, niveles[i]));
        }
        opcionDeRespuestaDAO.guardar(escala);

        OpcionDeRespuesta frecuencia = new OpcionDeRespuesta("Escala de frecuencia",
                "Frecuencia con la que ocurre una conducta");
        String[] freq = {"Nunca", "A veces", "Casi siempre", "Siempre"};
        for (int i = 0; i < freq.length; i++) {
            frecuencia.agregarItem(new ItemOpcion(i + 1, freq[i]));
        }
        opcionDeRespuestaDAO.guardar(frecuencia);
        return escala;
    }

    private void sembrarCompetenciasYPuestos(OpcionDeRespuesta escala) {
        // competencias (código, nombre, tipo) -> factores -> preguntas
        Competencia trabajoEquipo = competencia(1, "Trabajo en equipo", TipoCompetencia.ACTITUDINAL, escala, new String[][][]{
                {{"Colaboración"},
                        {"Ofrezco ayuda a mis compañeros", "Suelo ofrecer ayuda a mis compañeros cuando lo necesitan."},
                        {"Comparto información", "Comparto la información relevante con todo mi equipo."},
                        {"Reconozco logros", "Reconozco públicamente los logros de los demás."}},
                {{"Manejo de conflictos"},
                        {"Escucho posturas opuestas", "Escucho con atención las posturas contrarias a la mía."},
                        {"Busco acuerdos", "Ante un desacuerdo busco una solución que conforme a ambas partes."},
                        {"Mantengo la calma", "Mantengo la calma en discusiones de trabajo."}}});

        Competencia liderazgo = competencia(2, "Liderazgo", TipoCompetencia.ACTITUDINAL, escala, new String[][][]{
                {{"Motivación del equipo"},
                        {"Inspiro al equipo", "Inspiro a otros a dar lo mejor de sí."},
                        {"Delego con confianza", "Delego tareas confiando en las capacidades de mi equipo."},
                        {"Doy devolución", "Doy devoluciones claras y oportunas sobre el desempeño."}},
                {{"Toma de decisiones"},
                        {"Decido con información", "Tomo decisiones basándome en datos concretos."},
                        {"Asumo responsabilidad", "Asumo la responsabilidad de mis decisiones."},
                        {"Decido bajo presión", "Puedo decidir con rapidez cuando la situación lo exige."}}});

        Competencia java = competencia(3, "Desarrollo en Java", TipoCompetencia.TECNICA, escala, new String[][][]{
                {{"Programación orientada a objetos"},
                        {"Diseño clases cohesivas", "Diseño clases con una única responsabilidad bien definida."},
                        {"Uso herencia con criterio", "Prefiero la composición antes que la herencia cuando corresponde."},
                        {"Aplico patrones de diseño", "Reconozco y aplico patrones de diseño habituales."}},
                {{"Persistencia de datos"},
                        {"Modelo bases relacionales", "Puedo modelar un esquema relacional normalizado."},
                        {"Uso un ORM", "Uso un ORM como JPA/Hibernate de forma eficiente."},
                        {"Optimizo consultas", "Identifico y corrijo consultas lentas."}}});

        Competencia comunicacion = competencia(4, "Comunicación", TipoCompetencia.ACTITUDINAL, escala, new String[][][]{
                {{"Comunicación escrita"},
                        {"Redacto con claridad", "Redacto mensajes claros y sin ambigüedades."}}});

        Puesto dev = new Puesto(1, "Desarrollador Java Semi Senior", "Tecno Sur S.A.",
                "Desarrollo y mantenimiento de aplicaciones Java.");
        dev.agregarCompetencia(java, 2.5);
        dev.agregarCompetencia(trabajoEquipo, 2.0);

        Puesto lider = new Puesto(2, "Líder de Proyecto", "Consultora Litoral S.R.L.",
                "Conducción de equipos de desarrollo.");
        lider.agregarCompetencia(liderazgo, 2.5);
        lider.agregarCompetencia(trabajoEquipo, 2.0);

        Puesto analista = new Puesto(3, "Analista Funcional", "Tecno Sur S.A.",
                "Relevamiento y documentación de requerimientos.");
        analista.agregarCompetencia(comunicacion, 2.0);
        analista.agregarCompetencia(trabajoEquipo, 2.0);

        puestoDAO.guardar(dev);
        puestoDAO.guardar(lider);
        puestoDAO.guardar(analista);
    }

    private int proximoCodigoFactor = 1;

    /**
     * factores[i][0][0] = nombre del factor; factores[i][1..] = {nombre, texto} de cada pregunta.
     * Las ponderaciones de la escala son 0,1,2,3,4 (suman 10, como exige el CU021).
     */
    private Competencia competencia(int codigo, String nombre, TipoCompetencia tipo,
                                    OpcionDeRespuesta escala, String[][][] factores) {
        Competencia comp = new Competencia(codigo, nombre, "Competencia de demostración: " + nombre, tipo);
        int orden = 1;
        for (String[][] f : factores) {
            comp.agregarFactor(new Factor(proximoCodigoFactor++, f[0][0], "Factor " + f[0][0], orden++));
        }
        competenciaDAO.guardar(comp); // los factores se guardan en cascada

        for (int i = 0; i < factores.length; i++) {
            Factor factor = comp.getFactores().get(i);
            for (int j = 1; j < factores[i].length; j++) {
                Pregunta p = new Pregunta(factores[i][j][0], factores[i][j][1], null, factor);
                List<ItemOpcion> items = escala.getItems();
                for (int k = 0; k < items.size(); k++) {
                    new Opcion(p, items.get(k), k); // 0,1,2,3,4
                }
                preguntaDAO.guardar(p); // las opciones se guardan en cascada
            }
        }
        return comp;
    }
}
