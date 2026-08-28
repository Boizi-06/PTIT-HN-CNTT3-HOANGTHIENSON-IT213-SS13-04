Write-Host "=========================================================================" -ForegroundColor Cyan
Write-Host "DANG DAY CODE BAI 4 SESSION 13 LEN GITHUB" -ForegroundColor Yellow
Write-Host "=========================================================================" -ForegroundColor Cyan

Set-Location "c:\Users\Admin\Desktop\code\IT213\Session 13\Bai 4"
git init
git branch -M main
git add .
git commit -m "feat: Lap Trinh REST Controller Dieu Phoi Agent Phan Tich Va Doi Soat Buu Cuc (Session 13 - Bai 4)"
git remote remove origin 2>$null
git remote add origin https://github.com/Boizi-06/PTIT-HN-CNTT3-HOANGTHIENSON-IT213-SS13-04.git
git push -u origin main --force

Write-Host "`nDA HOAN TAT PUSH REPO BAI 4 SESSION 13!" -ForegroundColor Green
