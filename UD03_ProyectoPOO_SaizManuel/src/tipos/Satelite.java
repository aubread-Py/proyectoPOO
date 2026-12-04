package tipos;
public class Satelite {
    private String nombre;
    private String Satelite;
    private String tamanio;
    private Integer distancia;
    private Boolean hielo;
    public Planeta planeta;
    private final Integer id;

    public Satelite(String Satelite, Integer distancia, Boolean hielo, Integer id, String nombre, Planeta planeta, String tamanio) {
        this.Satelite = Satelite;
        this.distancia = distancia;
        this.hielo = hielo;
        this.id = id;
        this.nombre = nombre;
        this.planeta = planeta;
        this.tamanio = tamanio;
    }

    public String getNombre() {
        return nombre;
    }
    try{

    } catch(Exception e){
        System.out.println("Error: " + e.getMessage());
    }
    public String getSatelite() {
        return Satelite;
    }

    public String getTamanio() {
        return tamanio;
    }

    public Integer getDistancia() {
        return distancia;
    }

    public Boolean getHielo() {
        return hielo;
    }

    public Planetas getPlaneta() {
        return planeta;
    }

    public Integer getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSatelite(String Satelite) {
        this.Satelite = Satelite;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public void setDistancia(Integer distancia) {
        this.distancia = distancia;
    }

    public void setHielo(Boolean hielo) {
        this.hielo = hielo;
    }

    public void setPlaneta(Planetas planeta) {
        this.planeta = planeta;
    }

    @Override
    public String toString() {
        return "Satelite [nombre: " + nombre + "\nplaneta: " + planeta + "]";
    }

    public String (Integer numero) {
            numero = this.planeta.getSatelites().toString(); 
            return numero;


    }
}
