package br.com.gabriel.azureai;

import br.com.gabriel.azureai.dao.ConexaoBD;
import br.com.gabriel.azureai.service.AnalisadorSentimento;
import org.json.JSONObject;
import java.sql.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Connection conexao = ConexaoBD.conectar();
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== 💬 Análise de Sentimento com Azure Cognitive Services ===");

            while (true) {
                System.out.print("\nDigite um texto para análise (ou 'sair' para encerrar): ");
                String texto = scanner.nextLine().trim();

                if (texto.equalsIgnoreCase("sair")) {
                    System.out.println("Encerrando o programa. Até mais!");
                    break;
                }

                // 🔹 Envia o texto para o serviço de IA
                JSONObject resultado = AnalisadorSentimento.analisarTexto(texto);
                String sentimento = resultado.getString("sentiment");
                JSONObject scores = resultado.getJSONObject("confidenceScores");

                double positivo = scores.getDouble("positive");
                double neutro = scores.getDouble("neutral");
                double negativo = scores.getDouble("negative");

                System.out.println("\n🔍 Resultado da análise:");
                System.out.println("Sentimento geral: " + sentimento);
                System.out.printf("Confiança → Positivo: %.2f | Neutro: %.2f | Negativo: %.2f%n",
                        positivo, neutro, negativo);

                // 🔹 Grava no banco de dados
                PreparedStatement ps = conexao.prepareStatement(
                    "INSERT INTO analise_texto (texto, sentimento, positivo, neutro, negativo) VALUES (?, ?, ?, ?, ?)"
                );
                ps.setString(1, texto);
                ps.setString(2, sentimento);
                ps.setDouble(3, positivo);
                ps.setDouble(4, neutro);
                ps.setDouble(5, negativo);
                ps.executeUpdate();

                System.out.println("✅ Análise salva com sucesso no banco de dados!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
