# Arcane Mod

Мод крч для ТЗ for Forge 1.20,1. Добавляет 10 цветных блоков, верстачок 5 на 5 сеткой и два предмета с крафтами и приколами...

## Что есть

- 10 цветных блоков:белый блок, оранжевый блок, пурпурный блок, светло-голубой блок, жёлтый блок, лаймовый блок, розовый блок, серый блок, светло-серый блок, голубой блок
- Аркановый верстак - c сеткой 5 на 5
- Меч Роскомнадзора — бесконечный урон
- Злобный заяц — съедобный
  Вкладка `Arcane Mod` в креативе

## Скрины
<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 19-05-55" src="https://github.com/user-attachments/assets/eeb58957-09db-45c2-9c58-41ffe404e921" />

тута крч в Mods

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-37-36" src="https://github.com/user-attachments/assets/6e57de5c-da3e-40e9-b88d-10415ee70a16" />
крафт зайца
<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-37-46" src="https://github.com/user-attachments/assets/02ac3804-9dad-4952-a86c-9185edbebfff" />
что получилось

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-35-43" src="https://github.com/user-attachments/assets/790f1282-2dd1-48e0-b2eb-23e725e7ab6c" />
Вкладка в креативе
<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-36-26" src="https://github.com/user-attachments/assets/d1e1fd89-9df5-4efd-8d43-962fd3e32e3e" />
Новые блоки

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-36-33" src="https://github.com/user-attachments/assets/0071b8a9-c457-4f06-8f81-f0fa95dedb48" />
Это не бетон!

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-36-40" src="https://github.com/user-attachments/assets/4059773a-7ba3-471c-9f2f-029dc7404edd" />
Поедание зайца

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-36-47" src="https://github.com/user-attachments/assets/3483a32c-6876-4bb0-beeb-06ff9843514d" />
Меч жоский

<img width="1366" height="768" alt="Снимок экрана от 2026-12-24 21-36-57" src="https://github.com/user-attachments/assets/72c9109a-ac76-42a7-b1c9-e25a85117038" />
Верстак Арканы

## Как всё устроено

Верстак открывается в `ArcaneWorkbenchBlock.use()` через `NetworkHooks.openScreen`, а `ClientSetup` привязывает `MenuType` к `ArcaneWorkbenchScreen` через `MenuScreens.register`. Без этой привязки рука просто махала бы и GUI не открывался.

Экран рисуется кодом через `graphics.fill` без текстур: фон, рамка, сетка 5×5, слот результата, стрелка(кирпич) и инвентарь ниже. Раньше инвентарь наезжал на сетку — мой дорогой чат джпт помогал

### Схема открытия


ПКМ по блоку
     │
     ▼
ArcaneWorkbenchBlock.use()
     │  NetworkHooks.openScreen
     ▼
ArcaneWorkbenchMenu
     │  MenuType на клиенте
     ▼
MenuScreens.register -> ArcaneWorkbenchScreen



с шедевро ASCII помогал интернет.
