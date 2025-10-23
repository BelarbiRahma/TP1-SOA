package com.tp.xml;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.*;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            //Étape 1
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = schemaFactory.newSchema(new File("src/main/resources/films.xsd"));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File("src/main/resources/films.xml")));
            System.out.println("Le fichier XML est valide par rapport au XSD.");

            //Étape 2
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File("src/main/resources/films.xml"));

            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xpath = xPathFactory.newXPath();

            // Exemple de requête : Liste des titres
            XPathExpression expr = xpath.compile("//film/titre/text()");
            NodeList nodes = (NodeList) expr.evaluate(doc, XPathConstants.NODESET);

            System.out.println("\nListe des films :");
            for (int i = 0; i < nodes.getLength(); i++) {
                System.out.println("- " + nodes.item(i).getNodeValue());
            }

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
