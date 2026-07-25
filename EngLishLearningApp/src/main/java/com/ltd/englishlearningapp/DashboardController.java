/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.ltd.englishlearningapp;

import com.ltd.englishlearningapp.composite.Canh;
import com.ltd.englishlearningapp.composite.Lesson;
import com.ltd.englishlearningapp.composite.LessonProxy;
import com.ltd.englishlearningapp.factory.correctQuestionBuilder;
import com.ltd.englishlearningapp.model.UserSession;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.stream.DoubleStream;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;

/**
 * FXML Controller class
 *
 * @author letha
 */
public class DashboardController implements Initializable {
    @FXML private Label lblWelcome;
    @FXML private TreeView<String> treeCourses;
    
    private final Random random = new Random();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        UserSession session = UserSession.getInstance();
        
        // Giả lập gán tên nếu chưa qua màn hình Login để test chạy thử
        if(session.getUsername() == null || session.getUsername().equals("Guest")) {
            session.setUsername("Hoc vien xuat sac");
            session.addPoint(150); // Tặng trước 150 điểm XP
        }
        
        // Hiển thị lên cái Label phía trên cùng bên trái
        lblWelcome.setText("Xin chào: " + session.getUsername() + " | Diem tich luy: " + session.getPoint() + " XP");


//        // =======================================================
//        // BƯỚC 2: DỰNG CÂY KHÓA HỌC BẰNG COMPOSITE PATTERN
//        // =======================================================
//        // Tạo chương học gốc lớn nhất
//        Canh rootCourse = new Canh("Khóa Học Tiếng Anh Toàn Diện");
//        
//        // Tạo nhánh "Chủ đề Giao tiếp" và thêm các bài học (Lớp lá)
//        Canh chuDeGiaoTiep = new Canh("Chủ đề 1: Giao tiếp tại Sân Bay");
//        chuDeGiaoTiep.add(new Lesson("Bài 1.1: Thủ tục Check-in vé máy bay"));
//        chuDeGiaoTiep.add(new Lesson("Bài 1.2: Hỏi đường tìm cổng ra máy bay"));
//        
//        // Tạo nhánh "Chủ đề Ngữ pháp" và thêm bài học
//        Canh chuDeNguPhap = new Canh("Chủ đề 2: Ngữ pháp nền tảng");
//        chuDeNguPhap.add(new Lesson("Bài 2.1: Cách dùng thì Hiện tại đơn"));
//        chuDeNguPhap.add(new Lesson("Bài 2.2: Phân biệt Hiện tại đơn và Hiện tại tiếp diễn"));
//
//        // Gom 2 chủ đề nhỏ vào trong khóa học gốc lớn
//        rootCourse.add(chuDeGiaoTiep);
//        rootCourse.add(chuDeNguPhap);
//        
//        // Gọi hàm chuyển đổi đệ quy từ Composite sang TreeItem của JavaFX
//        TreeItem<String> fxmlTreeRoot = rootCourse.convertToTreeItem();
//        
//        // Gắn cây dữ liệu này vào component treeCourses của bạn
//        treeCourses.setRoot(fxmlTreeRoot);
        

        // =======================================================
        // BƯỚC 2: DỰNG CÂY KHÓA HỌC BẰNG COMPOSITE KẾT HỢP PROXY
        // =======================================================
        // Tạo chương học gốc lớn nhất
        Canh rootCourse = new Canh("Khoa hoc tieng anh");
        
        // Chủ đề 1: Học viên bình thường (Yêu cầu 0 điểm)
        Canh chuDeGiaoTiep = new Canh("Chu de 1: Giao tiep co ban");
        chuDeGiaoTiep.add(new LessonProxy("Bai 1.1: Chao hoi co ban", 0));
        chuDeGiaoTiep.add(new LessonProxy("Bai 1.2: Gioi thieu ban than", 0));
        chuDeGiaoTiep.add(new LessonProxy("Bai 1.3: Mua sam don gian", 0));
        chuDeGiaoTiep.add(new LessonProxy("Bai 1.4: Hoi duong", 0));
        chuDeGiaoTiep.add(new LessonProxy("Bai 1.5: Dat mon an tai nha hang", 0));
        
        // Chủ đề 2: Bài học VIP (Yêu cầu học viên phải có đủ điểm mới mở khóa)
        Canh chuDeNguPhap = new Canh("Chu de 2: Ngu phap nang cao (VIP)");
        chuDeNguPhap.add(new LessonProxy("Bai 2.1: Cac thi phuc hop tron tieng Anh", 200));
        chuDeNguPhap.add(new LessonProxy("Bai 2.2: Tuyet chieu cau dieu kien hon hop", 500));

        // Gom các chủ đề nhỏ vào trong khóa học gốc lớn
        rootCourse.add(chuDeGiaoTiep);
        rootCourse.add(chuDeNguPhap);
        
        // Gọi hàm chuyển đổi đệ quy từ Composite sang TreeItem của JavaFX
        TreeItem<String> fxmlTreeRoot = rootCourse.convertToTreeItem();
        
        // Gắn cây dữ liệu này vào component treeCourses
        treeCourses.setRoot(fxmlTreeRoot);
        
        // =======================================================
        // BƯỚC 3: XỬ LÝ SỰ KIỆN CLICK CHỌN BÀI HỌC
        // =======================================================
        treeCourses.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                String selectedTitle = newValue.getValue();
                
