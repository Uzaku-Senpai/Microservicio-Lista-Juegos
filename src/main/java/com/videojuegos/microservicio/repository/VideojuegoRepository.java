package com.videojuegos.microservicio.repository;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VideojuegoRepository {

    private List<String> juegos = new ArrayList<>();
    
        public VideojuegoRepository(){
        juegos.add("Fifa");
        juegos.add("Minecraft");
        juegos.add("Mario Kart");
        juegos.add("Mortal Combat");
    }
    public List<String> obtenerJuegos(){
        return juegos;
    }
    // metodo agregado (post)
    public void agregarJuego(String nombre){
        juegos.add(nombre);
    }
    // metodo para eliminar (delete)
    public void eliminarJuego(String nombre){
        juegos.remove(nombre);
    }
    // metodo para modificar (put)
    public void modificarJuego(String antiguo,String nuevo){
        int index = juegos.indexOf(antiguo);
        if (index != -1){
            juegos.set(index, nuevo);
        }
    }
    // metodo buscar por nombre (get)
    public String buscarJuego(String nombre){
        if (juegos.contains(nombre)){
            return nombre;
        }
        return "No encontrado";
    }
}