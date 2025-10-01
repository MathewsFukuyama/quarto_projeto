public class Motos extends Veiculo {
    private Integer cilindradas;

    public Motos(String nome, Integer ano, Integer modelo, String cor, Boolean unicoDono, Categoria categoria,
            Garagem garagem, Integer cilindradas) {
        super(nome, ano, modelo, cor, unicoDono, categoria, garagem);
        this.cilindradas = cilindradas;
    }

    public Integer getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(Integer cilindradas) {
        this.cilindradas = cilindradas;
    }
    
}
