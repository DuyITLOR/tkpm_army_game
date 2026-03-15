# Army Game Simulation

Bài tập Army Game áp dụng các mẫu thiết kế:
- **Structural:** Decorator, Proxy, Composite
- **Behavioral:** Visitor, Observer
- **Creational:** Singleton, Abstract Factory

## Hướng dẫn chạy chương trình

Chương trình đã được cấu trúc lại, với thư mục chứa mã nguồn (`src`) và kết quả biên dịch (`out`). Để biên dịch và chạy file `Main`, hãy mở terminal tại thu mục dự án (`tkpm_army_game`) và chạy lệnh sau:

```bash
# Xóa các file .class (nếu có) trong thư mục src
find src -name "*.class" -delete

# Tạo thư mục out và biên dịch toàn bộ source code
mkdir -p out && javac -d out $(find src -name "*.java")

# Chạy chương trình
javac -d out $(find src -name "*.java") && java -cp out Main
```

---

## Trả lời câu hỏi (Phần 1.1)

**Câu 5: Theo Decorator Pattern, "chức năng của đối tượng trở nên phong phú hơn" – điều này có đúng trong trường hợp này không? Giải thích.**

**Trả lời:**
Có, điều này **hoàn toàn đúng** trong trường hợp này. Decorator Pattern cho phép "gắn thêm" (attach) trách nhiệm mới hoặc thay đổi hành vi của một đối tượng tại runtime (thời gian chạy) mà không cần phải thay đổi mã nguồn của lớp gốc hay tạo ra quá nhiều subclass phức tạp.
- Đối tượng gốc ở đây là một binh lính cụ thể (`Infantryman` hay `Horseman`), ban đầu chỉ có các chỉ số công thủ cơ bản (base attack/health).
- Khi ta "bọc" (wrap) binh lính này bằng một lớp trang bị `EquipmentDecorator` (ví dụ `ShieldDecorator` hay `SwordDecorator`), ta đã **phong phú hóa chức năng** của 2 hàm `hit()` và `wardOff()`:
  - Dùng `SwordDecorator`, chức năng tấn công `hit()` trở nên phong phú hơn: nó gọi `hit()` của lõi bên trong tính ra damage cơ bản, sau đó tự cộng dồn thêm sức sát thương bổ sung của kiếm rồi mới trả về.
  - Dùng `ShieldDecorator`, chức năng phòng thủ `wardOff()` phong phú hơn: nó đánh chặn và giảm nhẹ hỏa lực từ đòn tấn công trước khi truyền mức sát thương còn lại vào lõi để trừ đi máu của lính gốc.
- Tính năng phong phú nhất của pattern là tính đệ quy: lính mang nhiều trang bị được tạo rất linh hoạt (`new SwordDecorator(new ShieldDecorator(...))`) tạo thành các lớp chức năng lồng nhau được kích hoạt theo một dây chuyền tuần tự rất tự nhiên.

**Câu 6: Nếu có thêm ràng buộc: một binh lính không thể mang hai trang bị cùng loại Decorator có phải là phương pháp thích hợp để đảm bảo ràng buộc này không? Tại sao?**

**Trả lời:**
**Không**, bản thân Decorator Pattern **không phải là phương pháp thích hợp** để thực thi hoặc đảm bảo ràng buộc "không trùng lặp trang bị" này.
1. **Thiết kế lỏng lẻo (Loose coupling):** Decorator sinh ra là để dễ dàng, tự do bọc (wrap) chồng lên nhau bao nhiêu lớp cũng được. Một `Decorator A` kề ngoài cùng chỉ biết nó tham chiếu về một `Soldier` nào đó bên trong nó, mà hoàn toàn **không quan tâm** cái `Soldier` đó có còn đang bị một `Decorator A` khác bọc sâu bên trong nữa hay không. Do vậy mã sẽ dễ dãi chấp nhận `new SwordDecorator(new SwordDecorator(...))`.
2. **Khó kiểm định trạng thái:** Để Decorator biết bên trong nó có loại Decorator nào trùng không, nó buộc phải thiết kế thủ thuật "đào sâu" (unwrap/traverse đệ quy) toàn bộ các lớp trong lõi và dùng toán tử check kiểu (`instanceof`), hoặc tạo thêm các flag quản lý. Cách này làm cho Decorator vi phạm *Tách biệt mối quan tâm* (Separation of Concerns), trở nên cồng kềnh, chậm, và phụ thuộc cứng. 
3. **Giải pháp phù hợp hơn:** Ràng buộc này (quản lý trạng thái và rào cản hành vi thêm trang bị) là trách nhiệm của một cơ chế quản trị đối tượng. Proxy Pattern (Yêu cầu 1.2) chính là câu trả lời tốt hơn cho bài toán này, hoặc kết hợp Builder / Factory Pattern, nơi Proxy sẽ làm cổng trung gian kiểm duyệt danh sách các trang bị đã khoác lên người `Soldier` gốc, trước khi quyết định gọi hàm để Decorator làm nhiệm vụ đúng nghĩa của chúng.
