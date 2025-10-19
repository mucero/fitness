package pe.fitness.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Plan")
public class Plan {
	
	private Boolean vip;
    private Integer limiteInasistencias;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Integer idPlan;
    
    @Column(name = "nombre", nullable = false, length = 80, unique = true)
    private String nombre;
    
    @Column(name = "categoria", nullable = false, length = 30)
    private String categoria;
    
    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;
    
    @Column(name = "max_grupales_mes", nullable = false)
    private Integer maxGrupalesMes;
    
    @Column(name = "max_personales_mes", nullable = false)
    private Integer maxPersonalesMes;
    
    @Column(name = "precio_soles", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioSoles;
    
    @Column(name = "aviso_dias", nullable = false)
    private Integer avisoDias = 7;
    
    @Column(name = "noshow_umbral", nullable = false)
    private Integer noshowUmbral = 3;
    
    @Column(name = "bloqueo_dias", nullable = false)
    private Integer bloqueoDias = 7;
    
    // Constructores
    public Plan() {}
    
    public Plan(String nombre, String categoria, Integer duracionDias, 
                Integer maxGrupalesMes, Integer maxPersonalesMes, BigDecimal precioSoles) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.duracionDias = duracionDias;
        this.maxGrupalesMes = maxGrupalesMes;
        this.maxPersonalesMes = maxPersonalesMes;
        this.precioSoles = precioSoles;
    }
    
    // Getters y Setters
    public Integer getIdPlan() { return idPlan; }
    public void setIdPlan(Integer idPlan) { this.idPlan = idPlan; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public Integer getDuracionDias() { return duracionDias; }
    public void setDuracionDias(Integer duracionDias) { this.duracionDias = duracionDias; }
    
    public Integer getMaxGrupalesMes() { return maxGrupalesMes; }
    public void setMaxGrupalesMes(Integer maxGrupalesMes) { this.maxGrupalesMes = maxGrupalesMes; }
    
    public Integer getMaxPersonalesMes() { return maxPersonalesMes; }
    public void setMaxPersonalesMes(Integer maxPersonalesMes) { this.maxPersonalesMes = maxPersonalesMes; }
    
    public BigDecimal getPrecioSoles() { return precioSoles; }
    public void setPrecioSoles(BigDecimal precioSoles) { this.precioSoles = precioSoles; }
    
    public Integer getAvisoDias() { return avisoDias; }
    public void setAvisoDias(Integer avisoDias) { this.avisoDias = avisoDias; }
    
    public Integer getNoshowUmbral() { return noshowUmbral; }
    public void setNoshowUmbral(Integer noshowUmbral) { this.noshowUmbral = noshowUmbral; }
    
    public Integer getBloqueoDias() { return bloqueoDias; }
    public void setBloqueoDias(Integer bloqueoDias) { this.bloqueoDias = bloqueoDias; }
    
    @Override
    public String toString() {
        return "Plan{" +
                "idPlan=" + idPlan +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precioSoles=" + precioSoles +
                '}';
    }
}