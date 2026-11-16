package com.prueba.pruebatp.boundary;

import com.prueba.pruebatp.DTO.FilaComparativaDTO;
import com.prueba.pruebatp.DTO.ReporteComparativoDTO;
import com.prueba.pruebatp.DTO.sesion.SesionActual;
import com.prueba.pruebatp.services.GestorDeReporte;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

/** CU027 - Reporte comparativo de un candidato (grilla y gráfico). Habla únicamente con GestorDeReporte. */
@Component
@Scope("prototype")
public class PantallaReporteDeCandidatoController implements Initializable {

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML private Label lblAvatar;
    @FXML private Label lblEmitido;
    @FXML private Label lblEmitidoPor;
    @FXML private Label lblFuncion;
    @FXML private Label lblEmpresa;
    @FXML private Label lblNombreCandidato;
    @FXML private Label lblDniCandidato;
    @FXML private Label lblResultado;

    @FXML private TableView<FilaComparativaDTO> tblComparativa;
    @FXML private TableColumn<FilaComparativaDTO, String> colCompetencia;
    @FXML private TableColumn<FilaComparativaDTO, String> colRequerido;
    @FXML private TableColumn<FilaComparativaDTO, String> colObtenido;
    @FXML private TableColumn<FilaComparativaDTO, String> colEstado;

    @FXML private BarChart<String, Number> grfComparativo;
    @FXML private NumberAxis ejeValores;

    @FXML private Button btnImprimir;
    @FXML private Button btnCancelar;

    @Autowired
    private GestorDeReporte gestorDeReporte;
    @Autowired
    private SesionActual sesionActual;

    private ReporteComparativoDTO datosReporte;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lblAvatar.setText(sesionActual.getInicialesUsuario());

        colCompetencia.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCompetencia()));
        colRequerido.setCellValueFactory(c -> new SimpleStringProperty(formato(c.getValue().getPuntajeRequerido())));
        colObtenido.setCellValueFactory(c -> new SimpleStringProperty(formato(c.getValue().getPuntajeObtenido())));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isCumple() ? "Cumple" : "No cumple"));
        colEstado.setCellFactory(col -> new TableCell<FilaComparativaDTO, String>() {
            @Override
            protected void updateItem(String texto, boolean empty) {
                super.updateItem(texto, empty);
                getStyleClass().removeAll("estado-cumple", "estado-no-cumple");
                if (empty || texto == null) {
                    setText(null);
                } else {
                    setText(texto);
                    getStyleClass().add("Cumple".equals(texto) ? "estado-cumple" : "estado-no-cumple");
                }
            }
        });
        grfComparativo.setAnimated(false);
    }

    public void inicializar(ReporteComparativoDTO datosReporte) {
        this.datosReporte = datosReporte;

        lblEmitido.setText("Emitido: " + datosReporte.getEmitidoFecha().format(FECHA) + " " + datosReporte.getEmitidoHora());
        lblEmitidoPor.setText("Emitido por: " + datosReporte.getNombreUsuarioEmision()
                + " (DNI " + datosReporte.getDniUsuarioEmision() + ")");
        lblFuncion.setText(datosReporte.getNombreFuncion());
        lblEmpresa.setText(datosReporte.getNombreEmpresa());
        lblNombreCandidato.setText(datosReporte.getNombreCandidato());
        lblDniCandidato.setText(datosReporte.getDniCandidato());
        lblResultado.setText(datosReporte.isAprobado()
                ? "Cumple lo requerido en todas las competencias"
                : "No cumple lo requerido en alguna competencia");
        lblResultado.getStyleClass().removeAll("estado-cumple", "estado-no-cumple");
        lblResultado.getStyleClass().add(datosReporte.isAprobado() ? "estado-cumple" : "estado-no-cumple");

        renderizarTablaComparativa(datosReporte);
    }

    // grilla y gráfico con los mismos datos: requerido vs obtenido por competencia
    private void renderizarTablaComparativa(ReporteComparativoDTO datos) {
        tblComparativa.getItems().setAll(datos.getFilasCompetencias());

        XYChart.Series<String, Number> requerido = new XYChart.Series<>();
        requerido.setName("Requerido");
        XYChart.Series<String, Number> obtenido = new XYChart.Series<>();
        obtenido.setName("Obtenido");

        double maximo = 10;
        for (FilaComparativaDTO f : datos.getFilasCompetencias()) {
            requerido.getData().add(new XYChart.Data<>(f.getNombreCompetencia(), f.getPuntajeRequerido()));
            obtenido.getData().add(new XYChart.Data<>(f.getNombreCompetencia(), f.getPuntajeObtenido()));
            maximo = Math.max(maximo, Math.max(f.getPuntajeRequerido(), f.getPuntajeObtenido()));
        }
        ejeValores.setUpperBound(Math.ceil(maximo));
        grfComparativo.getData().setAll(requerido, obtenido);
    }

    @FXML
    public void escucharClickImprimir() {
        try {
            gestorDeReporte.imprimirReporteComparativo(datosReporte);
        } catch (Exception e) {
            e.printStackTrace();
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText("No se pudo imprimir el reporte: " + e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    public void escucharClickCancelar() {
        ((Stage) btnCancelar.getScene().getWindow()).close(); // vuelve al paso 5 (lista de candidatos)
    }

    private String formato(double valor) {
        return String.format(Locale.forLanguageTag("es-AR"), "%.2f", valor);
    }
}
