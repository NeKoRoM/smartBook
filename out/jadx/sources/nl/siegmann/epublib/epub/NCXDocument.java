package nl.siegmann.epublib.epub;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.domain.TOCReference;
import nl.siegmann.epublib.domain.TableOfContents;
import nl.siegmann.epublib.util.ResourceUtil;
import nl.siegmann.epublib.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes13.dex */
public class NCXDocument {

    /* JADX INFO: renamed from: a */
    private static final Logger f184270a = LoggerFactory.m165259i(NCXDocument.class);

    /* JADX INFO: loaded from: classes3.dex */
    private interface NCXAttributeValues {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface NCXAttributes {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface NCXTags {
    }

    /* JADX INFO: renamed from: a */
    public static Resource m161857a(EpubBook epubBook, EpubFileReader epubFileReader) {
        Resource resourceM161826e = null;
        if (epubBook.m161747f().m161826e() == null) {
            f184270a.mo165242d("Book does not contain a table of contents file");
            return null;
        }
        try {
            resourceM161826e = epubBook.m161747f().m161826e();
            if (resourceM161826e == null) {
                return resourceM161826e;
            }
            epubBook.m161757r(new TableOfContents(m161861e(DOMUtil.m161843d(ResourceUtil.m161893b(resourceM161826e).getDocumentElement(), "http://www.daisy.org/z3986/2005/ncx/", "navMap").getChildNodes(), epubBook)));
        } catch (Exception e3) {
            f184270a.mo165239a(e3.getMessage(), e3);
        }
        return resourceM161826e;
    }

    /* JADX INFO: renamed from: b */
    private static String m161858b(Element element) {
        return DOMUtil.m161844e(DOMUtil.m161843d(DOMUtil.m161843d(element, "http://www.daisy.org/z3986/2005/ncx/", "navLabel"), "http://www.daisy.org/z3986/2005/ncx/", "text"));
    }

    /* JADX INFO: renamed from: c */
    private static String m161859c(Element element) {
        String strM161840a = DOMUtil.m161840a(DOMUtil.m161843d(element, "http://www.daisy.org/z3986/2005/ncx/", "content"), "http://www.daisy.org/z3986/2005/ncx/", "src");
        try {
            return URLDecoder.decode(strM161840a, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            f184270a.mo165242d(e3.getMessage());
            return strM161840a;
        }
    }

    /* JADX INFO: renamed from: d */
    static TOCReference m161860d(Element element, EpubBook epubBook) {
        String str;
        String strM161858b = m161858b(element);
        String strM161908m = StringUtil.m161908m(epubBook.m161747f().m161826e().m161793b(), '/');
        if (strM161908m.length() == epubBook.m161747f().m161826e().m161793b().length()) {
            str = "";
        } else {
            str = strM161908m + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        String strM161896a = StringUtil.m161896a(str + m161859c(element));
        String strM161907l = StringUtil.m161907l(strM161896a, '#');
        String strM161905j = StringUtil.m161905j(strM161896a, '#');
        Resource resourceM161818n = epubBook.m161746e().m161818n(strM161907l);
        if (resourceM161818n == null) {
            f184270a.mo165242d("Resource with href " + strM161907l + " in NCX document not found");
        }
        TOCReference tOCReference = new TOCReference(strM161858b, resourceM161818n, strM161905j);
        tOCReference.m161832f(m161861e(element.getChildNodes(), epubBook));
        return tOCReference;
    }

    /* JADX INFO: renamed from: e */
    private static List m161861e(NodeList nodeList, EpubBook epubBook) {
        if (nodeList == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(nodeList.getLength());
        for (int i3 = 0; i3 < nodeList.getLength(); i3++) {
            Node nodeItem = nodeList.item(i3);
            if (nodeItem.getNodeType() == 1 && nodeItem.getLocalName().equals("navPoint")) {
                arrayList.add(m161860d((Element) nodeItem, epubBook));
            }
        }
        return arrayList;
    }
}
