public class RecuperadorDeSenha {

    private NotificationService notificationService;

    // A INJEÇÃO DA NotificartionService
    public RecuperadorDeSenha(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void recuperador(String email) {
        String link = "http://techstore.com/reset?token=123";
        notificationService.enviar("Clique no link para resetar sua senha: "+ link);
    }
}