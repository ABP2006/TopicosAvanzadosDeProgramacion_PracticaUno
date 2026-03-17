package com.example.proyectouno.model;

public class RunningModel {

    private double peso;
    private double kilosPerder;
    private double velocidad;
    private double minutosSesion;

    public RunningModel(double peso, double kilosPerder, double velocidad, double minutosSesion) {
        this.peso = peso;
        this.kilosPerder = kilosPerder;
        this.velocidad = velocidad;
        this.minutosSesion = minutosSesion;
    }

    public double getMET() {
        if (velocidad < 8)  return 8.3;
        if (velocidad < 10) return 9.8;
        if (velocidad < 12) return 11.0;
        if (velocidad < 14) return 11.8;
        return 12.8;
    }

    public double getCaloriasTotales() {
        return kilosPerder * 7700;
    }

    public double getKcalPorMinuto() {
        return (getMET() * peso * 3.5) / 200;
    }

    public double getKcalPorHora() {
        return getKcalPorMinuto() * 60;
    }

    public double getHorasTotales() {
        return getCaloriasTotales() / getKcalPorHora();
    }

    public int getSesionesPorDuracion(double minutos) {
        double kcalPorSesion = getKcalPorMinuto() * minutos;
        return (int) Math.ceil(getCaloriasTotales() / kcalPorSesion);
    }

    public double getKmPorSesion(double minutos) {
        return (velocidad / 60) * minutos;
    }

    public double getKcalPorSesion(double minutos) {
        return getKcalPorMinuto() * minutos;
    }
}