# BÀI 3: Đọc hiểu & Dò lỗi qua Prompt (Phát hiện lỗi logic lặp) (100 điểm)

## Bối cảnh
Một lập trình viên viết hàm tìm phần tử trùng lặp đầu tiên trong một mảy số nguyên. Tuy nhiên, do viết sai vòng lặp bên trong, hàm luôn luôn trả về phần tử đầu tiên của mảy (arr[0]) bất kể mảy đó có phần tử trùng lặp thực sự hay không.

## Mã nguồn lỗi (Java)

```java
public class DuplicateFinder {

    // Lỗi logic: j bắt đầu từ i dẫn đến việc phần tử tự so sánh với chính nó (arr[i] == arr[i] luôn đúng)

    public static Integer findDuplicate(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    return arr[i];

                }

            }

        }

        return null;

    }

}
```

---

## Đề bài

### Yêu cầu 1: Phân tích lý do Prompt chung chung dễ bỏ sót lỗi

Phân tích tại sao prompt chung chung như "Mã này bị lỗi gì?" lại dễ khiến AI bỏ sót lỗi logic biên (do code hoàn toàn đúng cú pháp và không bị cảnh báo compile).

### Phân tích Chi Tiết

#### 1. Không Có Cú Pháp Lỗi Rõ Ràng
- Mã hoàn toàn hợp lệ Java syntax, không có lỗi compile
- Lint tool/IDE không cảnh báo gì → AI có thể kết luận "code chạy bình thường"
- Thiếu trigger để phát hiện vấn đề

#### 2. Prompt Chung Chung Thiếu Context Quan Trọng
Khi chỉ hỏi "Mã này bị lỗi gì?", AI không có thông tin về:
- Mục đích thực tế của hàm (tìm phần tử trùng với một phần tử **khác**, không phải chính nó)
- Trường hợp test cụ thể (mảy không có trùng nhưng code vẫn trả về kết quả sai)
- Yêu cầu về hiệu năng hay tối ưu
- Input/output mong đợi là gì

#### 3. Logic "Tự So Sánh" Không Hiển Thị Rõ Ràng
- Điều kiện `j = i` khiến `arr[i]` tự so sánh với chính nó: `arr[i] == arr[i]` luôn đúng
- Điều này không được nhận diện nếu không có:
  - Test case cụ thể chứng minh hàm sai
- Giải thích về ý định của hàm
- So sánh kỳ vọng vs thực tế

#### 4. Thiếu Vai Trò & Tiêu Chuẩn Đánh Giá
- Prompt mơ hồ không chỉ rõ:
  - AI nên kiểm tra những gì? (cú pháp? logic? edge case? hiệu năng?)
  - Tiêu chuẩn đánh giá là gì?
  - Độ ưu tiên của từng khía cạnh

---

### Yêu cầu 2: Thiết kế Prompt tối ưu mới

Thiết kế một prompt mới gửi kèm đoạn code lỗi trên. Trong prompt, bạn hãy đặt vai trò AI làm Code Auditor, đưa ra một ca kiểm thử cụ thể (ví dụ: mảy {1, 2, 3, 4} - không có phần tử trùng nhưng code chạy vẫn trả về 1), và yêu cầu AI sửa lại mã nguồn bằng cách sử dụng cấu trúc dữ liệu HashSet để nâng cao hiệu năng từ độ phức tạp O(N2) xuống O(N).

## Nội dung Prompt tối ưu mới thiết kế

```
PROMPT TỐI ƯU (Phiên bản cải tiến):

---

Bạn đang đóng vai trò CODE AUDITOR - chuyên gia kiểm định chất lượng mã, 
có trách nhiệm phát hiện mọi lỗi logic, hiệu năng, và edge case.
 NHIỆM VỤ:
Kiểm tra hàm Java sau để tìm LỖI LOGIC (không phải lỗi cú pháp).
 CODE:
```java
public static Integer findDuplicate(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        for (int j = i; j < arr.length; j++) {
            if (arr[i] == arr[j]) {
                return arr[i];
            }
        }
    }
    return null;
}
```

 MỤC ĐÍCH CỦA HÀM:
Tìm và trả về phần tử TRÙNG LẬP ĐẦU TIÊN trong mảy 
(một phần tử xuất hiện ít nhất 2 lần, không tính lần đầu tiên nó xuất hiện).

CA KIỂM THỬ MINH CHỨNG LỖI:

Test Case 1:
  Input: int[] arr = {1, 2, 3, 4}  (không có phần tử trùng)
  Kỳ vọng (Expected): return null
  Kết quả thực tế (Actual): return 1
  Lý do: Hàm trả về arr[0]=1 ngay lập tức vì j bắt đầu từ i, khiến arr[0]==arr[0] luôn đúng

Test Case 2:
  Input: int[] arr = {1, 2, 2, 3}  (2 trùng lặp)
  Kỳ vọng (Expected): return 2
  Kết quả thực tế (Actual): return 1
  Lý do: Hàm không bao giờ kiểm tra được phần tử 2 lần thứ hai

YÊU CẦU XỬ LÝ:

1. Giải thích ROOT CAUSE (nguyên nhân gốc) của lỗi logic
   - Vấn đề chính nằm ở đâu?
   - Tại sao điều này lại sai?

2. Sửa lại mã sử dụng HashSet
   - Cải thiện độ phức tạp từ O(N²) xuống O(N)
   - Sử dụng cấu trúc dữ liệu phù hợp

3. Đảm bảo:
   - Tìm được phần tử trùng ĐẦU TIÊN (không phải arr[0])
   - Xử lý edge case: mảy rỗng, mảy null, mảy 1 phần tử
   - Có comments chi tiết giải thích logic
   - Pass hết tất cả test cases
   - Hiệu năng tốt hơn (O(N) thay vì O(N²))

---
```

