# XML to PDF Converter - REST API

A Spring Boot REST API for transforming XML documents using XSLT 1.0 and generating professional PDF invoices.

## Features

- **XML to XSLT Transformation**: Transform XML documents using XSLT 1.0 stylesheets
- **PDF Generation**: Generate PDF documents from XML using XSL-FO
- **Multiple Input Methods**: Support for JSON requests and file uploads
- **Professional Invoice Templates**: Pre-built templates for invoice generation
- **Error Handling**: Comprehensive error handling and validation
- **XSLT 1.0 Compliance**: Uses standard Java XSLT 1.0 transformer

## Technology Stack

- **Java 17**
- **Spring Boot 3.5.6**
- **Apache FOP 2.9** - PDF generation
- **XSLT 1.0** - XML transformation
- **Lombok** - Reduce boilerplate code
- **Maven** - Dependency management

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Installation

1. Clone the repository
2. Navigate to the project directory
3. Build the project:
   ```bash
   mvn clean install
   ```

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. XSLT Transformation API

#### Transform XML (JSON Request)
```http
POST /api/transform
Content-Type: application/json

{
  "xmlContent": "<invoice>...</invoice>",
  "xsltContent": "<xsl:stylesheet>...</xsl:stylesheet>"
}
```

**Response:**
```json
{
  "result": "<html>...</html>",
  "message": "Transformation successful",
  "success": true
}
```

#### Transform XML (File Upload)
```http
POST /api/transform/files
Content-Type: multipart/form-data

xmlFile: [XML file]
xsltFile: [XSLT file]
```

#### Validate XML and XSLT
```http
POST /api/transform/validate
Content-Type: application/json

{
  "xmlContent": "<invoice>...</invoice>",
  "xsltContent": "<xsl:stylesheet>...</xsl:stylesheet>"
}
```

#### Health Check
```http
GET /api/transform/health
```

### 2. PDF Generation API

#### Generate PDF (JSON Request)
```http
POST /api/pdf/generate
Content-Type: application/json

{
  "xmlContent": "<invoice>...</invoice>",
  "xsltContent": "<xsl:stylesheet>...</xsl:stylesheet>"
}
```

**Response:** PDF file (application/pdf)

#### Generate PDF (File Upload)
```http
POST /api/pdf/generate/files
Content-Type: multipart/form-data

xmlFile: [XML file]
xsltFile: [XSLT file with XSL-FO output]
```

#### Generate PDF from XSL-FO
```http
POST /api/pdf/generate/fo
Content-Type: text/plain

[XSL-FO content]
```

#### Preview PDF (Inline)
```http
POST /api/pdf/preview
Content-Type: application/json

{
  "xmlContent": "<invoice>...</invoice>",
  "xsltContent": "<xsl:stylesheet>...</xsl:stylesheet>"
}
```

#### Health Check
```http
GET /api/pdf/health
```

## Sample Files

The project includes sample files in `src/main/resources/samples/`:

- **invoice.xml** - Sample invoice XML
- **invoice-to-html.xslt** - XSLT for HTML transformation
- **invoice-to-fo.xslt** - XSLT for PDF generation (XSL-FO)

## Testing with cURL

### Test XSLT Transformation
```bash
curl -X POST http://localhost:8080/api/transform/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-html.xslt"
```

### Test PDF Generation
```bash
curl -X POST http://localhost:8080/api/pdf/generate/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-fo.xslt" \
  -o invoice.pdf
```

## Testing with Postman

### XSLT Transformation (JSON)
1. Create a new POST request to `http://localhost:8080/api/transform`
2. Set Headers: `Content-Type: application/json`
3. Set Body (raw JSON):
```json
{
  "xmlContent": "<?xml version=\"1.0\"?><invoice><header><invoiceNumber>INV-001</invoiceNumber></header></invoice>",
  "xsltContent": "<?xml version=\"1.0\"?><xsl:stylesheet version=\"1.0\" xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\"><xsl:template match=\"/\"><html><body><h1>Invoice: <xsl:value-of select=\"invoice/header/invoiceNumber\"/></h1></body></html></xsl:template></xsl:stylesheet>"
}
```

### PDF Generation (File Upload)
1. Create a new POST request to `http://localhost:8080/api/pdf/generate/files`
2. Set Body type to `form-data`
3. Add keys:
   - `xmlFile` (type: File) - select `invoice.xml`
   - `xsltFile` (type: File) - select `invoice-to-fo.xslt`
4. Send request and save the response as PDF

## Project Structure

```
src/main/java/com/example/XML_TO_PDF/
├── controller/
│   ├── XsltTransformationController.java  # XSLT transformation endpoints
│   └── PdfGenerationController.java       # PDF generation endpoints
├── service/
│   ├── XsltTransformationService.java     # XSLT transformation logic
│   └── PdfGenerationService.java          # PDF generation logic
├── dto/
│   ├── TransformationRequest.java         # Request DTO
│   ├── TransformationResponse.java        # Response DTO
│   └── ErrorResponse.java                 # Error response DTO
├── exception/
│   └── GlobalExceptionHandler.java        # Global exception handling
└── XmlToPdfApplication.java               # Main application class

src/main/resources/
├── samples/
│   ├── invoice.xml                        # Sample invoice XML
│   ├── invoice-to-html.xslt              # HTML transformation template
│   └── invoice-to-fo.xslt                # PDF transformation template
└── application.properties                 # Application configuration
```

## XSLT 1.0 Features

This application uses XSLT 1.0 exclusively. Key features:

- Standard XPath 1.0 expressions
- Basic template matching
- For-each loops
- Value-of selections
- Attribute and element creation
- No XSLT 2.0/3.0 features (grouping, functions, etc.)

## XSL-FO for PDF Generation

The PDF generation uses XSL-FO (XSL Formatting Objects) with Apache FOP. Key elements:

- `fo:root` - Root element
- `fo:layout-master-set` - Page layout definitions
- `fo:page-sequence` - Page content
- `fo:flow` - Main content flow
- `fo:block` - Block-level elements
- `fo:table` - Tables
- Styling attributes (font-size, color, padding, etc.)

## Configuration

Edit `src/main/resources/application.properties`:

```properties
# Server port
server.port=8080

# File upload limits
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# Logging
logging.level.com.example.XML_TO_PDF=DEBUG
```

## Error Handling

The API returns structured error responses:

```json
{
  "timestamp": "2024-10-21T14:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "XSLT transformation failed: ...",
  "path": "/api/transform"
}
```

## Common Issues

### 1. XSLT Transformation Fails
- Ensure XML is well-formed
- Verify XSLT syntax is valid XSLT 1.0
- Check namespace declarations

### 2. PDF Generation Fails
- Ensure XSLT produces valid XSL-FO
- Check fo: namespace is declared
- Verify page layout is defined

### 3. File Upload Issues
- Check file size limits in application.properties
- Ensure correct Content-Type headers
- Verify file encoding (UTF-8)

## Next Steps

1. **Add Your XML**: Replace sample XML with your actual data
2. **Customize XSLT**: Modify XSLT templates to match your requirements
3. **Style PDF**: Adjust XSL-FO styling for your brand
4. **Test**: Use the provided endpoints to test transformations

## Support

For issues or questions:
1. Check the sample files for reference
2. Review XSLT 1.0 and XSL-FO documentation
3. Check application logs for detailed error messages

## License

This project is provided as-is for demonstration purposes.
