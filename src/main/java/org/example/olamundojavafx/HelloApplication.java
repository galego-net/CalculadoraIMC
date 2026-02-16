package org.example.olamundojavafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        // --- 1. CRIAR OS COMPONENTES VISUAIS ---

        // Título da aplicação
        Label lblTitulo = new Label("Calculadora de IMC");
        lblTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        // Campo para o Peso
        Label lblPeso = new Label("Digite seu Peso (kg):");
        TextField txtPeso = new TextField();
        txtPeso.setPromptText("Ex: 70.5"); // Texto fantasma de ajuda
        txtPeso.setMaxWidth(200); // Limita a largura da caixa

        // Campo para a Altura
        Label lblAltura = new Label("Digite sua Altura (m):");
        TextField txtAltura = new TextField();
        txtAltura.setPromptText("Ex: 1.75");
        txtAltura.setMaxWidth(200);

        // Botão de Calcular
        Button btnCalcular = new Button("Calcular IMC");
        btnCalcular.setStyle("-fx-background-color: #0078d7; -fx-text-fill: white;"); // Estilo CSS básico

        // Onde o resultado vai aparecer
        Label lblResultado = new Label("Aguardando valores...");
        lblResultado.setFont(Font.font("Arial", 14));

        // --- 2. LÓGICA (O QUE ACONTECE NO CLIQUE) ---

        btnCalcular.setOnAction(e -> {
            try {
                // Pega o texto digitado (String) e converte para número (Double)
                // O replace é para aceitar tanto vírgula quanto ponto
                String strPeso = txtPeso.getText().replace(",", ".");
                String strAltura = txtAltura.getText().replace(",", ".");

                double peso = Double.parseDouble(strPeso);
                double altura = Double.parseDouble(strAltura);

                // Cálculo do IMC
                double imc = peso / (altura * altura);

                // Formatação da mensagem
                String classificacao;
                if (imc < 18.5) classificacao = "Abaixo do peso";
                else if (imc < 25) classificacao = "Peso normal";
                else if (imc < 30) classificacao = "Sobrepeso";
                else classificacao = "Obesidade";

                // Atualiza o Label de resultado (String.format limita a 2 casas decimais)
                lblResultado.setText(String.format("IMC: %.2f - %s", imc, classificacao));
                lblResultado.setTextFill(Color.BLACK); // Cor normal

            } catch (NumberFormatException erro) {
                // Se o usuário digitar letras ou deixar vazio, entra aqui
                lblResultado.setText("Erro: Digite apenas números!");
                lblResultado.setTextFill(Color.RED); // Texto vermelho de erro
            }
        });

        // --- 3. LAYOUT (ORGANIZAÇÃO) ---

        VBox layout = new VBox(15); // Espaçamento vertical de 15px entre os itens
        layout.setPadding(new Insets(20)); // Margem interna de 20px
        layout.setAlignment(Pos.CENTER); // Centraliza tudo no meio da janela

        // Adiciona todos os componentes na ordem que devem aparecer
        layout.getChildren().addAll(lblTitulo, lblPeso, txtPeso, lblAltura, txtAltura, btnCalcular, lblResultado);

        // --- 4. CENA E PALCO ---
        Scene scene = new Scene(layout, 350, 400);
        stage.setTitle("Calculadora IMC JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}