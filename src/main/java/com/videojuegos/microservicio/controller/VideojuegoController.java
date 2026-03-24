package com.videojuegos.microservicio.controller;

import com.videojuegos.microservicio.service.VideojuegoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/juegos")
public class VideojuegoController {

    private final VideojuegoService service;
    
    public VideojuegoController(VideojuegoService service){
        this.service = service;
    }

    @GetMapping("/Listar")
    public List<String> listar() {
        return service.listar();
    }

    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String,String> body){
        String nombre = body.get("nombre");
        service.agregar(nombre);
        return "juego Agregado " + nombre;
    }

    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre){
        return "juego eliminado";
    }

    @PutMapping("/modificar")
    public String modificar(@RequestBody Map<String,String> body){
        String antiguo = body.get("antiguo");
        String nuevo =body.get("nuevo");

        service.modificar(antiguo, nuevo);
        return "juego modificado";
    }

    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        return service.buscar(nombre);
    }
}