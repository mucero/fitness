package pe.fitness.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Cliente", schema = "fitness")
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;
    
    @Column(name = "nombres", nullable = false, length = 80)
    private String nombres;
    
    @Column(name = "apellidos", nullable = false, length = 80)
    private String apellidos;
    
    @Column(name = "doc_tipo", length = 10)
    private String docTipo;
    
    @Column(name = "doc_numero", length = 20)
    private String docNumero;
    
    @Column(name = "email", nullable = false, length = 120)
    private String email;
    
    @Column(name = "telefono", length = 30)
    private String telefono;
    
    @Column(name = "estado", length = 15)
    private String estado = "ACTIVO";
    
    // Constructores
    public Cliente() {}
    
    public Cliente(String nombres, String apellidos, String email) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
    }
    
    // Getters y Setters
    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }
    
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getDocTipo() { return docTipo; }
    public void setDocTipo(String docTipo) { this.docTipo = docTipo; }
    
    public String getDocNumero() { return docNumero; }
    public void setDocNumero(String docNumero) { this.docNumero = docNumero; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    // Método útil para el frontend
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}