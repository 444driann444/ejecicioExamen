package examenHerencia;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class mainExamen {

	private  final static String RUTA = "Ficheros//tienda.bin";
	
	public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	int opcion = 0 ;
	List<Cliente> clientes = new ArrayList<Cliente>();

	do {
		System.out.println("--------");
		System.out.println("--MENU--");
		System.out.println("--------");
		System.out.println("0)Salir");
		System.out.println("1)Mostrar clientes");
		System.out.println("2)Añadir cliente");
		System.out.println("3)Realizar compra");
		System.out.println("4)Eliminar cliente");
		System.out.println("5)Ordenar cliente");
		System.out.println("6)Imprimir total de puntos de todos clientes VIP");
		System.out.println("Introduce una opcion");
		opcion = teclado.nextInt();
		teclado.nextLine();
		switch (opcion) {
		case 0:
			System.out.println("Vuelva cuando quiera...");
			break;
		case 1:
			System.out.println("Mostrar Cliente");
			try {
				clientes = lecturaFcihero(RUTA);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(clientes);
			break;
		case 2:
			System.out.println("Annadir cliente");
			
			System.out.println("Introduzca el dni ");
			String dni = teclado.nextLine();
			if(buscarCliente(dni,clientes) != null) {
				System.out.println("El cliente ya esta añadido");
			}else {
				System.out.println("Introduzca su nombre");
				String nombre = teclado.nextLine();
				System.out.println("El cliente es vip o no 1-si , 2-no");
				int pregunta = teclado.nextInt();
				teclado.nextLine();
				if (pregunta == 1) {
					ClienteVIP clienteVip = new ClienteVIP(nombre, dni);
					clientes.add(clienteVip);
					try {
						escribirFichero(RUTA, clientes);
					} catch (FileNotFoundException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.out.println("Cliente VIP añadido correctamente");
				}else if (pregunta == 2) {
					Cliente nueoCliente = new Cliente(nombre, dni);
					clientes.add(nueoCliente);
					try {
						escribirFichero(RUTA, clientes);
					} catch (FileNotFoundException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.out.println("Cliente añadido correctamente");
				}else {
					System.out.println("Opcion no reconocida");
				}
				
			}
			break;
		case 3:
			System.out.println("Realizar Compra: ");
			System.out.println();
			
			System.out.println("Introduzca el dni ");
		    dni = teclado.nextLine();
			Cliente clienteBuscado = buscarCliente(dni, clientes);
		    if(clienteBuscado != null) {
				System.out.println("Cual ha sido la cantidad de tu compra");
				float compra = teclado.nextFloat();
				if(compra <= 0) {
					System.out.println("No se puede implementar nada");
				}else {
					clienteBuscado.realizarCompra(compra);
					try {
						escribirFichero(RUTA, clientes);
					} catch (FileNotFoundException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.out.println("Compra realizada correctamente");
				}
			}else {
				System.out.println("No existe este cliente para relizar una compra");
			}
			break;
		case 4:
			System.out.println("Eliminar cliente");
			System.out.println();
			
			System.out.println("Introduzca el dni ");
		    dni = teclado.nextLine();
			clienteBuscado = buscarCliente(dni, clientes);
			if(clienteBuscado !=  null) {
				clientes.remove(clienteBuscado);
				try {
					escribirFichero(RUTA, clientes);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("Cliente eliminado correctamente");
			}else {
				System.out.println("El cliente no existe");
			}
			break;
		case 5:
			Collections.sort(clientes, new ordenadarPorGastos());
			try {
				escribirFichero(RUTA, clientes);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
		case 6:
			float sumaPuntos = 0;
			for(Cliente c : clientes) {
				if (c instanceof ClienteVIP == true) {
					
					ClienteVIP cv = (ClienteVIP) c;
					sumaPuntos+= cv.getPuntosVip();
				}
			}
			System.out.println("La suma de todos los puntos de clientes Vip es : " + sumaPuntos);
			break;

		default:
			System.out.println("Opcion no reconocida");
			break;
		}
	}while(opcion != 0);
	}
	public static Cliente buscarCliente (String nombre,List<Cliente> clientes){
		for (Cliente c : clientes) {
			if(c.getDni().equals(nombre)) {
				return c;
			}
		}
		return null;
	}
	public static void escribirFichero (String ruta,List<Cliente> clientesVip) throws FileNotFoundException, IOException{
		try(FileOutputStream fos = new FileOutputStream(ruta);
				ObjectOutputStream oos = new ObjectOutputStream(fos)){
			oos.writeObject(clientesVip);
		}
	}
	public static List<Cliente> lecturaFcihero (String ruta) throws FileNotFoundException, IOException, ClassNotFoundException{
		List<Cliente> clientes = new ArrayList<Cliente>();
		try(FileInputStream fis = new FileInputStream(ruta);
				ObjectInputStream ois = new ObjectInputStream(fis)){
			clientes = (List<Cliente>) ois.readObject();
		}
		return clientes;
	}

}
