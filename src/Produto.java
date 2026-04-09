public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    private boolean ativo;

    // Construtor padrão
    public Produto(){
        this.nome = "Sem nome";
        this.preco = 0.0;
        this.quantidade = 0;
        this.ativo = false;
    }

    // Construtor parametrizado
    public Produto(String nome, double preco, int quantidade, boolean ativo){
        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);
        this.ativo = ativo;
    }

    // Getters e Setters com validação
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco < 0){
            throw new IllegalArgumentException("Preço inválido");
        }
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if(quantidade < 0){
            throw new IllegalArgumentException("Quantidade inválida");
        }
        this.quantidade = quantidade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Método específico 1
    public double calcularValorTotal(){
        return preco * quantidade;
    }

    // Método específico 2
    public void ativarProduto(){
        this.ativo = true;
    }

    // toString
    @Override
    public String toString(){
        return "Produto: " + nome +
               " | Preço: " + preco +
               " | Quantidade: " + quantidade +
               " | Ativo: " + ativo +
               " | Total: " + calcularValorTotal();
    }
}
