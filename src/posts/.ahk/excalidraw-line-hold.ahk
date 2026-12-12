#Requires AutoHotkey v2.0
#SingleInstance Force

; Only active when Obsidian is the focused window
#HotIf WinActive("ahk_exe Obsidian.exe")

; Hold F13 (or change to your preferred trigger key, e.g., XButton1, RAlt, or CapsLock)
*F13:: {
    Send "{6}"          ; Switch to Excalidraw Line tool (or use "{l}")
    KeyWait "F13"       ; Wait until you release the button/key
    Send "{7}"          ; Switch immediately back to Freedraw Pen (or use "{p}")
}

#HotIf