package com.ganan.taller.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ganan.taller.Model.Artista;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {
    // Colección de artistas
    private List<Artista> artistas = new ArrayList<>();
    

    public ArtistaController() {
        artistas.add(new Artista(1, "Juan", "Perez", "Electronica"));
        artistas.add(new Artista(2, "Maria", "Gomez", "Pop"));
        artistas.add(new Artista(3, "Carlos", "Lopez", "Rock"));
    }


    // ==========================================
    // 1. REGISTRAR ARTISTA
    // ==========================================

    @PostMapping
    public Artista registrarArtista(@RequestBody Artista artista) {

        artistas.add(artista);

        return artista;
    }


    // ==========================================
    // 2. LISTAR TODOS LOS ARTISTAS
    // ==========================================

    @GetMapping
    public List<Artista> listarArtistas() {
        return artistas;
    }


    // ==========================================
    // 3. BUSCAR ARTISTA POR IDENTIFICACIÓN
    // ==========================================

    @GetMapping("/{identificacion}")
    public Artista buscarArtista(
            @PathVariable int identificacion) {

        for (Artista artista : artistas) {

            if (artista.getIdentificacion()
                    == identificacion) {
                return artista;
            }
        }

        return null;
    }

    // ==========================================
    // 4. REGISTRAR COSTOS
    // ==========================================

    @PostMapping("/{identificacion}/costos")
    public Artista registrarCostos(
            @PathVariable int identificacion,
            @RequestParam String tipo,
            @RequestParam double valor) {

        for (Artista artista : artistas) {

            if (artista.getIdentificacion()
                    == identificacion) {

                switch (tipo.toLowerCase()) {

                    case "familiar":
                        artista.getCostos()
                                .setFamiliar(valor);
                        break;

                    case "empresarial":
                        artista.getCostos()
                                .setEmpresarial(valor);
                        break;

                    case "infantil":
                        artista.getCostos()
                                .setInfantil(valor);
                        break;

                    default:
                        return null;
                }

                return artista;
            }
        }

        return null;
    }


    // ==========================================
    // 5. CALCULAR VALOR A COBRAR
    // ==========================================

    @GetMapping("/{identificacion}/cobro")
    public double calcularCobro(
            @PathVariable int identificacion,
            @RequestParam String tipo,
            @RequestParam int horas) {

        for (Artista artista : artistas) {

            if (artista.getIdentificacion()
                    == identificacion) {

                double costo = 0;

                switch (tipo.toLowerCase()) {

                    case "familiar":
                        costo = artista.getCostos()
                                .getFamiliar();
                        break;

                    case "empresarial":
                        costo = artista.getCostos()
                                .getEmpresarial();
                        break;

                    case "infantil":
                        costo = artista.getCostos()
                                .getInfantil();
                        break;
                }

                return costo * horas;
            }
        }

        return 0;
    }
}
