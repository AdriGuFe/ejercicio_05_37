public class App {
    public static String ContarPalotes(int num) {
        String palotes = "";
        for (int i = 0; i < num; i++) {
            palotes += "|";
        }
        return palotes;
    }
    public static int InvertirNumero(int num){
        int invertido=0;
        num=(num*10)+1;
        while (num>0){
            int digito=num%10;
            num/=10;
            invertido=invertido*10+digito;
        }
        return invertido;
    }
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca un número entero positivo: ");
        int num = Integer.parseInt(System.console().readLine());
        int numInvertido=InvertirNumero(num);
        String palotes="";
        while (numInvertido > 1) {
            int digito = numInvertido % 10;
            numInvertido /= 10;
            palotes+=(ContarPalotes(digito) + ((numInvertido>=1)?"-":""));
        }
        System.out.printf("El %d en decimal es el %s en el sistema de palotes.",num,palotes);
    }
}