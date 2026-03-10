public class ExampleFromNikiforovStringJoin {
    public static void main(String[] args){
        TestStringJoin tsj = new TestStringJoin();
        System.out.println(tsj.EngineStringJoin());
    }
}

class TestStringJoin {
    private String name1 = "Victor";
    private String name2 = "Kuzmin";
    private int age = 27;
    String EngineStringJoin(){
        String fullname = String.join(" ", name1, name2, String.valueOf(age));
        return fullname;
    }
}
