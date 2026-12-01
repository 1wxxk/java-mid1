package lang.immutable.change;

public class ImmutableMain2 {
    public static void main(String[] args) {
        ImmutableObj obj1 = new ImmutableObj(10);

        //20이 더해진 30객체가 만들어졌지만 주소를 받는 변수가 없음
        obj1.add(20);

        System.out.println("obj1 = " + obj1.getValue());
    }
}