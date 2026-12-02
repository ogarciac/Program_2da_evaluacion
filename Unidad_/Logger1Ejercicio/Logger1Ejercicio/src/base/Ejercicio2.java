package base;

import java.io.File;
import java.io.IOException;
import java.util.logging.*;

public class Ejercicio2 {

    public static void main(String[] args) {
       
        Logger logger = Logger.getLogger(Ejercicio2.class.getName());
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.INFO);

        Handler handler = null;
        try {
            File dir = new File("C:/Users/orlando.collantes/Desktop/Orlando/Tartanga/Entornos/Unidad");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            handler = new FileHandler(dir.getPath() + "/calculadora.log", true);
            handler.setFormatter(new SimpleFormatter());
            handler.setLevel(Level.INFO);
            logger.addHandler(handler);
        } catch (IOException e) {
            System.err.println("No se pudo crear el archivo de log: " + e.getMessage());
            return;
        }

        logger.info("Inicio del programa");
        Calculator calc = new Calculator();

        logger.info("Operación: suma de 3 y 4");
        double r1 = calc.add(3, 4);
        logger.info("Resultado de la suma: " + r1);

        logger.info("Operación: resta de 7 y 4");
        double r2 = calc.sub(7, 4);
        logger.info("Resultado de la resta: " + r2);

        logger.info("Operación: multiplicación de 5 y 2");
        double r3 = calc.mul(5, 2);
        logger.info("Resultado de la multiplicación: " + r3);

        logger.info("Operación: división de 10 entre 2");
        double r4 = calc.div(10, 2);
        logger.info("Resultado de la división: " + r4);

        // 3. Manejo de división por cero con mensaje SEVERE
        logger.info("Operación: división de 10 entre 0");
        try {
            double r5 = calc.div(10, 0);
            logger.info("Resultado de la división: " + r5);
        } catch (ArithmeticException e) {
            logger.severe("Error al dividir entre cero: " + e.getMessage());
        }

        logger.info("Programa finalizado");
        handler.close();
    }
}