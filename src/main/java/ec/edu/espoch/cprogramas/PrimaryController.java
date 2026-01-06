package ec.edu.espoch.cprogramas;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class PrimaryController {

    @FXML private VBox panelMenu;
    @FXML private VBox panelFormulario;
    @FXML private VBox panelLista;

    @FXML private TextField txtNombre;
    @FXML private TextField txtID;
    @FXML private TextField txtLibro;
    @FXML private TextField txtDias;

    @FXML private ComboBox<String> cbEstado;
    @FXML private ListView<String> listaPrestamos;

    private int indiceEditar = -1;

    @FXML
    public void initialize() {
        cbEstado.getItems().addAll(
                "Disponible",
                "Prestado",
                "Dañado"
        );
    }

    // ================= NAVEGACIÓN =================

    @FXML
    private void mostrarFormulario() {
        panelMenu.setVisible(false);
        panelFormulario.setVisible(true);
        panelLista.setVisible(false);
    }

    @FXML
    private void mostrarLista() {
        panelMenu.setVisible(false);
        panelFormulario.setVisible(false);
        panelLista.setVisible(true);
    }

    @FXML
    private void volverMenu() {
        panelMenu.setVisible(true);
        panelFormulario.setVisible(false);
        panelLista.setVisible(false);
        limpiarCampos();
        indiceEditar = -1;
    }

    // ================= LÓGICA =================

    @FXML
    private void agregarPrestamo() {

        String prestamo =
                "Nombre: " + txtNombre.getText() +
                " | ID: " + txtID.getText() +
                " | Libro: " + txtLibro.getText() +
                " | Días: " + txtDias.getText() +
                " | Estado: " + cbEstado.getValue();

        if (indiceEditar >= 0) {
            // EDITAR → volver a la lista
            listaPrestamos.getItems().set(indiceEditar, prestamo);
            indiceEditar = -1;
            limpiarCampos();
            mostrarLista();
        } else {
            // NUEVO → volver al menú
            listaPrestamos.getItems().add(prestamo);
            limpiarCampos();
            volverMenu();
        }
    }

    @FXML
    private void editarPrestamo() {

        indiceEditar = listaPrestamos.getSelectionModel().getSelectedIndex();
        if (indiceEditar == -1) return;

        String[] partes = listaPrestamos.getItems()
                .get(indiceEditar)
                .split(" \\| ");

        txtNombre.setText(partes[0].replace("Nombre: ", ""));
        txtID.setText(partes[1].replace("ID: ", ""));
        txtLibro.setText(partes[2].replace("Libro: ", ""));
        txtDias.setText(partes[3].replace("Días: ", ""));
        cbEstado.setValue(partes[4].replace("Estado: ", ""));

        mostrarFormulario();
    }

    @FXML
    private void eliminarPrestamo() {
        int index = listaPrestamos.getSelectionModel().getSelectedIndex();
        if (index != -1) {
            listaPrestamos.getItems().remove(index);
        }
    }

    @FXML
    private void salir() {
        System.exit(0);
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtID.clear();
        txtLibro.clear();
        txtDias.clear();
        cbEstado.setValue(null);
    }
}
