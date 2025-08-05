import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        var Scanner = new Scanner(System.in);
        System.out.println("Boas vindas ao cadastro de usuários, selecione a operação desejada:");
        System.out.println("1- Cadastrar");
        System.out.println("2- Atualizar");
        System.out.println("3- Excluir");
        System.out.println("4- Buscar por identificador");
        System.out.println("5- Listar");
        System.out.println("6- Sair");
        var selectedOption = Scanner.nextInt();
    }
}