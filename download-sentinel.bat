@echo off
echo 正在下载Sentinel Dashboard...
curl -L -o sentinel-dashboard-1.8.6.jar https://mirrors.huaweicloud.com/sentinel-dashboard-1.8.6.jar
if %errorlevel% equ 0 (
    echo 下载完成！
    echo 启动命令：java -Dserver.port=8080 -Dcsp.sentinel.dashboard.server=localhost:8080 -jar sentinel-dashboard-1.8.6.jar
) else (
    echo 下载失败，请检查网络连接
)
pause