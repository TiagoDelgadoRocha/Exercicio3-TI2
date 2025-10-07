package br.com.seuprojeto.app;

import static spark.Spark.*;

import br.com.seuprojeto.dao.ProdutoDAO;
import br.com.seuprojeto.modelo.Produto;

public class Aplicacao {

    public static void main(String[] args) {
        // Define a porta em que o servidor vai rodar
        port(8080);
        
        // Configura a pasta onde os arquivos estáticos (HTML, CSS) estarão
        // A pasta "public" deve estar dentro de "src/main/resources"
        staticFiles.location("/public");
        
        ProdutoDAO produtoDAO = new ProdutoDAO();

        // --- DEFINIÇÃO DAS ROTAS ---

        // Rota para receber os dados do formulário e INSERIR um produto
        post("/produto/inserir", (request, response) -> {
            String nome = request.queryParams("nome");
            double preco = Double.parseDouble(request.queryParams("preco"));
            
            Produto produto = new Produto();
            produto.setNome(nome);
            produto.setPreco(preco);
            
            produtoDAO.inserir(produto);
            
            return "Produto " + nome + " cadastrado com sucesso! <br><a href='/index.html'>Voltar</a>";
        });
        
        // Rota para MOSTRAR todos os produtos cadastrados
        get("/produtos", (request, response) -> {
            StringBuilder html = new StringBuilder("<h1>Lista de Produtos</h1>");
            html.append("<table border='1'><tr><th>ID</th><th>Nome</th><th>Preço</th></tr>");
            
            for (Produto p : produtoDAO.listar()) {
                html.append("<tr>");
                html.append("<td>").append(p.getId()).append("</td>");
                html.append("<td>").append(p.getNome()).append("</td>");
                html.append("<td>").append(String.format("R$ %.2f", p.getPreco())).append("</td>");
                html.append("</tr>");
            }
            
            html.append("</table>");
            html.append("<br><a href='/index.html'>Voltar</a>");
            return html.toString();
        });
    }
}