public class ExampeFromNikiforov {
    public static void main(String[] args) {
        MaxNum mn = new MaxNum();
        mn.setOne(77);
        mn.setTwo(14);
        mn.setThree(100);
        mn.Engine(mn.getOne(), mn.getTwo(), mn.getThree());
    }
}

class MaxNum {
    private int one ;
    private int two ;
    private int three ;
    private int result;

    public int getTwo() {
        return this.two;
    }

    public int getThree() {
        return this.three;
    }

    public void setOne(int one) {
        if (this.one >= 0) {
            this.one = one;
        }
    }

    public void setTwo(int two) {
        if (this.two >= 0) {
            this.two = two;
        }
    }

    public void setThree(int three) {
        if (this.three >= 0) {
            this.three = three;
        }
    }

    public int getOne() {
        return this.one;
    }

    void Engine(int a, int b, int c) {
        int x = 3;
        while (x > 0){
            if (result < a){
                result = a;
            } else if (result < b){
                result = b;
            } else if (result < c){
                result = c;
            }
            x = x - 1;
        }
        System.out.println(result);

    }

}
