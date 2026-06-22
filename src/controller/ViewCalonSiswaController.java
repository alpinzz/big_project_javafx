package controller;

import dao.CalonSiswaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lib.Navigator;
import model.CalonSiswa;
import util.Session;

public class ViewCalonSiswaController {
    @FXML
    private TableView<CalonSiswa> tableCalonSiswa;

    @FXML
    private TableColumn<CalonSiswa, String> colNoPendaftaran;

    @FXML
    private TableColumn<CalonSiswa, String> colNis;

    @FXML
    private TableColumn<CalonSiswa, String> colNama;

    @FXML
    private TableColumn<CalonSiswa, String> colNik;

    @FXML
    private TableColumn<CalonSiswa, String> colNisn;

    @FXML
    private TextField txtCari;

    @FXML
    private Button btnLihat, btnKembali;

    private ObservableList<CalonSiswa> allData;

    private CalonSiswaDAO calonSiswa = new CalonSiswaDAO();

    @FXML
    public void initialize() {
        colNoPendaftaran.setCellValueFactory(new PropertyValueFactory<>("noPendaftaran"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colNis.setCellValueFactory(new PropertyValueFactory<>("nis"));
        colNik.setCellValueFactory(new PropertyValueFactory<>("nik"));
        colNisn.setCellValueFactory(new PropertyValueFactory<>("nisn"));

        loadData();

        txtCari.textProperty().addListener((obs, oldValue, newValue) -> {

            if (newValue == null || newValue.trim().isEmpty()) {
                tableCalonSiswa.setItems(allData);
                return;
            }

            ObservableList<CalonSiswa> filtered = FXCollections.observableArrayList();

            for (CalonSiswa siswa : allData) {
                if (siswa.getAgama() != null && siswa.getNama().toLowerCase().contains(newValue.toLowerCase())) {
                    filtered.add(siswa);
                }
            }

            tableCalonSiswa.setItems(filtered);
        });

        btnLihat.setOnAction(e -> lihatDetail());
        btnKembali.setOnAction(e -> handleKembali());
    }

    private void loadData() {
        // ObservableList<CalonSiswa> data =
        // FXCollections.observableArrayList(calonSiswa.getAll());

        allData = FXCollections.observableArrayList(calonSiswa.getAll());

        tableCalonSiswa.setItems(allData);
    }

    private void lihatDetail() {
        CalonSiswa selected = tableCalonSiswa.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pilih calon siswa");
            alert.showAndWait();
            return;
        }

        Session.setCalonSiswa(selected.getId());

        try {
            FXMLLoader loader = Navigator.getLoader("/view/detail_calon_siswa.fxml");
            Scene scene = new Scene(loader.load());

            DetailCalonSiswaController controller = loader.getController();
            controller.setData(selected);

            Stage stage = (Stage) btnLihat.getScene().getWindow();

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/dashboard_admin.fxml");
    }
}