                // Kiểm tra xem dòng được chọn có phải là Bài học không (chứa chữ Bài hoặc icon)
                if (selectedTitle.contains("Bai") || selectedTitle.contains("🔒")) {
                    
                    // Kiểm tra Proxy chặn bài 500 XP dựa trên điểm thực tế của Singleton
                    if (selectedTitle.contains("500 XP") && UserSession.getInstance().getPoint() < 500) {
                        System.out.println("KHONG THE VAO: Bai hoc nay dang duoc khoa boi Proxy!");
                    } else if (selectedTitle.contains("200 XP") && UserSession.getInstance().getPoint() < 200) {
                        System.out.println("KHONG THE VAO: Bai hoc nay dang duoc khoa boi Proxy!");
                    } else {
                        System.out.println("HOP LE: Dang dung Factory Method de sinh cau hoi cho: " + selectedTitle);
                        
                        // --- GỌI FACTORY METHOD ĐỂ SINH CÂU HỎI TỰ ĐỘNG ---
                        com.ltd.englishlearningapp.factory.Questions q = null;
                        if(selectedTitle.contains("1.1") || selectedTitle.contains("1.2")){
                            if(selectedTitle.contains("Ngu phap") || selectedTitle.contains("thi") || selectedTitle.contains("dieu kien")) {
                                q = com.ltd.englishlearningapp.factory.QuestionFactory.createQuestions("GRAMMAR");
                            } else {
                                q = com.ltd.englishlearningapp.factory.QuestionFactory.createQuestions("VOCABULARY");
                            }
                        }
                        else if(selectedTitle.contains("1.3")){
                            int index = random.nextInt(2);
                            if(index == 0){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("Tu nao co nghia la 'bao nhieu tien' ")
                                        .builCorrectAnswer("how much")
                                        .builHint("Dung de hoi gia ca khi mua sam")
                                        .getResult();
                            }
                            else if(index == 1){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("Tu nao co nghia la 'dat do' ")
                                        .builCorrectAnswer("expensive")
                                        .builHint("Tu trai nghia voi 'cheap' ")
                                        .getResult();
                            }
                        }
                        else if(selectedTitle.contains("1.4")){
                            int index = random.nextInt(2);
                            if(index == 0){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("Tu nao co nghia la 're trai' ")
                                        .builCorrectAnswer("turn left")
                                        .builHint("Trai nghia voi tu 'turn right'")
                                        .getResult();
                            }
                            else if(index == 1){
                                q = new correctQuestionBuilder()
                                            .builQuestionText("Tu nao co nghia la 'di thang' ")
                                            .builCorrectAnswer("go straight")
                                            .builHint("tu ma di ve phia truoc khong re'")
                                            .getResult();
                            }
                        }
                        
                        else if(selectedTitle.contains("1.5")){
                            int index = random.nextInt(2);
                            if(index == 0){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("Tu nao co nghia la 'thuc don' ")
                                        .builCorrectAnswer("menu")
                                        .builHint("Cuon so liet ke danh sach mon ma moi nguoi thuong hay doc de keu mon")
                                        .getResult();
                            }
                            else if(index == 1){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("Tu nao co nghia la 'hoa don thanh toan' ")
                                        .builCorrectAnswer("bill")
                                        .builHint("yeu cau thanh toan tien sau khi an")
                                        .getResult();
                            }
                        }
                        else if(selectedTitle.contains("2.1")){
                            int index = random.nextInt(4);
                            if(index == 0){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'I....(live) here since 2020' ")
                                        .builCorrectAnswer("have lived")
                                        .builHint("Dung thi hien tai hoan thanh")
                                        .getResult();
                            }
                            else if(index == 1){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'She....(just/go) out' ")
                                        .builCorrectAnswer("has just gone")
                                        .builHint("Dung thi hien tai hoan thanh")
                                        .getResult();
                            }
                            else if(index == 2){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'By the time he arrived, the train....... (leave)' ")
                                        .builCorrectAnswer("had left")
                                        .builHint("Hanh dong xay ra va hoan thanh truoc mot hanh dong trong qua khu")
                                        .getResult();
                            }
                            else if(index == 3){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'I....(study) EngLish for 5 years before I moved' ")
                                        .builCorrectAnswer("had been studying")
                                        .builHint("Dung thi qua khu hoan thanh tiep dien")
                                        .getResult();
                            }
                        }
                        
                       else if(selectedTitle.contains("2.2")){
                            int index = random.nextInt(4);
                            if(index == 0){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'If I were you, I....(buy) it' ")
                                        .builCorrectAnswer("would buy")
                                        .builHint("Dung cau truc cau dieu kien loai 2")
                                        .getResult();
                            }
                            else if(index == 1){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'If it had rained yesterday, we ....(stay) at home' ")
                                        .builCorrectAnswer("would have stayed")
                                        .builHint("Dung cau truc cau dieu kien loai 3")
                                        .getResult();
                            }
                            else if(index == 2){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'If I had studied harder, I ... (be) a doctor now' ")
                                        .builCorrectAnswer("would be")
                                        .builHint("Cau dieu kien giua menh de qua khu va ket qua hien tai")
                                        .getResult();
                            }
                            else if(index == 3){
                                q = new correctQuestionBuilder()
                                        .builQuestionText("[Bai Vip] Chia thi dung 'Provided that you ..... (study) you will pass' ")
                                        .builCorrectAnswer("study")
                                        .builHint("Cau dieu kien loai 1")
                                        .getResult();
                            }
                        }
                        
                        System.out.println("Noi dung cau hoi vua sinh ra: " + q.getQuestionText());
                        
                        if(q != null){
                            PracticeController.setQuestion(q);
                            try{
                                App.setRoot("Practice");
                            }
                            catch(java.io.IOException e){
                                System.out.println("Loi");
                                e.printStackTrace();
                        }
                        }
                    }
                }
            }
        });     
    }     
}
