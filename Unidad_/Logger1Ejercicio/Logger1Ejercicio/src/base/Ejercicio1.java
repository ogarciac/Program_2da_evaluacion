																																																																																																																																																																																																													package base;

import java.util.logging.*;

public class Ejercicio1 {
	
    public static void main(String[] args) {
    			//1. Creacion del Logger
    			Logger logger= Logger.getLogger(Ejercicio1.class.getName());
    			//2. Desactivar el UseParentHandlers, evitar duplicado con el logger raiz
    			logger.setUseParentHandlers(false);
    			//3. CrearConsoleHandler
    			Handler handler = new ConsoleHandler();
    			logger.addHandler(handler);
    			//4. Dar nivel
    			handler.setLevel(Level.INFO);
    			
    			logger.info("Iniciando en programa");
              	Calculator calc = new Calculator();
              	//------------------------------------
              	logger.info("Sumando 3 y 4");
               	double r1 = calc.add(3, 4);
               	logger.info("Resultado suma: "+r1);
               	//------------------------------------
               	logger.info("Restando 7 y 4");
              	double r4 = calc.sub(7, 4);
              	logger.info("Resultado resta: "+r4);
              	//------------------------------------
              	logger.info("Multiplicando 5 y 2");
              	double r2 = calc.mul(5, 2);
              	logger.info("Resultado multiplicacion: "+r2);
              	//------------------------------------
              	logger.info("Dividiendo 10 y 2");
              	double r3= calc.div(10, 2);
              	logger.info("Resultado division: "+r3);
                //------------------------------------
              	try 
              	{
              		calc.div(10, 0);
              		
              	}catch(ArithmeticException e) 
              	{
              		logger.severe("Error de division - " + e.getMessage());
              	};
              	//------------------------------------
              	logger.info("Programa finalizado");
           }
}