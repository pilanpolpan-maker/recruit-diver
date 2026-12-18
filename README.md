# Recruits No Float (NeoForge 1.21.1) - v5

ต่อยอดจาก v4 (แนวทางเดินใต้น้ำแบบเบา):
- ปิด `RecruitFloatGoal` เฉพาะ Recruit ที่สวม `create:copper_diving_boots` หรือ `create:netherite_diving_boots`
- ปรับ `PathType.WATER` และ `PathType.WATER_BORDER` malus เป็น `0.0F` ใน `tick`
- ดัก `RecruitsPathNodeEvaluator.getPathTypeOfMob` (แบบ `require = 0`) เพื่อคืนค่า `WALKABLE` สำหรับน้ำ
- **[ใหม่ใน v5]** ปิดการถูกน้ำ/ของเหลวดัน (`isPushedByFluid` คืนค่า `false`) เฉพาะ Recruit ที่สวมรองเท้าดำน้ำ เพื่อลดแรงเฉื่อย/กระแสน้ำที่ทำให้เดินเลยโหนดและวนเป็นวงกลม
