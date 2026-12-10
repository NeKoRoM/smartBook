package nl.siegmann.epublib.epub;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Guide;
import nl.siegmann.epublib.domain.GuideReference;
import nl.siegmann.epublib.domain.MediaType;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.domain.Resources;
import nl.siegmann.epublib.domain.Spine;
import nl.siegmann.epublib.domain.SpineReference;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.ResourceUtil;
import nl.siegmann.epublib.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes6.dex */
public class PackageDocumentReader extends PackageDocumentBase {

    /* JADX INFO: renamed from: a */
    private static final Logger f184272a = LoggerFactory.m165259i(PackageDocumentReader.class);

    /* JADX INFO: renamed from: b */
    private static final String[] f184273b = {"toc", "ncx", "ncxtoc"};

    /* JADX INFO: renamed from: a */
    static Set m161872a(Document document) {
        HashSet hashSet = new HashSet();
        String strM161842c = DOMUtil.m161842c(document, "http://www.idpf.org/2007/opf", "meta", "name", "cover", "content");
        if (StringUtil.m161904i(strM161842c)) {
            String strM161842c2 = DOMUtil.m161842c(document, "http://www.idpf.org/2007/opf", "item", "id", strM161842c, "href");
            if (StringUtil.m161904i(strM161842c2)) {
                hashSet.add(strM161842c2);
            } else {
                hashSet.add(strM161842c);
            }
        }
        String strM161842c3 = DOMUtil.m161842c(document, "http://www.idpf.org/2007/opf", "reference", "type", "cover", "href");
        if (StringUtil.m161904i(strM161842c3)) {
            hashSet.add(strM161842c3);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    static Resource m161873b(String str, Resources resources) {
        Resource resourceM161820p = StringUtil.m161904i(str) ? resources.m161820p(str) : null;
        if (resourceM161820p != null) {
            return resourceM161820p;
        }
        Resource resourceM161814g = resources.m161814g(MediatypeService.f184278c);
        if (resourceM161814g == null) {
            int i3 = 0;
            while (true) {
                String[] strArr = f184273b;
                if (i3 >= strArr.length || (resourceM161814g = resources.m161820p(strArr[i3])) != null || (resourceM161814g = resources.m161820p(strArr[i3].toUpperCase())) != null) {
                    break;
                }
                i3++;
            }
        }
        if (resourceM161814g == null) {
            f184272a.mo165242d("Could not find table of contents resource. Tried resource with id '" + str + "', toc, " + "toc".toUpperCase() + " and any NCX resource.");
        }
        return resourceM161814g;
    }

    /* JADX INFO: renamed from: c */
    static Resources m161874c(String str, Resources resources) {
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return resources;
        }
        Resources resources2 = new Resources();
        for (Resource resource : resources.m161816k()) {
            if (StringUtil.m161904i(resource.m161793b()) && resource.m161793b().length() > iLastIndexOf) {
                resource.m161799i(resource.m161793b().substring(iLastIndexOf + 1));
            }
            resources2.m161811a(resource);
        }
        return resources2;
    }

    /* JADX INFO: renamed from: d */
    private static Spine m161875d(Resources resources) {
        Spine spine = new Spine();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(resources.m161817m());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resourceM161818n = resources.m161818n((String) it.next());
            if (resourceM161818n.m161796e() == MediatypeService.f184278c) {
                spine.m161828g(resourceM161818n);
            } else if (resourceM161818n.m161796e() == MediatypeService.f184276a) {
                spine.m161822a(new SpineReference(resourceM161818n));
            }
        }
        return spine;
    }

    /* JADX INFO: renamed from: e */
    public static void m161876e(Resource resource, EpubFileReader epubFileReader, EpubBook epubBook, Resources resources) {
        Document documentM161893b = ResourceUtil.m161893b(resource);
        if (documentM161893b != null) {
            HashMap map = new HashMap();
            if (resource != null) {
                String strM161793b = resource.m161793b();
                Resources resourcesM161874c = m161874c(strM161793b, resources);
                m161878g(documentM161893b, epubFileReader, epubBook, resourcesM161874c);
                resources = m161879h(documentM161893b, strM161793b, epubFileReader, resourcesM161874c, map);
            }
            epubBook.m161755p(resources);
            m161877f(documentM161893b, epubBook);
            epubBook.m161752m(PackageDocumentMetadataReader.m161870i(documentM161893b));
            epubBook.m161756q(m161880i(documentM161893b, epubBook.m161746e(), map));
        }
        if (epubBook.m161743b() != null || epubBook.m161747f().m161829i() <= 0) {
            return;
        }
        epubBook.m161751k(epubBook.m161747f().m161824c(0));
    }

