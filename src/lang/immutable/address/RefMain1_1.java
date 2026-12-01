package lang.immutable.address;

public class RefMain1_1 {
    public static void main(String[] args) {
        //참조형 변수는 하나의 인스턴스를 다른 변수와 공유할 수 있다.
        //같은 주소의 객체을 공유한다.
        Address a = new Address("서울");
        Address b = a;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        //b의 값을 부산으로 변경
        b.setValue("부산");
        System.out.println("부산 -> b");
        System.out.println("a = " + a); //같은 인스턴스를 바라보는 a도 변경됨(사이드 이펙트)
        System.out.println("b = " + b);
    }
}
