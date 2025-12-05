
/**
  1) Construya la clase de aplicación (código), con métodos necesarios
     para analizar un proceso recursivo e iterativo posibles de los
     siguientes cuestionamientos:
            a) El factorial de un valor ‘n’
            b) Generar la Serie de Fibonaci de ‘n’ valores
            c) Conversión entre sistemas de numeración de Decimal a Binario
            d) Conversión entre sistemas de numeración de Decimal a Octal
            e) Conversión entre sistemas de numeración de Decimal a
                Hexadecimal
            f) Mostrar la Inversión numérica.
            g) Calcular los movimientos en las torres de Hanoi.
            h) El triangulo de Pascal de un valor ‘n’
            
     CAMILA GERALDINE GUERRERO CARRASCO       ISIC    -   3ero GRUPO 'A'  

 */
import javax.swing.JOptionPane; //Pues el JOption para imprimir
import java.util.Stack; //Se importa las pilas para usarla en el metodo de hanoi

public class Practica2
{
    //METODO A) FACTORIAL DE UN VALOR    
    public int FactorialIterativo (int n)
    { 
        int f=1; //Inicializamos la variable f y que valga 1
        for (int i=1; i<=n; i++) //Un for normal
            f = f * i; //Multiplicamos lo que tiene f por i y se guarda lo que tiene nuevamente en f
        return f; //Se retorna el resultado
    } // fin del metodo
    
    public int FactorialRecursivo (int n)
    { 
        //Mientras n sea igual o menor a 0, retorna 1 directamente
        if (n<=0) 
            {return 1;}
        else 
        //Si no, se multiplica n por la llamada del metodo mandandole lo de n-1
        //Por ejemplo, 3, primero se mltiplica 3* FactorialRecursivo(2)
        //Entonces se repite, seria, 3 * 2 * FactorialRecursivo(1)
        //Ahora es 3 * 2 * 1 * FactorialRecurivo(0) pero como 0 choca con la base
        // Retorna 1, entonces queda 3*2*1*1 y retorna dicho resultado
            {return (n * FactorialRecursivo(n-1));}
    } // fin del metodo
    
    //METODO B) FIBONACCI DE UN NUMERO
    public String FiboIterativo(int n) // metodo iterativo
    { 
        //Declaracion e inicializacion de los indices 
        //FiboInf es el numero anteior, FiboSup es el actual y F es para actualizar valores
        int FiboInf=0, FiboSup = 1, F=0; 
        String res=" "; //Para guardar el resultado
        if (n <=1) //Si n es menor o igual a 1
        {res= res + "Fibonacci Iterativo: "+n;}
        else
        { 
            //Si no es el primero, se imprime el valor anterior y luego el actual
            res= res+FiboInf+", "+FiboSup+", ";
            for (int i=2; i<=n-1; i++)
            { 
                //Se actualiza F con el valor anterior
                F = FiboInf; 
                //El anterior es igual al superior ahora
                FiboInf = FiboSup; 
                //El superior ahora es el resultado del aterior con el que antes era actual para asi generar un nuevo valor
                FiboSup = F + FiboInf;
                //Se guarda el resultado
                res=res+FiboSup+", ";
            } // fin del bucle
        }
        return res;
    } // fin del metodo
    
    public int FiboRecursivo (int n) //metodo recursivo
    { 
        // si n = 1 nomas imprime el 0 porque la secuencia de fibonacci inicia con 0
        if (n == 1 ) return 0;
        //Si es n=2 signfica que busca el segundo valor que es 1 siempre
        else if (n==2) return 1;
        //Si no es ni 1 ni 2 ya podemos empezar el proceso recursivo
        else
        //Retornamos el valor de n-1 y lo sumamos a n-2, por ejemplo, elejimos el 4, no es 1 ni 2 entonces pasa directo al else, 
        //de alli n-1 es 3 entonces se llama al metodo otra vez, 3 no es 1 ni 2 entonces se llama al metodo, n-1 es 2 y n-2 es 1, entonces
        // se retorna 1+0, da 1, entonces al n-1=3 ser retorna 1, para el n-2 es 2, 4-2=2 entonces directo invoca directo el 1, 1+1 da 2
        //Y asi se debe de ir retornando cada valor formando la secuencia de fibonacci
            return FiboRecursivo(n-1) + FiboRecursivo(n-2);
        
    } // fin del metodo
    
    //METODO C) DECIMAL A BINARIO
    
