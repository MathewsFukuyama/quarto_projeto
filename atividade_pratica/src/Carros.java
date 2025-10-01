public class Carros extends Veiculo {
    private String motorizacaoCV;
    private Integer qtdeMarcha;
    private String opcionais;

    public Carros(String nome, Integer ano, Integer modelo, String cor, Boolean unicoDono, Categoria categoria,
            Garagem garagem, String motorizacaoCV, Integer qtdeMarcha, String opcionais) {
        super(nome, ano, modelo, cor, unicoDono, categoria, garagem);
        this.motorizacaoCV = motorizacaoCV;
        this.qtdeMarcha = qtdeMarcha;
        this.opcionais = opcionais;
    }

    public String getMotorizacaoCV() {
        return motorizacaoCV;
    }

    public void setMotorizacaoCV(String motorizacaoCV) {
        this.motorizacaoCV = motorizacaoCV;
    }

    public Integer getQtdeMarcha() {
        return qtdeMarcha;
    }

    public void setQtdeMarcha(Integer qtdeMarcha) {
        this.qtdeMarcha = qtdeMarcha;
    }

    public String getOpcionais() {
        return opcionais;
    }

    public void setOpcionais(String opcionais) {
        this.opcionais = opcionais;
    }

    

    
    
}
