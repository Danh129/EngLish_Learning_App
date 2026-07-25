# ENGLISH LEARNING APPLICATION USING GOF DESIGN PATTERNS

> **Document Type:** System Architecture & Technical Report  
> **Project Name:** English Learning Application (`EnglishLearningApp`)  
> **Lead Developer:** Thanh Danh <br>
> **Start date:** 15-07-2026 <br>
> **End date:** 25-07-2026 <br>
> **Course / Unit:** Software Architecture & Design Patterns (LTD)  
> **Core Frameworks:** JavaFX, FXML, Java Standard Edition  

---

## 🎯 Executive Summary (Tóm Tắt Nghiên Cứu)

Nghiên cứu này trình bày việc thiết kế và thực thi ứng dụng học tiếng Anh tương tác dựa trên nền tảng **JavaFX**, tập trung giải quyết bài toán quản lý cấu trúc
khóa học phân cấp, phân quyền truy cập nội dung theo cơ chế Gamification (XP Point System), và khả năng mở rộng bộ câu hỏi học tập linh hoạt.

Báo cáo tập trung phân tích việc ứng dụng **6 mẫu thiết kế chuẩn (Gang of Four - GoF Design Patterns)** nhằm giảm độ phụ thuộc dư thừa (*Coupling*), nâng cao tính
đóng gói (*Encapsulation*), và đảm bảo tuân thủ các nguyên lý thiết kế hướng đối tượng **SOLID**.

---

## 🖼️ Application Interfaces & Visual Illustrations (Hình Ảnh Minh Họa)

| 1. Authentication View | 
| :---: |
| > [<img width="811" height="646" alt="Screenshot 2026-07-25 204943" src="https://github.com/user-attachments/assets/4e2e93a7-619f-43e5-a36d-e514d4aa210a" />]| 
| *Giao diện Đăng nhập hệ thống (`LoginController` / `primary.fxml`)* |
| 2. Dashboard & Course TreeView |
| :---: |
> [<img width="803" height="648" alt="Screenshot 2026-07-25 205001" src="https://github.com/user-attachments/assets/cef6f273-5150-4da6-8199-3b8fd08100df" />]|
| *Màn hình Dashboard render cây bài học bằng Composite Pattern* |

| 3. Quiz Practice Engine 
| :---: |
| > [ <img width="802" height="646" alt="Screenshot 2026-07-25 205018" src="https://github.com/user-attachments/assets/04228aa9-5832-4792-ad38-04d212b63be1" />]|
| *Giao diện Luyện tập làm bài & Gợi ý (`PracticeController`)|

---

## ⚖️ Evaluation: Strengths & Weaknesses (Đánh Giá Ưu & Nhược Điểm)

### 🟢 Ưu Điểm (Strengths)
1.  **Chuẩn Hóa Kiến Trúc (Clean Architecture):** Phân chia package rõ ràng theo vai trò của từng Design Pattern (`composite`, `decorator`, `factory`, `model`), tuân thủ chặt chẽ các nguyên lý SOLID.
2.  **Khả Năng Mở Rộng Cao (Extensibility):** Dễ dàng thêm danh mục khóa học mới hoặc các loại câu hỏi mới mà không làm ảnh hưởng đến mã nguồn hiện tại (Open/Closed Principle).
3.  **Trải Nghiệm Tương Tác Liền Mạch:** Cơ chế Protection Proxy và Singleton giúp quản lý logic mở khóa bài học dựa trên XP rất trực quan và mượt mà.

### 🔴 Nhược Điểm (Weaknesses & Limitations)
1.  **Lưu Trữ Dữ Liệu Tạm Thời (In-Memory Data):** Dữ liệu câu hỏi và người dùng hiện tại chỉ lưu trữ trên RAM trong quá trình ứng dụng chạy, chưa kết nối với CSDL thực tế (MySQL/SQLite).
2.  **Giao Diện Cơ Bản:** Giao diện JavaFX sử dụng các thành phần mặc định, cần tích hợp thêm file CSS nâng cao để tối ưu UX/UI.

---

## 🏛️ System Architecture & Package Structure

Ứng dụng tuân thủ mô hình kiến trúc **MVC (Model-View-Controller)** kết hợp phân tầng logic theo từng nhóm Design Pattern cụ thể. Cấu trúc Package thực tế 
của hệ thống:

### 1. Root Package: `com.ltd.englishlearningapp` (UI Controllers & Application Entry)
*   `App.java`: Điểm khởi chạy ứng dụng (Entry Point), khởi tạo JavaFX `Stage` và nạp Scene đầu tiên (`primary.fxml` hoặc `LoginController`).
*   `LoginController.java`: Điều khiển màn hình Đăng nhập; tiếp nhận tên học viên, khởi tạo phiên làm việc thông qua `UserSession` và chuyển cảnh tới Dashboard.
*   `DashboardController.java`: Màn hình chính của ứng dụng; xây dựng cây khóa học (`TreeView`) bằng mẫu Composite, hiển thị điểm tích lũy XP và điều phối truy cập bài học qua `LessonProxy`.
*   `PracticeController.java`: Điều khiển màn hình làm bài tập; hiển thị câu hỏi, xử lý thao tác người dùng (nhập đáp án, bấm "Xem gợi ý", "Nộp Bài").
*   `LearningFacade.java`: Lớp Facade ẩn đi sự phức tạp của luồng chấm điểm, tính toán cộng/trừ XP và hiển thị các hộp thoại thông báo Alert.
*   `PrimaryController.java` & `SecondaryController.java`: Các controller bổ trợ chuyển đổi màn hình hoặc giao diện nền tảng của JavaFX.

