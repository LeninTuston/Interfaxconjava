package ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz;

import ec.edu.espoch.calculadorainterfazfxml.controlador.modelo.ControladorModelo;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class InterfazPrincipalController {

    ControladorModelo controladorModelo = new ControladorModelo();

    // Clases CSS (definidas en interfazprincipal.css)
    private static final String CLASE_CAMPO_ERROR = "campo-error";
    private static final String CLASE_PANEL_ERROR = "panel-error";
    private static final String CLASE_PANEL_EXITO = "panel-exito";
    private static final String CLASE_MENSAJE_ERROR = "mensaje-error";
    private static final String CLASE_MENSAJE_EXITO = "mensaje-exito";

    @FXML
    private AnchorPane rootPane;

    @FXML
    private TextField txtPrimerNumero;

    @FXML
    private TextField txtSegundoNumero;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnSumar;

    @FXML
    private VBox panelResultado;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblMensajeValidacion;

    @FXML
    private void onSumar() {
        String numOne = txtPrimerNumero.getText();
        String numTwo = txtSegundoNumero.getText();
        controladorModelo.controlarOperacion(numOne, numTwo);

    }

    @FXML
    private void onLimpiar() {

    }

    public String getNumOne() {

        return txtPrimerNumero.getText();
    }

    public String getNumTwo() {

        return txtSegundoNumero.getText();
    }

    public void Mostrar(float respuesta) {

        System.out.println("La respuesta es: " + respuesta);
        controlarOperacion;
        lblResultado.setText(String);

    }
}
