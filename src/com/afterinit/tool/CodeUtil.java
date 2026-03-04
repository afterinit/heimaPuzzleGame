package com.afterinit.tool;

import java.util.Random;

public final class CodeUtil {
    private CodeUtil() {
    }

    public static String getCode() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            // 随机决定是大写还是小写 (0: 大写, 1: 小写)
            int choice = r.nextInt(2);

            if (choice == 0) {
                // 大写字母 A-Z 的 ASCII 范围是 [65, 90]
                // 65 是 'A'，random.nextInt(26) 产生 0-25 的偏移量
                sb.append((char) (65 + r.nextInt(26)));
            } else {
                // 小写字母 a-z 的 ASCII 范围是 [97, 122]
                // 97 是 'a'
                sb.append((char) (97 + r.nextInt(26)));
            }

        }
        return sb.toString();
    }
}
