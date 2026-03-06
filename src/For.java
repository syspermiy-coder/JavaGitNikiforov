public class For {
    public static void main (String[] args){
        TestFor tf = new TestFor();
        tf.test();
    }
}

class TestFor {
    void test() {
        for (int a = 0; a < 10; a++) {
            System.out.println(a);
        }
    }
}