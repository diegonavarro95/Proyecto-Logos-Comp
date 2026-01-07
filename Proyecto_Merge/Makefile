# Makefile para Proyecto_Merge
# Compila fuentes en src/, output en bin/

JAVAC = javac
JAVA = java
SRC = src
BIN = bin

# Detectar OS para comando de borrado
ifeq ($(OS),Windows_NT)
    RM = rmdir /s /q
    MKDIR = mkdir
    CP = xcopy /E /I /Y
else
    RM = rm -rf
    MKDIR = mkdir -p
    CP = cp -r
endif

all: compile

compile:
	$(MKDIR) "$(BIN)"
	$(JAVAC) -d "$(BIN)" "$(SRC)"/*.java
# Copiar carpeta Media a bin para que los recursos carguen correctamente
ifeq ($(OS),Windows_NT)
	$(CP) "$(SRC)\Media" "$(BIN)\Media"
else
	$(CP) "$(SRC)/Media" "$(BIN)/Media"
endif
	@echo "-----------------------------------------------"
	@echo "Compilación exitosa."
	@echo "Ejecuta 'make run' para iniciar."
	@echo "-----------------------------------------------"

run:
	$(JAVA) -cp "$(BIN)" LogoIDE

clean:
ifeq ($(OS),Windows_NT)
	if exist "$(BIN)" $(RM) "$(BIN)"
else
	$(RM) "$(BIN)"
endif
