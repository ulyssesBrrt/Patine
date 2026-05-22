import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int bateria;
        int ocupado;
        boolean cronometro = false;

        System.out.print("Qual a porcentagem da bateria:");
        bateria = sc.nextInt();

        System.out.print("O patinete ta ocupado? (1-Sim / 2-Nao):");
        ocupado = sc.nextInt();

        Patinete patinete = new Patinete(bateria);
        Usuario usuario = new Usuario(ocupado);

        try {

            if (patinete.getBateria() < 20) {
                throw new BateriaFracaException();
            }

            if (usuario.getOcupado() == 1) {
                throw new OcupadoException();
            }

            System.out.println("Patinete destravado");

            cronometro = true;

            System.out.println("Cronometro de cobranca ativado");

        } catch (BateriaFracaException e) {

            System.out.println(e.getMessage());

        } catch (OcupadoException e) {

            System.out.println(e.getMessage());
        }

        if (cronometro == false) {

            System.out.println("Cronometro nao foi ativado");
        }

        sc.close();
    }
}