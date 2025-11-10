import java.util.Scanner;
import java.util.Stack;

public class ValidadorDelimitadores {

    public static boolean estaoBalanceados(String expressao) {
        Stack<Character> pilha = new Stack<>();

        for (char caractere : expressao.toCharArray()) {

            if (caractere == '(' || caractere == '[' || caractere == '{') {
                pilha.push(caractere);
            } 
            
            else if (caractere == ')' || caractere == ']' || caractere == '}') {
                
                if (pilha.isEmpty()) {
                    return false;
                }

                char topo = pilha.pop();

                if (caractere == ')' && topo != '(') {
                    return false;
                } else if (caractere == ']' && topo != '[') {
                    return false;
                } else if (caractere == '}' && topo != '{') {
                    return false;
                }
            }
        }

        return pilha.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Verificador de Delimitadores Balanceados ---");
        System.out.print("Digite uma expressão matemática: ");
        String expressao = scanner.nextLine();
        
        System.out.println("----------------------------------------------");
        System.out.println("Expressão lida: " + expressao);
        
        if (estaoBalanceados(expressao)) {
            System.out.println("✅ Status: A parametrização dos delimitadores está CORRETA (Balanceada).");
        } else {
            System.out.println("❌ Status: A parametrização dos delimitadores está INCORRETA (Não Balanceada).");
        }

        scanner.close();
    }
}