    //INICIO METODO DECIMAL BINARIO
     public String DecimalBinario(int Valor) //Se le pasa de parametro la cantidad a convertir
     {
        int duplica = Valor; // Se duplica el valor de entrada
        String secuencia = ""; // Se agrega una cadena donde se irán poniendo la secuencia de 0 y 1

        while (Valor > 0) { // Inicio de un ciclo
            int residuo = Valor % 2; // Se divide entre 2 y la variable guarda el residuo que generó
            Valor = Valor / 2; // El dato se divide para la siguiente operación
            // El valor de residuo se junta o concatena con la cadena de secuencia para que al leerse
            // se lea de último a primero en el orden que es, es decir, se lee de la última división
            // a la primera
            secuencia = residuo + secuencia;
        } // El límite es para cuando ya no se pueda dividir más y quede una división de 2/1

        // Se retorna el mensaje que muestra el resultado
        return duplica + " en Decimal equivale a " + secuencia + " en Binario";
    } // Fin del método Decimal a Binario
    
    public String DecBinRec(int Valor) 
    {
        //Si lo que mandan por parametro es 0, retorna directo " "
        if ( Valor == 0) return "";
        //Si no:
        else {
            //Guardamos en Bin el resultado de llamar al metodo nuevamente con lo que nos mandaron en el paso de parametro/2
            //Por ejemplo, 4, se divide entre 2 y se manda al metodo otra vez, como no es 0 vuelve a dividirse entre 2 dando 2/2 = 1 
            //pero 1/2 da 0 por tanto alli se para la recursividad
            String Bin = DecBinRec(Valor/2);
            //En esta variable sacamos el modulo, 4%2 = 0, 2%2= 0, 1%2=1
            int binMod = Valor%2;
            //Aqui se retorna el valor de Bin + su modulo, por ejemplo, en el primer caso es 4+0, 4
            // 2+0, 2; 1+1=2 pero funciona asi, Bin es la cadena, entonces la cadena se activa hasta que llegue a 0, entonces va alreves
            //una vez llega a cuando es 0 entonces el Bin+binMod es, ""+1 porque cuando es 0 es porque resulta 1/2 por tanto 1%2=1
            //entonces va hacia arriba, cuando va a cuando es 2/2 su modulo es 0 entonces cuando llama a Bin+binMod, recordemos que Bin trae
            //"1" del anterior entonces como su modulo es 0 y se concatena ahora queda "10" y se va al ultimo, el 4, su modulo es 0 igual
            //entonces al usar Bin+binMod pasa lo siguiente, "10"+0 lo que resulta en la cadena "100" 
            return Bin + binMod;
        }
    }
    
    //METODO D) CONVERSION DE DECIMAL A OCTAL
    public String DecimalOctal(int Valor) //Se le pasa de parametro la cantidad a convertir
    {   
        int duplica = Valor; //Se duplica el valor de entrada
        String secuencia=""; //Se agrega una cadena donde se iran poniendo la secuencia de valores
        
        while (Valor > 0) {   //Inicio de un ciclo
        
            int residuo=Valor%8; //Se divide entre 8 y la variable guarda el residuo que genero
            Valor = Valor/8;  //El dato se divide para la siguiente operacion 
            
            //el valor de residuo se junta o concatena con la cadena de secuencia para que al leerse
            //se lea de ultimo a primero en el orden que es, es decir, se lee de la ultima division 
            //a la primera
            secuencia = residuo + secuencia;
            
         } //El límite es para cuando ya no se pueda dividir mas y quede una division de 2/1
        
        // Se retorna el mensaje que muestra el resultado
        return duplica + " en Decimal equivale a " + secuencia + " en Octal";
    } //Fin del metodo DecimalOctal
    
    
    public String DecOctRec(int Valor) {
        //Si lo que mandan por parametro es 0, retorna directo " "
        if ( Valor == 0) return "";
        //Si no
        else {
            //Guardamos en Oct el resultado de llamar al metodo nuevamente con lo que nos mandaron en el paso de parametro/8
            //Por ejemplo, 9, se divide entre 8 y se manda al metodo otra vez, como no es 0 vuelve a dividirse entre 8 dando 1/8 = 0 
            // por tanto alli se para la recursividad
            String Oct = DecOctRec(Valor/8);
            //Aqui se saca el modulo, del primero es 8%8 da 0, ya el otro es 1%8=1 y alli muere
            int octMod = Valor%8;
            //Al igual que el binario, cuando da 0 se empieza la cadena por lo que va de abajo a arriba, entonces cuando da 0 es porque
            //es modulo es 1, por tanto es la cadena ""+1, de alli va al superior que es cuando es 8, por tanto la cadena ahora es "1"+0
            //dando como resultado 10
            return Oct + octMod;
        }
    }
    
