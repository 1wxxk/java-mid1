package lang.immutable.address;;

public class RefMain2 {
    public static void main(String[] args) {
        //참조형 변수는 하나의 인스턴스를 다른 변수와 공유할 수 있다.
        //같은 주소의 객체을 공유한다.
        ImmutableAddress a = new ImmutableAddress("서울");
        ImmutableAddress b = a;
        System.out.println("a = " + a);
        System.out.println("b = " + b);


        //b.setValue("부산"); //컴파일 오류 발생
        b = new ImmutableAddress("부산");
        System.out.println("부산 -> b");
        System.out.println("a = " + a); //같은 인스턴스를 바라보는 a도 변경됨(사이드 이펙트)
        System.out.println("b = " + b);
    }
}
