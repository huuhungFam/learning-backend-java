import java.util.ArrayDeque;

public class HeapLab {
    public static void main(String[] args) throws Exception {
        int limit = Integer.parseInt(args[0]);
        int rounds = Integer.parseInt(args[1]);
        if (limit < 0 || limit > 128 || rounds < 1 || rounds > 60)
            throw new IllegalArgumentException("limit 0..128, rounds 1..60");
        var live = new ArrayDeque<byte[]>();
        for (int r = 1; r <= rounds; r++) {
            allocate(live, limit);
            System.out.printf("round=%d kept=%d payloadKiB=%d%n", r, live.size(), live.size() * 64);
            Thread.sleep(250);
        }
    }

    static void allocate(ArrayDeque<byte[]> live, int limit) {
        for (int i = 0; i < 64; i++) {
            live.addLast(new byte[64 * 1024]);
            if (live.size() > limit) live.removeFirst();
        }
    }
}
