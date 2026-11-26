<%@page import="model.Pesquisa"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Editar Pesquisa - Açaí</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background-color: #f3e5f5; padding: 20px; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
        h1 { color: #4a148c; text-align: center; }
        label { font-weight: bold; color: #4a148c; display: block; margin-top: 10px; margin-bottom: 5px; }
        input, select { width: 100%; padding: 10px; margin-bottom: 10px; border: 1px solid #ce93d8; border-radius: 6px; box-sizing: border-box; }
        button { width: 100%; padding: 12px; background-color: #7b1fa2; color: white; border: none; border-radius: 6px; font-weight: bold; cursor: pointer; margin-top: 15px; }
        button:hover { background-color: #4a148c; }
        .btn-voltar { display: block; text-align: center; margin-top: 15px; color: #7b1fa2; text-decoration: none; }
    </style>
</head>
<body>
    <div class="container">
        <h1>✏️ Editar Pedido</h1>
        <% Pesquisa p = (Pesquisa) request.getAttribute("pesquisa"); %>
        
        <form action="AtualizarPesquisaServlet" method="POST">
            <!-- ID oculto necessário para saber qual a linha da tabela a atualizar -->
            <input type="hidden" name="id" value="<%= p.getId() %>">
            
            <label>Nome:</label>
            <input type="text" name="nomeEntrevistado" value="<%= p.getNomeEntrevistado() %>" required>

            <label>1. Tamanho:</label>
            <select name="q1" required>
                <option value="1" <%= p.getQ1()==1 ? "selected":"" %>>1 - 300ml (Pequeno)</option>
                <option value="2" <%= p.getQ1()==2 ? "selected":"" %>>2 - 500ml (Médio)</option>
                <option value="3" <%= p.getQ1()==3 ? "selected":"" %>>3 - 700ml (Grande)</option>
                <option value="4" <%= p.getQ1()==4 ? "selected":"" %>>4 - 1 Litro (Gigante)</option>
            </select>
            
            <label>2. Base:</label>
            <select name="q2" required>
                <option value="1" <%= p.getQ2()==1 ? "selected":"" %>>1 - Açaí puro tradicional</option>
                <option value="2" <%= p.getQ2()==2 ? "selected":"" %>>2 - Açaí com creme de Ninho</option>
                <option value="3" <%= p.getQ2()==3 ? "selected":"" %>>3 - Açaí com Cupuaçu</option>
                <option value="4" <%= p.getQ2()==4 ? "selected":"" %>>4 - Açaí com creme de Morango</option>
            </select>

            <label>3. Calda:</label>
            <select name="q3" required>
                <option value="1" <%= p.getQ3()==1 ? "selected":"" %>>1 - Leite Condensado</option>
                <option value="2" <%= p.getQ3()==2 ? "selected":"" %>>2 - Mel natural</option>
                <option value="3" <%= p.getQ3()==3 ? "selected":"" %>>3 - Xarope de Guaraná</option>
                <option value="4" <%= p.getQ3()==4 ? "selected":"" %>>4 - Prefiro sem calda</option>
            </select>

            <label>4. Fruta favorita:</label>
            <select name="q4" required>
                <option value="1" <%= p.getQ4()==1 ? "selected":"" %>>1 - Banana</option>
                <option value="2" <%= p.getQ4()==2 ? "selected":"" %>>2 - Morango</option>
                <option value="3" <%= p.getQ4()==3 ? "selected":"" %>>3 - Kiwi</option>
                <option value="4" <%= p.getQ4()==4 ? "selected":"" %>>4 - Manga</option>
            </select>

            <label>5. Crocante:</label>
            <select name="q5" required>
                <option value="1" <%= p.getQ5()==1 ? "selected":"" %>>1 - Granola tradicional</option>
                <option value="2" <%= p.getQ5()==2 ? "selected":"" %>>2 - Flocos de Arroz</option>
                <option value="3" <%= p.getQ5()==3 ? "selected":"" %>>3 - Sucrilhos</option>
                <option value="4" <%= p.getQ5()==4 ? "selected":"" %>>4 - Chocoball</option>
            </select>

            <label>6. Em pó:</label>
            <select name="q6" required>
                <option value="1" <%= p.getQ6()==1 ? "selected":"" %>>1 - Leite em pó</option>
                <option value="2" <%= p.getQ6()==2 ? "selected":"" %>>2 - Paçoca</option>
                <option value="3" <%= p.getQ6()==3 ? "selected":"" %>>3 - Farinha Láctea</option>
                <option value="4" <%= p.getQ6()==4 ? "selected":"" %>>4 - Amendoim</option>
            </select>

            <label>7. Premium:</label>
            <select name="q7" required>
                <option value="1" <%= p.getQ7()==1 ? "selected":"" %>>1 - Creme de Avelã</option>
                <option value="2" <%= p.getQ7()==2 ? "selected":"" %>>2 - Bombom picado</option>
                <option value="3" <%= p.getQ7()==3 ? "selected":"" %>>3 - Gotas de Chocolate</option>
                <option value="4" <%= p.getQ7()==4 ? "selected":"" %>>4 - KitKat</option>
            </select>

            <label>8. Textura:</label>
            <select name="q8" required>
                <option value="1" <%= p.getQ8()==1 ? "selected":"" %>>1 - Congelado e firme</option>
                <option value="2" <%= p.getQ8()==2 ? "selected":"" %>>2 - Cremoso</option>
                <option value="3" <%= p.getQ8()==3 ? "selected":"" %>>3 - Mais líquido</option>
                <option value="4" <%= p.getQ8()==4 ? "selected":"" %>>4 - Metade/metade</option>
            </select>

            <button type="submit">Salvar Alterações</button>
        </form>
        <a href="RelatorioServlet" class="btn-voltar">⬅️ Cancelar e Voltar</a>
    </div>
</body>
</html>