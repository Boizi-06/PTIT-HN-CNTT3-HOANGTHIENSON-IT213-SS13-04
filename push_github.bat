@echo off
chcp 65001 > nul
echo =========================================================================
echo DANG DAY CODE BAI 4 SESSION 13 LEN GITHUB
echo =========================================================================

cd /d "c:\Users\Admin\Desktop\code\IT213\Session 13\Bai 4"
git init
git branch -M main
git add .
git commit -m "feat: Lap Trinh REST Controller Dieu Phoi Agent Phan Tich Va Doi Soat Buu Cuc (Session 13 - Bai 4)"
git remote remove origin 2>nul
git remote add origin https://github.com/Boizi-06/PTIT-HN-CNTT3-HOANGTHIENSON-IT213-SS13-04.git
git push -u origin main --force

echo.
echo DA HOAN TAT PUSH REPO BAI 4 SESSION 13!
pause
