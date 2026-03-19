package com.javarush.task.task33.task3309;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/* 
Комментарий внутри xml
*/

public class Solution {
    public static String toXmlWithComment(Object obj, String tagName, String comment) {
        try {
            String writerString = objToXmlString(obj);
            Document doc = parseXmlString(tagName, comment, writerString);
            StringWriter writer = docToString(doc);
            return writer.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String objToXmlString(Object obj) throws JAXBException {
        //писать результат сериализации будем в Writer(StringWriter)
        StringWriter writer = new StringWriter();

        //создание объекта Marshaller, который выполняет сериализацию
        JAXBContext context = JAXBContext.newInstance(obj.getClass());
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        // сама сериализация
        marshaller.marshal(obj, writer);

        //преобразовываем в строку все записанное в StringWriter
        return writer.toString();
    }

    private static Document parseXmlString(String tagName, String comment, String parseString) throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(new ByteArrayInputStream(parseString.getBytes()));
        NodeList nodeList = doc.getElementsByTagName(tagName);
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            Node parentNode = node.getParentNode();
            Comment docComment = doc.createComment(comment);
            parentNode.insertBefore(docComment, node);
        }
        return doc;
    }

    private static StringWriter docToString(Document doc) throws TransformerException {
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();

        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.STANDALONE, "no");

        DOMSource source = new DOMSource(doc);
        StringWriter writer = new StringWriter();
        StreamResult result = new StreamResult(writer);

        transformer.transform(source, result);
        return writer;
    }

    public static void main(String[] args) {
//        FirstSecondObject firstSecondObject = new FirstSecondObject();
//        firstSecondObject.count = 123;
//        firstSecondObject.profit = 1.23;
//        firstSecondObject.second.add("some string");
//        firstSecondObject.second.add("some string");
//        firstSecondObject.second.add("![CDATA[need CDATA because of < and >]]");
//        System.out.println(toXmlWithComment(firstSecondObject, "second", "it's a comment"));
//        String path = "C:\\Users\\User\\javarush\\2256972\\javarush-project\\src\\com\\javarush\\task\\task33\\task3309\\test.xml";
//        try {
//            String str = new String(Files.readAllBytes(Paths.get(path)));
//            System.out.println(str);
//            System.out.println("---------------------------------------------");
//            System.out.println(docToString(parseXmlString("second", "it's a comment", str)));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//    }

//    @XmlType(name = "first")
//    @XmlRootElement
//    public static class FirstSecondObject {
//        @XmlTransient
//        public int count;
//        @XmlTransient
//        public double profit;
//        @XmlElement(name = "second")
//        List<String> second = new ArrayList<>();
    }
}
