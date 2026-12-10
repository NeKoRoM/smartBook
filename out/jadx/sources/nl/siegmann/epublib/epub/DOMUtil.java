package nl.siegmann.epublib.epub;

import java.util.ArrayList;
import java.util.List;
import nl.siegmann.epublib.util.StringUtil;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
class DOMUtil {
    /* JADX INFO: renamed from: a */
    public static String m161840a(Element element, String str, String str2) {
        String attributeNS = element.getAttributeNS(str, str2);
        return StringUtil.m161903h(attributeNS) ? element.getAttribute(str2) : attributeNS;
    }

    /* JADX INFO: renamed from: b */
    public static List m161841b(Element element, String str, String str2) {
        NodeList elementsByTagNameNS = element.getElementsByTagNameNS(str, str2);
        ArrayList arrayList = new ArrayList(elementsByTagNameNS.getLength());
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            arrayList.add(m161844e((Element) elementsByTagNameNS.item(i3)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static String m161842c(Document document, String str, String str2, String str3, String str4, String str5) {
        NodeList elementsByTagNameNS = document.getElementsByTagNameNS(str, str2);
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element = (Element) elementsByTagNameNS.item(i3);
            if (str4.equalsIgnoreCase(element.getAttribute(str3)) && StringUtil.m161904i(element.getAttribute(str5))) {
                return element.getAttribute(str5);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Element m161843d(Element element, String str, String str2) {
        NodeList elementsByTagNameNS = element.getElementsByTagNameNS(str, str2);
        if (elementsByTagNameNS.getLength() == 0) {
            return null;
        }
        return (Element) elementsByTagNameNS.item(0);
    }

    /* JADX INFO: renamed from: e */
    public static String m161844e(Element element) {
        if (element == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        NodeList childNodes = element.getChildNodes();
        for (int i3 = 0; i3 < childNodes.getLength(); i3++) {
            Node nodeItem = childNodes.item(i3);
            if (nodeItem != null && nodeItem.getNodeType() == 3) {
                sb.append(((Text) nodeItem).getData());
            }
        }
        return sb.toString().trim();
    }
}
