package com.game.products;

import java.util.ArrayList;
import java.util.List;

public abstract class Personaje {
    protected String nombre;
    protected String foto;
    protected int inteligencia;
    protected int fuerza;
    protected int poderMagico;
    protected double altura;
    protected List<String> habilidades = new ArrayList<>();

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFoto(String foto) { this.foto = foto; }
    public void setInteligencia(int inteligencia) { this.inteligencia = inteligencia; }
    public void setFuerza(int fuerza) { this.fuerza = fuerza; }
    public void setPoderMagico(int poderMagico) { this.poderMagico = poderMagico; }
    public void setAltura(double altura) { this.altura = altura; }
    public void addHabilidad(String habilidad) { this.habilidades.add(habilidad); }

    public String getNombre() { return nombre; }

    public void mostrarFicha() {
        System.out.println("=== FICHA PERSONAJE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Foto: " + foto);
        System.out.println("Inteligencia: " + inteligencia);
        System.out.println("Fuerza: " + fuerza);
        System.out.println("Poder mágico: " + poderMagico);
        System.out.println("Altura: " + altura);
        System.out.println("Habilidades: " + habilidades);
        System.out.println("=======================");
    }
}
