class Animal {
    private String nome;
    private String especie;

    public Animal(String nome, String especie) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        } else {
            this.nome = "Desconhecido";
        }
        if (especie != null && !especie.isBlank()) {
            this.especie = especie;
        } else {
            this.especie = "Desconhecida";
        }
    }

    public String consultarDados() {
        return "Nome: " + this.nome + ", Espécie: " + this.especie;
    }

    public void mudarNome(String novoNome) {
        if (novoNome != null && !novoNome.isBlank()) {
            this.nome = novoNome;
            System.out.println("Nome do animal alterado para: " + this.nome);
        } else {
            System.out.println("Erro: O novo nome não pode ser vazio ou em branco.");
        }
    }
}

public class Atividade3 {
    public static void main(String[] args) {
        Animal meuPet = new Animal("Rex", "Cachorro");
        System.out.println(meuPet.consultarDados());

        meuPet.mudarNome("Buddy");
        System.out.println(meuPet.consultarDados());

        meuPet.mudarNome("");
        System.out.println(meuPet.consultarDados());

        meuPet.mudarNome(null);
        System.out.println(meuPet.consultarDados());

        meuPet.mudarNome("Fido");
        System.out.println(meuPet.consultarDados());
    }
}
