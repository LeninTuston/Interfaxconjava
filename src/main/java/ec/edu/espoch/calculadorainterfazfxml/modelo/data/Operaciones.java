
package ec.edu.espoch.calculadorainterfazfxml.modelo.data;

import ec.edu.espoch.calculadorainterfazfxml.modelo.acces.InterfazOperacion;
import ec.edu.espoch.calculadorainterfazfxml.modelo.object.Operacion;

public class Operaciones implements InterfazOperacion{
    public float sumar(Operacion operacion){
        return operacion.getNumUno()+operacion.getNumTwo();
    }
    
}
