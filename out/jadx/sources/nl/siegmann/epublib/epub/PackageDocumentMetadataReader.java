package nl.siegmann.epublib.epub;

import androidx.core.app.NotificationCompat;
import com.json.C14330zk;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import nl.siegmann.epublib.domain.Author;
import nl.siegmann.epublib.domain.Date;
import nl.siegmann.epublib.domain.Identifier;
import nl.siegmann.epublib.domain.Metadata;
import nl.siegmann.epublib.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
class PackageDocumentMetadataReader extends PackageDocumentBase {

    /* JADX INFO: renamed from: a */
    private static final Logger f184271a = LoggerFactory.m165259i(PackageDocumentMetadataReader.class);

    /* JADX INFO: renamed from: a */
    private static Author m161862a(Element element) {
        String strM161844e = DOMUtil.m161844e(element);
        if (StringUtil.m161902g(strM161844e)) {
            return null;
        }
        int iLastIndexOf = strM161844e.lastIndexOf(32);
        Author author = iLastIndexOf < 0 ? new Author(strM161844e) : new Author(strM161844e.substring(0, iLastIndexOf), strM161844e.substring(iLastIndexOf + 1));
        author.m161738a(element.getAttributeNS("http://www.idpf.org/2007/opf", "role"));
        return author;
    }

    /* JADX INFO: renamed from: b */
    private static String m161863b(Document document) {
        Element elementM161843d = DOMUtil.m161843d(document.getDocumentElement(), "http://www.idpf.org/2007/opf", "package");
        if (elementM161843d == null) {
            return null;
        }
        return elementM161843d.getAttributeNS("http://www.idpf.org/2007/opf", "unique-identifier");
    }

    /* JADX INFO: renamed from: c */
    private static List m161864c(String str, Element element) {
        NodeList elementsByTagNameNS = element.getElementsByTagNameNS("http://purl.org/dc/elements/1.1/", str);
        ArrayList arrayList = new ArrayList(elementsByTagNameNS.getLength());
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Author authorM161862a = m161862a((Element) elementsByTagNameNS.item(i3));
            if (authorM161862a != null) {
                arrayList.add(authorM161862a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static List m161865d(Element element) {
        return m161864c("contributor", element);
    }

    /* JADX INFO: renamed from: e */
    private static List m161866e(Element element) {
        return m161864c("creator", element);
    }

    /* JADX INFO: renamed from: f */
    private static List m161867f(Element element) {
        NodeList elementsByTagNameNS = element.getElementsByTagNameNS("http://purl.org/dc/elements/1.1/", "date");
        ArrayList arrayList = new ArrayList(elementsByTagNameNS.getLength());
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element2 = (Element) elementsByTagNameNS.item(i3);
            try {
                arrayList.add(new Date(DOMUtil.m161844e(element2), element2.getAttributeNS("http://www.idpf.org/2007/opf", NotificationCompat.CATEGORY_EVENT)));
            } catch (IllegalArgumentException e3) {
                f184271a.mo165242d(e3.getMessage());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private static List m161868g(Element element) {
        NodeList elementsByTagNameNS = element.getElementsByTagNameNS("http://purl.org/dc/elements/1.1/", "identifier");
        if (elementsByTagNameNS.getLength() == 0) {
            f184271a.mo165242d("Package does not contain element identifier");
            return new ArrayList();
        }
        String strM161863b = m161863b(element.getOwnerDocument());
        ArrayList arrayList = new ArrayList(elementsByTagNameNS.getLength());
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element2 = (Element) elementsByTagNameNS.item(i3);
            String attributeNS = element2.getAttributeNS("http://www.idpf.org/2007/opf", "scheme");
            String strM161844e = DOMUtil.m161844e(element2);
            if (!StringUtil.m161902g(strM161844e)) {
                Identifier identifier = new Identifier(attributeNS, strM161844e);
                if (element2.getAttribute("id").equals(strM161863b)) {
                    identifier.m161767a(true);
                }
                arrayList.add(identifier);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static Map m161869h(Element element) {
        HashMap map = new HashMap();
        NodeList elementsByTagName = element.getElementsByTagName("meta");
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            Element element2 = (Element) elementsByTagName.item(i3);
            map.put(element2.getAttribute("name"), element2.getAttribute("content"));
        }
        return map;
    }

    /* JADX INFO: renamed from: i */
    public static Metadata m161870i(Document document) {
        Metadata metadata = new Metadata();
        Element elementM161843d = DOMUtil.m161843d(document.getDocumentElement(), "http://www.idpf.org/2007/opf", TtmlNode.TAG_METADATA);
        if (elementM161843d == null) {
            f184271a.mo165242d("Package does not contain element metadata");
            return metadata;
        }
        metadata.m161788q(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", "title"));
        metadata.m161785n(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", C14330zk.f104883b));
        metadata.m161780g(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", "description"));
        metadata.m161786o(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", "rights"));
        metadata.m161789r(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", "type"));
        metadata.m161787p(DOMUtil.m161841b(elementM161843d, "http://purl.org/dc/elements/1.1/", "subject"));
        metadata.m161781i(m161868g(elementM161843d));
        metadata.m161777d(m161866e(elementM161843d));
        metadata.m161778e(m161865d(elementM161843d));
        metadata.m161779f(m161867f(elementM161843d));
        metadata.m161784m(m161871j(elementM161843d));
        metadata.m161783k(m161869h(elementM161843d));
        Element elementM161843d2 = DOMUtil.m161843d(elementM161843d, "http://purl.org/dc/elements/1.1/", "language");
        if (elementM161843d2 != null) {
            metadata.m161782j(DOMUtil.m161844e(elementM161843d2));
        }
        return metadata;
    }

    /* JADX INFO: renamed from: j */
    private static Map m161871j(Element element) {
        HashMap map = new HashMap();
        NodeList elementsByTagName = element.getElementsByTagName("meta");
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            Node nodeItem = elementsByTagName.item(i3);
            Node namedItem = nodeItem.getAttributes().getNamedItem("property");
            if (namedItem != null) {
                String nodeValue = namedItem.getNodeValue();
                map.put(new QName(nodeValue), nodeItem.getTextContent());
            }
        }
        return map;
    }
}
