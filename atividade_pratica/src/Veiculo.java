public class Veiculo {
    private String nome;
    private Integer ano;
    private Integer modelo;
    private String cor;
    private Boolean unicoDono;
    private Categoria categoria;
    private Garagem garagem;
    
    public Veiculo(String nome, Integer ano, Integer modelo, String cor, Boolean unicoDono, Categoria categoria,
            Garagem garagem) {
        this.nome = nome;
        this.ano = ano;
        this.modelo = modelo;
        this.cor = cor;
        this.unicoDono = unicoDono;
        this.categoria = categoria;
        this.garagem = garagem;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Integer getModelo() {
        return modelo;
    }

    public void setModelo(Integer modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Boolean getUnicoDono() {
        return unicoDono;
    }

    public void setUnicoDono(Boolean unicoDono) {
        this.unicoDono = unicoDono;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Garagem getGaragem() {
        return garagem;
    }

    public void setGaragem(Garagem garagem) {
        this.garagem = garagem;
    }

    void salvar(){
        System.out.println("Dados salvos com sucesso!");
    }
    
}
