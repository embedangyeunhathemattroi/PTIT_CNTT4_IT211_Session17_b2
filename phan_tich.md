Trong JwtAuthenticationFilter, đoạn mã:

if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt, null))

đang truyền giá trị null vào phương thức validateToken().

Giả sử JwtTokenProvider được cài đặt theo chuẩn:

public boolean validateToken(String token, UserDetails userDetails) {
String username = getUsernameFromJWT(token);
return username.equals(userDetails.getUsername())
&& !isTokenExpired(token);
}

thì khi gọi:

tokenProvider.validateToken(jwt, null)

userDetails sẽ bằng null.

Lúc này:

userDetails.getUsername()

sẽ gây ra NullPointerException hoặc làm cho phương thức trả về false.

Kết quả:

JWT không được xác thực thành công.
UserDetails không được tải.
Authentication không được thiết lập vào SecurityContextHolder.
Spring Security xem request là chưa xác thực.
API trả về lỗi 401 Unauthorized hoặc 403 Forbidden.

Ngoài ra, đoạn code hiện tại chỉ tải:

UserDetails userDetails =
userDetailsService.loadUserByUsername(username);

nhưng không tạo:

UsernamePasswordAuthenticationToken

và cũng không đưa vào:

SecurityContextHolder

nên người dùng vẫn không được xác thực.