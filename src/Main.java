import java.util.Scanner;
public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int horaInicail, horaFinal, duracao;

        System.out.println("Quantas horas você jogou?");
        System.out.println("Digite que horas começou: ");
        horaInicail = sc.nextInt();
        System.out.println("Digite que horas terminou: ");
        horaFinal = sc.nextInt();
        duracao = 0;

        if (horaInicail < horaFinal) {
            duracao = horaFinal - horaInicail;
        } else {
            duracao = 24 - horaInicail + horaFinal;
        }

        System.out.printf("Você jogou por %d horas %n", duracao);
    }
}





