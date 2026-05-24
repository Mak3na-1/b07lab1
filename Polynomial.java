public class Polynomial{
    double coefficients[];

    Polynomial(){
        coefficients = new double[]{0};
    }

    Polynomial(double [] arr){
        int arr_length = arr.length;
        coefficients = new double[arr_length];
        for (int i = 0; i < arr_length; i++){
            coefficients[i] = arr[i];
        }
    }

    Polynomial add(Polynomial poly){

        int max_length = Math.max(poly.coefficients.length, this.coefficients.length);

        double [] arr = new double[max_length];
        for(int i = 0; i < max_length; i++){
            double a = 0;
            double b = 0;

            if (i< this.coefficients.length){
                a = this.coefficients[i];
            }
            if (i < poly.coefficients.length){
                b = poly.coefficients[i];
            }
            arr[i] = a + b;
            }
        return new Polynomial(arr);
    }

    double evaluate(double x){
        int length = this.coefficients.length;
        double result = 0;
        for (int i = 0; i < length; i++){
            result += (this.coefficients[i] * Math.pow(x, i));
        }
        return result;
    }

    boolean hasRoot(double x){
        return evaluate(x) == 0;
    }
}