@echo off
REM === Définition des chemins ===
set baseDir=D:\NainaFrameWork\MonFrameWorks
set temp=%baseDir%\temp
set jar=%baseDir%\lib\*
set src=%baseDir%\src
set libTest=D:\NainaFrameWork\Test\lib

REM === Nettoyage ===
if exist "%temp%" rmdir /s /q "%temp%"
mkdir "%temp%"

REM === Copie tous les fichiers Java dans temp ===
for /R "%src%" %%f in (*.java) do (
    copy "%%f" "%temp%\%%~nxf"
)

REM === Compilation avec un fichier list.txt pour éviter le problème *.java ===
cd "%temp%"
dir /b *.java > list.txt

echo Compilation en cours...
javac -cp "%jar%" -d "%temp%" @list.txt
if errorlevel 1 (
    echo [ERREUR] La compilation a échoué.
    pause
    exit /b 1
)

REM === Nettoyage des fichiers source dans temp ===
for /R "." %%f in (*.java) do del "%%f"

cd ..

REM === Création du JAR ===
jar cvf "sprint0.jar" -C temp/ .

REM === Déplacement vers le projet Test ===
move /y "sprint0.jar" "%libTest%"

echo Build terminé !
pause
