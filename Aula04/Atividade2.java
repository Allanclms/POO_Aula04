class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome, double notaInicial) {
        this.nome = nome;
        if (notaInicial >= 0 && notaInicial <= 10) {
            this.nota = notaInicial;
        } else {
            this.nota = 0;
            System.out.println("Nota inicial inválida para " + nome + ". Definida como 0.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void adicionarNota(double valor) {
        if (valor > 0) {
            double novaNota = this.nota + valor;
            if (novaNota <= 10) {
                this.nota = novaNota;
                System.out.println(nome + ": Nota adicionada. Nova nota: " + this.nota);
            } else {
                System.out.println(nome + ": Não foi possível adicionar. A nota excederia 10.");
            }
        } else {
            System.out.println(nome + ": Valor para adicionar nota deve ser positivo.");
        }
    }

    public void retirarNota(double valor) {
        if (valor > 0) {
            double novaNota = this.nota - valor;
            if (novaNota >= 0) {
                this.nota = novaNota;
                System.out.println(nome + ": Nota retirada. Nova nota: " + this.nota);
            } else {
                System.out.println(nome + ": Não foi possível retirar. Nota insuficiente.");
            }
        } else {
            System.out.println(nome + ": Valor para retirar nota deve ser positivo.");
        }
    }

    public double consultarNota() {
        return this.nota;
    }
}

public class Atividade2 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Maria", 7.5);
        System.out.println("Nota inicial de " + aluno1.getNome() + ": " + aluno1.consultarNota());

        aluno1.adicionarNota(1.0);
        aluno1.adicionarNota(3.0);
        aluno1.adicionarNota(-0.5);

        aluno1.retirarNota(2.0);
        aluno1.retirarNota(6.0);
        aluno1.retirarNota(-1.0);

        System.out.println("Nota final de " + aluno1.getNome() + ": " + aluno1.consultarNota());
    }
}
