package enumeration.test.ex1;

public enum AuthGrade {
    GUEST(1, "손님"), LOGIN(2, "로그인 회원"), ADMIN(3, "관리자");

    private final int level;
    private final String description;

    AuthGrade(int level1, String description1) {
        this.level = level1;
        this.description = description1;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }
}