    //METODO E) CONVERSION DE DECIMAL A HECADECIMAL
    public String DecimalHexadecimal (int Valor) //Se le pasa de parametro la cantidad a convertir
    {
        int duplica = Valor; //Se duplica el valor de entrada
        String secuencia=""; //Se agrega una cadena donde se iran poniendo la secuencia de valores
        do //Inicio de un ciclo para realizar la operacion de conversion
        {
            int residuo= Valor%16; // Se divide entre 16 y la variable guarda el residuo que generó para la conversion
         if (residuo>9) //Inicio de un if para aquellos valores que no arrojaran numeros si no que son letras
            { if(residuo==10) {secuencia = "A"+secuencia;} //Si el resido arrojado es igual a 10 equivale a una A en hexadecimal
              if(residuo==11) {secuencia = "B"+secuencia;} //Si el resido arrojado es igual a 11 equivale a una B en hexadecimal
              if(residuo==12) {secuencia = "C"+secuencia;} //Si el resido arrojado es igual a 12 equivale a una C en hexadecimal
              if(residuo==13) {secuencia = "D"+secuencia;} //Si el resido arrojado es igual a 13 equivale a una D en hexadecimal
              if(residuo==14) {secuencia = "E"+secuencia;} //Si el resido arrojado es igual a 14 equivale a una E en hexadecimal
              if(residuo==15) {secuencia = "F"+secuencia;} //Si el resido arrojado es igual a 15 equivale a una F en hexadecimal
             }else if (residuo < 10) { secuencia = residuo+secuencia; } //Aqui es por si el residuo si es un numero
               
            Valor=Valor/16; //Se realiza la division para que continue el ciclo de conversion 
         } while (Valor%16!=0); //Fin del ciclo y dentro esta la condicion del ciclo para que se detenga
    
        // Se retorna el mensaje que muestra el resultado
        return duplica + " en Decimal equivale a " + secuencia + " en Hexadecimal";
    } //Fin metodo DecimalHexadecimal
    


    // Método recursivo para convertir un número decimal a hexadecimal sin usar TDA ni funciones de conversión directa
    public String DecHexRec(int valor) 
    {
        // Caso base: si el número es menor que 16, se retorna el dígito hexadecimal correspondiente
        if (valor < 16) {
            // Si está entre 0 y 9, retornamos el carácter numérico manualmente
            if (valor < 10) {
                if (valor == 0) return "0";
                if (valor == 1) return "1";
                if (valor == 2) return "2";
                if (valor == 3) return "3";
                if (valor == 4) return "4";
                if (valor == 5) return "5";
                if (valor == 6) return "6";
                if (valor == 7) return "7";
                if (valor == 8) return "8";
                return "9"; // valor == 9
            } else {
                // Si está entre 10 y 15, retornamos la letra correspondiente
                if (valor == 10) return "A";
                if (valor == 11) return "B";
                if (valor == 12) return "C";
                if (valor == 13) return "D";
                if (valor == 14) return "E";
                return "F"; // valor == 15
            }
        } else {
            // Paso recursivo: dividimos el número entre 16 y procesamos el residuo
            //int cociente = valor / 16;
            int residuo = valor % 16;

            // Convertimos el residuo a su carácter hexadecimal por medio de if para cada caso, si es menor a 10, 
            // convertimos los numeros a cadenas, si es de 10 a 15 los volvemos letras
            String digito = "";
            if (residuo < 10) {
                if (residuo == 0) digito = "0";
                if (residuo == 1) digito = "1";
                if (residuo == 2) digito = "2";
                if (residuo == 3) digito = "3";
                if (residuo == 4) digito = "4";
                if (residuo == 5) digito = "5";
                if (residuo == 6) digito = "6";
                if (residuo == 7) digito = "7";
                if (residuo == 8) digito = "8";
                if (residuo == 9) digito = "9";
            } else {
                if (residuo == 10) digito = "A";
                if (residuo == 11) digito = "B";
                if (residuo == 12) digito = "C";
                if (residuo == 13) digito = "D";
                if (residuo == 14) digito = "E";
                if (residuo == 15) digito = "F";
            }

            // llamamos otra vez al metodo, por ejemplo 30, como no es menor a 15, se va directo a la conversion, 30%16 da 14, porque 16
            // solo cabe 1 vez, entonces el residuo que es 14 se evalua, se ve que es E entonces al momento de retornar se evalua otra vez,
            // como 30/16 = 1 la siguiente evaluacion es de 1/16 que da 0, y su modulo es 1 por tanto se concatena directo, entonces de
            //abajo a arriba es, "1" directamente, para la segunda vuelta DecHexRec ya tiene la cadena de "1" por tanto cuando se dice
            // + digito, el digito es E, por tanto es "1"+"E", resultando "1E" como resultado que se retorna
            return DecHexRec(valor/16) + digito;
        }
    }


