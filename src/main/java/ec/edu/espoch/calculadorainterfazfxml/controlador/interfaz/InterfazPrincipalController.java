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
    private void Sumar() {
        String numOne = txtPrimerNumero.getText();
        String numTwo = txtSegundoNumero.getText();
        String res=controladorModelo.controlarOperacion(numOne, numTwo);
        Mostrar(res);
    }

    @FXML
    private void Limpiar() {
        txtPrimerNumero.clear();
        txtSegundoNumero.clear();
        lblResultado.setText("");
    }

    public String getNumOne() {

        return txtPrimerNumero.getText();
    }

    public String getNumTwo() {

        return txtSegundoNumero.getText();
    }

    public void Mostrar(String res) {

        System.out.println("La respuesta es: " + res);
        
        lblResultado.setText(res);

    }
}
