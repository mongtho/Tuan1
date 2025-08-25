# Week 01 - Jakarta Servlet Lab (Tomcat 10)

## Yêu cầu môi trường
- JDK 17+
- Apache Tomcat 10.x
- Maven 3.9+
- IntelliJ IDEA hoặc Eclipse EE

## Cách chạy nhanh (IntelliJ)
1. File > New > Project from Existing Sources... > chọn thư mục `20000685_DangThiMongTho_Tuan01`.
2. IntelliJ tự nhận Maven, đợi tải dependencies.
3. Tạo cấu hình Tomcat:
   - Add New Configuration > Tomcat Server (Local) > chọn Tomcat home.
   - Deployment > + > Artifact > `20000685_DangThiMongTho_Tuan01:war exploded` > Application context: `/`.
4. Run. Truy cập:
   - `http://localhost:8080/` (index.html)
   - `http://localhost:8080/hello`
   - `http://localhost:8080/user-json`
   - `http://localhost:8080/params`

## Cách chạy nhanh (Eclipse)
1. File > Import > Existing Maven Projects > chọn thư mục dự án.
2. Window > Show View > Servers > Add new Tomcat 10 server.
3. Add dự án vào server > Start.
4. Truy cập các URL như trên.

## Ghi chú
- `ParamsServlet` đọc `init-param` bằng annotation và `context-param` từ `WEB-INF/web.xml`.
- `RegistrationFormServlet` minh họa GET/POST và không echo password.
- `UserJsonServlet` dùng Jackson để trả JSON.