    //METODO F) INVERTIR UN NUMERO
    public int Invertir (int n)
    {
        //Inicializamos variables 
        int res=0, inv=0;
        while(n!=0) { //Mientras n no sea 0, se sigue el proceso
            // Se saca el modulo de n, por ejemplo, digamos que n es 24, por tanto su modulo es 4, en la segunda vuekta
            //n es 2 por tanto 2%10 da 2
            res = n%10; 
             //Lo que trae inv se multiplica por 10 y se le suma res, como no tenemos inv, directo es 0+4, en la segunda vuelta
             // inv trae 4, entonces 4+10 da 40 + res que es 2, da 42
            inv = inv*10+res;
            // Finalmente dividimos n/10, por tanto es 24/10, es 2 y se repite, para la segunda vuelta n valia 2 entonces no se puede dividir
            //entre 10 por tanto da 0 y se acaba el circuito dando 0 como resultado
            n = n/10; 
        } 
        return inv; //Se retorna lo que trae inv, que en el ejemplo que pusimos es 42
    }
    
    //Aqui recibe de parametro tanto la cantidad como su numero de digitos
    public int InvRec(int n, int p)
    {
        //Inicializamos variables
        int res=0, inv=0;
        //Si n es 0 retorna 0 directamente
        if (n == 0) return 0;
        //Se saca el modulo del digito, tal como antes
        int digito = n % 10;
        // lo que tiene digito se multiplica por la cantidad de digitos elevado, es decir, si tiene 3 se eleva el 10 a la 2 resultando 100
        // y eso se suma a la llamada recursiva del numero dividido y la potencia dividida. Por ejemplo, 123, primero el modulo, da 3
        // dicho 3 pasa a multiplicarse por 10^2 que da 300 y eso se le suma a la llamada pero ahora con 12 y con 2.
        // 12%10 da 2, y al pasar al return es 2 * 10 porque 2-1 es 1, por tanto da 20 y se le suma la llamada recursiva de 12/10 que es 1
        // 1%10 da 1 entonces no se eleva a nada, porque 10 a la 0 es 1, entonces ahora queda suma, 300 de la primera llamada + 20 de la segunda
        // y 1 de la ultima da 321
        return digito * (int)Math.pow(10, p - 1) + InvRec(n / 10, p - 1);
     
        
    }
    
