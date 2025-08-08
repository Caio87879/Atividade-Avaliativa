import java.util.ArrayList;

class Professor {
    String nome;
    int anosExperiencia;

    public Professor(String nome, int anosExperiencia) {
        this.nome = nome;
        this.anosExperiencia = anosExperiencia;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Professor> professores = new ArrayList<>();

        professores.add(new Professor("Josephi", 10));
        professores.add(new Professor("Cleiton", 38));
        professores.add(new Professor("Jeniffer", 47));
        professores.add(new Professor("Lorrane", 6));
        professores.add(new Professor("Paola", 9));

        System.out.println("Professores com mais de 10 anos de experiência: ");

        int totalAnos = 0;
        for (Professor professor : professores) {
            if (professor.anosExperiencia > 10) {
                System.out.println(professor.nome + " tem " + professor.anosExperiencia + " anos ensinando.");
            }
            totalAnos += professor.anosExperiencia;
        }

        double mediaEnsinando = (double) totalAnos / professores.size();
        System.out.println("\nTotal de anos ensinando de todos os professores: " + totalAnos + " anos");
        System.out.println("Média de anos: " + mediaEnsinando);
    }
}