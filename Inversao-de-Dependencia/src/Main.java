public class Main {
    public static void main(String[] args) {

        NotificationService sms = new ServicoSMS();
        RecuperadorDeSenha recuperarViaSms = new RecuperadorDeSenha(sms);

        NotificationService email = new ServicoEmail();
        RecuperadorDeSenha recuperarViaEmail = new RecuperadorDeSenha(email);


        System.out.println("\nResetar Senha Via SMS: ");
        recuperarViaSms.recuperador("");

        System.out.println("\n---------------------------------------------------------------------------------");
        System.out.println("\nResetar Senha Via Email: ");
        recuperarViaEmail.recuperador("");
    }
}