package cl.mudanzasgarrido.model;

import java.util.List;

public record Empresa(String nombre, String eslogan, String descripcion, String nosotros,
                      String zona, String instagram, String whatsappNumero, String whatsappUrl,
                      List<String> beneficios) {}
