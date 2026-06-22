package controller;

import dao.JadwalDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lib.Navigator;
import model.JadwalPelajaran;

public class ViewJadwalController {

    @FXML
    private TableView<JadwalPelajaran> tableJadwal;

    @FXML
    private TableColumn<JadwalPelajaran, Integer> colId;

    @FXML
    private TableColumn<JadwalPelajaran, String> colMapel;

    @FXML
    private TableColumn<JadwalPelajaran, String> colGuru;

    @FXML
    private TableColumn<JadwalPelajaran, String> colHari;

    @FXML
    private TableColumn<JadwalPelajaran, String> colJamMulai;

    @FXML
    private TableColumn<JadwalPelajaran, String> colJamSelesai;

    @FXML
    private Button btnTambah, btnEdit, btnLihat, btnHapus, btnKembali;

    private JadwalDAO dao = new JadwalDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMapel.setCellValueFactory(new PropertyValueFactory<>("mataPelajaran"));
        colGuru.setCellValueFactory(new PropertyValueFactory<>("guru"));
        colHari.setCellValueFactory(new PropertyValueFactory<>("hari"));
        colJamMulai.setCellValueFactory(new PropertyValueFactory<>("jamMulai"));
        colJamSelesai.setCellValueFactory(new PropertyValueFactory<>("jamSelesai"));

        loadData();

        tableJadwal.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        btnKembali.setOnAction(e -> handleKembali());
        btnTambah.setOnAction(e -> formTambahJadwal());
        btnEdit.setOnAction(e -> editJadwal(e));
        btnLihat.setOnAction(e -> lihatJadwal(e));
        btnHapus.setOnAction(e -> hapusJadwal());

    }

    private void loadData() {
        ObservableList<JadwalPelajaran> data = FXCollections.observableArrayList(dao.getAll());

        tableJadwal.setItems(data);
    }

    private void formTambahJadwal() {

        Navigator.switchScene(btnTambah, "/view/jadwal_pelajaran.fxml");
    }

    private void editJadwal(ActionEvent action) {
        JadwalPelajaran selected = tableJadwal.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pilih data jadwal terlebih dahulu");
            alert.show();

            return;
        } else {
            try {
                FXMLLoader loader = Navigator.getLoader("/view/jadwal_pelajaran.fxml");

                Stage stage = (Stage) ((Node) action.getSource()).getScene().getWindow();
                Scene scene = new Scene(loader.load());

                TambahJadwalController controller = loader.getController();
                controller.editData(selected);

                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    private void lihatJadwal(ActionEvent action) {
        JadwalPelajaran selected = tableJadwal.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pilih data jadwal terlebih dahulu");
            alert.show();

            return;
        } else {
            try {
                FXMLLoader loader = Navigator.getLoader("/view/detail_jadwal.fxml");
                Stage stage = (Stage) ((Node) action.getSource()).getScene().getWindow();
                Scene scene = new Scene(loader.load());

                DetailJadwalController controller = loader.getController();
                controller.setData(selected);

                stage.setScene(scene);
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void hapusJadwal() {
        JadwalPelajaran selected = tableJadwal.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pilih data jadwal terlebih dahulu");
            alert.show();

            return;
        } else {

            if (dao.hapus(selected.getId())) {
                loadData();
            }
        }
    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/dashboard_admin.fxml");
    }

}
