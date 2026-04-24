package ExercicioENUM;

public class Main {

	public static void main(String[] args) {

		        StatusPedido status = StatusPedido.PROCESSANDO;

		        System.out.println("Status do pedido: " + status);

		        switch (status) {
		            case PENDENTE:
		                System.out.println("Pedido ainda não foi iniciado.");
		                break;

		            case PROCESSANDO:
		                System.out.println("Pedido está sendo preparado.");
		                break;

		            case ENVIADO:
		                System.out.println("Pedido já foi enviado.");
		                break;

		            case ENTREGUE:
		                System.out.println("Pedido entregue ao cliente.");
		                break;
		        }
		    }

}
