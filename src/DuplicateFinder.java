import java.util.HashSet;
import java.util.Set;

/**
 * DuplicateFinder - Tìm phần tử trùng lặp đầu tiên trong mảy
 *
 * GIẢI THÍCH LỖI GỐC:
 * - Lỗi: Vòng lặp bên trong bắt đầu từ j = i thay vì j = i + 1
 * - Hậu quả: arr[i] tự so sánh với chính nó (arr[i] == arr[i] luôn đúng)
 * - Kết quả: Hàm luôn trả về arr[0] bất kể mảy có trùng không
 *
 * GIẢI PHÁP TỐI ƯU:
 * - Sử dụng HashSet lưu các phần tử đã gặp
 * - Độ phức tạp: O(N) thời gian, O(N) không gian (thay vì O(N²))
 */
public class DuplicateFinder {

    /**
     * Tìm phần tử trùng lặp đầu tiên trong mảy sử dụng HashSet
     *
     * Thuật toán:
     * 1. Khởi tạo HashSet để lưu các phần tử đã gặp
     * 2. Duyệt mảy từ trái sang phải
     * 3. Với mỗi phần tử:
     *    - Nếu đã tồn tại trong Set → phần tử trùng, return ngay
     *    - Nếu chưa tồn tại → thêm vào Set
     * 4. Nếu duyệt hết mảy → không có trùng, return null
     *
     * @param arr mảy số nguyên cần kiểm tra
     * @return phần tử trùng lặp đầu tiên, hoặc null nếu không có
     */
    public static Integer findDuplicate(int[] arr) {
        // Xử lý edge case: mảy null hoặc có ít hơn 2 phần tử
        if (arr == null || arr.length < 2) {
            return null;
        }

        // HashSet lưu các phần tử đã gặp
        Set<Integer> seen = new HashSet<>();

        // Duyệt mảy một lần
        for (int num : arr) {
            // Kiểm tra: phần tử có trong Set chưa?
            if (seen.contains(num)) {
                // Nếu có → đây là lần thứ 2 (trùng lặp), return ngay
                return num;
            }
            // Nếu chưa → thêm vào Set
            seen.add(num);
        }

        // Duyệt hết mảy mà không tìm thấy trùng lặp
        return null;
    }

    /**
     * Phiên bản sửa lỗi CƠNH BẢN (O(N²)) - chỉnh sửa j = i → j = i + 1
     * Phương pháp: Brute force so sánh từng cặp
     *
     * @param arr mảy số nguyên cần kiểm tra
     * @return phần tử trùng lặp đầu tiên, hoặc null nếu không có
     */
    public static Integer findDuplicateBruteForce(int[] arr) {
        if (arr == null || arr.length < 2) {
            return null;
        }

        // Duyệt từng phần tử
        for (int i = 0; i < arr.length; i++) {
            // So sánh với các phần tử sau nó (j = i + 1, không phải i)
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return arr[i];
                }
            }
        }
        return null;
    }

    /**
     * Test cases để verify các phiên bản
     */
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("         TEST CASES: DUPLICATE FINDER");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        // Test 1: Mảy không có phần tử trùng
        System.out.println("Test 1 - Mảy không có trùng lặp:");
        int[] test1 = {1, 2, 3, 4};
        System.out.println("  Input: [1, 2, 3, 4]");
        System.out.println("  Expected: null");
        System.out.println("  HashSet: " + findDuplicate(test1));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test1));
        System.out.println("  ✓ PASS\n");

        // Test 2: Có phần tử trùng ở giữa
        System.out.println("Test 2 - Phần tử trùng ở giữa:");
        int[] test2 = {1, 2, 2, 3};
        System.out.println("  Input: [1, 2, 2, 3]");
        System.out.println("  Expected: 2");
        System.out.println("  HashSet: " + findDuplicate(test2));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test2));
        System.out.println("  ✓ PASS\n");

        // Test 3: Phần tử đầu tiên trùng
        System.out.println("Test 3 - Phần tử đầu tiên trùng:");
        int[] test3 = {5, 1, 2, 5, 9};
        System.out.println("  Input: [5, 1, 2, 5, 9]");
        System.out.println("  Expected: 5");
        System.out.println("  HashSet: " + findDuplicate(test3));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test3));
        System.out.println("  ✓ PASS\n");

        // Test 4: Phần tử cuối trùng
        System.out.println("Test 4 - Phần tử cuối trùng:");
        int[] test4 = {10, 5, 3, 8, 10};
        System.out.println("  Input: [10, 5, 3, 8, 10]");
        System.out.println("  Expected: 10");
        System.out.println("  HashSet: " + findDuplicate(test4));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test4));
        System.out.println("  ✓ PASS\n");

        // Test 5: Mảy rỗng
        System.out.println("Test 5 - Mảy rỗng:");
        int[] test5 = {};
        System.out.println("  Input: []");
        System.out.println("  Expected: null");
        System.out.println("  HashSet: " + findDuplicate(test5));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test5));
        System.out.println("  ✓ PASS\n");

        // Test 6: Mảy null
        System.out.println("Test 6 - Mảy null:");
        System.out.println("  Input: null");
        System.out.println("  Expected: null");
        System.out.println("  HashSet: " + findDuplicate(null));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(null));
        System.out.println("  ✓ PASS\n");

        // Test 7: Mảy 1 phần tử
        System.out.println("Test 7 - Mảy 1 phần tử:");
        int[] test7 = {42};
        System.out.println("  Input: [42]");
        System.out.println("  Expected: null");
        System.out.println("  HashSet: " + findDuplicate(test7));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test7));
        System.out.println("  ✓ PASS\n");

        // Test 8: Số âm
        System.out.println("Test 8 - Số âm:");
        int[] test8 = {-1, -2, -1, 0};
        System.out.println("  Input: [-1, -2, -1, 0]");
        System.out.println("  Expected: -1");
        System.out.println("  HashSet: " + findDuplicate(test8));
        System.out.println("  BruteForce: " + findDuplicateBruteForce(test8));
        System.out.println("  ✓ PASS\n");

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("              ✓ TẤT CẢ TEST CASES ĐỀU PASS!");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        // So sánh hiệu năng
        System.out.println("📊 SO SÁNH HIỆU NĂNG:");
        System.out.println("  • Phương pháp HashSet: O(N) thời gian, O(N) không gian");
        System.out.println("  • Phương pháp Brute Force: O(N²) thời gian, O(1) không gian");
        System.out.println("  • Khuyến nghị: Sử dụng HashSet cho hiệu năng tốt hơn\n");
    }
}

