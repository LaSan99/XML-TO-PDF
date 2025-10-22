<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:fo="http://www.w3.org/1999/XSL/Format">
    
    <xsl:output method="xml" indent="yes"/>
    
    <xsl:template match="/">
        <fo:root>
            <!-- Define page layout -->
            <fo:layout-master-set>
                <fo:simple-page-master master-name="A4" 
                    page-height="29.7cm" 
                    page-width="21cm"
                    margin-top="1cm" 
                    margin-bottom="1cm" 
                    margin-left="1.5cm" 
                    margin-right="1.5cm">
                    <fo:region-body margin-top="1cm" margin-bottom="1.5cm"/>
                    <fo:region-before extent="1cm"/>
                    <fo:region-after extent="1cm"/>
                </fo:simple-page-master>
            </fo:layout-master-set>
            
            <!-- Page content -->
            <fo:page-sequence master-reference="A4">
                <!-- Footer -->
                <fo:static-content flow-name="xsl-region-after">
                    <fo:block text-align="center" font-size="9pt" color="#666666">
                        Page <fo:page-number/> - Invoice <xsl:value-of select="invoice/header/invoiceNumber"/>
                    </fo:block>
                </fo:static-content>
                
                <!-- Main content -->
                <fo:flow flow-name="xsl-region-body">
                    
                    <!-- Invoice Header -->
                    <fo:block font-size="24pt" font-weight="bold" text-align="center" 
                        color="#2c3e50" margin-bottom="10pt" border-bottom="3pt solid #2c3e50" 
                        padding-bottom="10pt">
                        INVOICE
                    </fo:block>
                    
                    <!-- Invoice metadata -->
                    <fo:block margin-bottom="15pt" text-align="center" font-size="10pt">
                        <fo:inline font-weight="bold">Invoice #: </fo:inline>
                        <xsl:value-of select="invoice/header/invoiceNumber"/>
                        <fo:inline> | </fo:inline>
                        <fo:inline font-weight="bold">Date: </fo:inline>
                        <xsl:value-of select="invoice/header/invoiceDate"/>
                        <fo:inline> | </fo:inline>
                        <fo:inline font-weight="bold">Due Date: </fo:inline>
                        <xsl:value-of select="invoice/header/dueDate"/>
                    </fo:block>
                    
                    <!-- Seller and Buyer Information -->
                    <fo:table table-layout="fixed" width="100%" margin-bottom="15pt">
                        <fo:table-column column-width="50%"/>
                        <fo:table-column column-width="50%"/>
                        <fo:table-body>
                            <fo:table-row>
                                <fo:table-cell padding="10pt" background-color="#f8f9fa" 
                                    border="1pt solid #dee2e6" margin-right="5pt">
                                    <fo:block font-weight="bold" font-size="12pt" 
                                        color="#2c3e50" border-bottom="2pt solid #3498db" 
                                        padding-bottom="5pt" margin-bottom="8pt">
                                        From (Seller)
                                    </fo:block>
                                    <fo:block font-weight="bold" margin-bottom="3pt">
                                        <xsl:value-of select="invoice/seller/name"/>
                                    </fo:block>
                                    <fo:block font-size="9pt" line-height="1.4">
                                        <xsl:value-of select="invoice/seller/address"/><fo:block/>
                                        <xsl:value-of select="invoice/seller/city"/>, 
                                        <xsl:value-of select="invoice/seller/state"/> 
                                        <xsl:value-of select="invoice/seller/zip"/><fo:block/>
                                        <xsl:value-of select="invoice/seller/country"/><fo:block/>
                                        Phone: <xsl:value-of select="invoice/seller/phone"/><fo:block/>
                                        Email: <xsl:value-of select="invoice/seller/email"/><fo:block/>
                                        Tax ID: <xsl:value-of select="invoice/seller/taxId"/>
                                    </fo:block>
                                </fo:table-cell>
                                
                                <fo:table-cell padding="10pt" background-color="#f8f9fa" 
                                    border="1pt solid #dee2e6" margin-left="5pt">
                                    <fo:block font-weight="bold" font-size="12pt" 
                                        color="#2c3e50" border-bottom="2pt solid #3498db" 
                                        padding-bottom="5pt" margin-bottom="8pt">
                                        To (Buyer)
                                    </fo:block>
                                    <fo:block font-weight="bold" margin-bottom="3pt">
                                        <xsl:value-of select="invoice/buyer/name"/>
                                    </fo:block>
                                    <fo:block font-size="9pt" line-height="1.4">
                                        <xsl:value-of select="invoice/buyer/address"/><fo:block/>
                                        <xsl:value-of select="invoice/buyer/city"/>, 
                                        <xsl:value-of select="invoice/buyer/state"/> 
                                        <xsl:value-of select="invoice/buyer/zip"/><fo:block/>
                                        <xsl:value-of select="invoice/buyer/country"/><fo:block/>
                                        Phone: <xsl:value-of select="invoice/buyer/phone"/><fo:block/>
                                        Email: <xsl:value-of select="invoice/buyer/email"/><fo:block/>
                                        Tax ID: <xsl:value-of select="invoice/buyer/taxId"/>
                                    </fo:block>
                                </fo:table-cell>
                            </fo:table-row>
                        </fo:table-body>
                    </fo:table>
                    
                    <!-- Items Table -->
                    <fo:table table-layout="fixed" width="100%" margin-bottom="15pt" 
                        border="1pt solid #dee2e6">
                        <fo:table-column column-width="40%"/>
                        <fo:table-column column-width="15%"/>
                        <fo:table-column column-width="15%"/>
                        <fo:table-column column-width="15%"/>
                        <fo:table-column column-width="15%"/>
                        
                        <!-- Table Header -->
                        <fo:table-header>
                            <fo:table-row background-color="#2c3e50" color="white">
                                <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                    <fo:block font-weight="bold">Description</fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                    <fo:block font-weight="bold">Quantity</fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                    <fo:block font-weight="bold">Unit</fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                    <fo:block font-weight="bold" text-align="right">Unit Price</fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                    <fo:block font-weight="bold" text-align="right">Total</fo:block>
                                </fo:table-cell>
                            </fo:table-row>
                        </fo:table-header>
                        
                        <!-- Table Body -->
                        <fo:table-body>
                            <xsl:for-each select="invoice/items/item">
                                <fo:table-row>
                                    <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                        <fo:block><xsl:value-of select="description"/></fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                        <fo:block><xsl:value-of select="quantity"/></fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                        <fo:block><xsl:value-of select="unit"/></fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                        <fo:block text-align="right">$<xsl:value-of select="unitPrice"/></fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="8pt" border="1pt solid #dee2e6">
                                        <fo:block text-align="right">$<xsl:value-of select="total"/></fo:block>
                                    </fo:table-cell>
                                </fo:table-row>
                            </xsl:for-each>
                        </fo:table-body>
                    </fo:table>
                    
                    <!-- Summary -->
                    <fo:block-container width="8cm" margin-left="10cm" margin-bottom="15pt">
                        <fo:table table-layout="fixed" width="100%">
                            <fo:table-column column-width="60%"/>
                            <fo:table-column column-width="40%"/>
                            <fo:table-body>
                                <fo:table-row>
                                    <fo:table-cell padding="5pt" border-bottom="1pt solid #dee2e6">
                                        <fo:block>Subtotal:</fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="5pt" border-bottom="1pt solid #dee2e6">
                                        <fo:block text-align="right">$<xsl:value-of select="invoice/summary/subtotal"/></fo:block>
                                    </fo:table-cell>
                                </fo:table-row>
                                <fo:table-row>
                                    <fo:table-cell padding="5pt" border-bottom="1pt solid #dee2e6">
                                        <fo:block>Tax (<xsl:value-of select="invoice/summary/taxRate * 100"/>%):</fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="5pt" border-bottom="1pt solid #dee2e6">
                                        <fo:block text-align="right">$<xsl:value-of select="invoice/summary/taxAmount"/></fo:block>
                                    </fo:table-cell>
                                </fo:table-row>
                                <fo:table-row background-color="#2c3e50" color="white">
                                    <fo:table-cell padding="8pt">
                                        <fo:block font-weight="bold" font-size="12pt">Total (<xsl:value-of select="invoice/summary/currency"/>):</fo:block>
                                    </fo:table-cell>
                                    <fo:table-cell padding="8pt">
                                        <fo:block text-align="right" font-weight="bold" font-size="12pt">$<xsl:value-of select="invoice/summary/total"/></fo:block>
                                    </fo:table-cell>
                                </fo:table-row>
                            </fo:table-body>
                        </fo:table>
                    </fo:block-container>
                    
                    <!-- Notes -->
                    <fo:block padding="10pt" background-color="#fff3cd" 
                        border-left="4pt solid #ffc107" margin-bottom="10pt">
                        <fo:block font-weight="bold" margin-bottom="5pt">Notes:</fo:block>
                        <xsl:for-each select="invoice/notes/note">
                            <fo:block margin-left="10pt">• <xsl:value-of select="."/></fo:block>
                        </xsl:for-each>
                    </fo:block>
                    
                    <!-- Payment Information -->
                    <fo:block padding="10pt" background-color="#e7f3ff" 
                        border-left="4pt solid #3498db">
                        <fo:block font-weight="bold" margin-bottom="5pt">Payment Information:</fo:block>
                        <fo:block font-size="9pt" line-height="1.4">
                            Bank: <xsl:value-of select="invoice/paymentInfo/bankName"/><fo:block/>
                            Account: <xsl:value-of select="invoice/paymentInfo/accountNumber"/><fo:block/>
                            Routing: <xsl:value-of select="invoice/paymentInfo/routingNumber"/><fo:block/>
                            SWIFT: <xsl:value-of select="invoice/paymentInfo/swiftCode"/>
                        </fo:block>
                    </fo:block>
                    
                </fo:flow>
            </fo:page-sequence>
        </fo:root>
    </xsl:template>
</xsl:stylesheet>
