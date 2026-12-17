package cl.mudanzasgarrido.model;

import java.util.List;

public record Servicio(String id, String titulo, String descripcion, List<String> puntos) {}
