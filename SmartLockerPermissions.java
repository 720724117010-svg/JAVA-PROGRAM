class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String s = "";

        if (has(current, ENTER))
            s = s + "ENTER";

        if (has(current, LOCK))
            s = s + (s.equals("") ? "" : "|") + "LOCK";

        if (has(current, GUEST))
            s = s + (s.equals("") ? "" : "|") + "GUEST";

        if (has(current, FREEZE))
            s = s + (s.equals("") ? "" : "|") + "FREEZE";

        return s;
    }

    public static void main(String[] args) {

        int current = 0;

        current = grant(current, ENTER);
        current = grant(current, GUEST);
        System.out.println(describe(current));

        current = toggle(current, LOCK);
        System.out.println(describe(current));

        current = revoke(current, ENTER);
        System.out.println(describe(current));
    }
}
