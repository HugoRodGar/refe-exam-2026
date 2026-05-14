package edu.iesam.features.domain; //cambiar por la ruta correcta

public class Train {
    private String id;
    private String nombre;
    private String kilometros;
    private String vagones;

    public Train(String id, String nombre, String kilometros, String vagones) {
        this.id = id;
        this.nombre = nombre;
        this.kilometros = kilometros;
        this.vagones = vagones;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getKilometros() {
        return kilometros;
    }

    public void setKilometros(String kilometros) {
        this.kilometros = kilometros;
    }

    public String getVagones() {
        return vagones;
    }

    public void setVagones(String vagones) {
        this.vagones = vagones;
    }

    @Override
    public String toString() {
        return "Train{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", kilometros='" + kilometros + '\'' +
                ", vagones='" + vagones + '\'' +
                '}';
    }
}
