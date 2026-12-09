package ec.edu.espoch.calculadorainterfazfxml.controlador.modelo;

import ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz.InterfazPrincipalController;
import ec.edu.espoch.calculadorainterfazfxml.modelo.acces.InterfazOperacion;
import ec.edu.espoch.calculadorainterfazfxml.modelo.data.Operaciones;
import ec.edu.espoch.calculadorainterfazfxml.modelo.object.Operacion;

public class ControladorModelo {

    public String controlarOperacion(String one, String two) {
        InterfazPrincipalController interfazPrincipalController = new InterfazPrincipalController();
        
        try {
            float numUno = Float.parseFloat(one);
            float numDos = Float.parseFloat(two);

            Operacion operacion = new Operacion(numUno, numDos);
            InterfazOperacion intgerfazoperacion = new Operaciones();
            float respuesta = intgerfazoperacion.sumar(operacion);
            String res = String.valueOf(respuesta);
            return res;
        } catch (Exception e) {

        }
        return "";
    }
}
