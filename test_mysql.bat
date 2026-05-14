@echo off
set MYSQL_PATH=C:\wamp64\bin\mysql\mysql9.1.0\bin\mysql.exe
%MYSQL_PATH% -u root -e "SELECT 1 as Test"
pause