
package ec.edu.espoch.calculadorainterfazfxml.modelo.object;

public class Operacion {
    private float NumUno;
    private float NumTwo;

    public Operacion() {
    }
    
    public Operacion(float NumUno, float NumTwo) {
        this.NumUno = NumUno;
        this.NumTwo = NumTwo;
    }

    public float getNumUno() {
        return NumUno;
    }

    public void setNumUno(float NumUno) {
        this.NumUno = NumUno;
    }

    public float getNumTwo() {
        return NumTwo;
    }

    public void setNumTwo(float NumTwo) {
        this.NumTwo = NumTwo;
    }
    
    
}
