package lang.immutable.change;

public class ImmutableObj {
    private final int value;

    public int getValue() {
        return value;
    }

    public ImmutableObj add(int addValue) {
        int result = value + addValue;
        //객체의 값 변경이 아닌 새로운 객체 생성
        return new ImmutableObj(result);
    }

    public ImmutableObj(int value) {
        this.value = value;
    }
}
