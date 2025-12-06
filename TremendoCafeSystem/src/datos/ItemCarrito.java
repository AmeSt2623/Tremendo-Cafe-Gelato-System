package datos;

public class ItemCarrito {
    private String nombre;
    private String tamano;
    private String tipoLeche;
    private String notas;
    private double precio;

    public ItemCarrito(String nombre, String tamano, String tipoLeche, String notas, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.tipoLeche = tipoLeche;
        this.notas = notas;
        this.precio = precio;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getTamano() { return tamano; }
    public String getTipoLeche() { return tipoLeche; }
    public String getNotas() { return notas; }
    public double getPrecio() { return precio; }
}

