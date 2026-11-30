public class MaterialBibliografico {
    
    private String titulo = "";
    private String tematica = "";
    private int agnoPublicacion = 0;
    private boolean disponible = true;

    public MaterialBibliografico (String iniciotitulo, String iniciotematica, int incioagnopublicacion){

        titulo = iniciotitulo;
        tematica = iniciotematica;
        agnoPublicacion = incioagnopublicacion;
    }
    
    public String gettitulo(){
        return titulo;
    }

    public String gettematica(){
        return tematica;
    }

    public int getagnopublicacion(){
        return agnoPublicacion;
    }

    public void settitulo (String nuevoTitulo){
        titulo = nuevoTitulo;
    }
    public void settematica (String nuevaTematica){
        tematica = nuevaTematica;
    }
    public void setagnopublicacion (int nuevoAgnopublicacion){
        if (nuevoAgnopublicacion <= java.time.Year.now().getValue()){
            agnoPublicacion = nuevoAgnopublicacion;
        }
    }

    public boolean isDisponible(){
        return disponible;
    }

    public void setDisponible(boolean nuevoEstado){
        disponible = nuevoEstado;
    }

    public void mostrarInfo(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Tematica: " + tematica);
        System.out.println("Año de Publicacion: " + agnoPublicacion);

        if (disponible){
            System.out.println("Disponible");
        } else {
            System.out.println("no disponible");
        }
    }
}