package com.prueba.pruebatp.boundary;


import com.prueba.pruebatp.DTO.sesion.SesionActual;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.prueba.pruebatp.services.GestorDePuestos;


@Component  //@Component para que Spring pueda inyectarle dependencias
public class PantallaPrincipalController {

    @FXML private Button btnPuestos;
    @FXML private Button btnCompetencias;
    @FXML private Button btnFactores;
    @FXML private Button btnPreguntas;
    @FXML private Button btnOpcionesDeRespuestas;
    @FXML private Button btnImportarCandidatos;
    @FXML private Button btnEvaluarCandidatos;
    @FXML private Button btnExportarResultados;

    @Autowired
    private GestorDePuestos gestorDePuestos;// Spring inyecta el gestor
    @Autowired
    private SesionActual sesionActual;

    // en initialize() o cuando se necesite:
    //ResultadoAutenticacionDTO usuario = sesionActual.getUsuarioLogueado();

    @FXML
    public void escucharClickPuestos(ActionEvent actionEvent) {
        // abre la pantalla de búsqueda de puestos
    }

    @FXML
    public void escucharClickCompetencias(ActionEvent actionEvent) {
    }
}
