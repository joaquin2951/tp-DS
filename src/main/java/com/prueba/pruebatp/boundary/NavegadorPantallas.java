package com.prueba.pruebatp.boundary;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Carga pantallas FXML haciendo que Spring cree los controladores así reciben sus gestores inyectados.
 * Lo consideramos como un recurso de la implementación JavaFX, por eso no forma parte del diagrama.
 */
@Component
public class NavegadorPantallas {

    private final ConfigurableApplicationContext springContext;

    @Autowired
    public NavegadorPantallas(ConfigurableApplicationContext springContext) {
        this.springContext = springContext;
    }

    private Parent cargar(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
        loader.setControllerFactory(springContext::getBean);
        return loader.load();
    }

    /** Reemplaza el contenido de la ventana donde está el nodo "origen". */
    public void abrirEnMismaVentana(String fxml, String titulo, Node origen) throws IOException {
        Parent raiz = cargar(fxml);
        Stage stage = (Stage) origen.getScene().getWindow();
        stage.setScene(new Scene(raiz));
        stage.setTitle(titulo);
        stage.show();
    }

    /** Abre una ventana nueva y cierra la ventana donde está el nodo "origen". */
    public void abrirEnNuevaVentana(String fxml, String titulo, Node origen) throws IOException {
        Parent raiz = cargar(fxml);
        Stage nueva = new Stage();
        nueva.setTitle(titulo);
        nueva.setScene(new Scene(raiz));
        nueva.show();
        origen.getScene().getWindow().hide();
    }
}
