package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes11.dex */
public abstract class DOMDeserializer<T> extends FromStringDeserializer<T> {

    /* JADX INFO: renamed from: g */
    private static final DocumentBuilderFactory f70789g;

    /* JADX INFO: loaded from: classes12.dex */
    public static class DocumentDeserializer extends DOMDeserializer<Document> {
        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public Document mo64119y0(String str, DeserializationContext deserializationContext) {
            return m64381H0(str);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class NodeDeserializer extends DOMDeserializer<Node> {
        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public Node mo64119y0(String str, DeserializationContext deserializationContext) {
            return m64381H0(str);
        }
    }

    static {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        } catch (Error | ParserConfigurationException unused) {
        }
        try {
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        } catch (Throwable unused2) {
        }
        try {
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } catch (Throwable unused3) {
        }
        f70789g = documentBuilderFactoryNewInstance;
    }

    /* JADX INFO: renamed from: G0 */
    protected DocumentBuilder m64380G0() {
        return f70789g.newDocumentBuilder();
    }

    /* JADX INFO: renamed from: H0 */
    protected final Document m64381H0(String str) {
        try {
            return m64380G0().parse(new InputSource(new StringReader(str)));
        } catch (Exception e3) {
            throw new IllegalArgumentException("Failed to parse JSON String as XML: " + e3.getMessage(), e3);
        }
    }
}
