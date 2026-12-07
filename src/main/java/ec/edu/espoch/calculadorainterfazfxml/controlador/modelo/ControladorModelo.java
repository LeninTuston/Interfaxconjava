package ec.edu.espoch.calculadorainterfazfxml.controlador.modelo;

import ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz.InterfazPrincipalController;
import ec.edu.espoch.calculadorainterfazfxml.modelo.acces.InterfazOperacion;
import ec.edu.espoch.calculadorainterfazfxml.modelo.data.Operaciones;
import ec.edu.espoch.calculadorainterfazfxml.modelo.object.Operacion;

public class ControladorModelo {

    public String controlarOperacion(String one, String two) {
        InterfazPrincipalController interfazPrincipalController = new InterfazPrincipalController();
        float respuesta = 0.0f;
        try {
            float numUno = Float.parseFloat(one);
            float numDos = Float.parseFloat(two);

            Operacion operacion = new Operacion(numUno, numDos);
            InterfazOperacion intgerfazoperacion = new Operaciones();
            respuesta = intgerfazoperacion.sumar(operacion);
        } catch (Exception e) {

        }
        String res = String.valueOf(respuesta);
        return res;
    }
}
