package tipos;
public class Satelite {
    private String nombre;
    private TipoSatelite tipo;
    private Integer distancia;
    private Planeta planeta;
    private Boolean hielo;
    private final Integer id;
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public TipoSatelite getTipo() {
        return tipo;
    }
    public void setTipo(TipoSatelite tipo) throws Error{
        try {
                this.tipo = tipo;
        } catch (Exception e) {
            throw new ArithmeticException("Dicho tipo no existe");
        }
    }
    public Integer getDistancia() {
        return distancia;
    }
    public void setDistancia(Integer distancia) {
        this.distancia = distancia;
    }
    public Planeta getPlaneta() {
        return planeta;
    }
    public void setPlaneta(Planeta planeta) {
        this.planeta = planeta;
    }
    public Boolean getHielo() {
        return hielo;
    }
    public void setHielo(Boolean hielo) {
        this.hielo = hielo;
    }
    public Integer getId() {
        return id;
    }
    public String toString() {
        return "Satelites [nombre:" + nombre +  "\nplaneta:" + planeta + "]";
    }
    public Satelite(String nombre, TipoSatelite tipo, Integer distancia, Planeta planeta, Boolean hielo, Integer id) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.distancia = distancia;
        this.planeta = planeta;
        this.hielo = hielo;
        this.id = id;
    }
    public void pierdePlaneta(){
        if (this.getTipo() == TipoSatelite.Errante){
            System.out.println("El satélite seleccionado es errante y no orbita alrededor de ningún planeta u asteroide");
        }
        else{
            this.setTipo(TipoSatelite.Errante);
            this.setDistancia(0);
        }
    }
    public Double distanicaComparativa(Satelite satelite){
        Double distNumerador = (double) this.getDistancia();
        Double distDenominador = (double) satelite.getDistancia();
        return distNumerador/distDenominador;
    }
}