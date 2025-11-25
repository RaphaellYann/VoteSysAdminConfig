package com.votesys.votesysadminconfig.controller;

import com.votesys.votesysadminconfig.model.DAO.EnderecoDAO;
import com.votesys.votesysadminconfig.model.Endereco;
import com.votesys.votesysadminconfig.utils.JPAUtils;
import jakarta.persistence.EntityManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TesteBancoApiBancoController {


    @FXML
    private TextArea txtEndereco;

    @FXML
    private TextField txtCep;

    public void consultar(ActionEvent actionEvent) {
        try {
            String urlEndereco = "https://viacep.com.br/ws/" + txtCep.getText() + "/json/";
            URL url = new URL(urlEndereco);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");

            int status = conn.getResponseCode();

            if (status == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }

                in.close();

                txtEndereco.setText(response.toString());

                // AJUSTE 1: Correção da sintaxe (faltava a vírgula)
                salvarEndereco(response.toString(), txtCep.getText());
            }

        } catch (Exception e) {
            // Mantido como no original
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Dados do Banco");
        alert.setHeaderText(null);
        alert.setContentText("CEP: " + txtCep.getText());

        alert.showAndWait();
    }

    public void voltar(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/votesys/votesysadminconfig/menu-view.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }

    private boolean salvarEndereco(String endereco, String cep) {
        try{
            EntityManager em = JPAUtils.getEntityManager();

            // AJUSTE 2: Correção do nome da variável para 'em'
            EnderecoDAO enderecoDAO = new EnderecoDAO(em);

            Endereco enderecoBanco = new Endereco();
            enderecoBanco.setCep(cep);
            enderecoBanco.setEndereco(endereco);

            enderecoDAO.salvar(enderecoBanco);

            return true;

        }catch (Exception e){
            // Mantido como no original
            return false;
        }
    }
}