### 2. Package: `com.ltd.englishlearningapp.composite` (Cấu Trúc Cây Bài Học & Phân Quyền)
*   `CourseComponent.java`: Abstract Class định nghĩa giao diện chung cho các phần tử trong khóa học (tên bài/chủ đề, điểm XP yêu cầu, các thao tác thêm/xóa component).
*   `Canh.java` *(Composite Node)*: Đại diện cho thư mục/chủ đề lớn (VD: *Chủ đề 1: Giao tiếp cơ bản*), chứa danh sách các `CourseComponent` con.
*   `Lesson.java` *(Leaf Node)*: Đại diện cho một bài học cụ thể chứa nội dung câu hỏi thực tế.
*   `LessonProxy.java` *(Protection Proxy)*: Đóng vai trò kiểm soát truy cập; chặn người dùng mở bài học VIP nếu điểm XP trong `UserSession` không đủ điều kiện.

### 3. Package: `com.ltd.englishlearningapp.factory` (Khởi Tạo & Tùy Biến Câu Hỏi)
*   `Questions.java`: Interface quy định các phương thức cơ bản của một câu hỏi (`getQuestion()`, `checkAnswer()`, `getPoint()`).
*   `VocabularyQuestions.java` & `GrammarQuestions.java`: Các lớp câu hỏi cụ thể cho chuyên mục Từ vựng và Ngữ pháp.
*   `QuestionFactory.java` *(Factory Method)*: Lớp khởi tạo đối tượng câu hỏi tương ứng dựa trên tham số truyền vào mà không để Controller gọi trực tiếp `new`.
*   `QuestionBuilder.java` & `correctQuestionBuilder.java` *(Builder Pattern)*: Interface và Class triển khai hỗ trợ dựng các câu hỏi linh hoạt (`CustomQuestion`) bằng chuỗi phương thức chaining.
*   `CustomQuestion.java`: Lớp đối tượng câu hỏi tùy biến được tạo ra từ Builder.

### 4. Package: `com.ltd.englishlearningapp.decorator` (Mở Rộng Tính Năng Câu Hỏi)
*   `QuestionDecorator.java`: Lớp bọc (Wrapper) cho phép bổ sung tính năng gợi ý (`Hint`) hoặc tăng điểm thưởng cho câu hỏi một cách động ngay tại Runtime.

### 5. Package: `com.ltd.englishlearningapp.model` (Quản Lý Trạng Thái Session)
*   `UserSession.java` *(Singleton Pattern)*: Quản lý thông tin người dùng duy nhất (Tên, Điểm XP) xuyên suốt toàn bộ vòng đời ứng dụng.

### 6. Resources Package: `src/main/resources/com.ltd.englishlearningapp`
*   `primary.fxml` / `secondary.fxml` / `Dashboard.fxml` / `Practice.fxml`: Các file định dạng FXML định nghĩa cấu trúc giao diện người dùng.
*   `styles.css`: Stylesheet chứa các quy tắc màu sắc, font chữ và căn chỉnh bố cục UI.

---

```text
com.ltd.englishlearningapp
 ├── 📄 App.java                    [Application Entry Point]
 ├── 📄 DashboardController.java    [Dashboard View Controller]
 ├── 📄 LearningFacade.java         [Facade Interface for Learning Workflow]
 ├── 📄 LoginController.java        [Authentication View Controller]
 ├── 📄 PracticeController.java     [Quiz Execution Controller]
 ├── 📄 PrimaryController.java      [Primary View Controller]
 ├── 📄 SecondaryController.java    [Secondary View Controller]
 │
 ├── 📂 composite                    [Composite & Proxy Pattern Implementation]
 │    ├── 📄 Canh.java              [Composite Node - Chapter/Category]
 │    ├── 📄 CourseComponent.java   [Component Abstract Class]
 │    ├── 📄 Lesson.java             [Leaf Node - Concrete Lesson]
 │    └── 📄 LessonProxy.java        [Protection Proxy for VIP Content]
 │
 ├── 📂 decorator                    [Decorator Pattern Implementation]
 │    └── 📄 QuestionDecorator.java  [Decorator for Adding Dynamic Hints]
 │
 ├── 📂 factory                      [Factory & Builder Pattern Implementation]
 │    ├── 📄 CustomQuestion.java     [Concrete Question Product]
 │    ├── 📄 GrammarQuestions.java   [Concrete Product - Grammar]
 │    ├── 📄 QuestionBuilder.java    [Builder Interface]
 │    ├── 📄 QuestionFactory.java    [Factory Method Creator]
 │    ├── 📄 Questions.java          [Base Product Interface]
 │    ├── 📄 VocabularyQuestions.java [Concrete Product - Vocabulary]
 │    └── 📄 correctQuestionBuilder.java [Concrete Builder Implementation]
 │
 └── 📂 model                        [Singleton Pattern Implementation]
      └── 📄 UserSession.java        [Singleton Session Management]

src/main/resources/com.ltd.englishlearningapp
 ├── 🎨 Dashboard.fxml              [UI Layout for Dashboard & TreeView]
 ├── 🎨 Practice.fxml               [UI Layout for Quiz Practice]
 ├── 🎨 primary.fxml                [Primary UI Scene]
 ├── 🎨 secondary.fxml              [Secondary UI Scene]
 └── 🎨 styles.css                 [Global CSS Stylesheet]
---


