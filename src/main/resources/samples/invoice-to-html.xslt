<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes"/>
    
    <xsl:template match="/">
        <html>
            <head>
                <title>Invoice <xsl:value-of select="invoice/header/invoiceNumber"/></title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        margin: 40px;
                        color: #333;
                    }
                    .invoice-header {
                        text-align: center;
                        margin-bottom: 30px;
                        border-bottom: 3px solid #2c3e50;
                        padding-bottom: 20px;
                    }
                    .invoice-title {
                        font-size: 32px;
                        font-weight: bold;
                        color: #2c3e50;
                        margin-bottom: 10px;
                    }
                    .invoice-meta {
                        display: flex;
                        justify-content: space-between;
                        margin-bottom: 30px;
                    }
                    .party-info {
                        width: 45%;
                        padding: 15px;
                        background-color: #f8f9fa;
                        border-radius: 5px;
                    }
                    .party-title {
                        font-weight: bold;
                        font-size: 18px;
                        color: #2c3e50;
                        margin-bottom: 10px;
                        border-bottom: 2px solid #3498db;
                        padding-bottom: 5px;
                    }
                    table {
                        width: 100%;
                        border-collapse: collapse;
                        margin: 20px 0;
                    }
                    th {
                        background-color: #2c3e50;
                        color: white;
                        padding: 12px;
                        text-align: left;
                        font-weight: bold;
                    }
                    td {
                        padding: 10px;
                        border-bottom: 1px solid #ddd;
                    }
                    tr:hover {
                        background-color: #f5f5f5;
                    }
                    .summary {
                        float: right;
                        width: 300px;
                        margin-top: 20px;
                    }
                    .summary-row {
                        display: flex;
                        justify-content: space-between;
                        padding: 8px 0;
                        border-bottom: 1px solid #ddd;
                    }
                    .summary-total {
                        font-weight: bold;
                        font-size: 18px;
                        background-color: #2c3e50;
                        color: white;
                        padding: 12px;
                        margin-top: 10px;
                    }
                    .notes {
                        clear: both;
                        margin-top: 40px;
                        padding: 15px;
                        background-color: #fff3cd;
                        border-left: 4px solid #ffc107;
                    }
                    .payment-info {
                        margin-top: 30px;
                        padding: 15px;
                        background-color: #e7f3ff;
                        border-left: 4px solid #3498db;
                    }
                    .text-right {
                        text-align: right;
                    }
                </style>
            </head>
            <body>
                <div class="invoice-header">
                    <div class="invoice-title">INVOICE</div>
                    <div>
                        <strong>Invoice #:</strong> <xsl:value-of select="invoice/header/invoiceNumber"/><br/>
                        <strong>Date:</strong> <xsl:value-of select="invoice/header/invoiceDate"/><br/>
                        <strong>Due Date:</strong> <xsl:value-of select="invoice/header/dueDate"/>
                    </div>
                </div>
                
                <div class="invoice-meta">
                    <div class="party-info">
                        <div class="party-title">From (Seller)</div>
                        <strong><xsl:value-of select="invoice/seller/name"/></strong><br/>
                        <xsl:value-of select="invoice/seller/address"/><br/>
                        <xsl:value-of select="invoice/seller/city"/>, 
                        <xsl:value-of select="invoice/seller/state"/> 
                        <xsl:value-of select="invoice/seller/zip"/><br/>
                        <xsl:value-of select="invoice/seller/country"/><br/>
                        Phone: <xsl:value-of select="invoice/seller/phone"/><br/>
                        Email: <xsl:value-of select="invoice/seller/email"/><br/>
                        Tax ID: <xsl:value-of select="invoice/seller/taxId"/>
                    </div>
                    
                    <div class="party-info">
                        <div class="party-title">To (Buyer)</div>
                        <strong><xsl:value-of select="invoice/buyer/name"/></strong><br/>
                        <xsl:value-of select="invoice/buyer/address"/><br/>
                        <xsl:value-of select="invoice/buyer/city"/>, 
                        <xsl:value-of select="invoice/buyer/state"/> 
                        <xsl:value-of select="invoice/buyer/zip"/><br/>
                        <xsl:value-of select="invoice/buyer/country"/><br/>
                        Phone: <xsl:value-of select="invoice/buyer/phone"/><br/>
                        Email: <xsl:value-of select="invoice/buyer/email"/><br/>
                        Tax ID: <xsl:value-of select="invoice/buyer/taxId"/>
                    </div>
                </div>
                
                <table>
                    <thead>
                        <tr>
                            <th>Description</th>
                            <th>Quantity</th>
                            <th>Unit</th>
                            <th class="text-right">Unit Price</th>
                            <th class="text-right">Total</th>
                        </tr>
                    </thead>
                    <tbody>
                        <xsl:for-each select="invoice/items/item">
                            <tr>
                                <td><xsl:value-of select="description"/></td>
                                <td><xsl:value-of select="quantity"/></td>
                                <td><xsl:value-of select="unit"/></td>
                                <td class="text-right">$<xsl:value-of select="unitPrice"/></td>
                                <td class="text-right">$<xsl:value-of select="total"/></td>
                            </tr>
                        </xsl:for-each>
                    </tbody>
                </table>
                
                <div class="summary">
                    <div class="summary-row">
                        <span>Subtotal:</span>
                        <span>$<xsl:value-of select="invoice/summary/subtotal"/></span>
                    </div>
                    <div class="summary-row">
                        <span>Tax (<xsl:value-of select="invoice/summary/taxRate * 100"/>%):</span>
                        <span>$<xsl:value-of select="invoice/summary/taxAmount"/></span>
                    </div>
                    <div class="summary-total">
                        <div class="summary-row" style="border: none;">
                            <span>Total (<xsl:value-of select="invoice/summary/currency"/>):</span>
                            <span>$<xsl:value-of select="invoice/summary/total"/></span>
                        </div>
                    </div>
                </div>
                
                <div class="notes">
                    <strong>Notes:</strong><br/>
                    <xsl:for-each select="invoice/notes/note">
                        • <xsl:value-of select="."/><br/>
                    </xsl:for-each>
                </div>
                
                <div class="payment-info">
                    <strong>Payment Information:</strong><br/>
                    Bank: <xsl:value-of select="invoice/paymentInfo/bankName"/><br/>
                    Account: <xsl:value-of select="invoice/paymentInfo/accountNumber"/><br/>
                    Routing: <xsl:value-of select="invoice/paymentInfo/routingNumber"/><br/>
                    SWIFT: <xsl:value-of select="invoice/paymentInfo/swiftCode"/>
                </div>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