    //METODO G) RESOLVER LOS MOVIMIENTOS DE LA TORRE DE HANNOI
    public void torresDeHanoiIterativo(int n) {
            
            // Creamos tres pilas para representar las torres, usamos pilas por su LIFO
            // Pues literalmetne las torers son pilas, el primero en entrar es el ultimo en salor
            // Las declaramos como Integer porque lo que guardaremos son numeros, entonces el Integer es int
            // la torre1 es la torre de origen, torre2 la auxiliar y torre3 la destino
            Stack<Integer> torre1 = new Stack<>(); //Se declaran todas vacias de momento
            Stack<Integer> torre2 = new Stack<>();
            Stack<Integer> torre3 = new Stack<>();
        
            // Inicializamos torre1 con los discos del más grande (n) al más pequeño (1)
            // Esto se hace porque en las Torres de Hanoi el disco más grande debe estar abajo y porque
            // La torre1 es la de origen, es decir, la que empieza todo, todo esto por el LIFO tambien
            for (int i = n; i >= 1; i--) {
                torre1.push(i); // push agrega un elemento al tope de la pila
            }
        
            // Asignamos nombres a las torres para usarlos en las impresiones
            // Estos nombres son simplemente etiquetas para identificar cada torre
            String nombre1 = "torre1"; // origen
            String nombre2 = "torre2"; // auxiliar
            String nombre3 = "torre3"; // destino
        
            // Si el número de discos es par, se intercambian torre2 y torre3 porque asi se hace siempre
            // tempNombre guarda temporalmente el nombre de torre3 para hacer el intercambio sin perder datos
            if (n % 2 == 0) {
                String tempNombre = nombre2; // guardamos nombre2 temporalmente
                nombre2 = nombre3; // nombre2 toma el valor de nombre3
                nombre3 = tempNombre; // nombre3 toma el valor original de nombre2
        
                // También intercambiamos las pilas físicas no solo el nombre para que los datos tambien cambien
                Stack<Integer> tempTorre = torre2; // guardamos torre2 temporalmente
                torre2 = torre3; // torre2 toma el valor de torre3
                torre3 = tempTorre; // torre3 toma el valor original de torre2
            }
        
            // Calculamos el número total de movimientos con 2 a la n cantidad de discos - 1
            // Esto es fijo siempre creo, en persona cambia pero en un algoritmo creo si es fijo
            int totalMovimientos = (int) Math.pow(2, n) - 1;
        
            // Iniciamos el ciclo principal para realizar cada movimiento
            for (int mov = 1; mov <= totalMovimientos; mov++) {
        
                // Variables para determinar qué torres se usan en este movimiento
                // Todos vacios porque se llenaran mas adelante
                Stack<Integer> origen = null;
                Stack<Integer> destino = null;
                String nombreOrigen = "", nombreDestino = "";
        
                // El patrón de movimientos se repite cada 3 pasos, es decir, el algoritmo a seguir cada 3
                // Discos es el mismo por eso se sigue el siguiente "proceso" por decirlo asi, es casi como imitar lo recursivo
                // Si mov % 3 == 1 entonces el movimiento es entre torre1 y torre3
                // Si mov % 3 == 2 entonces el movimiento es entre torre1 y torre2
                // Si mov % 3 == 0 entonces el movimiento es entre torre2 y torre3
                if (mov % 3 == 1) {
                    origen = torre1;
                    destino = torre3;
                    nombreOrigen = nombre1;
                    nombreDestino = nombre3;
                } else if (mov % 3 == 2) {
                    origen = torre1;
                    destino = torre2;
                    nombreOrigen = nombre1;
                    nombreDestino = nombre2;
                } else {
                    origen = torre2;
                    destino = torre3;
                    nombreOrigen = nombre2;
                    nombreDestino = nombre3;
                }
        
                // Realizamos el movimiento válido entre las dos torres seleccionadas
                // isEmpty() verifica si una pila está vacía, es decir, Si una torre está vacía, movemos desde la otra
                // Sin preocuparnos si ya tiene un valor y ver si es menor o mayor al del movimiento
                if (origen.isEmpty()) {
                    // Si la torre de origen está vacía, movemos desde destino hacia origen
                    origen.push(destino.pop()); // pop extrae el disco del tope, push lo coloca en la otra pila
                    JOptionPane.showMessageDialog(null, "Mover disco de " + nombreDestino + " a " + nombreOrigen);
                } else if (destino.isEmpty()) {
                    // Si la torre de destino está vacía, movemos desde origen hacia destino
                    destino.push(origen.pop());
                    JOptionPane.showMessageDialog(null, "Mover disco de " + nombreOrigen + " a " + nombreDestino);
                } else if (origen.peek() < destino.peek()) {
                    // peek() permite ver el disco en el tope sin removerlo, nomas para poder consultar su valor
                    // Si el disco en origen es más pequeño, se puede mover
                    destino.push(origen.pop());
                    JOptionPane.showMessageDialog(null, "Mover disco de " + nombreOrigen + " a " + nombreDestino);
                } else {
                    // Si el disco en destino es más pequeño, se mueve hacia origen porque no hay de otra 
                    origen.push(destino.pop());
                    JOptionPane.showMessageDialog(null, "Mover disco de " + nombreDestino + " a " + nombreOrigen);
                }
            }
        }

    
       public void HanoiRec(int discos, int torre1, int torre2, int torre3){
        // Si discos es 1, directo se mueve de la torre 1 a la 3, en cualquier caso siempre que sea 1, realiza ese movimiento,
        //Aunque hay que tener en cuenta el paso de parametros entonces no siempre es literalmente de la primera a la tercera
        //Si no, de acuerdo al pase de parametros, lo que contenga la primera a lo que contenga la 3era
        if (discos==1){
            JOptionPane.showMessageDialog(null,"Mover disco de Torre " + torre1 + " a Torre " + torre3);
        } else {
            // Llamamos a la función de tal forma que el número de discos disminuye para que sea 1, y seguimos el algoritmo
            // (origen, destino, auxiliar) para ir intercambiando por cada disminucion
            HanoiRec(discos-1, torre1, torre3, torre2);
            //Depues de finalizar el primer recursivo, imprime tal cual lo que tengan las variables torre1 a torre3
            //Lo que equivale a otro movimiento mas
            JOptionPane.showMessageDialog(null, "Mover disco de Torre " + torre1 + " a Torre " + torre3);
            // Una vez finalizado el primer recursivo entra al segundo que regresara al primero y terminara aqui hasta que
            // innevitablemente llegue a 1
            HanoiRec(discos-1, torre2, torre1, torre3);

        }
   }
    
    
    //METODO H) TRIANGULO DE PASCAL
    public String trianguloPascal(int n) {
        // Variable que almacenará el resultado final como cadena
        String resultado = "";
        
        // Bucle principal que recorre cada fila del triángulo
        // la fila representa el número de fila actual del triangulo, por tanto comienza desde 0
        for (int fila = 0; fila < n; fila++) {
            // Inicializar el primer número de cada fila porque siempre son 1 los de las orillas
            int numero = 1;
            
            // Bucle interno que recorre cada columna de la fila actual
            // Cada fila tiene (fila + 1) números esto porque empezamos en 0
            // y no hay fila 0 por tanto fila+1 es para la fila 1
            for (int columna = 0; columna <= fila; columna++) {
                // Agregar el número actual al resultado, es decir, concatenas lo que tienes en la cadena con lo que tiene numero
                resultado += numero;
                
                // Agregar un espacio después del número, 
                resultado += " ";
                
                // Se usa la fórmula del coeficiente binomial para calular el siguiente valor 
                // dicha formula es C(n, k) = C(n, k-1) * (n - k + 1) / k 
                // Donde n = fila, k = columna y la C = numero
                numero = numero * (fila - columna) / (columna + 1);
            }
            
            // Agregar salto de línea después de cada fila, excepto después de la última fila
            if (fila < n - 1) {
                resultado += "\n";
            }
        }
        
        // Retornar el triángulo completo como una sola cadena listo para imprimir
        return resultado;
    }
    
