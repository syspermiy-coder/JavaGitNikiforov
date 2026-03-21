public class ExampleNasledovanie {
    public static void main(String[] args) {
        Animal d = new Dog();
        Animal c = new Cat();
//        TestDrive td = new TestDrive();
//        td.engine(d);
//        td.engine(c);
        Dog d1 = (Dog) d;
        d1.voice();
        d1.pets();
    }
}
 abstract class Animal{
   abstract void eat();
}

class Dog extends Animal implements homePets{
    @Override
    void eat() {
        System.out.println("Я ПЁС и я хочу есть!");
    }

    @Override
    public void pets() {
        System.out.println("Я домашнее животное!");
    }

    void voice(){
        System.out.println("Гав");
    }
}

class Cat extends Animal{
    @Override
    void eat() {
        System.out.println("Я КОТ и я хочу есть!");
    }
    void voice(){
        System.out.println("мяу");
    }
}

interface homePets{
    void pets();
}

class TestDrive{
    private Animal[] Alist = new Animal[4];
    private int index;
    void engine(Animal animal){
        if (index < Alist.length){
            Alist[index] = animal;
            animal.eat();
            System.out.println("Новый объект типа " + animal.toString().length() + " добавлен в коллекцию!");
            index++;
        }
    }
}



