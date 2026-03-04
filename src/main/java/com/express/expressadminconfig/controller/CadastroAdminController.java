package com.express.expressadminconfig.controller;

import com.express.expressadminconfig.model.Admin;
import com.express.expressadminconfig.model.DAO.AdminDAO;
import com.express.expressadminconfig.utils.JPAUtils;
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
    private PasswordField senhaField;

    // --- CORREÇÃO: A declaração que faltava ---
    @FXML
    private TextField telefoneField;

    @FXML
    void cadastrar(ActionEvent event) {
        String nome = nomeField.getText();
        String email = emailField.getText();
        String senha = senhaField.getText();
        // Verifica se o campo telefone existe para evitar NullPointerException
        String telefone = telefoneField != null ? telefoneField.getText() : "";

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || telefone.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Erro de Validação", "Todos os campos são obrigatórios!");
            return;
        }

        Admin admin = new Admin();
        admin.setNome(nome);
        admin.setEmail(email);
        admin.setTelefone(telefone);
        admin.setRole("ROLE_ADMIN");

        // Hash da senha
        String hashSenha = BCrypt.hashpw(senha, BCrypt.gensalt());
        admin.setSenha(hashSenha);

        EntityManager em = null;
        try {
            em = JPAUtils.getEntityManager();

            // --- ALTERAÇÃO: Removemos o begin() e commit() daqui ---
            // O AdminDAO já deve estar abrindo e fechando a transação internamente.

            AdminDAO adminDAO = new AdminDAO(em);
            adminDAO.salvar(admin);

            // Se chegou aqui, é porque salvou com sucesso
            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Administrador cadastrado com sucesso!");
            limparCampos();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erro no Banco de Dados", "Erro: " + e.getMessage());
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    @FXML
    void voltar(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/express/expressadminconfig/menu-view.fxml"));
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
        senhaField.clear();
        // Limpar o telefone também
        if (telefoneField != null) telefoneField.clear();
    }
}