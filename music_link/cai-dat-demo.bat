@echo off
setlocal
cd /d "%~dp0"
echo ==================================================
echo   MusicWeb - cai du lieu demo (10 bai hat co nhac)
echo ==================================================
echo.

set "DEST=%USERPROFILE%\music-uploads"
echo [1/2] Chep file nhac va anh vao: %DEST%
if not exist "%DEST%" mkdir "%DEST%"
copy /Y "nhac\*.mp3" "%DEST%\" >nul
copy /Y "anh\*.jpg" "%DEST%\" >nul
if errorlevel 1 (
    echo       LOI: khong chep duoc file.
) else (
    echo       Da chep xong.
)
echo.

echo [2/2] Nap demo-data.sql vao CSDL music_web
set "MYSQL=C:\xampp\mysql\bin\mysql.exe"
if not exist "%MYSQL%" goto nomysql
"%MYSQL%" -u root --default-character-set=utf8mb4 music_web < demo-data.sql
if errorlevel 1 goto sqlfail
echo       Da nap du lieu demo.
goto done

:nomysql
echo       Khong tim thay %MYSQL%
echo       Hay mo phpMyAdmin, chon CSDL music_web, tab Import, chon file demo-data.sql
goto done

:sqlfail
echo       LOI khi nap SQL. Kiem tra: MySQL da bat chua, da chay database.sql chua,
echo       tai khoan root co mat khau khong.
echo       Cach khac: phpMyAdmin - chon CSDL music_web - tab Import - chon demo-data.sql

:done
echo.
echo Xong. Mo http://localhost:8080/MusicWeb de xem.
pause
