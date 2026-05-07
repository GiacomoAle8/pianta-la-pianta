@echo off
set PATH=C:\Users\giaco\.jdks\openjdk-21.0.2\bin;%PATH%
java --module-path "C:\Users\giaco\.m2\repository\org\openjfx\javafx-controls\21-ea+24;C:\Users\giaco\.m2\repository\org\openjfx\javafx-fxml\21-ea+24;C:\Users\giaco\.m2\repository\org\openjfx\javafx-base\21-ea+24;C:\Users\giaco\.m2\repository\org\openjfx\javafx-graphics\21-ea+24" --add-modules javafx.controls,javafx.fxml -jar C:\Users\giaco\Desktop\SPACCA\out\artifacts\PiantaLaPianta3_jar\PiantaLaPianta3.jar
pause