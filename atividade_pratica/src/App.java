public class App {
    public static void main(String[] args) throws Exception {
        Garagem garagem1 = new Garagem("Garagem do João", "São Paulo");
        Garagem garagem2 = new Garagem("Garagem da Maria", "Rio de Janeiro");

        Categoria categoria1 = new Categoria("Esportivo");
        Categoria categoria2 = new Categoria("SUV");

        Veiculo veiculo1 = new Veiculo("Carro A", 2020, 2021, "Vermelho", true, categoria1, garagem1);
        Veiculo veiculo2 = new Veiculo("Carro B", 2019, 2020, "Azul", false, categoria2, garagem2);

        veiculo1.salvar();

        Motos moto1 = new Motos("Moto A", 2021, 2022, "Preto", true, categoria1, garagem1, 600);
        Motos moto2 = new Motos("Moto B", 2018, 2019, "Branco", false, categoria2, garagem2, 750);

        System.out.println("Veículo 1: " + veiculo1.getNome() + ", Ano: " + veiculo1.getAno() + ", Modelo: " + veiculo1.getModelo() +
                ", Cor: " + veiculo1.getCor() + ", Único Dono: " + veiculo1.getUnicoDono() +
                ", Categoria: " + veiculo1.getCategoria().getDescricao() +
                ", Garagem: " + veiculo1.getGaragem().getNome() + ", Cidade: " + veiculo1.getGaragem().getCidade());

        System.out.println("Veículo 2: " + veiculo2.getNome() + ", Ano: " + veiculo2.getAno() + ", Modelo: " + veiculo2.getModelo() +
                ", Cor: " + veiculo2.getCor() + ", Único Dono: " + veiculo2.getUnicoDono() +
                ", Categoria: " + veiculo2.getCategoria().getDescricao() +
                ", Garagem: " + veiculo2.getGaragem().getNome() + ", Cidade: " + veiculo2.getGaragem().getCidade());

        System.out.println("Moto 1: " + moto1.getNome() + ", Ano: " + moto1.getAno() + ", Modelo: " + moto1.getModelo() +
                ", Cor: " + moto1.getCor() + ", Único Dono: " + moto1.getUnicoDono() +
                ", Categoria: " + moto1.getCategoria().getDescricao() + ", Cilindradas: " + moto1.getCilindradas() +
                ", Garagem: " + moto1.getGaragem().getNome() + ", Cidade: " + moto1.getGaragem().getCidade());
    }
}
