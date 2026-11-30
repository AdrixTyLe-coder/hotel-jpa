package com.example.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String localizador;

    @Column(name = "fecha_reserva", nullable = false)
    private LocalDateTime fechaReserva = LocalDateTime.now();

    @Column(name = "fecha_entrada", nullable = false)
    private LocalDate fechaEntrada;

    @Column(name = "fecha_salida", nullable = false)
    private LocalDate fechaSalida;

    @Column(name = "num_adultos", nullable = false)
    private Integer numAdultos;

    @Column(name = "num_ninos", nullable = false)
    private Integer numNinos;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReserva estado = EstadoReserva.CONFIRMADA;

    @Column(name = "precio_total", nullable = false)
    private BigDecimal precioTotal;

    // Habitación reservada (habitacion_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "habitacion_id", nullable = false)
    private Habitacion habitacion;

    // Papel 1 de Huesped: titular (titular_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "titular_id", nullable = false)
    private Huesped titular;

    

    // Acompañantes (tabla intermedia N:M)
    @ManyToMany
    @JoinTable(name = "reserva_acompanantes", joinColumns = @JoinColumn(name = "reserva_id"), 
    inverseJoinColumns = @JoinColumn(name = "huesped_id"))
    private List<Huesped> acompanantes = new ArrayList<>();



    // Composición 1:N con ConsumoServicio (lado inverso)
    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsumoServicio> consumos = new ArrayList<>();

    // Relación 1:1 opcional con Factura (lado inverso)
    @OneToOne(mappedBy = "reserva")
    private Factura factura;

    public Reserva() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocalizador() {
        return localizador;
    }

    public void setLocalizador(String localizador) {
        this.localizador = localizador;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Integer getNumAdultos() {
        return numAdultos;
    }

    public void setNumAdultos(Integer numAdultos) {
        this.numAdultos = numAdultos;
    }

    public Integer getNumNinos() {
        return numNinos;
    }

    public void setNumNinos(Integer numNinos) {
        this.numNinos = numNinos;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public BigDecimal getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(BigDecimal precioTotal) {
        this.precioTotal = precioTotal;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public Huesped getTitular() {
        return titular;
    }

    public void setTitular(Huesped titular) {
        this.titular = titular;
    }

    public List<Huesped> getAcompanantes() {
        return acompanantes;
    }

    public void setAcompanantes(List<Huesped> acompanantes) {
        this.acompanantes = acompanantes;
    }

    public List<ConsumoServicio> getConsumos() {
        return consumos;
    }

    public void setConsumos(List<ConsumoServicio> consumos) {
        this.consumos = consumos;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }
}
