package example;

import jakarta.persistence.*;

@Entity
public class Pedido {
    @Id
    @GeneratedValue
    private Long id;
    private String descripcion;

    @ManyToOne
    private Usuario usuario;

    public Pedido() {
    }

    public Pedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
