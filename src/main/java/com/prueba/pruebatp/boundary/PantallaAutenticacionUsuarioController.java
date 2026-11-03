package com.prueba.pruebatp.boundary;

import com.prueba.pruebatp.DTO.auth.ResultadoAutenticacionDTO;
import com.prueba.pruebatp.DTO.auth.SolicitudAutenticacionDTO;
import com.prueba.pruebatp.DTO.sesion.SesionActual;
import com.prueba.pruebatp.enums.TipoDeLogueo;
import com.prueba.pruebatp.services.GestorDeAutenticacion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;

@Component //@Component para que Spring pueda inyectarle dependencias
public class PantallaAutenticacionUsuarioController implements Initializable {


    @Autowired
    private SesionActual sesionActual;
    @Autowired
    private GestorDeAutenticacion gestorDeAutenticacion;

    @Autowired
    private ConfigurableApplicationContext springContext;

    @FXML private VBox panelAcciones;

    @FXML private VBox panelConsultor;
    @FXML private TextField txtNombreUsuario;
    @FXML private PasswordField txtContrasenia;

    @FXML private VBox panelCandidato;
    @FXML private ComboBox drpTipoDocumento;
    @FXML private TextField txtNroDocumento;
    @FXML private PasswordField txtClaveAcceso;

    @FXML private Button btnIngresarUsuarioConsultor;
    @FXML private Button btnRealizarCuestionario;
    @FXML private Button btnIngresar;
    @FXML private Button btnCancelar;
    @FXML private TipoDeLogueo modoDeLogueo;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        if (drpTipoDocumento != null) {
            drpTipoDocumento.getItems().addAll("DNI", "LE", "LC", "PP");
            drpTipoDocumento.setValue("DNI");
        }

