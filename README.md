# Java Chatbot API

Spring Boot ve Spring AI OpenAI ile geliştirilmiş, sadece Java ve Java ekosistemiyle ilgili sorulara Türkçe cevap veren REST API projesi.

## Teknolojiler

- Java 21
- Spring Boot
- Maven
- Spring AI OpenAI
- REST API

## Paket Yapısı

```text
com.esra.javachatbot
├── JavaChatbotApplication
├── controller
│   └── ChatController
├── model
│   ├── ChatRequest
│   └── ChatResponse
└── service
    └── ChatService
```

## IntelliJ IDEA'da Çalıştırma

1. IntelliJ IDEA'da `File > Open` ile proje klasörünü açın.
2. Maven bağımlılıklarının yüklenmesini bekleyin.
3. Project SDK olarak Java 21 seçin.
4. `OPENAI_API_KEY` environment variable değerini tanımlayın.

IntelliJ run configuration için:

1. `JavaChatbotApplication` dosyasını açın.
2. `main` metodunun yanındaki çalıştırma ikonuna tıklayın.
3. Run configuration içinde `Environment variables` alanına şunu ekleyin:

```text
OPENAI_API_KEY=sk-...
```

## Terminalden Çalıştırma

Windows PowerShell:

```powershell
$env:OPENAI_API_KEY="sk-..."
mvn spring-boot:run
```

macOS/Linux:

```bash
export OPENAI_API_KEY="sk-..."
mvn spring-boot:run
```

Uygulama varsayılan olarak `http://localhost:8080` adresinde çalışır.

## Chat Endpoint

`POST /api/chat`

Request body:

```json
{
  "question": "Java'da record nedir?"
}
```

Örnek istek:

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d "{\"question\":\"Java'da record nedir?\"}"
```

Örnek cevap:

```json
{
  "answer": "Java'da record, değişmez veri taşıyıcı sınıfları daha kısa yazmak için kullanılan bir yapıdır..."
}
```

Java dışı sorularda cevap:

```json
{
  "answer": "Ben sadece Java ve Java ekosistemiyle ilgili sorulara cevap verebilirim."
}
```

## Desteklenen Konular

- Java
- Spring Boot
- JVM
- Maven
- Gradle
- OOP
- Collections
- Stream API
- JPA
- Hibernate
- Spring Security
- Spring AI
