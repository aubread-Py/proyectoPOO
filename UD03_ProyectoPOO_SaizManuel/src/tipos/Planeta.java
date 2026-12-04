package tipos;
import java.util.ArrayList;
import java.util.List;
public class Planeta {
    private String nombre;
    private String tamanio;
    private TipoPlaneta tipo;
    private List<Satelite> satelites;
    private Double temperatura;
    private Boolean atmosfera;
    private Boolean errante;
    final private Integer id;



    public Planeta(List<Satelite> satelites, Boolean atmosfera, Boolean errante, String nombre, String tamanio, Double temperatura, TipoPlaneta tipo, Integer id) {
        this.satelites = satelites;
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

    public List<Satelite> getSatelites() {
        return satelites;
    }

    public void setSatelites(List<Satelite> satelites) {
        this.satelites = satelites;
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
    //C1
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
    //C4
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
    //C5
    public Integer contarSatelites(){
        return satelites.size();
    }
    //C6
    public ListfiltroAtmosfera(Boolean atmosfera){
        List<Satelite> res = new ArrayList<>();
        for(Satelite i:satelites){
            if(s.getHielo()){
                res.add(s);
            }
        }
        return res;
    }
    //C7
    public List<Satelite> filtroHIELO(String tamanio){
        List<Satelite> res = new ArrayList<>();
        for(Satelite i:satelites){
            if(i.getHielo()){
                res.add(i);
            }
        }
        return res;
    }
    //C8
    public Double MediaLegania(){
        Double contador = 0.0;
        Double total   = 0.0;
        for(Satelite i:satelites){
            total += (double) i.getDistancia();
            contador+ = 1.0;
        }
        return total/contador;
    }
    //C8









//C9
public Integer getDistanciaTotalSatelitesPlaneta(){
    Integer res = 0;
    for(Satelite satelite:satelites){
        res += satelite.getDistancia();
    }
    return res;
}
public Integer getDistanciaTotalSatelitesPlanetaRecursivo(){
    return auxiliar(0);
}

private Integer auxiliar(int i){
    Integer res;
    if (i==satelites.size()){
        res = 0;    
    }else{
        res=satelites.get(i).getDistancia() + auxiliar(i+1);
        return res;
}

//C10(haz los ej del Examen del Tema 2 pero adaptados a esta base de datos)





}
