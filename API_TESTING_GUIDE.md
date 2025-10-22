# API Testing Guide

## Prerequisites
- Application running on `http://localhost:8080`
- Sample files in `src/main/resources/samples/`

## Test 1: Health Check

### XSLT Service Health
```bash
curl http://localhost:8080/api/transform/health
```

Expected Response: `XSLT Transformation Service is running`

### PDF Service Health
```bash
curl http://localhost:8080/api/pdf/health
```

Expected Response: `PDF Generation Service is running`

## Test 2: XSLT Transformation (File Upload)

### Using cURL (Linux/Mac)
```bash
curl -X POST http://localhost:8080/api/transform/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-html.xslt" \
  -o output.json
```

### Using PowerShell (Windows)
```powershell
$uri = "http://localhost:8080/api/transform/files"
$xmlPath = "src\main\resources\samples\invoice.xml"
$xsltPath = "src\main\resources\samples\invoice-to-html.xslt"

$form = @{
    xmlFile = Get-Item -Path $xmlPath
    xsltFile = Get-Item -Path $xsltPath
}

$response = Invoke-RestMethod -Uri $uri -Method Post -Form $form
$response | ConvertTo-Json -Depth 10 | Out-File "output.json"
Write-Host "Transformation successful!"
$response.result | Out-File "output.html"
```

Expected: JSON response with transformed HTML in `result` field

## Test 3: XSLT Transformation (JSON Body)

### Using cURL
```bash
curl -X POST http://localhost:8080/api/transform \
  -H "Content-Type: application/json" \
  -d '{
    "xmlContent": "<?xml version=\"1.0\"?><invoice><header><invoiceNumber>TEST-001</invoiceNumber></header></invoice>",
    "xsltContent": "<?xml version=\"1.0\"?><xsl:stylesheet version=\"1.0\" xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\"><xsl:template match=\"/\"><html><body><h1>Invoice: <xsl:value-of select=\"invoice/header/invoiceNumber\"/></h1></body></html></xsl:template></xsl:stylesheet>"
  }'
```

### Using PowerShell
```powershell
$uri = "http://localhost:8080/api/transform"
$body = @{
    xmlContent = '<?xml version="1.0"?><invoice><header><invoiceNumber>TEST-001</invoiceNumber></header></invoice>'
    xsltContent = '<?xml version="1.0"?><xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"><xsl:template match="/"><html><body><h1>Invoice: <xsl:value-of select="invoice/header/invoiceNumber"/></h1></body></html></xsl:template></xsl:stylesheet>'
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
Write-Host "Success: $($response.success)"
Write-Host "Result: $($response.result)"
```

Expected: JSON with `success: true` and HTML result

## Test 4: Validate XML and XSLT

### Using PowerShell
```powershell
$uri = "http://localhost:8080/api/transform/validate"
$body = @{
    xmlContent = '<?xml version="1.0"?><invoice><header><invoiceNumber>TEST-001</invoiceNumber></header></invoice>'
    xsltContent = '<?xml version="1.0"?><xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"><xsl:template match="/"><html><body><h1>Test</h1></body></html></xsl:template></xsl:stylesheet>'
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
Write-Host "Valid: $($response.success)"
Write-Host "Message: $($response.message)"
```

Expected: `success: true` with validation message

## Test 5: Generate PDF (File Upload)

### Using cURL
```bash
curl -X POST http://localhost:8080/api/pdf/generate/files \
  -F "xmlFile=@src/main/resources/samples/invoice.xml" \
  -F "xsltFile=@src/main/resources/samples/invoice-to-fo.xslt" \
  -o invoice.pdf
```

### Using PowerShell
```powershell
$uri = "http://localhost:8080/api/pdf/generate/files"
$xmlPath = "src\main\resources\samples\invoice.xml"
$xsltPath = "src\main\resources\samples\invoice-to-fo.xslt"

$form = @{
    xmlFile = Get-Item -Path $xmlPath
    xsltFile = Get-Item -Path $xsltPath
}

Invoke-RestMethod -Uri $uri -Method Post -Form $form -OutFile "invoice.pdf"
Write-Host "PDF generated successfully: invoice.pdf"
```

Expected: PDF file saved as `invoice.pdf`

## Test 6: Preview PDF (Inline)

### Using PowerShell
```powershell
$uri = "http://localhost:8080/api/pdf/preview"

# Read sample files
$xmlContent = Get-Content "src\main\resources\samples\invoice.xml" -Raw
$xsltContent = Get-Content "src\main\resources\samples\invoice-to-fo.xslt" -Raw

$body = @{
    xmlContent = $xmlContent
    xsltContent = $xsltContent
} | ConvertTo-Json

Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json" -OutFile "preview.pdf"
Write-Host "PDF preview generated: preview.pdf"
```

Expected: PDF file for inline viewing

## Test 7: Error Handling

