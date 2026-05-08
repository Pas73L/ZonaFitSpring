//package gm.zona_fit;
//
//import gm.zona_fit.modelo.Cliente;
//import gm.zona_fit.servicio.IClienteServicio;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//import java.util.List;
//import java.util.Scanner;
//
////@SpringBootApplication
//public class ZonaFitApplication implements CommandLineRunner {
//
//	@Autowired
//	private IClienteServicio clienteServicio;
//
//	String nl = System.lineSeparator(); // Salto de linea
//
//	private static final Logger logger =  LoggerFactory.getLogger(ZonaFitApplication.class);
//
//
//	public static void main(String[] args) {
//		logger.info("Iniciando la aplicacion");
//		//Levanta la fabrica de Spring
//		SpringApplication.run(ZonaFitApplication.class, args);
//		logger.info("Terminando la aplicacion");
//	}
//
//	@Override
//	public void run(String... args) throws Exception {
//		zonaFitApp();
//	}
//	private void zonaFitApp() {
//		logger.info(nl + "*** Aplicacion Zona Fit (GYM) ***" + nl);
//		var salir = false;
//		var sc = new Scanner(System.in);
//		while (!salir) {
//			var opcion = mostrarMenu(sc);
//			salir = ejecutarOpciones(sc, opcion);
//			logger.info(nl);// Salto de linea
//
//		}
//	}
//	private int mostrarMenu(Scanner sc) {
//		logger.info("""
//				\n*** Menu Zona Fit ***
//				1. Listar Clientes
//				2. Buscar Cliente
//				3. Agregar Cliente
//				4. Modificar Cliente
//				5. Eliminar Cliente
//				6. Salir
//				Elige una opcion:\s
//				""");
//		return Integer.parseInt(sc.nextLine());
//
//	}
//	private boolean ejecutarOpciones(Scanner sc, int opcion) {
//		var salir = false;
//		switch (opcion) {
//			case 1 -> {
//				logger.info(nl + "---- Listar Clientes ----" + nl);
//				List<Cliente> clientes = clienteServicio.ListarClientes();
//				clientes.forEach(cliente ->  logger.info(cliente.toString() + nl));
//			}
//			case 2 -> {
//				logger.info( "--- Buscar Cliente por Id ---" + nl);
//				logger.info("Id Cliente a buscar: ");
//				var idCliente =  Integer.parseInt(sc.nextLine());
//				Cliente cliente = clienteServicio.BuscarClientePorId(idCliente);
//				if (cliente != null) {
//					logger.info(nl + "Cliente encontrado: " + cliente.toString() + nl);
//				}
//				else  {
//					logger.info(nl + "Cliente no encontrado en la bbdd: " + idCliente + nl);
//				}
//			}
//			case 3 -> {
//				logger.info("--- Agregar Cliente ---" + nl);
//				logger.info("Nombre: ");
//				var nombre = sc.nextLine();
//				logger.info("Apellido: ");
//				var apellido = sc.nextLine();
//				logger.info("membresia: ");
//				var membresia = Integer.parseInt(sc.nextLine());
//				var cliente = new Cliente();
//				cliente.setNombre(nombre);
//				cliente.setApellido(apellido);
//				cliente.setMembresia(membresia);
//				clienteServicio.guardarCliente(cliente);
//				logger.info("Cliente guardado: " + cliente.toString() + nl);
//
//			}
//			case 4 -> {
//				logger.info("--- Modificar Cliente ---" + nl);
//				logger.info("Id Cliente a Modificar: ");
//				var idCliente =  Integer.parseInt(sc.nextLine());
//				Cliente cliente = clienteServicio.BuscarClientePorId(idCliente);
//				if (cliente != null) {
//					logger.info("Cliente encontrado: " + cliente.toString() + nl);
//					logger.info("Nombre: ");
//					var nombre = sc.nextLine();
//					logger.info("Apellido: ");
//					var apellido = sc.nextLine();
//					logger.info("membresia: ");
//					var membresia = Integer.parseInt(sc.nextLine());
//					cliente.setNombre(nombre);
//					cliente.setApellido(apellido);
//					cliente.setMembresia(membresia);
//					clienteServicio.guardarCliente(cliente);
//					logger.info("Cliente modificado: " + cliente.toString() + nl);
//				}
//				else {
//					logger.info(nl + "Cliente no encontrado: " + idCliente + nl);
//				}
//			}
//			case 5 -> {
//				logger.info("--- Eliminar Cliente ---" + nl);
//				logger.info("Id Cliente a Eliminar: ");
//				var idCliente =  Integer.parseInt(sc.nextLine());
//				Cliente	cliente = clienteServicio.BuscarClientePorId(idCliente);
//				if (cliente != null) {
//					clienteServicio.borrarCliente(cliente);
//					logger.info("Cliente eliminado: " + cliente.toString() + nl);
//				}else {
//					logger.info(nl + "Cliente no encontrado en la bbdd: " + idCliente + nl);
//				}
//			}
//			case 6 -> {
//				logger.info("Hasta pronto" + nl + nl);
//				salir = true;
//			}
//			default -> {
//				logger.info("Opcion no reconocida " + opcion);
//			}
//		}
//		return salir;
//	}
//}
