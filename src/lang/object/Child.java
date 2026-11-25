package lang.object;

//부모가 있으면 Object 클래스를 상속받지 않는다.
public class Child extends Parent {
    public void childMethod() {
        System.out.println("Child.childMethod");
    }
}
