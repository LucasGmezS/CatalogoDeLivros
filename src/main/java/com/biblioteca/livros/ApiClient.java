package com.biblioteca.livros;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {
    // Método para buscar livros na API
    public String buscarLivros(String termoBusca) {
        StringBuilder resultado = new StringBuilder();

        try {
            // 1. Monta a URL da API com o termo de busca
            String urlApi = "https://gutendex.com/books/?search=" + termoBusca.replace(" ", "%20");
            URL url = new URL(urlApi);

            // 2. Abre a conexão HTTP
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            // 3. Verifica se a resposta foi bem-sucedida (código 200)
            if (conexao.getResponseCode() == 200) {
                // 4. Lê a resposta da API
                BufferedReader leitor = new BufferedReader(
                        new InputStreamReader(conexao.getInputStream())
                );

                String linha;
                while ((linha = leitor.readLine()) != null) {
                    resultado.append(linha);
                }
                leitor.close();
            } else {
                System.out.println("Erro: API retornou código " + conexao.getResponseCode());
            }

        } catch (Exception e) {
            System.out.println("Erro ao acessar a API:");
            e.printStackTrace();
        }

        return resultado.toString();
    }
}
