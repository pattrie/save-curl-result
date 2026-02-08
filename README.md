# Save File from Curl List 🚀

![Java](https://img.shields.io/badge/Java-21-blue)
![Maven](https://img.shields.io/badge/Maven-3.9.0-red)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📄 Description

> This project is only used to save the result of the curl query.


---

## ✨ Features

* **Sequential curl execution:** Processes requests in the exact order defined in the curl file.
* **Dynamic variables:** Supports placeholders like `{{variable}}` inside curl commands.
* **Chained requests:** Uses values from previous responses to build the next request.
* **Automatic JSON saving:** Each response is saved as a `.json` file.
* **Lightweight and simple:** Uses native Java `HttpClient`.

---

## 🛠️ Technologies Used

* Java 21
* Maven 3.9.0
* Spring Boot
* Java Native HttpClient

---

## 📁 Project Structure

```
domain/
  CurlEntry
  RequestEntry
  ExecutionContext

gateway/
  CurlExecutor
  CurlExecutorImpl

usecase/
  CurlProcessor

util/
  CurlFileReader
  CurlPreparer
  CurlVariableResolver
  ParamFileReader
  ResponseVariableExtractor
  JsonFileSaver
```

---

## ⚙️ Configuration

### File: curls.ps1 → For the curl request list

Located at:

```
src/main/resources/curls.ps1
```

Example:

```
#File name: pokemon1
curl -X GET https://pokeapi.co/api/v2/pokemon/{{pokemonName1}}

#File name: pokemon2
curl -X GET https://pokeapi.co/api/v2/pokemon/{{game_index}}
```

* `#File name:` defines the output file name.
* Each response is saved as `<fileName>.json`.

---

### File: params.txt → For the list of initial parameters

Located at:

```
src/main/resources/params.txt
```

Example:

```
pokemonName1=1;
```

Variables use the format:

```
{{variableName}}
```

---

### application.yml (optional future configuration)

Example:

```yaml
app:
  curl-file: src/main/resources/curls.ps1
  params-file: src/main/resources/params.txt
  output-dir: src/main/resources/saved-files
```

---

## 🚀 How to Run

### Prerequisites

```bash
java -version   # Java 21.0.9-zulu
mvn -version    # Maven 3.9.0
```

### Build the project

```bash
mvn clean install
```

### Run the application

```bash
mvn spring-boot:run
```

Or run the main class:

```
SaveJsonFileApplication.java
```

---

## 📦 Output

All JSON files are saved in:

```
src/main/resources/saved-files
```

Example result:

```
pokemon1.json
pokemon2.json
```

---

## 🔄 Execution Flow

```
params.txt
    ↓
Execution Context (initial variables)
    ↓
Read curls.ps1
    ↓
For each curl (in order):
    ↓
Resolve {{variables}}
    ↓
Execute HTTP request
    ↓
Save response as JSON
    ↓
Extract variables from response
    ↓
Update execution context
    ↓
Next curl
```

---

## 📊 Workflow Diagram

```
+------------------+
|   params.txt     |
+------------------+
          |
          v
+------------------+
| ExecutionContext |
+------------------+
          |
          v
+------------------+
|   curls.ps1      |
+------------------+
          |
          v
+---------------------------+
| Sequential Curl Execution |
+---------------------------+
          |
          v
+------------------+
| HTTP Request     |
+------------------+
          |
          v
+------------------+
| Save JSON File   |
+------------------+
          |
          v
+---------------------------+
| Extract Variables         |
+---------------------------+
          |
          v
+------------------+
| Update Context   |
+------------------+
          |
          v
        Next Curl
```

---

## 🖥️ Run with Bash Script (Optional)

You can run the project using the provided interactive bash script.

### Make the script executable
```bash
chmod +x run.sh 
```

And execute:
```bash
./run.sh
```

You will see an interactive menu:

```bash
1) Edit parameters (params.txt)
2) Edit curls (curls.ps1)
3) Run application
4) Exit
```

---

## 📜 License

This project is licensed under the MIT License. Feel free to use and modify it.
