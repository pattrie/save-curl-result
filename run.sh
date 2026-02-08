#!/bin/bash

JAR_FILE="target/save-curl-result-1.0-SNAPSHOT.jar"
PARAMS_FILE="src/main/resources/params.txt"
CURLS_FILE="src/main/resources/curls.ps1"

function show_menu() {
    echo ""
    echo "==== Save JSON from Curl Tool ===="
    echo "1) Edit parameters (params.txt)"
    echo "2) Edit curls (curls.ps1)"
    echo "3) Run application"
    echo "4) Exit"
    echo ""
    read -p "Choose an option: " option

    case $option in
        1)
            edit_params
            ;;
        2)
            edit_curls
            ;;
        3)
            run_app
            ;;
        4)
            exit 0
            ;;
        *)
            echo "Invalid option"
            ;;
    esac
}

function edit_params() {
    echo "Opening params file..."
    ${EDITOR:-nano} "$PARAMS_FILE"
}

function edit_curls() {
    echo "Opening curls file..."
    ${EDITOR:-nano} "$CURLS_FILE"
}

function run_app() {
    if [ ! -f "$JAR_FILE" ]; then
        echo "JAR not found. Build the project first with:"
        echo "mvn clean package"
        return
    fi

    echo "Running application..."
    java -jar "$JAR_FILE"
}

while true; do
    show_menu
done