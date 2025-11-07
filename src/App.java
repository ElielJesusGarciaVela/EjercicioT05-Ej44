public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numero = 0;
        int posicion = 0;
        int numeroInsertar = 0;
        while (!correcto){
            try{
                numero = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
                correcto = (numero >= 10)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un número entero positivo de mínimos dos digitos o mas.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        correcto = false;
        while(!correcto){
            try {
                posicion = Integer.parseInt(System.console().readLine
                ("Introduzca la posición a partir de la cual quiere partir el número: "));
                correcto = (posicion >= 2)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un posición valida.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        correcto = false;
        while (!correcto){
            try{
                numeroInsertar = Integer.parseInt(System.console().readLine(
                    "Por favor, introduzca un número entero positivo: "));
                correcto = (numeroInsertar >= 0)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un número entero positivo.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        long aux1 = numero * 10 + 1;
        long aux2 = 0;
        long volteado = 0;
        int contador = 1;
        boolean corte = false;
        while (aux1 > 0){
            volteado = (volteado * 10)+(aux1 % 10);
            aux1 /=10;
        }
        while (volteado > 1){
            corte = (posicion > contador)?false:true;
            if (!corte)
                aux1 = (aux1*10)+(volteado % 10);
            else if (corte)
                aux2 = (aux2*10)+(volteado % 10);
            volteado /=10;
            contador++;
        }
        System.out.println("El número resultante es "+aux1+""+numeroInsertar+""+aux2+".");
    }
}
