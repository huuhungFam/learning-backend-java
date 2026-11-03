# Script tạo dữ liệu luyện tập riêng và chạy xuyên suốt các API chính trên app local đang mở.
[CmdletBinding()] # Bật tham số PowerShell tiêu chuẩn như -Verbose.
param( # Giá trị có thể ghi đè khi chạy script.
    [string]$BaseUrl = 'http://localhost:8081', # Địa chỉ backend local.
    [string]$AdminEmail = 'admin@example.com', # Admin mẫu được SeedAdminRunner tạo.
    [string]$AdminPassword = 'Admin@12345' # Chỉ là password mẫu local.
) # Kết thúc danh sách tham số.
$ErrorActionPreference = 'Stop' # HTTP/error bất kỳ làm script dừng, không tiếp tục với dữ liệu thiếu.
function Invoke-LearningApi { # Helper dùng chung để gửi JSON đúng cấu trúc.
    param([string]$Method, [string]$Path, [object]$Body = $null, [string]$Token = '') # Token để trống cho endpoint public.
    $requestArgs = @{ Method = $Method; Uri = "$BaseUrl$Path"; Headers = @{} } # Gom tham số, không nối chuỗi JSON thủ công.
    if ($Token) { $requestArgs.Headers.Authorization = "Bearer $Token" } # Chỉ gửi Bearer khi có token.
    if ($null -ne $Body) { # Một số method như GET/DELETE không cần body.
        $requestArgs.ContentType = 'application/json' # Cho MVC biết dùng Jackson đọc body.
        $requestArgs.Body = $Body | ConvertTo-Json -Depth 10 -Compress # Depth đủ cho danh sách items lồng nhau.
    } # Kết thúc xử lý body.
    Invoke-RestMethod @requestArgs # PowerShell tự đọc JSON response thành object.
} # Kết thúc helper.
$stamp = [guid]::NewGuid().ToString('N').Substring(0, 12) # Nhãn riêng tránh trùng tên/email giữa các lần thực hành.
$admin = Invoke-LearningApi -Method Post -Path '/api/v1/auth/login' -Body @{ email = $AdminEmail; password = $AdminPassword } # Đăng nhập admin local.
$learnerEmail = "learner-$stamp@example.com" # Tài khoản mới cho lần thực hành này.
$null = Invoke-LearningApi -Method Post -Path '/api/v1/auth/register' -Body @{ email = $learnerEmail; password = 'Learner@12345'; fullName = 'Learning Customer' } # Tạo USER và Customer.
$user = Invoke-LearningApi -Method Post -Path '/api/v1/auth/login' -Body @{ email = $learnerEmail; password = 'Learner@12345' } # Lấy token của người mua.
$category = Invoke-LearningApi -Method Post -Path '/api/v1/categories' -Token $admin.accessToken -Body @{ name = "Practice-$stamp"; description = 'Du lieu hoc tap' } # Admin tạo danh mục.
$first = Invoke-LearningApi -Method Post -Path '/api/v1/products' -Token $admin.accessToken -Body @{ categoryId = $category.id; name = 'First'; price = 10.00; stockQuantity = 10 } # Sản phẩm đầu.
$second = Invoke-LearningApi -Method Post -Path '/api/v1/products' -Token $admin.accessToken -Body @{ categoryId = $category.id; name = 'Second'; price = 2.50; stockQuantity = 10 } # Sản phẩm thứ hai.
$items = @(@{ productId = $first.id; quantity = 2 }, @{ productId = $second.id; quantity = 3 }) # Hai dòng hàng trong cùng một đơn.
$order = Invoke-LearningApi -Method Post -Path '/api/v1/orders' -Token $user.accessToken -Body @{ shippingAddress = '123 Learning Street'; items = $items } # USER không cần gửi customerId.
if ([decimal]$order.totalAmount -ne [decimal]27.50) { throw 'Tong tien khong dung 27.50' } # Kiểm giá backend tính.
foreach ($state in @('PROCESSING', 'SHIPPED', 'DELIVERED')) { # Đi từng bước đúng state machine.
    $order = Invoke-LearningApi -Method Patch -Path "/api/v1/orders/$($order.id)/status?status=$state" -Token $admin.accessToken # Staff/admin xác nhận vận hành.
} # Đơn hiện đã DELIVERED.
$mine = Invoke-LearningApi -Method Get -Path '/api/v1/orders/me' -Token $user.accessToken # Người mua chỉ xem đơn của mình.
if ($mine.totalElements -ne 1) { throw 'Danh sach don cua user moi phai co dung 1 don' } # Không lẫn đơn của người khác.
$day = [DateTime]::UtcNow.ToString('yyyy-MM-dd') # Report dùng ngày UTC.
$report = Invoke-LearningApi -Method Get -Path "/api/v1/reports/sales?from=$day&to=$day" -Token $admin.accessToken # Có thể gồm dữ liệu thực hành cũ cùng ngày.
$rotated = Invoke-LearningApi -Method Post -Path '/api/v1/auth/refresh' -Body @{ refreshToken = $user.refreshToken } # Refresh thay cả cặp token.
$null = Invoke-LearningApi -Method Post -Path '/api/v1/auth/logout' -Token $rotated.accessToken # Thu hồi refresh sau khi thực hành xong.
[pscustomobject]@{ OrderId = $order.id; Status = $order.status; Total = $order.totalAmount; TodayDeliveredOrders = $report.orderCount } # Chỉ xuất kết quả nghiệp vụ, không in token/password.
