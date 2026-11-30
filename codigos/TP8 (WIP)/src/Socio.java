public class Socio {

    private String nombre = "";
    private int nroSocio = 0;
    private int limitePrestamos = 0;
    
    public Socio(String nuevoNombre, int nuevoNroSocio, int nuevoLimitePrestamos){
        this.nombre = nuevoNombre;
        this.nroSocio = nuevoNroSocio;
        this.limitePrestamos = nuevoLimitePrestamos;
    }

    public String getNombre(){
        return nombre;
    }

    public int getNroSocio(){
        return nroSocio;
    }

    public int getLimitePrestamos(){
        return limitePrestamos;
    }

    public void setNombre(String nuevoNombre){
        nombre = nuevoNombre;
    }

    public void setLimitePrestamos(int nuevoLimitePrestamos){
        limitePrestamos = nuevoLimitePrestamos;
    }

    public void mostrarInfo(){
        System.out.println("Socio: " + nombre);
        System.out.println("Numero de socio: " + nroSocio);
        System.out.println("Limite de prestamos: " + limitePrestamos);
    }
}