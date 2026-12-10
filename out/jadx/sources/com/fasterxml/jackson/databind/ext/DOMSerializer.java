package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.StringWriter;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public class DOMSerializer extends StdSerializer<Node> {

    /* JADX INFO: renamed from: d */
    protected final TransformerFactory f70790d;

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Node node, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws JsonMappingException {
        try {
            Transformer transformerNewTransformer = this.f70790d.newTransformer();
            transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
            transformerNewTransformer.setOutputProperty("indent", "no");
            StreamResult streamResult = new StreamResult(new StringWriter());
            transformerNewTransformer.transform(new DOMSource(node), streamResult);
            jsonGenerator.mo61914K1(streamResult.getWriter().toString());
        } catch (TransformerConfigurationException e3) {
            throw new IllegalStateException("Could not create XML Transformer for writing DOM `Node` value: " + e3.getMessage(), e3);
        } catch (TransformerException e4) {
            serializerProvider.m63408w0(e4, "DOM `Node` value serialization failed: %s", e4.getMessage());
        }
    }
}