        // Estado por defecto al abrir la ventana: Consultor seleccionado
        modoDeLogueo = TipoDeLogueo.CONSULTOR;
        mostrarPanel(modoDeLogueo);
    }

    @FXML
    public void escucharClickIngresarUsuarioConsultor(ActionEvent actionEvent) {
        modoDeLogueo = TipoDeLogueo.CONSULTOR;
        mostrarPanel(modoDeLogueo);
        limpiarCampos();
    }

    @FXML
    public void escucharClickRealizarCuestionario(ActionEvent actionEvent) {
        modoDeLogueo = TipoDeLogueo.CANDIDATO;
        mostrarPanel(modoDeLogueo);
        limpiarCampos();
    }

    @FXML
    public void mostrarPanel(TipoDeLogueo modoDeLogueo){

        if(modoDeLogueo == TipoDeLogueo.CANDIDATO){
            panelCandidato.setVisible(true);
            panelCandidato.setManaged(true);
            panelConsultor.setVisible(false);
            panelConsultor.setManaged(false);
            // Estilos activos para botones superiores
            btnRealizarCuestionario.getStyleClass().add("mode-btn-active");
            btnIngresarUsuarioConsultor.getStyleClass().remove("mode-btn-active");
            //btnIngresarUsuarioConsultor.getStyleClass().remove("mode-btn-active");
        }else if(modoDeLogueo == TipoDeLogueo.CONSULTOR){
            panelConsultor.setVisible(true);
            panelConsultor.setManaged(true);
            panelCandidato.setVisible(false);
            panelCandidato.setManaged(false);

            // Estilos activos para botones superiores
            btnIngresarUsuarioConsultor.getStyleClass().add("mode-btn-active");
            btnRealizarCuestionario.getStyleClass().remove("mode-btn-active");
        }

        //btnIngresar.setVisible(true);
        //btnCancelar.setVisible(true);
        //btnIngresarUsuarioConsultor.setVisible(false);
        //btnRealizarCuestionario.setVisible(false);
    }

    @FXML
    public void ocultarPanel(TipoDeLogueo modoDeLogueo){
        panelCandidato.setVisible(false);
        panelCandidato.setManaged(false);

        panelConsultor.setVisible(false);
        panelConsultor.setManaged(false);

        panelAcciones.setVisible(false);
        panelAcciones.setManaged(false);

        // Volver a mostrar los botones principales de selección
        btnRealizarCuestionario.setVisible(true);
        btnRealizarCuestionario.setManaged(true);
        btnIngresarUsuarioConsultor.setVisible(true);
        btnIngresarUsuarioConsultor.setManaged(true);

        limpiarCampos();
        /*
        if(modoDeLogueo == TipoDeLogueo.CANDIDATO){
            panelCandidato.setVisible(false);
        }else if(modoDeLogueo == TipoDeLogueo.CONSULTOR){
            panelConsultor.setVisible(false);
        }

        btnIngresar.setVisible(false);
        btnCancelar.setVisible(false);
        btnRealizarCuestionario.setVisible(true);
        btnIngresarUsuarioConsultor.setVisible(true);
        limpiarCampos();
        */

    }

    @FXML
    public void limpiarCampos(){
        txtClaveAcceso.clear();
        txtContrasenia.clear();
        txtNombreUsuario.clear();
        txtNroDocumento.clear();
    }

    public void escucharClickCancelar(ActionEvent actionEvent) {
        //ocultarPanel(modoDeLogueo);
        limpiarCampos();
    }

    public void escucharClickIngresar(ActionEvent actionEvent) {

        if(modoDeLogueo == TipoDeLogueo.CANDIDATO){
            String tipoDoc = drpTipoDocumento.getValue().toString();
            String nroDoc = txtNroDocumento.getText();
            String claveAcceso = txtClaveAcceso.getText();
            //System.out.println(tipoDoc + ":"+nroDoc+":"+claveAcceso);

            if(tipoDoc == null || nroDoc.isEmpty() || claveAcceso.isEmpty()){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Error - Campos incompletos");
                alert.setContentText("Se deben completar todos los campos");
                alert.showAndWait();
            }else{
                SolicitudAutenticacionDTO solicitudAutenticacionDTO = new SolicitudAutenticacionDTO();
                solicitudAutenticacionDTO.setTipoDocumento(tipoDoc);
                solicitudAutenticacionDTO.setNroDocumento(nroDoc);
                solicitudAutenticacionDTO.setClaveAcceso(claveAcceso);

                try{
                    ResultadoAutenticacionDTO resultadoAutenticacionDTO = gestorDeAutenticacion.autenticarCandidato(solicitudAutenticacionDTO);
                    // Autenticación exitosa: abrimos la pantalla Cuestionario
                    sesionActual.setUsuarioLogueado(resultadoAutenticacionDTO);
                    abrirPantallaCuestionario();
                } catch (IllegalArgumentException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Error al ingresar al Cuestionario");
                    alert.setContentText("....");
                    alert.showAndWait();
                    limpiarCampos();
                }

            }


        }else if(modoDeLogueo == TipoDeLogueo.CONSULTOR){

            String nombreUsuario = txtNombreUsuario.getText();
            String contrasenia = txtContrasenia.getText();


            if(nombreUsuario.isEmpty() || contrasenia.isEmpty()){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Error - Campos incompletos");
                alert.setContentText("Se deben completar todos los campos");
                alert.showAndWait();
            }else{
                SolicitudAutenticacionDTO solicitudAutenticacionDTO = new SolicitudAutenticacionDTO();
                solicitudAutenticacionDTO.setNombreUsuario(nombreUsuario);
                solicitudAutenticacionDTO.setContrasenia(contrasenia);

                try{
                    ResultadoAutenticacionDTO resultadoAutenticacionDTO = gestorDeAutenticacion.autenticarConsultor(solicitudAutenticacionDTO);
                    sesionActual.setUsuarioLogueado(resultadoAutenticacionDTO);
                    abrirPantallaPrincipal();
                } catch (IllegalArgumentException e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Error al iniciar sesión");
                    alert.setContentText("Usuario o Contraseña inválidos");
                    alert.showAndWait();
                    limpiarCampos();
                }

            }
        }
    }

    @FXML
    public void abrirPantallaPrincipal(){
        //System.out.println("pantalla princ");
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/PantallaPrincipal.fxml")
            );
            loader.setControllerFactory(springContext::getBean);
            Stage stage = new Stage();
            stage.setTitle("Capital Humano - Panel Principal");
            stage.setScene(new Scene(loader.load()));
            stage.show();
            // Cerramos la pantalla de login
            btnIngresar.getScene().getWindow().hide();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al abrir Pantalla");
            alert.setContentText("Pantalla Principal no disponible");
            alert.showAndWait();
        }
    }

    @FXML
    public void abrirPantallaCuestionario(){
        System.out.println("pantalla Cuest");
    }

}
