import java.util.Scanner;
import java.util.ArrayList; 

/**
 * CLASE MENUJUEGO - EDICIÓN JAVATOON (Dibujos Animados)
 */
public class MenuJuego {
    private Scanner scanner;
    private ArrayList<Personaje> listaPersonajes;

    // Banderas para no repetir las lecciones
    private boolean yaExplicoClase = false;
    private boolean yaExplicoInstancia = false;
    private boolean yaExplicoPerroRobot = false;
    private boolean yaExplicoPolimorfismo = false;
    private boolean yaExplicoInstaceof = false;
    private boolean yaExplicoSobreescritura = false;
    private boolean yaExplicoReferencia = false;
    private boolean yaExplicoEncapsulamiento = false;
    private boolean yaExplicoSobrecarga = false;

    public MenuJuego() {
        this.scanner = new Scanner(System.in);
        // El ArrayList es el "Elenco" (los actores listos para entrar a la TV)
        this.listaPersonajes = new ArrayList<>();
    }

    public void iniciarJuego() {
        System.out.println("==========================================================");
        System.out.println("*        EQUIPO DE DESARROLLO: Dinamita                  *");
        System.out.println("*        PROYECTO: Prototipo Javatoon                    *");
        System.out.println("*Licenciatura en Desarrollo de Software - Proyecto final *");
        System.out.println("==========================================================\n");
        
        while (true) {
            boolean encenderTV = crearPersonajes();
                
            if (encenderTV && !listaPersonajes.isEmpty()) {
                nivel3(); 
            } else {
                if (verificarProgresoEducativo()) {
                    break; 
                }
            }
        }
        
        System.out.println("\n==========================================================");
        System.out.println("🎬 ¡Corte Final! La transmisión especial de Javatoon ha terminado.");
        System.out.println("¡Gracias por jugar! Has completado exitosamente tu aventura");
        System.out.println("dominando los pilares y fundamentos de la Programación Orientada");
        System.out.println("a Objetos (POO) usando Java. ¡Sigue programando y animando!");
        System.out.println("==========================================================\n");
        scanner.close(); 
    }

    private boolean crearPersonajes() {
        System.out.println("--- ESTUDIO DE ANIMACIÓN: Diseñando el Elenco ---");
        
        if (!yaExplicoClase) {
            System.out.println("\n🎓 [LECCIÓN]: ¿Qué es una CLASE Y LA ABSTRACCIÓN?");
            System.out.println("Una 'Clase' es como la primera página en el Cuaderno de Dibujo (Storyboard).");
            System.out.println("La 'Abstracción' es decidir qué trazos exactos y características guardarás en el Cuaderno.");
            System.out.println("El código fuente no es un dibujo con vida, es solo la tinta y el molde de sus trazos.\n");
            yaExplicoClase = true;
        }
        
        while (true) {
            String tipo = pedirTipo();
            
            if (tipo.equals("SALIR")) {
                return false; 
            }
            if (tipo.equals("TV")) {
                if (listaPersonajes.isEmpty()) {
                    System.out.println("Aviso del Director: ¡El Estudio está vacío! Dibuja al menos un actor primero.\n");
                    continue; 
                }
                return true; 
            }
            
            String color = pedirColor(tipo);
            if (color == null) {
                return false; 
            }
            
            Personaje nuevoPersonaje;
            if (tipo.equals("Robot")) {
                nuevoPersonaje = new Robot(color);
            } else if (tipo.equals("Perro")) {
                nuevoPersonaje = new Perro(color); 
            } else {
                nuevoPersonaje = new PerroRobot(color); 
            }
            
            listaPersonajes.add(nuevoPersonaje); // Se añade al elenco (ArrayList)
            
            System.out.println("\n✏️ ¡Trazo listo! Se ha dibujado un " + nuevoPersonaje.getTipo() 
                + " con un estilo visual " + nuevoPersonaje.getEstiloVisual() + ".");
            
            if (!yaExplicoInstancia) {
                System.out.println("\n🎓 [LECCIÓN]: ¡Acabas de crear una INSTANCIA (un OBJETO)!");
                System.out.println("Arrancaste una página del Cuaderno de Dibujo y le diste vida en la pantalla.");
                System.out.println("El personaje utiliza 'Herencia', lo que significa que de la tinta del Cuaderno");
                System.out.println("extrajo su estilo visual. Además, agrupamos todas estas páginas animadas en");
                System.out.println("un portafolio o fólder especial (ArrayList) que funciona como nuestro Elenco.");
                yaExplicoInstancia = true;
            }

            if (nuevoPersonaje instanceof PerroRobot && !yaExplicoPerroRobot) {
                System.out.println("\n🤖🐶 [LECCIÓN]: El PerroRobot es un caso de dibujo muy intrigante.");
                System.out.println("En el Cuaderno de Java, un dibujo no puede ser calcado de dos bocetos distintos simultáneamente.");
                System.out.println("Para resolverlo usamos 'INTERFACES'. Las interfaces son simples reglas de diseño.");
                System.out.println("Tu animador trazó este personaje respetando las reglas visuales del Perro y del Robot a la vez.");
                yaExplicoPerroRobot = true;
            }

            if(listaPersonajes.size() == 1) {
                System.out.println("\n(Sugerencia del Director: Usa las opciones 1, 2 o 3 para animar a un co-protagonista, o usa 4 para encender la TV.)\n");
            } else {
                System.out.println("\nEstado del Elenco: Tienes a " + listaPersonajes.size() + " actores listos. (Usa 4 para ir a la TV)\n");
            }
            System.out.println("-------------------------------------------------");
        }
    }

