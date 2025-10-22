# XSLT 1.0 Patterns and Examples

## Common XSLT 1.0 Patterns for Invoice Generation

### 1. Basic Template Structure

```xml
<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes"/>
    
    <xsl:template match="/">
        <!-- Your transformation here -->
    </xsl:template>
</xsl:stylesheet>
```

### 2. Accessing Elements

```xml
<!-- Get element value -->
<xsl:value-of select="invoice/header/invoiceNumber"/>

<!-- Get attribute value -->
<xsl:value-of select="invoice/@id"/>

<!-- Conditional value -->
<xsl:choose>
    <xsl:when test="invoice/total > 1000">
        <span class="high-value">High Value</span>
    </xsl:when>
    <xsl:otherwise>
        <span class="normal">Normal</span>
    </xsl:otherwise>
</xsl:choose>
```

### 3. Looping Through Items

```xml
<!-- For-each loop -->
<xsl:for-each select="invoice/items/item">
    <tr>
        <td><xsl:value-of select="description"/></td>
        <td><xsl:value-of select="quantity"/></td>
        <td><xsl:value-of select="price"/></td>
    </tr>
</xsl:for-each>
```

### 4. Conditional Display

```xml
<!-- If statement -->
<xsl:if test="invoice/discount > 0">
    <div class="discount">
        Discount: <xsl:value-of select="invoice/discount"/>%
    </div>
</xsl:if>

<!-- Choose/When/Otherwise -->
<xsl:choose>
    <xsl:when test="invoice/status = 'paid'">
        <span class="status-paid">PAID</span>
    </xsl:when>
    <xsl:when test="invoice/status = 'pending'">
        <span class="status-pending">PENDING</span>
    </xsl:when>
    <xsl:otherwise>
        <span class="status-unknown">UNKNOWN</span>
    </xsl:otherwise>
</xsl:choose>
```

### 5. Calculations

```xml
<!-- Sum of values -->
<xsl:value-of select="sum(invoice/items/item/total)"/>

<!-- Count items -->
<xsl:value-of select="count(invoice/items/item)"/>

<!-- Multiply values -->
<xsl:value-of select="quantity * unitPrice"/>

<!-- Format numbers (2 decimal places) -->
<xsl:value-of select="format-number(total, '#,##0.00')"/>
```

### 6. String Operations

```xml
<!-- Concatenate strings -->
<xsl:value-of select="concat(firstName, ' ', lastName)"/>

<!-- Substring -->
<xsl:value-of select="substring(invoiceNumber, 1, 3)"/>

<!-- String length -->
<xsl:value-of select="string-length(description)"/>

<!-- Translate (replace characters) -->
<xsl:value-of select="translate(phone, '-', '')"/>
```

### 7. Date Formatting

```xml
<!-- Note: XSLT 1.0 has limited date support -->
<!-- Display as-is -->
<xsl:value-of select="invoiceDate"/>

<!-- Custom format (requires extension functions or manual parsing) -->
<!-- For basic formatting, keep dates in desired format in XML -->
```

### 8. Sorting

```xml
<!-- Sort items by price -->
<xsl:for-each select="invoice/items/item">
    <xsl:sort select="price" data-type="number" order="descending"/>
    <tr>
        <td><xsl:value-of select="description"/></td>
        <td><xsl:value-of select="price"/></td>
    </tr>
</xsl:for-each>
```

### 9. Variables

```xml
<!-- Define variable -->
<xsl:variable name="taxRate" select="0.08"/>
<xsl:variable name="subtotal" select="sum(invoice/items/item/total)"/>

<!-- Use variable -->
<xsl:value-of select="$subtotal * $taxRate"/>
```

### 10. Named Templates

```xml
<!-- Define named template -->
<xsl:template name="formatCurrency">
    <xsl:param name="amount"/>
    $<xsl:value-of select="format-number($amount, '#,##0.00')"/>
</xsl:template>

<!-- Call named template -->
<xsl:call-template name="formatCurrency">
    <xsl:with-param name="amount" select="total"/>
</xsl:call-template>
```

## XSL-FO Patterns for PDF

### 1. Basic Page Layout

```xml
<fo:layout-master-set>
    <fo:simple-page-master master-name="A4" 
        page-height="29.7cm" 
        page-width="21cm"
        margin-top="2cm" 
        margin-bottom="2cm" 
        margin-left="2cm" 
        margin-right="2cm">
        <fo:region-body margin-top="1cm" margin-bottom="1.5cm"/>
        <fo:region-before extent="1cm"/>
        <fo:region-after extent="1cm"/>
    </fo:simple-page-master>
</fo:layout-master-set>
```

### 2. Text Styling

```xml
<!-- Bold text -->
<fo:block font-weight="bold">Bold Text</fo:block>

<!-- Colored text -->
<fo:block color="#FF0000">Red Text</fo:block>

<!-- Font size -->
<fo:block font-size="14pt">Large Text</fo:block>

<!-- Alignment -->
<fo:block text-align="center">Centered</fo:block>
<fo:block text-align="right">Right Aligned</fo:block>
```

### 3. Tables

