Write-Host "===== 秒杀系统启动脚本 =====" -ForegroundColor Cyan

Write-Host ""
Write-Host "环境检测:" -ForegroundColor Yellow
$javaOk = $false
try { java -version 2>&1 | Out-Null; $javaOk = $true } catch {}
$mvnOk = $false
try { mvn --version 2>&1 | Out-Null; $mvnOk = $true } catch {}
$nodeOk = $false
try { node -v 2>&1 | Out-Null; $nodeOk = $true } catch {}

if ($javaOk) { Write-Host "  [✓] Java 已安装" -ForegroundColor Green } else { Write-Host "  [✗] Java 未安装" -ForegroundColor Red }
if ($mvnOk) { Write-Host "  [✓] Maven 已安装" -ForegroundColor Green } else { Write-Host "  [✗] Maven 未安装" -ForegroundColor Red }
if ($nodeOk) { Write-Host "  [✓] Node.js 已安装" -ForegroundColor Green } else { Write-Host "  [✗] Node.js 未安装" -ForegroundColor Red }

if (-not ($javaOk -and $mvnOk -and $nodeOk)) {
    Write-Host "请先安装缺失的环境！" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "清理旧数据库文件..." -ForegroundColor Yellow
if (Test-Path "data") { Remove-Item -LiteralPath "data" -Recurse -Force; Write-Host "  [✓] 已删除 data/ 目录" -ForegroundColor Green }

Write-Host ""
Write-Host "1. 编译后端项目" -ForegroundColor Yellow
mvn clean package -DskipTests "-Dmaven.clean.failOnError=false"
if (-not $?) { Write-Host "编译失败！" -ForegroundColor Red; exit 1 }

Write-Host ""
Write-Host "2. 检查 RabbitMQ（秒杀功能必须）" -ForegroundColor Yellow
$rmqOk = $false
try {
    $sock = New-Object System.Net.Sockets.TcpClient
    $sock.Connect("localhost", 5672)
    $sock.Close()
    $rmqOk = $true
} catch {}
if ($rmqOk) { Write-Host "  [✓] RabbitMQ 已运行" -ForegroundColor Green }
else {
    Write-Host "  [✗] RabbitMQ 未运行! 请先启动 RabbitMQ 再执行本脚本。" -ForegroundColor Red
    Write-Host "      安装: choco install rabbitmq (管理员 PowerShell)" -ForegroundColor Gray
    exit 1
}

Write-Host ""
Write-Host "3. 按顺序启动微服务" -ForegroundColor Yellow

if (-not (Test-Path "logs")) { New-Item -ItemType Directory -Path "logs" -Force | Out-Null }

$services = @(
    @{Name="Auth服务"; Jar="flashsale-auth\target\flashsale-auth-1.0.0-exec.jar"; Port=8001},
    @{Name="用户服务"; Jar="flashsale-user\target\flashsale-user-1.0.0-exec.jar"; Port=8002},
    @{Name="商品服务"; Jar="flashsale-product\target\flashsale-product-1.0.0-exec.jar"; Port=8003},
    @{Name="订单服务"; Jar="flashsale-order\target\flashsale-order-1.0.0-exec.jar"; Port=8004},
    @{Name="秒杀服务"; Jar="flashsale-seckill\target\flashsale-seckill-1.0.0-exec.jar"; Port=8005},
    @{Name="网关服务"; Jar="flashsale-gateway\target\flashsale-gateway-1.0.0-exec.jar"; Port=8000}
)

foreach ($svc in $services) {
    Write-Host "  启动 $($svc.Name) (端口 $($svc.Port))..." -ForegroundColor Green
    $logFile = "logs\$($svc.Name).log"
    $proc = Start-Process -FilePath "java" -ArgumentList "-jar $($svc.Jar)" -PassThru -NoNewWindow -RedirectStandardOutput $logFile
    Write-Host "    PID: $($proc.Id)  日志: $logFile" -ForegroundColor Gray
    Start-Sleep -Seconds 2
}

Write-Host ""
Write-Host "  等待所有服务启动 (15 秒)..." -ForegroundColor Yellow
Start-Sleep -Seconds 15

Write-Host ""
Write-Host "  验证端口:" -ForegroundColor Yellow
$portNames = @{8000="网关"; 8001="Auth"; 8002="用户"; 8003="商品"; 8004="订单"; 8005="秒杀"}
$allOk = $true
foreach ($entry in $portNames.GetEnumerator() | Sort-Object Name) {
    $port = $entry.Name
    $name = $entry.Value
    $conn = $null
    try {
        $conn = New-Object System.Net.Sockets.TcpClient
        $conn.Connect("localhost", $port)
        Write-Host "    [✓] 端口 $port ($name) 已开放" -ForegroundColor Green
    } catch {
        Write-Host "    [✗] 端口 $port ($name) 未开放" -ForegroundColor Red
        $allOk = $false
    } finally { if ($conn) { $conn.Close() } }
}
if (-not $allOk) {
    Write-Host "部分服务启动失败，请检查 logs/ 目录下的日志文件" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "4. 安装并启动前端 (新开窗口)" -ForegroundColor Yellow
Set-Location -LiteralPath "frontend"
Start-Process -FilePath "cmd" -ArgumentList "/c npm install --registry=https://registry.npmmirror.com && npm run serve" -NoNewWindow
Set-Location -LiteralPath ".."

Write-Host ""
Write-Host "===== 启动完成 =====" -ForegroundColor Cyan
Write-Host ""
Write-Host "访问地址:" -ForegroundColor White
Write-Host "  前端页面:       http://localhost:8080" -ForegroundColor Yellow
Write-Host "  网关入口:       http://localhost:8000" -ForegroundColor Yellow
Write-Host "  H2数据库控制台: http://localhost:8001/h2-console (JDBC URL: jdbc:h2:file:./data/flashsale)" -ForegroundColor Yellow
Write-Host "  RabbitMQ管理台: http://localhost:15672 (guest/guest)" -ForegroundColor Yellow
Write-Host "  测试账号:       admin / 123456" -ForegroundColor Yellow
