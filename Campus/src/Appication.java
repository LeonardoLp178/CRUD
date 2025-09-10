import javafx.application.Application;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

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
    private final List<Tarea> tareas = new ArrayList<>();
    private int nextId = 1;

    private TableView<Tarea> tableView;
    private ObservableList<Tarea> tareasObservable;

    private TextField tituloField;
    private TextArea descripcionArea;
    private ComboBox<String> prioridadBox;
    private DatePicker fechaPicker;

    @Override
    public void start(Stage primaryStage) {
        tareasObservable = FXCollections.observableArrayList();

        tituloField = new TextField();
        descripcionArea = new TextArea();
        prioridadBox = new ComboBox<>(FXCollections.observableArrayList("Alta", "Media", "Baja"));
        fechaPicker = new DatePicker();

        tableView = new TableView<>();
        tableView.setItems(tareasObservable);
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> cargarTarea(newSel));

        TableColumn<Tarea, String> colTitulo = new TableColumn<>("Titulo");
        colTitulo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitulo()));

        TableColumn<Tarea, String> colPrioridad = new TableColumn<>("Prioridad");
        colPrioridad.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPrioridad()));

        TableColumn<Tarea, String> colFecha = new TableColumn<>("Fecha Limite");
        colFecha.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFechaLimite().toString()));

        tableView.getColumns().addAll(colTitulo, colPrioridad, colFecha);

        Button agregarBtn = new Button("Agregar");
        agregarBtn.setOnAction(e -> agregarTarea());

        Button editarBtn = new Button("Editar");
        editarBtn.setOnAction(e -> editarTarea());

        Button eliminarBtn = new Button("Eliminar");
        eliminarBtn.setOnAction(e -> eliminarTarea());

        Button limpiarBtn = new Button("Limpiar");
        limpiarBtn.setOnAction(e -> limpiarCampos());

        HBox botones = new HBox(10, agregarBtn, editarBtn, eliminarBtn, limpiarBtn);
        botones.setPadding(new Insets(10));

        GridPane formulario = new GridPane();
        formulario.setPadding(new Insets(10));
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.add(new Label("Titulo:"), 0, 0);
        formulario.add(tituloField, 1, 0);
        formulario.add(new Label("Descripcion:"), 0, 1);
        formulario.add(descripcionArea, 1, 1);
        formulario.add(new Label("Prioridad:"), 0, 2);
        formulario.add(prioridadBox, 1, 2);
        formulario.add(new Label("Fecha Limite:"), 0, 3);
        formulario.add(fechaPicker, 1, 3);

        VBox centro = new VBox(10, formulario, botones, tableView);
        centro.setPadding(new Insets(10));

        Scene scene = new Scene(new BorderPane(centro), 800, 600);
        primaryStage.setTitle("Gestor de Tareas");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private void agregarTarea() {
        Tarea nueva = new Tarea(nextId++, tituloField.getText(), descripcionArea.getText(),
                prioridadBox.getValue(), fechaPicker.getValue());
        tareas.add(nueva);
        actualizarLista();
        limpiarCampos();
    }
    private void editarTarea() {
        Tarea seleccionada = tableView.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            seleccionada.setTitulo(tituloField.getText());
            seleccionada.setDescripcion(descripcionArea.getText());
            seleccionada.setPrioridad(prioridadBox.getValue());
            seleccionada.setFechaLimite(fechaPicker.getValue());
            actualizarLista();
            limpiarCampos();
        }
    }
    private void eliminarTarea() {
        Tarea seleccionada = tableView.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            tareas.removeIf(t -> t.getId() == seleccionada.getId());
            actualizarLista();
            limpiarCampos();
        }
    }
    private void cargarTarea(Tarea tarea) {
        if (tarea != null) {
            tituloField.setText(tarea.getTitulo());
            descripcionArea.setText(tarea.getDescripcion());
            prioridadBox.setValue(tarea.getPrioridad());
            fechaPicker.setValue(tarea.getFechaLimite());
        }
    }
    private void limpiarCampos() {
        tituloField.clear();
        descripcionArea.clear();
        prioridadBox.setValue(null);
        fechaPicker.setValue(null);
        tableView.getSelectionModel().clearSelection();
    }
    private void actualizarLista() {
        tareasObservable.setAll(tareas);
    }
    public static void main(String[] args) {
        launch(args);
    }
}