```xml
<fo:table table-layout="fixed" width="100%">
    <fo:table-column column-width="50%"/>
    <fo:table-column column-width="50%"/>
    
    <fo:table-header>
        <fo:table-row background-color="#CCCCCC">
            <fo:table-cell padding="5pt" border="1pt solid black">
                <fo:block font-weight="bold">Header 1</fo:block>
            </fo:table-cell>
            <fo:table-cell padding="5pt" border="1pt solid black">
                <fo:block font-weight="bold">Header 2</fo:block>
            </fo:table-cell>
        </fo:table-row>
    </fo:table-header>
    
    <fo:table-body>
        <fo:table-row>
            <fo:table-cell padding="5pt" border="1pt solid black">
                <fo:block>Cell 1</fo:block>
            </fo:table-cell>
            <fo:table-cell padding="5pt" border="1pt solid black">
                <fo:block>Cell 2</fo:block>
            </fo:table-cell>
        </fo:table-row>
    </fo:table-body>
</fo:table>
```

### 4. Borders and Spacing

```xml
<!-- Border -->
<fo:block border="2pt solid #000000" padding="10pt">
    Content with border
</fo:block>

<!-- Margin and Padding -->
<fo:block margin-top="10pt" margin-bottom="10pt" padding="5pt">
    Spaced content
</fo:block>

<!-- Background color -->
<fo:block background-color="#F0F0F0" padding="10pt">
    Highlighted content
</fo:block>
```

### 5. Page Numbers

```xml
<!-- In footer (region-after) -->
<fo:static-content flow-name="xsl-region-after">
    <fo:block text-align="center">
        Page <fo:page-number/>
    </fo:block>
</fo:static-content>
```

### 6. Line Breaks

```xml
<!-- Force line break -->
<fo:block>Line 1<fo:block/>Line 2</fo:block>

<!-- Or -->
<fo:block>Line 1</fo:block>
<fo:block>Line 2</fo:block>
```

## Complete Invoice Example (HTML Output)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes"/>
    
    <xsl:template match="/">
        <html>
            <head>
                <title>Invoice</title>
                <style>
                    body { font-family: Arial; }
                    table { width: 100%; border-collapse: collapse; }
                    th, td { border: 1px solid #ddd; padding: 8px; }
                    th { background-color: #4CAF50; color: white; }
                    .total { font-weight: bold; font-size: 18px; }
                </style>
            </head>
            <body>
                <h1>Invoice #<xsl:value-of select="invoice/number"/></h1>
                
                <p>Date: <xsl:value-of select="invoice/date"/></p>
                
                <h2>Items</h2>
                <table>
                    <tr>
                        <th>Description</th>
                        <th>Qty</th>
                        <th>Price</th>
                        <th>Total</th>
                    </tr>
                    <xsl:for-each select="invoice/items/item">
                        <tr>
                            <td><xsl:value-of select="description"/></td>
                            <td><xsl:value-of select="quantity"/></td>
                            <td>$<xsl:value-of select="format-number(price, '#,##0.00')"/></td>
                            <td>$<xsl:value-of select="format-number(quantity * price, '#,##0.00')"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
                
                <p class="total">
                    Total: $<xsl:value-of select="format-number(sum(invoice/items/item/quantity * invoice/items/item/price), '#,##0.00')"/>
                </p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
```

## Tips and Best Practices

### 1. Always Declare Version
```xml
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
```

### 2. Use Proper Namespaces
```xml
<!-- For HTML output -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!-- For XSL-FO output -->
<xsl:stylesheet version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:fo="http://www.w3.org/1999/XSL/Format">
```

### 3. Handle Missing Data
```xml
<xsl:choose>
    <xsl:when test="phone">
        Phone: <xsl:value-of select="phone"/>
    </xsl:when>
    <xsl:otherwise>
        Phone: Not provided
    </xsl:otherwise>
</xsl:choose>
```

### 4. Format Currency
```xml
<xsl:value-of select="format-number(amount, '$#,##0.00')"/>
```

### 5. Escape Special Characters
```xml
<!-- Use &lt; for < -->
<!-- Use &gt; for > -->
<!-- Use &amp; for & -->
<!-- Use &quot; for " -->
<!-- Use &apos; for ' -->
```

## Common Errors and Solutions

### Error: "Cannot find template"
**Solution:** Ensure template match pattern is correct
```xml
<xsl:template match="/"> <!-- Correct -->
<xsl:template match="invoice"> <!-- Also valid -->
```

### Error: "Namespace not declared"
**Solution:** Add namespace declaration
```xml
<xsl:stylesheet version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:fo="http://www.w3.org/1999/XSL/Format">
```

### Error: "Invalid XPath"
**Solution:** Check XPath syntax
```xml
<!-- Correct -->
<xsl:value-of select="invoice/total"/>

<!-- Incorrect -->
<xsl:value-of select="/invoice//total"/>
```

## Resources

- **XSLT 1.0 Spec:** https://www.w3.org/TR/xslt-10/
- **XPath 1.0 Spec:** https://www.w3.org/TR/xpath-10/
- **XSL-FO Spec:** https://www.w3.org/TR/xsl/
- **Apache FOP:** https://xmlgraphics.apache.org/fop/

## Testing Your XSLT

1. Create your XSLT file
2. Test with sample XML
3. Use the API to validate:
   ```bash
   POST /api/transform/validate
   ```
4. Check the output
5. Iterate and refine