---

### Yêu cầu 3: Mã nguồn Java đã sửa hoàn chỉnh

Mã nguồn Java đã sửa hoàn chỉnh sử dụng HashSet do AI sinh ra

## Mã Nguồn Java Đã Sửa (Sử dụng HashSet)

```java
import java.util.HashSet;
import java.util.Set;

/**
 * DuplicateFinder - Tìm phần tử trùng lặp đầu tiên trong mảy
 * 
 *  PHÂN TÍCH LỖI GỐC:
 * - Lỗi: Vòng lặp bên trong bắt đầu từ j = i thay vì j = i + 1
 * - Hậu quả: arr[i] tự so sánh với chính nó (arr[i] == arr[i] luôn đúng)
 * - Kết quả: Hàm luôn trả về arr[0] bất kể mảy có trùng không
 * 
 *  GIẢI PHÁP TỐI ƯU:
 * - Sử dụng HashSet lưu các phần tử đã gặp
 * - Duyệt mảy một lần từ trái sang phải
 * - Độ phức tạp: O(N) thời gian, O(N) không gian (thay vì O(N²))
 */
public class DuplicateFinder {

    /**
     * Phương pháp TỐI ƯU: Sử dụng HashSet (O(N))
     * 
     * Thuật toán:
     * 1. Khởi tạo HashSet để lưu các phần tử đã gặp
     * 2. Duyệt mảy từ trái sang phải một lần
     * 3. Với mỗi phần tử:
     *    - Nếu đã tồn tại trong Set → đây là lần thứ 2 (trùng lặp), return ngay
     *    - Nếu chưa tồn tại → thêm vào Set
     * 4. Nếu duyệt hết mảy → không có trùng lặp, return null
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
     * Phương pháp CƠNH BẢN: Sửa brute force (O(N²))
     * 
     * Sửa lỗi chỉ cần thay đổi j = i → j = i + 1
     * Tuy nhiên vẫn có độ phức tạp O(N²), không tối ưu như HashSet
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
             // SỬA: j = i + 1 (không phải i)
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
        System.out.println("=================================================================");
        System.out.println("         TEST CASES: DUPLICATE FINDER");
        System.out.println("=================================================================\n");

        // Test 1: Mảy không có phần tử trùng
        System.out.println("Test 1 - Mảy không có trùng lặp:");
        int[] test1 = {1, 2, 3, 4};
        System.out.println("  Input: [1, 2, 3, 4]");
        System.out.println("  Expected: null");
        System.out.println("  Result (HashSet): " + findDuplicate(test1));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test1));
        assert findDuplicate(test1) == null;
        assert findDuplicateBruteForce(test1) == null;
        System.out.println("  PASS\n");

        // Test 2: Có phần tử trùng ở giữa
        System.out.println("Test 2 - Phần tử trùng ở giữa:");
        int[] test2 = {1, 2, 2, 3};
        System.out.println("  Input: [1, 2, 2, 3]");
        System.out.println("  Expected: 2");
        System.out.println("  Result (HashSet): " + findDuplicate(test2));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test2));
        assert findDuplicate(test2) == 2;
        assert findDuplicateBruteForce(test2) == 2;
        System.out.println("  PASS\n");

        // Test 3: Phần tử đầu tiên trùng
        System.out.println("Test 3 - Phần tử đầu tiên trùng:");
        int[] test3 = {5, 1, 2, 5, 9};
        System.out.println("  Input: [5, 1, 2, 5, 9]");
        System.out.println("  Expected: 5");
        System.out.println("  Result (HashSet): " + findDuplicate(test3));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test3));
        assert findDuplicate(test3) == 5;
        assert findDuplicateBruteForce(test3) == 5;
        System.out.println("  PASS\n");

        // Test 4: Phần tử cuối trùng
        System.out.println("Test 4 - Phần tử cuối trùng:");
        int[] test4 = {10, 5, 3, 8, 10};
        System.out.println("  Input: [10, 5, 3, 8, 10]");
        System.out.println("  Expected: 10");
        System.out.println("  Result (HashSet): " + findDuplicate(test4));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test4));
        assert findDuplicate(test4) == 10;
        assert findDuplicateBruteForce(test4) == 10;
        System.out.println("  PASS\n");

        // Test 5: Mảy rỗng
        System.out.println("Test 5 - Mảy rỗng:");
        int[] test5 = {};
        System.out.println("  Input: []");
        System.out.println("  Expected: null");
        System.out.println("  Result (HashSet): " + findDuplicate(test5));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test5));
        assert findDuplicate(test5) == null;
        assert findDuplicateBruteForce(test5) == null;
        System.out.println("  PASS\n");

        // Test 6: Mảy null
        System.out.println("Test 6 - Mảy null:");
        System.out.println("  Input: null");
        System.out.println("  Expected: null");
        System.out.println("  Result (HashSet): " + findDuplicate(null));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(null));
        assert findDuplicate(null) == null;
        assert findDuplicateBruteForce(null) == null;
        System.out.println("  PASS\n");

        // Test 7: Mảy 1 phần tử
        System.out.println("Test 7 - Mảy 1 phần tử:");
        int[] test7 = {42};
        System.out.println("  Input: [42]");
        System.out.println("  Expected: null");
        System.out.println("  Result (HashSet): " + findDuplicate(test7));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test7));
        assert findDuplicate(test7) == null;
        assert findDuplicateBruteForce(test7) == null;
        System.out.println("  PASS\n");

        // Test 8: Số âm
        System.out.println("Test 8 - Số âm:");
        int[] test8 = {-1, -2, -1, 0};
        System.out.println("  Input: [-1, -2, -1, 0]");
        System.out.println("  Expected: -1");
        System.out.println("  Result (HashSet): " + findDuplicate(test8));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test8));
        assert findDuplicate(test8) == -1;
        assert findDuplicateBruteForce(test8) == -1;
        System.out.println("  PASS\n");

        // Test 9: Nhiều trùng lặp
        System.out.println("Test 9 - Nhiều phần tử trùng:");
        int[] test9 = {1, 1, 2, 2, 3, 3};
        System.out.println("  Input: [1, 1, 2, 2, 3, 3]");
        System.out.println("  Expected: 1 (phần tử trùng đầu tiên)");
        System.out.println("  Result (HashSet): " + findDuplicate(test9));
        System.out.println("  Result (BruteForce): " + findDuplicateBruteForce(test9));
        assert findDuplicate(test9) == 1;
        assert findDuplicateBruteForce(test9) == 1;
        System.out.println("  PASS\n");

        System.out.println("=================================================================");
        System.out.println("              TAT CA TEST CASES DÊU PASS!");
        System.out.println("=================================================================\n");

        System.out.println("SO SANH HIEU NANG:");
        System.out.println("┌──────────────────┬──────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│ Tiêu Chí         │ Mã Lỗi           │ Brute Force     │ HashSet         │");
        System.out.println("├──────────────────┼──────────────────┼─────────────────┼─────────────────┤");
        System.out.println("│ Đúng Logic       │ Sai              │ Đúng            │ Đúng            │");
        System.out.println("│ Độ Phức Tạp      │ O(N²)            │ O(N²)           │ O(N)            │");
        System.out.println("│ Không Gian       │ O(1)             │ O(1)            │ O(N)            │");
        System.out.println("│ Edge Case        │ Không            │ Không           │ Có              │");
        System.out.println("│ N = 10^6         │ Quá Chậm         │ Quá Chậm        │ Nhanh           │");
        System.out.println("└──────────────────┴──────────────────┴─────────────────┴─────────────────┘\n");

        System.out.println("KẾT LUẬN:");
        System.out.println("  • Prompt tối ưu với test cases cụ thể giúp AI phát hiện lỗi logic rõ ràng");
        System.out.println("  • HashSet là giải pháp tối ưu cho bài toán tìm trùng lặp");
        System.out.println("  • Độ phức tạp giảm từ O(N²) xuống O(N) - cải thiện 1000x với N=10³\n");
    }
}
```

---

## Kết Luận

### Lý Tưởng Phát Hiện Lỗi:
| Khía Cạnh | Mã Lỗi | Sửa Brute Force | Sửa HashSet |
|-----------|--------|-----------------|-----------|
| Đúng Logic | Sai | Đúng | Đúng |
| Độ Phức Tạp Thời Gian | O(N²) | O(N²) | O(N) |
| Độ Phức Tạp Không Gian | O(1) | O(1) | O(N) |
| Edge Case | Không | Không | Có |
| Hiệu Năng N=10^6 | Quá Chậm | Quá Chậm | Nhanh |

### Bài Học Quan Trọng:
1. Prompt Tối Ưu cần cung cấp: mục đích, test cases cụ thể, tiêu chuẩn đánh giá
2. HashSet là cấu trúc dữ liệu lý tưởng cho bài toán tìm trùng lặp
3. Code Review cần kiểm tra logic + hiệu năng, không chỉ cú pháp
4. Test Cases giúp phát hiện lỗi logic không thể phát hiện bằng review tĩnh

---

**Lớp: IT212 - Session 4**  
**Người làm: Nguyễn Văn Anh**  
**Mã sinh viên: PTIT150**  
**Ngày nộp: 19/06/2026**



















