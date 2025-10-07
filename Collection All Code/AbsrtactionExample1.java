abstract class ArithematicOperation {
    public abstract int addition(int num1, int num2);
    public abstract int substraction(int num1, int num2);
    public abstract int multi(int num1, int num2);
}

class ArithematicImp extends ArithematicOperation {

  
    public int addition(int num1, int num2) {
        return num1 + num2;
    }

 
    public int substraction(int num1, int num2) {
        return num1 - num2;
    }

    
    public int multi(int num1, int num2) {
        return num1 * num2;
    }
}

public class AbsrtactionExample1 {
    public static void main(String[] args) {
        ArithematicOperation operation = new ArithematicImp();
        
        int addResult = operation.addition(5, 3);
        int subResult = operation.substraction(5, 3);
        int multiResult = operation.multi(5, 3);

        System.out.println("Addition: " + addResult);
        System
