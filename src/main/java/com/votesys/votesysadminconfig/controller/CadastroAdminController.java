package com.votesys.votesysadminconfig.controller;

import com.votesys.votesysadminconfig.model.Admin;
import com.votesys.votesysadminconfig.model.DAO.AdminDAO;
import com.votesys.votesysadminconfig.utils.JPAUtils;
import jakarta.persistence.EntityManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
import java.io.IOException;

public class CadastroAdminController {

    @FXML
    private TextField nomeField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField cpfField;

    @FXML
    private PasswordField senhaField;

    @FXML
    void cadastrar(ActionEvent event) {
        String nome = nomeField.getText();
        String email = emailField.getText();
        String cpf = cpfField.getText();
        String senha = senhaField.getText();

        if (nome.isEmpty() || email.isEmpty() || cpf.isEmpty() || senha.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Erro de Validação", "Todos os campos são obrigatórios!");
            return;
        }

        Admin admin = new Admin();
        admin.setNome(nome);
        admin.setEmail(email);
        admin.setCpf(cpf);

        admin.setRole("ROLE_ADMIN_GERAL");

        String hashSenha = BCrypt.hashpw(senha, BCrypt.gensalt());
        admin.setSenha(hashSenha);

        try {
            EntityManager em = JPAUtils.getEntityManager();
            AdminDAO adminDAO = new AdminDAO(em);
            adminDAO.salvar(admin);
            em.close();

            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Admin Geral Cadastrado!");
            limparCampos();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erro no Banco de Dados", "Erro: " + e.getMessage());
        }
    }

    @FXML
    void voltar(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/votesys/votesysadminconfig/menu-view.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void limparCampos() {
        nomeField.clear();
        emailField.clear();
        cpfField.clear();
        senhaField.clear();
    }
}