### Test Invalid XML
```powershell
$uri = "http://localhost:8080/api/transform"
$body = @{
    xmlContent = '<invalid>xml<without>closing</tags>'
    xsltContent = '<?xml version="1.0"?><xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"><xsl:template match="/"><html><body>Test</body></html></xsl:template></xsl:stylesheet>'
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
} catch {
    $errorResponse = $_.ErrorDetails.Message | ConvertFrom-Json
    Write-Host "Error Status: $($errorResponse.status)"
    Write-Host "Error Message: $($errorResponse.message)"
}
```

Expected: Error response with status 400

### Test Missing Fields
```powershell
$uri = "http://localhost:8080/api/transform"
$body = @{
    xmlContent = '<?xml version="1.0"?><test/>'
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
} catch {
    $errorResponse = $_.ErrorDetails.Message | ConvertFrom-Json
    Write-Host "Validation Error: $($errorResponse.message)"
}
```

Expected: Validation error for missing xsltContent

## Complete Test Script (PowerShell)

Save as `test-api.ps1`:

```powershell
# Test Script for XML to PDF API
Write-Host "=== XML to PDF API Test Suite ===" -ForegroundColor Cyan

# Test 1: Health Checks
Write-Host "`n[Test 1] Health Checks" -ForegroundColor Yellow
try {
    $health1 = Invoke-RestMethod -Uri "http://localhost:8080/api/transform/health"
    Write-Host "✓ XSLT Service: $health1" -ForegroundColor Green
    
    $health2 = Invoke-RestMethod -Uri "http://localhost:8080/api/pdf/health"
    Write-Host "✓ PDF Service: $health2" -ForegroundColor Green
} catch {
    Write-Host "✗ Health check failed. Is the application running?" -ForegroundColor Red
    exit
}

# Test 2: XSLT Transformation (Files)
Write-Host "`n[Test 2] XSLT Transformation (File Upload)" -ForegroundColor Yellow
try {
    $form = @{
        xmlFile = Get-Item -Path "src\main\resources\samples\invoice.xml"
        xsltFile = Get-Item -Path "src\main\resources\samples\invoice-to-html.xslt"
    }
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/transform/files" -Method Post -Form $form
    if ($response.success) {
        Write-Host "✓ Transformation successful" -ForegroundColor Green
        $response.result | Out-File "test-output.html"
        Write-Host "  Output saved to: test-output.html" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Transformation failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 3: PDF Generation
Write-Host "`n[Test 3] PDF Generation" -ForegroundColor Yellow
try {
    $form = @{
        xmlFile = Get-Item -Path "src\main\resources\samples\invoice.xml"
        xsltFile = Get-Item -Path "src\main\resources\samples\invoice-to-fo.xslt"
    }
    Invoke-RestMethod -Uri "http://localhost:8080/api/pdf/generate/files" -Method Post -Form $form -OutFile "test-invoice.pdf"
    Write-Host "✓ PDF generated successfully" -ForegroundColor Green
    Write-Host "  Output saved to: test-invoice.pdf" -ForegroundColor Gray
} catch {
    Write-Host "✗ PDF generation failed: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 4: Validation
Write-Host "`n[Test 4] Validation" -ForegroundColor Yellow
try {
    $body = @{
        xmlContent = '<?xml version="1.0"?><test><item>Valid</item></test>'
        xsltContent = '<?xml version="1.0"?><xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"><xsl:template match="/"><html><body>Test</body></html></xsl:template></xsl:stylesheet>'
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/transform/validate" -Method Post -Body $body -ContentType "application/json"
    if ($response.success) {
        Write-Host "✓ Validation passed" -ForegroundColor Green
    }
} catch {
    Write-Host "✗ Validation failed: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== Test Suite Complete ===" -ForegroundColor Cyan
Write-Host "Check generated files: test-output.html, test-invoice.pdf" -ForegroundColor Gray
```

Run with: `.\test-api.ps1`

## Postman Testing

1. Import `postman-collection.json`
2. Ensure application is running
3. Run collection or individual requests
4. Check response status and body

## Expected Results Summary

| Test | Endpoint | Expected Status | Expected Response |
|------|----------|----------------|-------------------|
| Health Check | GET /api/transform/health | 200 | Text message |
| Transform (Files) | POST /api/transform/files | 200 | JSON with result |
| Transform (JSON) | POST /api/transform | 200 | JSON with result |
| Validate | POST /api/transform/validate | 200 | JSON with success |
| Generate PDF | POST /api/pdf/generate/files | 200 | PDF binary |
| Preview PDF | POST /api/pdf/preview | 200 | PDF binary |
| Invalid XML | POST /api/transform | 400 | Error JSON |
| Missing Fields | POST /api/transform | 400 | Validation error |

## Troubleshooting

### Connection Refused
- Ensure application is running: `mvn spring-boot:run`
- Check port 8080 is not in use

### File Not Found
- Verify file paths are correct
- Use absolute paths if relative paths fail

### Transformation Errors
- Check XML is well-formed
- Verify XSLT is valid XSLT 1.0
- Review error message in response

### PDF Generation Errors
- Ensure XSLT produces XSL-FO output
- Check namespace declarations
- Verify page layout is defined
