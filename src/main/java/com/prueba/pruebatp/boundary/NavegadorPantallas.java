package com.prueba.pruebatp.boundary;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.function.Consumer;

/**
 * Carga pantallas FXML haciendo que Spring cree los controladores (así reciben sus gestores inyectados).
 * Es un recurso de la implementación JavaFX, no forma parte del diagrama.
 */
@Component
public class NavegadorPantallas {

    private final ConfigurableApplicationContext springContext;

    @Autowired
    public NavegadorPantallas(ConfigurableApplicationContext springContext) {
        this.springContext = springContext;
    }

    private FXMLLoader prepararCarga(String fxml) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
        loader.setControllerFactory(springContext::getBean);
        return loader;
    }

    /** Reemplaza el contenido de la ventana donde está el nodo "origen". */
    public void abrirEnMismaVentana(String fxml, String titulo, Node origen) throws IOException {
        abrirEnMismaVentana(fxml, titulo, origen, controlador -> { });
    }

    /**
     * Igual que la anterior, pero antes de mostrar la pantalla le da a su controlador la oportunidad
     * de inicializarse con datos (por ejemplo inicializar(candidatos)).
     */
    public <T> void abrirEnMismaVentana(String fxml, String titulo, Node origen, Consumer<T> inicializador)
            throws IOException {
        FXMLLoader loader = prepararCarga(fxml);
        Parent raiz = loader.load();
        T controlador = loader.getController();
        inicializador.accept(controlador);

        Stage stage = (Stage) origen.getScene().getWindow();
        stage.setScene(new Scene(raiz));
        stage.setTitle(titulo);
        stage.show();
    }

    /** Abre una ventana nueva y cierra la ventana donde está el nodo "origen". */
    public void abrirEnNuevaVentana(String fxml, String titulo, Node origen) throws IOException {
        Parent raiz = prepararCarga(fxml).load();
        Stage nueva = new Stage();
        nueva.setTitle(titulo);
        nueva.setScene(new Scene(raiz));
        nueva.show();
        origen.getScene().getWindow().hide();
    }

    /**
     * Abre una pantalla como ventana modal sobre la ventana del nodo "origen" y espera a que se cierre.
     * Antes de mostrarla le da al controlador de la pantalla la oportunidad de inicializarse
     * (por ejemplo inicializar(modo, datos)).
     */
    public <T> void abrirModal(String fxml, String titulo, Node origen, Consumer<T> inicializador) throws IOException {
        FXMLLoader loader = prepararCarga(fxml);
        Parent raiz = loader.load();
        T controlador = loader.getController();
        inicializador.accept(controlador);

        Stage modal = new Stage();
        modal.initOwner(origen.getScene().getWindow());
        modal.initModality(Modality.WINDOW_MODAL);
        modal.setTitle(titulo);
        modal.setScene(new Scene(raiz, 1000, 820));
        modal.showAndWait();
    }
}