    private String pedirTipo() {
        while (true) {
            System.out.print("Elige un boceto (1:Robot, 2:Perro, 3:PerroRobot, 4:Encender la TV) o 'esc' para salir: ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("1") || input.equals("robot")) return "Robot";
            if (input.equals("2") || input.equals("perro")) return "Perro";
            if (input.equals("3") || input.equals("perrorobot")) return "PerroRobot";
            if (input.equals("4") || input.equals("tv")) return "TV";
            if (input.equals("esc") || input.equals("salir")) return "SALIR";
            
            System.out.println("\n❌ Boceto no válido. Por favor elige solamente 1, 2, 3 o 4.");
            System.out.println("🎓 [LECCIÓN]: Trata de darle números exactos a la computadora.\n");
        }
    }

    private String pedirColor(String tipo) {
        while (true) {
            System.out.print("Estilo visual del " + tipo + " (1:Blanco y Negro, 2:Technicolor, 3:Cel-Shading, 4:CGI 3D) o 'esc' para salir: ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("1") || input.contains("blanco")) return "Blanco y Negro";
            if (input.equals("2") || input.contains("technicolor")) return "Technicolor Clásico";
            if (input.equals("3") || input.contains("cel")) return "Cel-Shading (Cómic)";
            if (input.equals("4") || input.contains("cgi")) return "Polígonos CGI 3D";
            if (input.equals("esc") || input.equals("salir")) return null;
            
            System.out.println("\n❌ Estilo visual inválido.");
            System.out.println("🎓 [LECCIÓN]: Acuérdate de solo insertar los números de las técnicas de animación disponibles.\n");
        }
    }

    private void nivel3() {
        System.out.println("\n--- EPISODIO AL AIRE (TRANSMISIÓN DE JAVATOON) ---");
        
        if (!yaExplicoPolimorfismo) {
            System.out.println("\n🎓 [LECCIÓN]: ¡POLIMORFISMO y Variables ESTÁTICAS!");
            System.out.println("La variable 'static' es simplemente la numeración general en tu Cuaderno de Dibujo.");
            System.out.println("A lo largo de toda tu sesión has gastado " + Personaje.cantidadPersonajes + " páginas de dibujos totales.");
            System.out.println("\n¿Recuerdas el 'Polimorfismo'? Significa que si gritas la orden de '¡ACCION!',");
            System.out.println("cada monito en pantalla usará sus propios fotogramas para moverse a su propia manera.");
            yaExplicoPolimorfismo = true;
        } else {
            System.out.println("Reporte del Estudio: " + Personaje.cantidadPersonajes + " dibujos animados totales (Variable Static).\n");
        }
        
        while (true) {
            System.out.println("\n=== ELENCO EN PANTALLA (ArrayList) ===");
            for (int i = 0; i < listaPersonajes.size(); i++) {
                Personaje p = listaPersonajes.get(i); 
                System.out.println("   [" + (i + 1) + "] " + p.getTipo() + " animado en " + p.getEstiloVisual());
            }
            System.out.println("======================================");
            
            System.out.print("¿A qué personaje vas a dirigir? (elige su número o 'esc' para volver al estudio): ");
            String input = scanner.nextLine().trim().toLowerCase();
            
            if (input.equals("esc") || input.equals("salir") || input.equals("volver") || input.equals("v")) {
                System.out.println("Moviendo las cámaras de vuelta al Estudio de Animación...\n");
                return; 
            }
            
            int indice = -1;
            try {
                indice = Integer.parseInt(input) - 1; 
            } catch (NumberFormatException e) { }
            
            if (indice >= 0 && indice < listaPersonajes.size()) {
                boolean regresarAEstudio = controlarPersonaje(listaPersonajes.get(indice));
                if (regresarAEstudio) {
                    return; 
                }
            } else {
                System.out.println("\n❌ ¡Aviso! El número de actor proporcionado es inválido.");
                System.out.println("🎓 [LECCIÓN]: Aquí aplicamos 'Manejo de Excepciones', evitando que la televisión");
                System.out.println("y el programa fallen por completo si intentas elegir un actor que no existe.\n");
            }
        }
    }

    private boolean controlarPersonaje(Personaje pActivo) {
        while (true) {
            System.out.println("\n--- Dirigiendo a: " + pActivo.getTipo().toUpperCase() + " (" + pActivo.getEstiloVisual() + ") ---");
            
            if (!yaExplicoInstaceof) {
                System.out.println("🎓 [LECCIÓN]: La computadora evalúa la función 'instanceof' hojeando silenciosamente el Cuaderno.");
                System.out.println("Esta función revisa si tu dibujo actual fue entintado usando las reglas de anatomía");
                System.out.println("de la Interfaz 'Robotico' con tal de permitirte dibujar el botón del Láser.\n");
                yaExplicoInstaceof = true;
            }

            System.out.print("Acciones del Guion: 1: Mover | 2: Saltar | 3: Bailar | 4: Compartir Escena (Interactuar) ");
            
            boolean esRobotico = pActivo instanceof Robotico;
            boolean esCanino = pActivo instanceof Canino;

            if (esRobotico) {
                System.out.print("| 5: ¡DISPARAR LÁSER! ");
            } 
            if (esCanino) {
                if (esRobotico) {
                    System.out.print("| 6: ¡LADRAR A PANTALLA! ");
                } else {
                    System.out.print("| 5: ¡LADRAR A PANTALLA! ");
                }
            }
            System.out.println("| esc: Dejar de dirigir a este actor | s: Cambiar Diseño (Setter)");
            
            System.out.print("Corte a escena: ");
            String accion = scanner.nextLine().trim().toLowerCase();
            System.out.println();
            
            if (accion.equals("1") || accion.equals("a")) {
                if (!yaExplicoSobreescritura) {
                    System.out.println("🎓 [LECCIÓN]: ¡Llamaste al Método 'correr' en el código fuente!");
                    System.out.println("Aunque casi todos puedan correr, cada uno necesita que le dibujen fotogramas distintos.");
                    System.out.println("Al dibujar fotogramas especiales por encima de los trazos simples, usamos 'Sobreescritura'.\n");
                    yaExplicoSobreescritura = true;
                }
                pActivo.correr();
            } else if (accion.equals("2") || accion.equals("b")) {
                pActivo.saltar();
            } else if (accion.equals("3") || accion.equals("c")) {
                pActivo.bailar();
            } else if (accion.equals("4") || accion.equals("interactuar") || accion.equals("d")) {
                boolean debeSalirAEstudio = interactuarConOtro(pActivo);
                if (debeSalirAEstudio) {
                    return true; 
                }
            } else if (accion.equals("5") || accion.equals("e")) {
                if (esRobotico) {
                    System.out.print("¿Qué intensidad de Láser quieres? (Escribe un número para usar la 'Sobrecarga', o dale Enter para Láser normal): ");
                    String num = scanner.nextLine().trim();
                    if (num.isEmpty()) {
                        ((Robotico) pActivo).dispararLaser(); 
                    } else {
                        try {
                            int nivel = Integer.parseInt(num);
                            if (!yaExplicoSobrecarga) {
                                System.out.println("\n🎓 [LECCIÓN]: ¡Acabas de usar la 'SOBRECARGA DE MÉTODOS'!");
                                System.out.println("Usaste 'dispararLaser', pero le anotaste una instrucción en el borde derecho del papel:");
                                System.out.println("Escribirle este parámetro numérico [" + nivel + "] hace que el animador deseche");
                                System.out.println("el disparo aburrido y pinte la versión láser más potente directamente en esa hoja de tu Cuaderno.");
                                yaExplicoSobrecarga = true;
                            }
                            ((Robotico) pActivo).dispararLaser(nivel);
                        } catch(Exception e) {
                            ((Robotico) pActivo).dispararLaser();
                        }
                    }
                } else if (esCanino) { 
                    System.out.print("¿Cuántas veces quieres que ladre? (Escribe un número para usar la 'Sobrecarga', o dale Enter para Ladrido normal): ");
                    String num = scanner.nextLine().trim();
                    if (num.isEmpty()) {
                        ((Canino) pActivo).ladrar(); 
                    } else {
                        try {
                            int veces = Integer.parseInt(num);
                            if (!yaExplicoSobrecarga) {
                                System.out.println("\n🎓 [LECCIÓN]: ¡Acabas de usar la 'SOBRECARGA DE MÉTODOS'!");
                                System.out.println("Diste la indicación 'ladrar', pero marcaste el boceto con un número adicional:");
                                System.out.println("Al leer el parámetro [" + veces + "] a un lado del dibujo, el animador lo escanea");
                                System.out.println("y duplica mágicamente tus fotogramas originales para repetirlos esa cantidad de veces en pantalla.");
                                yaExplicoSobrecarga = true;
                            }
                            ((Canino) pActivo).ladrar(veces);
                        } catch(Exception e) {
                            ((Canino) pActivo).ladrar();
                        }
                    }
                } else {
                    System.out.println("Opción del guion no válida.");
                }
            } else if (accion.equals("6") || accion.equals("f")) {
                if (esRobotico && esCanino) {
                    System.out.print("¿Cuántas veces quieres que ladre? (Escribe un número para usar la 'Sobrecarga', o dale Enter para Ladrido normal): ");
                    String num = scanner.nextLine().trim();
                    if (num.isEmpty()) {
                        ((Canino) pActivo).ladrar(); 
                    } else {
                        try {
                            int veces = Integer.parseInt(num);
                            if (!yaExplicoSobrecarga) {
                                System.out.println("\n🎓 [LECCIÓN]: ¡Acabas de usar la 'SOBRECARGA DE MÉTODOS'!");
                                System.out.println("Diste la indicación 'ladrar', pero marcaste el boceto con un número adicional:");
                                System.out.println("Al leer el parámetro [" + veces + "] a un lado del dibujo, el animador lo escanea");
                                System.out.println("y duplica mágicamente tus fotogramas originales para repetirlos esa cantidad de veces en pantalla.");
                                yaExplicoSobrecarga = true;
                            }
                            ((Canino) pActivo).ladrar(veces);
                        } catch(Exception e) {
                            ((Canino) pActivo).ladrar();
                        }
                    }
                } else {
                    System.out.println("Opción del guion no válida.");
                }
            } else if (accion.equals("s") || accion.equals("setter")) {
                System.out.println("\n[MESA DE REDISEÑO]");
                String nuevoEstilo = pedirColor(pActivo.getTipo());
                
                if (nuevoEstilo != null) {
                    pActivo.setEstiloVisual(nuevoEstilo);
                    
                    if (!yaExplicoEncapsulamiento) {
                        System.out.println("\n🎓 [LECCIÓN]: ¡ENCAPSULAMIENTO y GETTERS/SETTERS!");
                        System.out.println("El 'Estilo Visual' original está dibujado con tinta inborrable en tu Cuaderno ('protected').");
                        System.out.println("A esto le decimos 'Encapsulamiento': Nadie puede borrar ni rayar la libreta accidentalmente.");
                        System.out.println("Si quieres modificar la manera de pintarlo, le pides ayuda a tu Animador Oficial (Setter).");
                        System.out.println("La magia del Animador (Setter) es que valida tu petición usando sus reglas de dibujo y verifica");
                        System.out.println("que elijas opciones verídicas (del 1 al 4), bloqueando cualquier trazo inventado con lápiz falso.");
                        yaExplicoEncapsulamiento = true;
                    }
                    System.out.println("¡Corte! El dibujo usó su marco transparente (Getter) para mostrar su nueva tinta animada en pantalla: " + pActivo.getEstiloVisual());
                }
            } else if (accion.equals("esc") || accion.equals("atras") || accion.equals("soltar")) {
                return false; 
            } else {
                System.out.println("Opción del guion no válida.");
            }
            
            try { Thread.sleep(2500); } catch (Exception e) {}
        }
    }

    private boolean interactuarConOtro(Personaje pActivo) {
        if (listaPersonajes.size() == 1) {
            System.out.println("Aviso del Director: ¡Este personaje animado está solo en la escena!");
            System.out.println("No puede hacer una escena con la nada. Te regresaremos al Estudio de Animación...");
            System.out.println("¡Dibuja a un compañero para reanudar el evento cruzado (crossover)!\n");
            return true;
        }
        
        if (!yaExplicoReferencia) {
            System.out.println("\n🎓 [LECCIÓN]: Vamos a aplicar código con 'Paso por Referencia'.");
            System.out.println("Significa que en tu programa agarrarás una de tus páginas terminadas con un dibujo entero");
            System.out.println("para insertarlo temporalmente en la misma capa de hojas (Crossover) donde estás coloreando tu trazo principal.");
            yaExplicoReferencia = true;
        }
        
        System.out.println("\n¿Qué co-protagonista quieres que ingrese en el cuadro de la escena?");
            for (int i = 0; i < listaPersonajes.size(); i++) {
                Personaje otro = listaPersonajes.get(i);
                if (otro != pActivo) {
                    System.out.println("   [" + (i + 1) + "] Compartir la cámara con el " + otro.getTipo() + " estilo " + otro.getEstiloVisual());
                }
            }
        
        System.out.print("Señala al actor invitado (o 'esc' para cortar): ");
        String seleccion = scanner.nextLine().trim().toLowerCase();
        System.out.println();
        
        if (seleccion.equals("esc")) return false;
        
        int friendIndex = -1;
        try {
            friendIndex = Integer.parseInt(seleccion) - 1;
        } catch (NumberFormatException e) { }
        
        if (friendIndex >= 0 && friendIndex < listaPersonajes.size() && listaPersonajes.get(friendIndex) != pActivo) {
            Personaje amigoElegido = listaPersonajes.get(friendIndex);
            pActivo.interactuarCon(amigoElegido);
        } else {
            System.out.println("Ese personaje se encuentra fuera del canal de TV.");
        }
        return false;
    }

    private boolean verificarProgresoEducativo() {
        ArrayList<String> faltantes = new ArrayList<>();
        
        if (!yaExplicoInstancia) faltantes.add("- Instancias y Herencia (Pista: Convierte tu primer Boceto en un Actor real)");
        if (!yaExplicoPerroRobot) faltantes.add("- Interfaces Múltiples (Pista: Intenta dibujar el boceto híbrido rarísimo del final)");
        if (!yaExplicoPolimorfismo) faltantes.add("- Polimorfismo y Static (Pista: Enciende la TV para ver el conteo total de actores)");
        if (!yaExplicoInstaceof) faltantes.add("- Instanceof (Pista: Ve al menú de la TV y selecciona a un actor para dirigir su escena particular)");
        if (!yaExplicoSobreescritura) faltantes.add("- Sobreescritura (Pista: Al dirigir a un actor animado, intenta hacerlo 'Moverse')");
        if (!yaExplicoSobrecarga) faltantes.add("- Sobrecarga (Pista: Intenta usar el Láser o Ladrido escribiendo un número secreto antes de dar Enter)");
        if (!yaExplicoReferencia) faltantes.add("- Paso por Referencia (Pista: En la TV, intenta hacer que un actor 'Comparta Escena' con otro)");
        if (!yaExplicoEncapsulamiento) faltantes.add("- Encapsulamiento y Setters (Pista: Presiona 's' para repintar el diseño de un actor animado)");

        if (faltantes.isEmpty()) {
            return true; // Ya aprendió todo, puede salir tranquilo
        }

        System.out.println("\n🚨 ¡ESPERA DIRECTOR! 🚨");
        System.out.println("Aún tienes " + faltantes.size() + " tareas de Programación Orientada a Objetos pendientes.");
        System.out.println("Tu Lista de Tareas por investigar en el Estudio es la siguiente:");
        for (String f : faltantes) {
            System.out.println("  " + f);
        }
        System.out.print("\n¿Estás absolutamente seguro de que deseas abandonar el Estudio y perderte las lecciones? (si/no): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        
        if (respuesta.equals("si") || respuesta.equals("s") || respuesta.equals("salir") || respuesta.equals("sí")) {
            return true;
        } else {
            System.out.println("¡Excelente decisión! Las cámaras vuelven al Estudio de Animación...\n");
            return false;
        }
    }
}