        public  String PascalRec(int nivel) {
        // Caso base: si el nivel es 1, devolvemos la primera fila "1\n"
        if (nivel == 1) {
            return "1\n";
        }

        // obtenemos el triángulo hasta el nivel anterior y con esto  se construye la parte superior del triángulo
        //Ademas qui esta la recursividad porque llamamos al metodo nuevamente para ir constriyendo pcoo a poco el triangulo
        String resultado = PascalRec(nivel - 1);

        // Ahora vamos a construir la fila actual (nivel) y  con cada número en la fila se calcula usando 
        //coeficientes binomiales: C(n-1, k), ademas usamos una variable para acumular la fila como texto
        String fila = "";

        // Recorremos desde k = 0 hasta k = nivel - 1 para construir la fila, es nivel -1 porque toma el 0 como nivel 1
        for (int k = 0; k < nivel; k++) {

            // Si k == 0 o k == n-1, el valor es 1
            int valor = 1;
            if (k != 0 && k != nivel - 1) {
                // Si no es borde, es decir, 1, usamos la fórmula recursiva:
                // C(n-1, k) = C(n-2, k-1) + C(n-2, k)

                // Variables para acumular los dos términos
                int a = 1, b = 1;

                // Calculamos C(n-2, k-1)
                for (int i = 1; i <= k - 1; i++) {
                    a = a * (nivel - 1 - i) / i;
                }

                // Calculamos C(n-2, k)
                for (int i = 1; i <= k; i++) {
                    b = b * (nivel - 1 - i) / i;
                }

                // Sumamos ambos valores para obtener C(n-1, k)
                valor = a + b;
            }

            // Concatenamos el valor calculado a la fila, seguido de un espacio
            fila += valor + " ";
        }

        // Agregamos salto de línea al final de la fila
        fila += "\n";

        // Retornamos el triángulo anterior más la fila actual para si ir formando el triangulo con cada llamada
        return resultado + fila;
    }

}