    /* JADX INFO: renamed from: f */
    private static void m161877f(Document document, EpubBook epubBook) {
        for (String str : m161872a(document)) {
            Resource resourceM161818n = epubBook.m161746e().m161818n(str);
            if (resourceM161818n == null) {
                f184272a.mo165242d("Cover resource " + str + " not found");
            } else if (resourceM161818n.m161796e() == MediatypeService.f184276a) {
                epubBook.m161751k(resourceM161818n);
            } else if (MediatypeService.m161886c(resourceM161818n.m161796e())) {
                epubBook.m161750j(resourceM161818n);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m161878g(Document document, EpubFileReader epubFileReader, EpubBook epubBook, Resources resources) {
        Element elementM161843d = DOMUtil.m161843d(document.getDocumentElement(), "http://www.idpf.org/2007/opf", "guide");
        if (elementM161843d == null) {
            return;
        }
        Guide guideM161744c = epubBook.m161744c();
        NodeList elementsByTagNameNS = elementM161843d.getElementsByTagNameNS("http://www.idpf.org/2007/opf", "reference");
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element = (Element) elementsByTagNameNS.item(i3);
            String strM161840a = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "href");
            if (!StringUtil.m161902g(strM161840a)) {
                Resource resourceM161818n = resources.m161818n(StringUtil.m161907l(strM161840a, '#'));
                if (resourceM161818n == null) {
                    f184272a.mo165242d("Guide is referencing resource with href " + strM161840a + " which could not be found");
                } else {
                    String strM161840a2 = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "type");
                    if (StringUtil.m161902g(strM161840a2)) {
                        f184272a.mo165242d("Guide is referencing resource with href " + strM161840a + " which is missing the 'type' attribute");
                    } else {
                        String strM161840a3 = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "title");
                        if (!GuideReference.f183982g.equalsIgnoreCase(strM161840a2)) {
                            guideM161744c.m161761a(new GuideReference(resourceM161818n, strM161840a2, strM161840a3, StringUtil.m161905j(strM161840a, '#')));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static Resources m161879h(Document document, String str, EpubFileReader epubFileReader, Resources resources, Map map) {
        Element elementM161843d = DOMUtil.m161843d(document.getDocumentElement(), "http://www.idpf.org/2007/opf", "manifest");
        Resources resources2 = new Resources();
        if (elementM161843d == null) {
            f184272a.mo165242d("Package document does not contain element manifest");
            return resources2;
        }
        NodeList elementsByTagNameNS = elementM161843d.getElementsByTagNameNS("http://www.idpf.org/2007/opf", "item");
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element = (Element) elementsByTagNameNS.item(i3);
            String strM161840a = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "id");
            String strM161840a2 = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "href");
            try {
                strM161840a2 = URLDecoder.decode(strM161840a2, C16907C.UTF8_NAME);
            } catch (UnsupportedEncodingException e3) {
                f184272a.mo165242d(e3.getMessage());
            }
            String strM161840a3 = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "media-type");
            Resource resourceM161821s = resources.m161821s(strM161840a2);
            if (resourceM161821s == null) {
                f184272a.mo165242d("resource with href '" + strM161840a2 + "' not found");
            } else {
                resourceM161821s.m161800j(strM161840a);
                MediaType mediaTypeM161885b = MediatypeService.m161885b(strM161840a3);
                if (mediaTypeM161885b != null) {
                    resourceM161821s.m161802m(mediaTypeM161885b);
                }
                resources2.m161811a(resourceM161821s);
                map.put(strM161840a, resourceM161821s.m161794c());
            }
        }
        return resources2;
    }

    /* JADX INFO: renamed from: i */
    private static Spine m161880i(Document document, Resources resources, Map map) {
        Element elementM161843d = DOMUtil.m161843d(document.getDocumentElement(), "http://www.idpf.org/2007/opf", "spine");
        if (elementM161843d == null) {
            f184272a.mo165242d("Element spine not found in package document, generating one automatically");
            return m161875d(resources);
        }
        Spine spine = new Spine();
        spine.m161828g(m161873b(DOMUtil.m161840a(elementM161843d, "http://www.idpf.org/2007/opf", "toc"), resources));
        NodeList elementsByTagNameNS = document.getElementsByTagNameNS("http://www.idpf.org/2007/opf", "itemref");
        ArrayList arrayList = new ArrayList(elementsByTagNameNS.getLength());
        for (int i3 = 0; i3 < elementsByTagNameNS.getLength(); i3++) {
            Element element = (Element) elementsByTagNameNS.item(i3);
            String strM161840a = DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "idref");
            if (StringUtil.m161902g(strM161840a)) {
                f184272a.mo165242d("itemref with missing or empty idref");
            } else {
                String str = (String) map.get(strM161840a);
                if (str != null) {
                    strM161840a = str;
                }
                Resource resourceM161820p = resources.m161820p(strM161840a);
                if (resourceM161820p == null) {
                    f184272a.mo165242d("resource with id '" + strM161840a + "' not found");
                } else {
                    SpineReference spineReference = new SpineReference(resourceM161820p);
                    if ("no".equalsIgnoreCase(DOMUtil.m161840a(element, "http://www.idpf.org/2007/opf", "linear"))) {
                        spineReference.m161830c(false);
                    }
                    arrayList.add(spineReference);
                }
            }
        }
        spine.m161827f(arrayList);
        return spine;
    }
}
