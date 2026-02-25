package SFWR3SO3_A1.Q4;

class Calculator_V2{
    //... Other methods
    public double divide (double x, double y) throws Exception{
        //Handle division by zero
        if (y == 0){
            throw new ArithmeticException("Division by zero");
        }
        double res = x / y;

        //Handle overflow
        if(Double.isInfinite(res)){
            throw new Exception("Division overflow");
        }
        
        //Handle underflow
        if(res == 0.0 && x != 0){
            throw new Exception("Division underflow");
        }
        
        return res;
    }
}

