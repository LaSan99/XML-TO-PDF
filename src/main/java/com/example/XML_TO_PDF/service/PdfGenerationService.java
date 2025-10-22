package com.example.XML_TO_PDF.service;

import org.apache.fop.apps.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.transform.*;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;

/**
 * Service for PDF generation from XML using XSLT-FO
 */
@Service
public class PdfGenerationService {

    @Autowired
    private XsltTransformationService xsltTransformationService;

    /**
     * Generate PDF from XML and XSLT
     * 
     * @param xmlContent XML content as string
     * @param xsltContent XSLT content as string (should produce XSL-FO)
     * @return PDF as byte array
     * @throws Exception if PDF generation fails
     */
    public byte[] generatePdf(String xmlContent, String xsltContent) throws Exception {
        // Create FOP factory
        FopFactory fopFactory = FopFactory.newInstance(new File(".").toURI());
        
        // Create output stream for PDF
        ByteArrayOutputStream pdfOutputStream = new ByteArrayOutputStream();
        
        // Create FOUserAgent
        FOUserAgent foUserAgent = fopFactory.newFOUserAgent();
        
        // Create FOP instance
        Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, pdfOutputStream);
        
        // Create transformer factory
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        // Create XSLT source
        Source xsltSource = new StreamSource(new ByteArrayInputStream(xsltContent.getBytes("UTF-8")));
        
        // Create transformer
        Transformer transformer = transformerFactory.newTransformer(xsltSource);
        
        // Create XML source
        Source xmlSource = new StreamSource(new ByteArrayInputStream(xmlContent.getBytes("UTF-8")));
        
        // Create SAX result
        Result result = new SAXResult(fop.getDefaultHandler());
        
        // Perform transformation and generate PDF
        transformer.transform(xmlSource, result);
        
        return pdfOutputStream.toByteArray();
    }

    /**
     * Generate PDF from pre-transformed XSL-FO content
     * 
     * @param xslFoContent XSL-FO content as string
     * @return PDF as byte array
     * @throws Exception if PDF generation fails
     */
    public byte[] generatePdfFromFo(String xslFoContent) throws Exception {
        // Create FOP factory
        FopFactory fopFactory = FopFactory.newInstance(new File(".").toURI());
        
        // Create output stream for PDF
        ByteArrayOutputStream pdfOutputStream = new ByteArrayOutputStream();
        
        // Create FOUserAgent
        FOUserAgent foUserAgent = fopFactory.newFOUserAgent();
        
        // Create FOP instance
        Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, pdfOutputStream);
        
        // Create transformer factory
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        // Create identity transformer (no transformation)
        Transformer transformer = transformerFactory.newTransformer();
        
        // Create XSL-FO source
        Source foSource = new StreamSource(new ByteArrayInputStream(xslFoContent.getBytes("UTF-8")));
        
        // Create SAX result
        Result result = new SAXResult(fop.getDefaultHandler());
        
        // Generate PDF
        transformer.transform(foSource, result);
        
        return pdfOutputStream.toByteArray();
    }

    /**
     * Generate PDF from XML and XSLT with custom configuration
     * 
     * @param xmlContent XML content
     * @param xsltContent XSLT content
     * @param configPath Optional FOP configuration file path
     * @return PDF as byte array
     * @throws Exception if PDF generation fails
     */
    public byte[] generatePdfWithConfig(String xmlContent, String xsltContent, String configPath) throws Exception {
        FopFactory fopFactory;
        
        if (configPath != null && !configPath.isEmpty()) {
            // Use custom configuration
            File configFile = new File(configPath);
            fopFactory = FopFactory.newInstance(configFile);
        } else {
            // Use default configuration
            fopFactory = FopFactory.newInstance(new File(".").toURI());
        }
        
        // Create output stream for PDF
        ByteArrayOutputStream pdfOutputStream = new ByteArrayOutputStream();
        
        // Create FOUserAgent
        FOUserAgent foUserAgent = fopFactory.newFOUserAgent();
        
        // Create FOP instance
        Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, pdfOutputStream);
        
        // Create transformer factory
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        // Create XSLT source
        Source xsltSource = new StreamSource(new ByteArrayInputStream(xsltContent.getBytes("UTF-8")));
        
        // Create transformer
        Transformer transformer = transformerFactory.newTransformer(xsltSource);
        
        // Create XML source
        Source xmlSource = new StreamSource(new ByteArrayInputStream(xmlContent.getBytes("UTF-8")));
        
        // Create SAX result
        Result result = new SAXResult(fop.getDefaultHandler());
        
        // Perform transformation and generate PDF
        transformer.transform(xmlSource, result);
        
        return pdfOutputStream.toByteArray();
    }
}
