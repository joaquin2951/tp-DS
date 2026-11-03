package com.prueba.pruebatp.boundary;

import com.prueba.pruebatp.DTO.sesion.SesionActual;
import com.prueba.pruebatp.services.GestorDeCompetencias;
import com.prueba.pruebatp.services.GestorDeFactores;
import com.prueba.pruebatp.services.GestorDePreguntas;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class PantallaBusquedaPreguntaController {
    @FXML private ComboBox drpCompetencia;
    @FXML private ComboBox drpFactor;
    @FXML private Button btnSalir;
    @FXML private Button btnEliminar;
    @FXML private Button btnModificar;
    @FXML private TableColumn colPregunta;
    @FXML private TableColumn colFactor;
    @FXML private TableColumn colCompetencia;
    @FXML private TableColumn colSeleccion;
    @FXML private TableView tblPreguntas;
    @FXML private Button btnBuscar;
    @FXML private Button btnNuevo;
    @FXML private TextField txtNombrePregunta;


    @Autowired
    private ConfigurableApplicationContext springContext;

    @Autowired
    private SesionActual sesionActual;

    @Autowired
    private GestorDeCompetencias gestorDeCompetencias;

    @Autowired
    private GestorDeFactores gestorDeFactores;

    @Autowired
    private GestorDePreguntas gestorDePreguntas;



    public void escucharClickNuevo(ActionEvent actionEvent) {
    }

    public void escucharClickBuscar(ActionEvent actionEvent) {
    }

    public void escucharClickModificar(ActionEvent actionEvent) {
    }

    public void escucharClickEliminar(ActionEvent actionEvent) {
    }

    @FXML
    public void escucharClickSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/PantallaPrincipal.fxml"));
            loader.setControllerFactory(springContext::getBean);
            Stage stage = (Stage) btnSalir.getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
