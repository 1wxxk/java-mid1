package lang.system;

import java.util.Arrays;

public class SystemMain {
    public static void main(String[] args) {
        //현재 시간(밀리초)를 가져온다.
        long currentTimeMillis = System.currentTimeMillis();
        System.out.println("currentTimeMillis = " + currentTimeMillis);

        //현재 시간(나노초)를 가져온다.
        long currentTimeNano = System.nanoTime();
        System.out.println("currentTimeNano = " + currentTimeNano);

        //환경변수를 읽는다.
        System.out.println("getenv = " + System.getenv());

        //시스템 속성을 읽는다.
        System.out.println("Properties = " + System.getProperties());
        System.out.println("java.version = " + System.getProperty("java.version"));

        //배열을 고속으로 복사한다.
        char[] orginalArry = {'h', 'e', 'l', 'l', 'o'};
        char[] copiedArry = new char[5];
        System.arraycopy(orginalArry, 0, copiedArry, 0, orginalArry.length);

        //배열 출력
        System.out.println("copiedArry = " + copiedArry);
        System.out.println("Arrays.toString = " + Arrays.toString(copiedArry));

        //프로그램 종료
        System.exit(0);

    }
}
