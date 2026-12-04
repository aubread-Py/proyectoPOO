package tipos;
import java.util.List;
public class Planeta {
    private String nombre;
    private TipoPlaneta tipo;
    private TamanioPlaneta tamanio;
    private List<Satelite> satelites;
    private Boolean atmosfera;
    private Double temperatura;
    private Boolean Errante;
    private final Integer id;
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public TipoPlaneta getTipo() {
        return tipo;
    }
    public void setTipo(TipoPlaneta tipo) {
        this.tipo = tipo;
    }
    public TamanioPlaneta getTamanio() {
        return tamanio;
    }
    public void setTamanio(TamanioPlaneta tamanio) {
        this.tamanio = tamanio;
    }
    public List<Satelite> getSatelites() {
        return satelites;
    }
    public void setSatelites(List<Satelite> satelites) {
        this.satelites = satelites;
    }
    public Boolean getAtmosfera() {
        return atmosfera;
    }
    public void setAtmosfera(Boolean atmosfera) {
        this.atmosfera = atmosfera;
    }
    public Double getTemperatura() {
        return temperatura;
    }
    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }
    public Boolean getErrante() {
        return Errante;
    }
    public void setErrante(Boolean errante) {
        Errante = errante;
    }
    public Integer getId() {
        return id;
    }
    public String toString() {
        return "Planetas [Planeta: " + nombre + "\n" + (getErrante()==true?"Es errante":"No es errante") + "]";
    }
    public Planeta(String nombre, TipoPlaneta tipo, TamanioPlaneta tamanio, List<tipos.Satelite> satelites, Boolean atmosfera, Double temperatura, Boolean errante, Integer id) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.tamanio = tamanio;
        this.satelites = satelites;
        this.atmosfera = atmosfera;
        this.temperatura = temperatura;
        Errante = errante;
        this.id = id;
    }
    public void muerteEstrella(Double porcTempRes){
        if (this.getErrante()){
            System.out.println("El planeta seleccionado es errante y no orbita alrededor de ninguna estrella");
        }
        else{
            this.setErrante(true);
            this.setTemperatura((double)Math.round(this.getTemperatura()*porcTempRes));
        }
    }
    public Double temperaturaComparativa(Planeta planeta){
        Double tempNumerador = this.getTemperatura();
        Double tempDenominador = planeta.getTemperatura();
        return tempNumerador/tempDenominador;
    }
    public Satelite buscarSatelite(Integer id){
        Satelite res = null;
        for(Satelite s:satelites){
            if(s.getId().equals(id)){
                res=s;
                break;
            }
        }
        return res;
    }
    public void eliminarSatelite(Integer id){
        Boolean encontrado = false;
        for(Satelite s:satelites){
            if(s.getId().equals(id)){
                satelites.remove(s);
                encontrado=true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se ha encontrado");
        }
    }
    //Hacer C5-C10
}