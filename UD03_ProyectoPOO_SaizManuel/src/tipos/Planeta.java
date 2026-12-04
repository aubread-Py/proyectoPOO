package tipos;
import java.util.List;
public class Planeta {
    private String nombre;
    private String tamanio;
    private TipoPlaneta tipo;
    private List<Saterite>Saterite;
    private Double temperatura;
    private Boolean atmosfera;
    private Boolean errante;
    final private Integer id;



    public Planeta(List<Saterite> Saterite, Boolean atmosfera, Boolean errante, String nombre, String tamanio, Double temperatura, TipoPlaneta tipo, Integer id) {
        this.Saterite = Saterite;
        this.atmosfera = atmosfera;
        this.errante = errante;
        this.nombre = nombre;
        this.tamanio = tamanio;
        this.temperatura = temperatura;
        this.tipo = tipo;
        this.id=id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public TipoPlaneta getTipo() {
        return tipo;
    }

    public void setTipo(TipoPlaneta tipo) {
        this.tipo = tipo;
    }

    public List<Saterite> getSaterite() {
        return Saterite;
    }

    public void setSaterite(List<Saterite> Saterite) {
        this.Saterite = Saterite;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }

    public Boolean getAtmosfera() {
        return atmosfera;
    }

    public void setAtmosfera(Boolean atmosfera) {
        this.atmosfera = atmosfera;
    }

    public Boolean getErrante() {
        return errante;
    }

    public void setErrante(Boolean errante) {
        this.errante = errante;
    }

    @Override
    public String toString() {
        return "Planetas [Planeta " + nombre +"\n" + (getErrante()==true?"\nEs errante":"\nNo es errante") +"]";
    }

    public Integer getId() {
        return id;
    }
    
    public void muerteEstrella(Double porTemp){
        if(this.getErrante()){
            System.out.println("El planeta seleccionado es errante y no orbita alrededor de ninguna estrella");
        }else{
            this.setErrante( true);
            this.setTemperatura((double) Math.round(this.getTemperatura()*porTemp));
            }
        
    }
    public Double TemperaturaComparativo(Planeta planeta){
            Double tempNumerador = this.getTemperatura();
            Double tempDenominador = planeta.getTemperatura();
            return tempNumerador / tempDenominador;
    }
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
                satelite.remove(s);
                encontrado=true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se ha encontrado");
        }
    }
    //Hacer C5-C10

    public Integer contarSatelites(){
        return satelites.size();
    }

    public filtroAtmosfera(Boolean atmosfera){
        List<Satelite> res = new ArrayList<>();
        for(Satelite s:satelites){
            if(s.getAtmosfera().equals(atmosfera)){
                res.add(s);
            }
        }
        return res;
    }

    




























}
