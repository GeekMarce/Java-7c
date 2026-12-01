import java.time.LocalDate;

public class Prestamo {

    private Socio socio;
    private MaterialBibliografico material;
    private LocalDate fechaPrestamo;
    private LocalDate fechaVencimiento;
    private LocalDate fechaDevolucion;

    public Prestamo(Socio nuevoSocio, MaterialBibliografico nuevoMaterial){
        this.socio = nuevoSocio;
        this.material = nuevoMaterial;

        this.fechaPrestamo = LocalDate.now();
        this.fechaVencimiento = fechaPrestamo.plusDays(14);
        this.material.setDisponible(false);
    }

    public Socio getSocio(){
        return socio;
    }

    public MaterialBibliografico getMaterial(){
        return material;
    }

    public LocalDate getFechaPrestamo(){
        return fechaPrestamo;
    }

    public LocalDate getFechaVencimiento(){
        return fechaVencimiento;
    }

    public LocalDate getFechaDevolucion(){
        return fechaDevolucion;
    }

    public void devolver(){
        this.fechaDevolucion = LocalDate.now();
        this.material.setDisponible(true);
    }

    public void mostrarInfo(){
        socio.mostrarInfo();
        material.mostrarInfo();
        System.out.println("Fecha de prestamo: " + fechaPrestamo);
        System.out.println("Fecha de vencimiento: " + fechaVencimiento);
        if (fechaDevolucion == null){
            System.out.println("Devolucion: todavia no fue devuelto");
        } else {
            System.out.println("Fecha de devolucion: " + fechaDevolucion);
        }
    }
}
