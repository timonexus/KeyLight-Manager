param([int]$level = 2)   # 0 = off, 1 = dim, 2 = bright

# picks the newest version folder, so Vantage updates don't break the path
$dll = Get-ChildItem 'C:\ProgramData\Lenovo\Vantage\Addins\ThinkKeyboardAddin\*\Keyboard_Core.dll' |
       Sort-Object { [version]$_.Directory.Name } | Select-Object -Last 1

Add-Type -Path $dll.FullName

$control = New-Object Keyboard_Core.KeyboardControl
$control.SetKeyboardBackLightStatus($level, $null)