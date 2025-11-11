package EjercicioP;
import java.io.*;
import java.util.Scanner;
import java.util.Arrays;

public class Pokemon {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File archivo=new File("pokemons.csv");
		Scanner lector;
		
		String[] nombre;
		String[] tipo;
		int[] nivel;
		int[] ataque;
		int[] defensa;
		int[] velocidad;
		
		int contador=0;
		
		try {
			lector=new Scanner(archivo);
			lector.nextLine();
			
			while (lector.hasNext()) {
				lector.nextLine();
				contador++;
			}
			
			lector.close();
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}
		
		nombre=new String[contador];
		tipo=new String[contador];
		nivel=new int[contador];
		ataque=new int[contador];
		defensa=new int[contador];
		velocidad=new int[contador];
		
		cargarDatos(nombre, tipo, nivel, ataque, defensa, velocidad, archivo);

		ejecutarMenu(nombre, tipo, nivel, ataque, defensa, velocidad, archivo);
		
		System.out.println("Fin del programa");
	}
	
	public static void cargarDatos(String[] nom, String[] tip, int[] niv, int[] at, int[] def, int[] vel, File arch) {
		String linea;
		int cont=0;
		
		String[] campos;
		
		try {
			Scanner sc=new Scanner(arch);
			sc.nextLine();
			
			while (sc.hasNext()) {
				linea=sc.nextLine();
				campos=linea.split(",");
				
				nom[cont]=campos[0];
				tip[cont]=campos[1];
				niv[cont]=Integer.parseInt(campos[2]);
				at[cont]=Integer.parseInt(campos[3]);
				def[cont]=Integer.parseInt(campos[4]);
				vel[cont]=Integer.parseInt(campos[5]);
				cont++;
			}
			
			sc.close();
		}
		
		catch (Exception f) {
			f.printStackTrace();
		}
	}
	
	public static void ejecutarMenu(String[] nom, String[] tip, int[] niv, int[] at, int[] def, int[] vel, File arch) {
		int menu=-400;
		Scanner scan=new Scanner(System.in);
		
		do {
			System.out.println("[0] SALIR");
			System.out.println("[1] LISTA POKEMON");
			System.out.println("[2] GUARDAR DATOS");
			System.out.println("[3] CONSULTAR POKEMON");
			System.out.println("[4] MODIFICAR DATOS");
			System.out.println("[5] BUSCAR POR NOMBRE");
			System.out.println("[6] BUSCAR RAPIDOS");
			System.out.println("[7] BUSCAR POR TIPO");
			System.out.println("[8] LUCHA 1");
			System.out.println("[9] LUCHA 2");
			System.out.println("Introduce el numero correspondiente a una opcion:");
			menu=scan.nextInt();
			
			switch (menu) {
			case 0:
				System.out.println("Finalizando programa.");
				scan.close();
				break;
				
			case 1:
				listaPokemon(nom);
				break;
				
			case 2:
				guardarDatos(nom, tip, niv, at, def, vel, arch);
				break;
				
			case 3:
				consultarDatos(nom, tip, niv, at, def, vel, scan);
				break;
				
			case 4:
				modificarDatos(nom, niv, at, def, vel, scan);
				break;
				
			case 5:
				buscarCadena(nom, scan);
				break;
				
			case 6:
				buscarRapidos(nom, vel, scan);
				break;
				
			case 7:
				buscarTipo(nom, tip, scan);
				break;
				
			case 8:
				lucha1(nom, niv, at, def, vel, scan);
				break;
				
			case 9:
				lucha2(nom, niv, at, def, vel, scan);
				break;
				
			default:
				System.out.println("El numero introducido no es valido. Intentalo de nuevo:");
			}
		}
		
		while (menu!=0);
	}
	
	public static void listaPokemon(String[] nom) {
		System.out.println("Esta es la lista de Pokemon:");
		System.out.println(Arrays.toString(nom));
	}
	
	public static void guardarDatos(String[] nom, String[] tip, int[] niv, int[] at, int[] def, int[] vel, File arch) {
		
		try {
			PrintWriter escritor=new PrintWriter(arch);
			
			escritor.println("Nombre,Tipo,Nivel,Ataque,Defensa,Velocidad");
			
			for (int i=0; i<nom.length; i++) {
				escritor.println(nom[i] + "," + tip[i] + "," + niv[i] + "," + at[i] + "," + def[i] + "," + vel[i]);
			}
			
			escritor.close();
			
			System.out.println("Se han guardado los datos con exito.");
		}
		
		catch (Exception f) {
			f.printStackTrace();
		}
	}

	public static void consultarDatos(String[] nom, String[] tip, int[] niv, int[] at, int[] def, int[] vel, Scanner sc) {
		String respuesta;
		boolean existe=false;
		
		System.out.println("De que Pokemon quieres consultar los datos?");
		respuesta=sc.next();
		
		for (int i=0; i<nom.length; i++) {
			if (nom[i].equalsIgnoreCase(respuesta)) {
				System.out.println("Los datos de " + nom[i] + " son los siguientes:");
				System.out.println("Tipo: " + tip[i]);
				System.out.println("Nivel: " + niv[i]);
				System.out.println("Ataque: " + at[i]);
				System.out.println("Defensa: " + def[i]);
				System.out.println("Velocidad: " + vel[i]);
				
				existe=true;
			}
		}
		
		if (!existe) {
			System.out.println("Ese Pokemon no esta en la lista.");
		}
	}

	public static void modificarDatos(String[] nom, int[] niv, int[] at, int[] def, int[] vel, Scanner sc) {
		String respuesta;
		boolean existe=false;
		
		System.out.println("De que Pokemon quieres modificar los datos?");
		respuesta=sc.next();
		
		for (int i=0; i<nom.length; i++) {
			if (nom[i].equalsIgnoreCase(respuesta)) {
				System.out.println("Cual quieres que sea el nivel de " + nom[i] + "?");
				niv[i]=sc.nextInt();
				System.out.println("Cual quieres que sea el ataque de " + nom[i] + "?");
				at[i]=sc.nextInt();
				System.out.println("Cual quieres que sea la defensa de " + nom[i] + "?");
				def[i]=sc.nextInt();
				System.out.println("Cual quieres que sea la velocidad de " + nom[i] + "?");
				vel[i]=sc.nextInt();
				
				existe=true;
			}
		}
		
		if (!existe) {
			System.out.println("Ese Pokemon no esta en la lista.");
		}
	}

	public static void buscarCadena(String[] nom, Scanner sc) {
		String respuesta;
		String[] encontrados;
		int cont=0;
		
		
		System.out.println("Que cadena quieres buscar?");
		respuesta=sc.next();
		
		for (int i=0; i<nom.length; i++) {
			if (nom[i].toLowerCase().contains(respuesta.toLowerCase())) {
				cont++;
			}
		}
		
		encontrados=new String[cont];
		
		if (cont>0) {
			cont=0;
			
			for (int i=0; i<nom.length; i++) {
				if (nom[i].toLowerCase().contains(respuesta.toLowerCase())) {
					encontrados[cont]=nom[i];
					cont++;
				}
			}
			
			System.out.println("Los Pokemon con esa cadena en el nombre son los siguientes:");
			System.out.println(Arrays.toString(encontrados));
		}
		else {
			System.out.println("No se ha encontrado ningun Pokemon con esa cadena en el nombre.");
		}
	}

	public static void buscarRapidos(String[] nom, int[] vel, Scanner sc) {
		Double media=0.0;
		String[] encontrados;
		int cont=0;
		
		for (int i=0; i<vel.length; i++) {
			media=media+vel[i];
		}
		
		media=media/vel.length;
		
		for (int i=0; i<vel.length; i++) {
			if (vel[i]>media) {
				cont++;
			}
		}
		
		encontrados=new String[cont];
		cont=0;
		
		for (int i=0; i<vel.length; i++) {
			if (vel[i]>media) {
				encontrados[cont]=nom[i];
				cont++;
			}
		}
		
		System.out.println("Los Pokemon cuya velocidad supera la media son los siguientes:");
		System.out.println(Arrays.toString(encontrados));
	}

	public static void buscarTipo(String[] nom, String[] tip, Scanner sc) {
		String respuesta;
		String[] encontrados;
		int cont=0;
		
		
		System.out.println("Los Pokemon de que tipo quieres buscar?");
		respuesta=sc.next();
		
		for (int i=0; i<tip.length; i++) {
			if (tip[i].contains("/")) {
				String[] tipos=tip[i].split("/");
				int cont2=0;
				
				if (tipos[cont2].equalsIgnoreCase(respuesta)) {
					cont++;
				}
			}
			else if (tip[i].equalsIgnoreCase(respuesta)) {
				cont++;
			}
		}
		
		encontrados=new String[cont];
		
		if (cont>0) {
			cont=0;
			
			for (int i=0; i<tip.length; i++) {
				if (tip[i].contains("/")) {
					String[] tipos=tip[i].split("/");
					int cont2=0;
					
					if (tipos[cont2].equalsIgnoreCase(respuesta)) {
						encontrados[cont]=nom[i];
						cont++;
					}
				}
				else if (tip[i].equalsIgnoreCase(respuesta)) {
					encontrados[cont]=nom[i];
					cont++;
				}
			}
			
			System.out.println("Los Pokemon de ese tipo son los siguientes:");
			System.out.println(Arrays.toString(encontrados));
		}
		else {
			System.out.println("No se ha encontrado ningun Pokemon de ese tipo en el nombre.");
		}
	}

	public static void lucha1(String[] nom, int[] niv, int[] at, int[] def, int[] vel, Scanner sc) {
		String poke1;
		String poke2;
		boolean existe=false;
		
		System.out.println("Elige un Pokemon para la pelea:");
		poke1=sc.next();
		
		while (!existe) {
			for (int i=0; i<nom.length; i++) {
				if (nom[i].equalsIgnoreCase(poke1)) {
					poke1=nom[i];
					existe=true;
				}
			}
			if (!existe) {
				System.out.println("Ese Pokemon no se encuentra en la lista. Intentalo de nuevo:");
				poke1=sc.next();
			}
		}
		
		existe=false;
		
		System.out.println("Elige otro Pokemon para la pelea:");
		poke2=sc.next();
		
		while (!existe) {
			for (int i=0; i<nom.length; i++) {
				if (nom[i].equalsIgnoreCase(poke2)) {
					poke2=nom[i];
					existe=true;
				}
			}
			if (!existe) {
				System.out.println("Ese Pokemon no se encuentra en la lista. Intentalo de nuevo:");
				poke2=sc.next();
			}
		}
		
		poke1=batalla(poke1, poke2, nom, niv, at, def, vel);
	}

	public static void lucha2(String[] nom, int[] niv, int[] at, int[] def, int[] vel, Scanner sc) {
		String poke1;
		int id=(int)(Math.random()*20);
		String poke2=nom[id];
		String perdedor;
		int mayor=0;
		boolean existe=false;
		
		System.out.println("Elige un Pokemon para la pelea:");
		poke1=sc.next();
		
		while (!existe) {
			for (int i=0; i<nom.length; i++) {
				if (nom[i].equalsIgnoreCase(poke1)) {
					poke1=nom[i];
					existe=true;
				}
			}
			if (!existe) {
				System.out.println("Ese Pokemon no se encuentra en la lista. Intentalo de nuevo:");
				poke1=sc.next();
			}
		}
		
		System.out.println("El segundo Pokemon para la pelea es " + poke2);
		
		perdedor=batalla(poke1, poke2, nom, niv, at, def, vel);
		
		if (perdedor!=null) {
			for (int i=0; i<nom.length; i++) {
				if (nom[i].equals(perdedor)) {
					if (at[i]>niv[i] && at[i]>def[i] && at[i]>vel[i]) {
						mayor=at[i];
					}
					else if (niv[i]>at[i] && niv[i]>def[i] && niv[i]>vel[i]){
						mayor=niv[i];
					}
					else if (def[i]>niv[i] && def[i]>at[i] && def[i]>vel[i]) {
						mayor=def[i];
					}
					else {
						mayor=vel[i];
					}
					
					niv[i]=(int)(Math.random()*mayor);
					at[i]=(int)(Math.random()*mayor);
					def[i]=(int)(Math.random()*mayor);
					vel[i]=(int)(Math.random()*mayor);
				}
			}
		}
	}
	
	public static String batalla(String poke1, String poke2, String[] nom, int[] niv, int[] at, int[] def, int[] vel) {
		Double media1=0.0;
		Double media2=0.0;
		String perdedor;
		
		for (int i=0; i<nom.length; i++) {
			if (nom[i].equals(poke1)) {
				media1=Double.valueOf(niv[i])+Double.valueOf(at[i])+Double.valueOf(def[i])+Double.valueOf(vel[i]);
				media1=media1/4.0;
			}
		}
		
		for (int i=0; i<nom.length; i++) {
			if (nom[i].equals(poke2)) {
				media2=Double.valueOf(niv[i])+Double.valueOf(at[i])+Double.valueOf(def[i])+Double.valueOf(vel[i]);
				media2=media2/4;
			}
		}
		
		if (media1>media2) {
			System.out.println("El ganador es " + poke1 + "!");
			perdedor=poke2;
		}
		else if (media1<media2) {
			System.out.println("El ganador es " + poke2 + "!");
			perdedor=poke1;
		}
		else {
			System.out.println("Ha habido un empate!");
			perdedor=null;
		}
		
		return perdedor;
	}
}