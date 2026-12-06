public class NumberToTextConverter {

    private static final int MIN = 0;
    private static final int MAX = 1_000_000;

    private static final String ZERO = "нөл";
    private static final String HUNDRED = "жүз";
    private static final String THOUSAND = "миң";
    private static final String MILLION = "миллион";

    private static final String[] UNITS = {
            "", "бир", "эки", "үч", "төрт", "беш", "алты", "жети", "сегиз", "тогуз"
    };

    private static final String[] TENS = {
            "", "он", "жыйырма", "отуз", "кырк", "эллү", "алтымыш", "жетимиш", "сексен", "токсон"
    };


    public static String convert(int number) {
        if (!isInRange(number)) {
            throw new IllegalArgumentException(
                    "число должно быть от " + MIN + " до " + MAX + ", получено: " + number);
        }
        if (number == 0) {
            return ZERO;
        }
        if (number == MAX) {
            return MILLION;
        }

        String thousands = convertThousands(number / 1000);
        String rest = convertBelowThousand(number % 1000);
        return joinWords(thousands, rest);
    }

    private static boolean isInRange(int number) {
        return number >= MIN && number <= MAX;
    }


    private static String convertThousands(int thousands) {
        if (thousands == 0) {
            return "";
        }
        if (thousands == 1) {
            return THOUSAND;
        }
        return joinWords(convertBelowThousand(thousands), THOUSAND);
    }


    private static String convertBelowThousand(int n) {
        if (n == 0) {
            return "";
        }
        String hundreds = n >= 100 ? hundredsWord(n / 100) : "";
        return joinWords(hundreds, convertBelowHundred(n % 100));
    }


    private static String hundredsWord(int hundreds) {
        if (hundreds == 1) {
            return HUNDRED;
        }
        return joinWords(unitWord(hundreds), HUNDRED);
    }


    private static String convertBelowHundred(int n) {
        if (n == 0) {
            return "";
        }
        if (n < 10) {
            return unitWord(n);
        }
        return joinWords(tensWord(n / 10), unitWord(n % 10));
    }

    private static String unitWord(int digit) {
        return UNITS[digit];
    }

    private static String tensWord(int tens) {
        return TENS[tens];
    }


    private static String joinWords(String first, String second) {
        if (first.isEmpty()) {
            return second;
        }
        if (second.isEmpty()) {
            return first;
        }
        return first + " " + second;
    }
}
