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





/* 
public class Ejercicios {
	public static String clasificarTriangulo(Integer a, Integer b, Integer c) {
		
		Integer mayor;
		Integer menor1;
		Integer menor2;
		//calculo primero quien es el mayor de los 3, los otros dos lados son menor 1 y 2
		if (a>b) {
			if (a>c) {
				mayor=a;
				menor1=b;
				menor2=c;
			} else {
				mayor=c;
				menor1=a;
				menor2=b;
			}
		} else {
			if (b>c) {
				mayor=b;
				menor1=a;
				menor2=c;
			} else {
				mayor=c;
				menor1=a;
				menor2=b;
			}
		}
		//supongo que el resultado es inválido y si no lo es los comienzo a clasificar
		String res = "INVALIDO";
		if ( (menor1+menor2) > mayor ) { //entonces es válido
			if(mayor*mayor == menor1*menor1 + menor2*menor2) {
				res = "RECTANGULO";
			}
			else if(mayor==menor1 && mayor==menor2) {
				res = "EQUILATERO";
			}
			else if(mayor==menor1 || mayor==menor2 || menor1==menor2) {
				res = "ISOSCELES";
			}
			else {
				res="ESCALENO";
			}
		}
		return res;
	}
	
	public static void trianguloAlterno(Integer n) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i>=j) {
					if ((i + j) % 2 == 0) {
						System.out.print("1");
					} else {
						System.out.print("0");
					} 
				}
			}
			System.out.println();
		}
	}
	
	public static Integer primeroConDivisores(Integer inicio, Integer fin, Integer minimoDivisores) {
		Integer res=-1;
		for (int i = inicio; i <= fin; i++) {
			if (Utiles.cuentaDivisoresPropios(i)>=minimoDivisores) {
				res=i;
				break;
			}
		}
		return res;
	}
	
	public static Integer tribonacci(Integer n) {
		Integer res;
		if (n==0) {
			res=0;
		}
		else if(n==1) {
			res=1;
		}
		else if(n==2) {
			res=1;
		}
		else {
			res= tribonacci(n-1) + tribonacci(n-2) + tribonacci(n-3);
		}
		return res;
	}
	
	public static Boolean esCasiCreciente(List<Integer> datos) {
		Boolean res = true;
		Integer rupturas=0;
		if (datos.size()>=2) {
			for (int i = 1; i < datos.size(); i++) {
				Integer e = datos.get(i);
				Integer anterior = datos.get(i - 1);
				if (e <= anterior) {
					rupturas++;
//					No es obligatorio pero sería lo más correcto añadir esto que está comentado
//					ya que si hay más de una ruptura para qué vamos a continuar.
//					if (rupturas>1) {
//						break;
//					}
				}
			} 
			if (rupturas>1) {
				res = false;
			}
		}
		return res;
	}
	
	public static Integer primeraVentanaObjetivo(List<Integer> ventas, Integer longitud, Integer objetivo) {
		Integer res = -1;
		for (int i = 0; i <= ventas.size() - longitud; i++) {
			Integer suma = 0;
			for (int j = i; j < i+longitud; j++) {
				suma += ventas.get(j);
			}
			if (suma>=objetivo) {
				res=i;
				break;
			}
		}
		
		return res;
	}
	
	public static Boolean alternatesEvenOdd(List<Integer> numbers) {
		Boolean solution = true;
		if (numbers.size()>=2) {
			for (int i = 1; i < numbers.size(); i++) {
				Integer e = numbers.get(i);
				Integer previous = numbers.get(i-1);
				if ((e%2==0 && previous%2==0) || (e%2!=0 && previous%2!=0)) {
					solution=false;
					break;
				}
			} 
		}
		return solution;
	}

	public static Integer cuentaImparesPrimeros34Numeros() {
		Integer res=0;
		for(int i=1; i<=34;i++) {
			if(i%2!=0) {
				res++;
			}
		}
		return res;
	}
	
	public static Integer cuentaParesEntre1Numero(Integer a) {
		Integer res=0;
		for(int i=1; i<=a; i++) {
			if(i%2==0) {
				res++;
			}
		}
		return res;
	}
	*/
//C10.6
public boolean alternatesTemperature (Double Zone){
	boolean res=true;
	for (int i = 1; i<=planetas.size(); i++) {
		double now=planetas.get(i).getTemperatura();
        double last=planetas.get(i-1).getTemperatura();
		if((now>=Zone && last>=Zone)||(now<Zone && last<Zone)) {
			res=false;
			break;
			}
		}	
	return res;
	}

}
