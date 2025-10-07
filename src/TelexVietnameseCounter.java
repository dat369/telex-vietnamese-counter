
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * <p>Telex rule:
 * <ul>
 *   <li>ă = aw</li>
 *   <li>â = aa</li>
 *   <li>đ = dd</li>
 *   <li>ê = ee</li>
 *   <li>ô = oo</li>
 *   <li>ơ = ow</li>
 *   <li>ư = w</li>
 * </ul>
 *
 * <p>Example:
 * Input: hwfdawhwhcoomddfgwdc
 * Output: 6
 *
 * @author dat
 * @version 1.0
 */
public class TelexVietnameseCounter {

    /**
     * A set of valid two-letter Telex combinations
     * that represent Vietnamese accented letters.
     */
    private static final Set<String> TELEX_COMBINATIONS = new HashSet<>();

    static {
        TELEX_COMBINATIONS.add("aw");
        TELEX_COMBINATIONS.add("aa");
        TELEX_COMBINATIONS.add("dd");
        TELEX_COMBINATIONS.add("ee");
        TELEX_COMBINATIONS.add("oo");
        TELEX_COMBINATIONS.add("ow");
    }

    /**
     * Counts how many Vietnamese accented letters
     *
     * @param input A lowercase Latin string without spaces or special characters
     * @return The total number of accented Vietnamese letters that can be formed
     * @throws IllegalArgumentException if set empty or null
     */
    public static int countVietnameseAccentedLetters(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Input không được để trống hoặc null.");
        }

        int count = 0;
        int index = 0;
        int length = input.length();

        while (index < length) {

            if (index + 1 < length) {
                String twoChars = input.substring(index, index + 2);
                if (TELEX_COMBINATIONS.contains(twoChars)) {
                    count++;
                    index += 2;
                    continue;
                }
            }

            if (input.charAt(index) == 'w') {
                count++;
            }

            index++;
        }

        return count;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập chuỗi Telex: ");
            String input = scanner.nextLine().trim().toLowerCase();

            int result = countVietnameseAccentedLetters(input);
            System.out.println("Số lượng chữ cái có dấu có thể tạo thành: " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Đã xảy ra lỗi không mong muốn: " + e.getMessage());
        }
    }
}
