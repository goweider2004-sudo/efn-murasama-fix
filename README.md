# EFN Murasama Config Fix

Точечный фикс краша NightFall 3.4.0 на выделенном сервере (NeoForge 1.21.1):

```
IllegalStateException: Cannot get config value before config is loaded.
  at EFNMurasamaAnimations.lambda$static$4(EFNMurasamaAnimations.java:229)
```

## Что делает

Миксин перехватывает все обращения к `ModConfigSpec.ConfigValue.get()` внутри
статических лямбд класса `com.hm.efn.gameasset.animations.EFNMurasamaAnimations`.
Если конфиг ещё не загружен (типичная ситуация на выделенном сервере для
клиентских спек), вместо исключения возвращается значение по умолчанию.

Мод только для сервера. На клиенте ставится, но ничего не делает.

## Сборка

1. Установи JDK 21 (https://adoptium.net).
2. В корне проекта выполни:

   Windows: `gradlew.bat build`  или  `gradle build`
   Linux:   `./gradlew build`

3. Готовый jar появится в `build/libs/efn-murasama-config-fix-1.0.0.jar`.

Альтернативный быстрый путь: клонировать репозиторий Fix-Nightfall
(у него уже настроена сборка), добавить файл
`EFNMurasamaAnimationsMixin.java` в его пакет mixin-ов и добавить строку
`"EFNMurasamaAnimationsMixin"` в массив `mixins` его `mixins.json`,
после чего запустить `build.bat`.

Если в build.gradle плагин версии 2.0.78 не найдётся, возьми актуальную
версию ModDevGradle со страницы https://github.com/neoforged/ModDevGradle/releases
и подставь её.
