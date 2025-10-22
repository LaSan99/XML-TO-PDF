package com.example.XML_TO_PDF.service;

import org.springframework.stereotype.Service;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.StringWriter;

/**
 * Service for XSLT 1.0 transformation
 */
@Service
public class XsltTransformationService {

    /**
     * Transform XML using XSLT 1.0
     * 
     * @param xmlContent XML content as string
     * @param xsltContent XSLT content as string
     * @return Transformed result as string
     * @throws Exception if transformation fails
     */
    public String transform(String xmlContent, String xsltContent) throws Exception {
        // Create transformer factory (defaults to XSLT 1.0)
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        // Create XSLT source
        Source xsltSource = new StreamSource(new ByteArrayInputStream(xsltContent.getBytes("UTF-8")));
        
        // Create transformer
        Transformer transformer = transformerFactory.newTransformer(xsltSource);
        
        // Set output properties
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.METHOD, "xml");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        
        // Create XML source
        Source xmlSource = new StreamSource(new ByteArrayInputStream(xmlContent.getBytes("UTF-8")));
        
        // Create result writer
        StringWriter writer = new StringWriter();
        Result result = new StreamResult(writer);
        
        // Perform transformation
        transformer.transform(xmlSource, result);
        
        return writer.toString();
    }

    /**
     * Transform XML using XSLT 1.0 and return as DOM Document
     * 
     * @param xmlContent XML content as string
     * @param xsltContent XSLT content as string
     * @return Transformed result as DOM Document
     * @throws Exception if transformation fails
     */
    public Document transformToDocument(String xmlContent, String xsltContent) throws Exception {
        // Create transformer factory
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        // Create XSLT source
        Source xsltSource = new StreamSource(new ByteArrayInputStream(xsltContent.getBytes("UTF-8")));
        
        // Create transformer
        Transformer transformer = transformerFactory.newTransformer(xsltSource);
        
        // Create XML source
        Source xmlSource = new StreamSource(new ByteArrayInputStream(xmlContent.getBytes("UTF-8")));
        
        // Create document builder
        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
        Document document = docBuilder.newDocument();
        
        // Create result using DOMResult
        Result result = new javax.xml.transform.dom.DOMResult(document);
        
        // Perform transformation
        transformer.transform(xmlSource, result);
        
        return document;
    }

    /**
     * Validate XML against XSLT
     * 
     * @param xmlContent XML content
     * @param xsltContent XSLT content
     * @return true if valid, false otherwise
     */
    public boolean validate(String xmlContent, String xsltContent) {
        try {
            transform(xmlContent, xsltContent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
