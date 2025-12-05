/**
  2) Una clase principal que pruebe cada uno de los módulos de la
     primera clase.  
            
     CAMILA GERALDINE GUERRERO CARRASCO       ISIC    -   3ero GRUPO 'A'  

 */
import javax.swing.JOptionPane;
public class Prueba
{
    //Metodo para pedir valores enteros que tiene de parametro el mensaje de que se pide
    public int PedirDato(String S) {
        
        return Integer.parseInt(JOptionPane.showInputDialog(null, "Digite "+S));
    }
    
    //El menu de las opciones
    public void MenuRec(){
    //Son 12 opciones en total, representa los botones
    String[] opciones = {"Fact_I", "Fact_R", "Fibo_I", "Fibo_R", "DecBin_I",  "DecBin_R", "DecOct_I", "DecOct_R", 
                         "DecHex_I", "DecHex_R", "Inv_I", "Inv_R", "Hanoi_I", "Hanoi_R", "Pascal_I", "Pascal_R", "Salir"};
    int opc = 0;
    String cad = ""; 
    Practica2 obj = new Practica2(); //El objeto para acceder a los metodos de los botones
    do
        {
            opc = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Menu de Opciones", 1, 1, null, opciones, opciones[0]);
            switch (opc){
                case 0: //La opcion de Factorial Iterativo
                    int A= PedirDato("el numero factorial");
                    //Aqui evalua si el numero es positivo, no existe factoriales negativos
                    if (A<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "El factorial iterativo es: "+obj.FactorialIterativo(A));}
                    break;
                    
                case 1: //La opcion de Factorial Recursivo
                    int B= PedirDato("el numero factorial");
                    //Aqui evalua si el numero es positivo, no existe factoriales negativos
                    if (B<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "El factorial recursivo es: "+obj.FactorialRecursivo(B));}
                    break;
                    
                case 2://La opcion de Fibonacci Iterativo
                    int C = PedirDato("el dato");
                    //Aqui evalua si el numero es positivo, no existe Fibonacci de negativos
                    if (C<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "SERIE DE FIBONACCI ITERATIVO\n "+obj.FiboIterativo(C));}
                    break;
                    
                case 3: //La opcion de Fibonacci Recursivo
                    int n = PedirDato("el dato"); //Para saber cuantos elementos se imprimiran
                    String resultado=""; //La cadena donde se guardara el resultado
                    //Aqui evalua si el numero es positivo, no existe Fibonacci de negativos
                    if (n<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        for (int i = 1; i <= n; i++) { //Un for para imprimir cada valor
                            resultado += obj.FiboRecursivo(i) + ", "; //Se guarda el valor en la cadena
                        }
                    }
                    JOptionPane.showMessageDialog(null,resultado); //Se imprime la cadena
                    break;
                    
                case 4: //La opcion de Decimal Binario Iterativo
                    int D =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (D<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null,"Decimal a Binario Iterativo: \n"+ obj.DecimalBinario(D));}
                    break;
                    
                case 5: //La opcion de Decimal Binario Recursivo
                    int E =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (E<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "Decimal a Binario Recursivo: "+obj.DecBinRec(E));}
                    break;
                    
                case 6: //La opcion de Decimal Octar iterativo
                    
                    int F =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (F<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null,"Decimal a Octal Iterativo: \n"+ obj.DecimalOctal(F));}
                    break;
                    
                case 7: //La opcion de Decimal Binario Recursivo
                    int G =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (G<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "Decimal a Octal Recursivo: "+obj.DecOctRec(G));}
                    break;
                    
                case 8: //La opcion de Decimal Hexadecimal iterativo
                    int H =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (H<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null,"Decimal a Hexadecimal Iterativo: \n"+ obj.DecimalHexadecimal(H));}
                    break;
                    
                case 9: //La opcion de Decimal Hexadecimal Recursivo
                    int I =PedirDato("el numero decimal");
                    //Aqui evalua si el numero es positivo
                    if (I<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");} 
                    else{
                        JOptionPane.showMessageDialog(null, "Decimal a Hexadecimal Recursivo: "+obj.DecHexRec(I));}
                    break;
                    
                case 10: //La opcion que invierte una cantidad por Iteracion
                    JOptionPane.showMessageDialog(null, "El numero inverso Iterativo es: "+obj.Invertir(PedirDato("el numero a invertir")));
                    break;
                    
                case 11: // La opcion que invierte una cantidad por recursión
                    JOptionPane.showMessageDialog(null, "El numero inverso recursivo es: "+obj.InvRec(PedirDato("el numero a invertir"), PedirDato("los digitos del numero")));
                    break;
                    
                case 12: //La opcion que realiza la torre de Hannoi Iterativo
                    int discos = PedirDato("el numero de discos"); //La cantidad de discos
                    int mov = (int) Math.pow(2, discos) - 1; //Calculamos la cantidad de movimientos
                    //Aqui evalua si el numero es positivo
                    if (discos<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");}
                    else{
                        obj.torresDeHanoiIterativo(discos); //Llamamos al metodo para que imprima que movimientos se hicieron
                        JOptionPane.showMessageDialog(null, "El total de movimientos fue de: " + mov); //Imprimimos cuantos movimientos fueron
                    }
                    break;
                    
                case 13: //La opcion que realiza la torre de Hannoi Recursivo
                    int disc = PedirDato("el numero de discos"); //La cantidad de discos
                    int movi = (int) Math.pow(2, disc) - 1; //La cantidad de movimientos
                    //Aqui evalua si el numero es positivo
                    if (disc<0) { JOptionPane.showMessageDialog(null, "El valor debe ser positivo");}
                    else{
                        obj.HanoiRec(disc, 1,2,3); //Llamamos al metodo para que imprima que movimientos se hicieron
                        JOptionPane.showMessageDialog(null, "El total de movimientos fue de: " + movi); //Imprimimos cuantos movimientos fueron
                    }
                    break;
                    
                case 14: // La opcion que realiza el triangulo de pascal Iterativo
                    int a = PedirDato("el tamaño del triangulo:");
                    //Aqui evalua si el numero es positivo
                    if (a<0) {JOptionPane.showMessageDialog(null, "El valor debe ser positivo");}
                    else{
                        JOptionPane.showMessageDialog(null, obj.trianguloPascal(a));}
                    break;
                    
                case 15: //La opcion que realiza el triangulo de pascal Recursivo
                    int b = PedirDato("el tamaño del triangulo:");
                    //Aqui evalua si el numero es positivo
                    if (b<0) {JOptionPane.showMessageDialog(null, "El valor debe ser positivo");}
                    else{
                        JOptionPane.showMessageDialog(null, obj.PascalRec(b)); }
                    break;
                }
        }while(opc!=16);    
    }
    
    
    public static void main (String [] s) {
        Prueba pr = new Prueba(); //Objeto para acceder a los metodos no estaticos
        
        pr.MenuRec(); //Llamamos al menu
    }
}
