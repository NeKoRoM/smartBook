package nl.siegmann.epublib.epub;

import java.net.URL;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes8.dex */
public class EpubProcessorSupport {

    /* JADX INFO: renamed from: a */
    private static final Logger f184266a = LoggerFactory.m165259i(EpubProcessorSupport.class);

    /* JADX INFO: renamed from: b */
    protected static DocumentBuilderFactory f184267b;

    /* JADX INFO: loaded from: classes4.dex */
    static class EntityResolverImpl implements EntityResolver {

        /* JADX INFO: renamed from: a */
        private String f184268a;

        EntityResolverImpl() {
        }

        @Override // org.xml.sax.EntityResolver
        public InputSource resolveEntity(String str, String str2) {
            String str3;
            if (str2.startsWith("http:")) {
                URL url = new URL(str2);
                str3 = "dtd/" + url.getHost() + url.getPath();
                this.f184268a = str3.substring(0, str3.lastIndexOf(47));
            } else {
                str3 = this.f184268a + str2.substring(str2.lastIndexOf(47));
            }
            if (getClass().getClassLoader().getResource(str3) != null) {
                return new InputSource(EpubProcessorSupport.class.getClassLoader().getResourceAsStream(str3));
            }
            throw new RuntimeException("remote resource is not cached : [" + str2 + "] cannot continue");
        }
    }

    static {
        m161856c();
    }

    /* JADX INFO: renamed from: a */
    public static DocumentBuilder m161854a() {
        DocumentBuilder documentBuilderNewDocumentBuilder = null;
        try {
            documentBuilderNewDocumentBuilder = f184267b.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setEntityResolver(m161855b());
            return documentBuilderNewDocumentBuilder;
        } catch (ParserConfigurationException e3) {
            f184266a.mo165242d(e3.getMessage());
            return documentBuilderNewDocumentBuilder;
        }
    }

    /* JADX INFO: renamed from: b */
    public static EntityResolver m161855b() {
        return new EntityResolverImpl();
    }

    /* JADX INFO: renamed from: c */
    private static void m161856c() {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        f184267b = documentBuilderFactoryNewInstance;
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        f184267b.setValidating(false);
    }
}
