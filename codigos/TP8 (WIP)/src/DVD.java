public class DVD extends MaterialBibliografico {

    private int duracion = 0;
    private String director = "";

    public DVD(String titulo, String tematica, int agnopublicacion, int nuevaDuracion, String nuevoDirector){
        super(titulo, tematica, agnopublicacion);
        this.duracion = nuevaDuracion;
        this.director = nuevoDirector;
    }

    public int getDuracion(){
        return duracion;
    }

    public String getDirector(){
        return director;
    }

    public void setDuracion(int nuevaDuracion){
        duracion = nuevaDuracion;
    }

    public void setDirector(String nuevoDirector){
        director = nuevoDirector;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Director: " + director);
        System.out.println("Duracion: " + duracion + " minutos");
    }
}