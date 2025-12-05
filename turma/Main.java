package turma;

public class Main {
    public static void main(String[] args) {
        Professor p1 = new Professor("Augusto");

        Turma t1 = new Turma("ADS-101");
        t1.setProfessor(p1);
        t1.resumo();

        Professor p2 = new Professor("Mariana");
        t1.setProfessor(p2);
        t1.resumo();
    }
}

