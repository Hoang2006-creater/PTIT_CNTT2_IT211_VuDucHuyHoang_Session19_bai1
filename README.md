Trong đoạn code TokenService, biến:

java
private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30); // 30 giây
đang thiết lập thời gian sống của Access Token chỉ 30 giây. Điều này có nghĩa là sau khi người dùng đăng nhập, token sẽ hết hạn sau đúng 30 giây. Khi token hết hạn, mọi request tiếp theo đến API sẽ bị từ chối, buộc người dùng phải đăng nhập lại.

Theo yêu cầu nghiệp vụ (Lesson 01), Access Token phải có thời hạn 15 phút để vừa đảm bảo bảo mật vừa giữ trải nghiệm liền mạch. Việc cấu hình sai (30 giây thay vì 15 phút) chính là nguyên nhân gốc rễ khiến người dùng liên tục bị đăng xuất.