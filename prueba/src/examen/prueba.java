package examen;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class prueba {
	private int id;
	private String nombre;
	private String apellidos;
	private String empresa;
	private String fechaAñadido;

	
	static Connection conn;
	 static Scanner teclado = new Scanner(System.in);
	
	public prueba(int id, String nombre, String apellidos, String empresa, String fechaAñadido) {
		
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.empresa = empresa;
		this.fechaAñadido = fechaAñadido;
		
		
	}
	public prueba() {
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getFechaAñadido() {
		return fechaAñadido;
	}

	public void setFechaAñadido(String fechaPublicacion) {
		this.fechaAñadido = fechaPublicacion;
	}
	public static void mostrarTabla() {
		/*dos metodos para printear una tabla de sql entera, uno de ellos añadiendo 
		 * el valor final de la tabla (entrada4) a los atributos del objeto lib1
		 * ademas, se le ha añadido una manera de filtrar que opcion se desea*/
		
		
		prueba ejemploSinConstructor = new prueba();
		int cont = 0;
		try {
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pruebaSQL", "jon", "1234");
			Statement sentencia = conn.createStatement();
			
			
			String sql = "select * from Ejemplos;";
			ResultSet resul = sentencia.executeQuery(sql);	
				
			
			while (resul.next()&& cont < 1) {
					
				cont++;
					//System.out.println(resul.getInt(1) + " " + resul.getString(2)+ " " + resul.getString(3)+ " " + resul.getString(4)+ " " + resul.getString(5));
					System.out.println();
					
					
					ejemploSinConstructor = new prueba (resul.getInt(1), resul.getString(2), resul.getString(3), resul.getString(4), resul.getString(5));
					//System.out.println(lib1.getId()+ " "+ lib1.getTitulo()+ " "+  lib1.get()+ " "+ lib1.getEditorial()+ " "+ lib1.getFechaPublicacion());
					
				}
		} catch (SQLException e) {
			e.printStackTrace();

		}
		
	}
	/*ejemplo de como sacar con una variable del teclado algo de la base de datos:*/
	public static void ejemploVariable() {
		ResultSet resul = null;
		
		try {

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pruebaSQL", "jon", "1234");
			
			String sql = "select * from Ejemplos where fechaAñadido < ?"; //No poner ; despues del ?, puede causar errores
			String fechaBuscada = "2020-01-01";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, fechaBuscada);
			
			 resul = ps.executeQuery();	
			 while (resul.next()) {
				 
				 System.out.println(resul.getInt(1) + " " + resul.getString(2)+ " " + resul.getString(3)+ " " + resul.getString(4)+ " " + resul.getString(5));
			 }
			 
			 
		} catch (Exception e) {
			
					
		
			e.printStackTrace();
		}
		
	}
	public static void crearFichero() {
		File fichero = new File("FichTexto.txt");
		/*declara fichero, puedes introducir una ruta o si lo 
		 * prefieres meter el archivo unicamenyr y se creará fuera del src, pero dentro del proyecto  
		*/
		prueba prueba3 = new prueba(1, "cuatro", "tres", "dos", "uno");;									
		FileWriter fic = null;
		BufferedReader br = null;
		try {
			if (fichero.exists()) {
				fichero.delete();
				System.out.println("El archivo se borrará");
			}else {
				fichero.createNewFile();
				System.out.println("el archivo se creo correctamente");
			}
			
			
			try {
				fic = new FileWriter(fichero);
				fic.write(prueba3.getApellidos()+ prueba3.getEmpresa() + prueba3.getNombre());
				fic.close(); //importante recordar cerrar tanto el fichero
				System.out.println("Entrada introducida correctamente");
			} catch (Exception e) {
				// TODO: handle exception
			}
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} //crear el flujo de salida
		
		
		try {
			System.out.println("Introduce el nombre: ");
			String nombreBuscado =teclado.nextLine().trim(); //trim quita los espacios al principio y al final del texto introducido por teclado
			
			
			br = new BufferedReader(new FileReader(fichero));
			
			String linea;
			boolean encontrado = false;
			System.out.println("Resultados de la busqueda: ");
			
			while((linea = br.readLine()) != null) {
				if (linea.toLowerCase().contains(nombreBuscado.toLowerCase())) { //aplicar un formato especifico a lo que se ha introducido por teclado
					System.out.println(linea);
					encontrado = true;
				}
			if (encontrado = true) {
				System.out.println("Se ha encontrado una entrada con el nombre buscado: " + nombreBuscado);
			}else {
				System.out.println("No se ha encontrado un anetrada con el nombre: " +nombreBuscado);
			}
			}
			br.close(); // importante ******************
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	}
