import javafx.application.Application;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CRUD extends Application {

    public static class Tarea {
        private int id;
        private String titulo;
        private String descripcion;
        private String prioridad;
        private LocalDate fechaLimite;

        public Tarea(int id, String titulo, String descripcion, String prioridad, LocalDate fechaLimite) {
            this.id = id;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.prioridad = prioridad;
            this.fechaLimite = fechaLimite;
        }

        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }
        public String getTitulo() {
            return titulo;
        }
        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }
        public String getDescripcion() {
            return descripcion;
        }
        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }
        public String getPrioridad() {
            return prioridad;
        }
        public void setPrioridad(String prioridad) {
            this.prioridad = prioridad;
        }
        public LocalDate getFechaLimite() {
            return fechaLimite;
        }
        public void setFechaLimite(LocalDate fechaLimite) {
            this.fechaLimite = fechaLimite;
        }
    }
}