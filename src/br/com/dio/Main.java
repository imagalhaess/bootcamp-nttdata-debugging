package br.com.dio;

import br.com.dio.dao.UserDAO;
import br.com.dio.model.MenuOption;
import br.com.dio.model.UserModel;

import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private final static UserDAO dao = new UserDAO();

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("Boas vindas ao cadastro de usuários, selecione a operação desejada:");
            System.out.println("1- Cadastrar");
            System.out.println("2- Atualizar");
            System.out.println("3- Excluir");
            System.out.println("4- Buscar por identificador");
            System.out.println("5- Listar");
            System.out.println("6- Sair");
            var userInput = scanner.nextInt();
            var selectedOption = MenuOption.values()[userInput -1];
            switch (selectedOption) {
                case SAVE -> {
                    var user = dao.save(requestToSave());
                    System.out.printf("Usuário cadastrado %s", user);
                }
                case UPDATE -> {
                    var user = dao.update(requestToUpdate());
                    System.out.printf("Usuário atualizado %s", user);
                }
                case DELETE -> {
                    dao.delete(requestId());
                    System.out.println("Usuário excluído com sucesso.");
                }
                case FIND_BY_ID -> {
                    var id = requestId();
                    var user = dao.findById(requestId());
                    System.out.printf("Usuário com id %s:", id);
                    System.out.println(user);
                }
                case FIND_ALL -> {
                    var users = dao.findAll();
                    System.out.println("Usuários cadastrados: ");
                    System.out.println("======================");
                    users.forEach(System.out::println);
                    System.out.println("===========FIM===========");
                }
                case EXIT -> System.exit(0);
            }
        }
    }

    private static long requestId(){
        System.out.println("Informe o identificador do usuario: ");
        return scanner.nextLong();
    }

    private static UserModel requestToSave(){
        System.out.println("Digite seu nome: ");
        var name = scanner.next();
        System.out.println("Digite seu email: ");
        var email = scanner.next();
        System.out.println("Digite sua data de nascimento (dd/MM/yyyy): ");
        var birthdayInput = scanner.next();
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = OffsetDateTime.parse(birthdayInput, formatter);
        return new UserModel(0, name, email, birthday);
    }

    private static UserModel requestToUpdate(){
        System.out.println("Informe o identificador do usuario: ");
        var id = scanner.nextLong();
        System.out.println("Digite seu nome: ");
        var name = scanner.next();
        System.out.println("Digite seu email: ");
        var email = scanner.next();
        System.out.println("Digite sua data de nascimento (dd/MM/yyyy): ");
        var birthdayInput = scanner.next();
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = OffsetDateTime.parse(birthdayInput, formatter);
        return new UserModel(id, name, email, birthday);
    }

}