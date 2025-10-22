# Quick Start Guide

## Get Started in 3 Steps

### Step 1: Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will start at `http://localhost:8080`

### Step 2: Test XSLT Transformation

**Using cURL:**
```bash
curl -X POST http://localhost:8080/api/transform/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-html.xslt"
```

**Using PowerShell:**
```powershell
$uri = "http://localhost:8080/api/transform/files"
$xmlPath = "src/main/resources/samples/invoice.xml"
$xsltPath = "src/main/resources/samples/invoice-to-html.xslt"

$form = @{
    xmlFile = Get-Item -Path $xmlPath
    xsltFile = Get-Item -Path $xsltPath
}

Invoke-RestMethod -Uri $uri -Method Post -Form $form
```

### Step 3: Generate PDF

**Using cURL:**
```bash
curl -X POST http://localhost:8080/api/pdf/generate/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-fo.xslt" \
  -o invoice.pdf
```

**Using PowerShell:**
```powershell
$uri = "http://localhost:8080/api/pdf/generate/files"
$xmlPath = "src/main/resources/samples/invoice.xml"
$xsltPath = "src/main/resources/samples/invoice-to-fo.xslt"

$form = @{
    xmlFile = Get-Item -Path $xmlPath
    xsltFile = Get-Item -Path $xsltPath
}

Invoke-RestMethod -Uri $uri -Method Post -Form $form -OutFile "invoice.pdf"
```

## API Endpoints Summary

### XSLT Transformation
- `POST /api/transform` - Transform with JSON body
- `POST /api/transform/files` - Transform with file upload
- `POST /api/transform/validate` - Validate XML and XSLT
- `GET /api/transform/health` - Health check

### PDF Generation
- `POST /api/pdf/generate` - Generate PDF with JSON body
- `POST /api/pdf/generate/files` - Generate PDF with file upload
- `POST /api/pdf/preview` - Preview PDF inline
- `GET /api/pdf/health` - Health check

## Sample Files Location

```
src/main/resources/samples/
├── invoice.xml              # Sample invoice data
├── invoice-to-html.xslt    # Transform to HTML
└── invoice-to-fo.xslt      # Transform to PDF (XSL-FO)
```

## Testing with Postman

1. Import `postman-collection.json` into Postman
2. Update file paths in the collection if needed
3. Run the requests

## Common Use Cases

### 1. Transform XML to HTML
Use `invoice-to-html.xslt` to convert XML to a styled HTML page.

### 2. Generate PDF Invoice
Use `invoice-to-fo.xslt` to create a professional PDF invoice.

### 3. Custom Transformation
Create your own XSLT file following XSLT 1.0 standards.

## Next Steps

1. **Customize XML**: Edit `invoice.xml` with your data
2. **Modify XSLT**: Update XSLT files for your layout
3. **Test API**: Use Postman or cURL to test
4. **Integrate**: Call the API from your application

## Troubleshooting

### Application won't start
- Check Java version: `java -version` (needs Java 17+)
- Check port 8080 is available
- Review logs in console

### Transformation fails
- Verify XML is well-formed
- Check XSLT is valid XSLT 1.0
- Review error message in response

### PDF generation fails
- Ensure XSLT produces XSL-FO output
- Check `fo:` namespace is declared
- Verify page layout is defined

## Documentation

See `README.md` for complete documentation.
