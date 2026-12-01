package lang.immutable.change;

public class ImmutableMain1 {
    public static void main(String[] args) {
        ImmutableObj obj1 = new ImmutableObj(10);

        //불변인데 값 변경이 가능할경우 무조건 객체를 반환한다.
        //꼭 변수를 만들어서 반환값(객체)를 받아야 한다.
        ImmutableObj obj2 = obj1.add(20);

        //계산 이후 기존 값은 사라짐
        System.out.println("obj1 = " + obj1.getValue());
        System.out.println("obj2 = " + obj2.getValue());
    }
}