import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args){

        Libro libro1 = new Libro("El Hobbit", "Fantasia", 1937, "Minotauro", "J.R.R. Tolkien");
        Revista revista1 = new Revista("National Geographic", "Ciencia y naturaleza", 2025, 1000);
        DVD dvd1 = new DVD("El Padrino", "Drama", 1972, 175, "Francis Ford Coppola");

        Socio socio1 = new Socio("Marce", 1, 3);
        Prestamo prestamo = null;

        int seleccion = Integer.parseInt(JOptionPane.showInputDialog(
            "Seleccione el material: Libro (1), Revista (2), DVD (3)"));

        switch (seleccion){
            case 1:
                libro1.mostrarInfo();
                prestamo = new Prestamo(socio1, libro1);
                break;
            case 2:
                revista1.mostrarInfo();
                prestamo = new Prestamo(socio1, revista1);
                break;
            case 3:
                dvd1.mostrarInfo();
                prestamo = new Prestamo(socio1, dvd1);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion invalida");
                break;
        }

        if (prestamo != null){
            System.out.println("=== PRESTAMO ===");
            prestamo.mostrarInfo();

            prestamo.devolver();

            System.out.println("=== DEVOLUCION ===");
            prestamo.mostrarInfo();
        }
    }
}