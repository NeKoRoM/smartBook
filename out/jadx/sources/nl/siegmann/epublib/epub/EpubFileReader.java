package nl.siegmann.epublib.epub;

import java.util.Arrays;
import java.util.List;
import net.p414sf.jazzlib.ZipFile;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.domain.Resources;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.ResourceUtil;
import nl.siegmann.epublib.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes11.dex */
public class EpubFileReader {

    /* JADX INFO: renamed from: b */
    private static final Logger f184264b = LoggerFactory.m165259i(EpubFileReader.class);

    /* JADX INFO: renamed from: a */
    private BookProcessor f184265a = BookProcessor.f184263a;

    /* JADX INFO: renamed from: a */
    private String m161845a(Resources resources) {
        String attribute;
        Resource resourceM161821s = resources.m161821s("META-INF/container.xml");
        if (resourceM161821s == null) {
            return "OEBPS/content.opf";
        }
        try {
            attribute = ((Element) ((Element) ResourceUtil.m161893b(resourceM161821s).getDocumentElement().getElementsByTagName("rootfiles").item(0)).getElementsByTagName("rootfile").item(0)).getAttribute("full-path");
        } catch (Exception e3) {
            f184264b.mo165239a(e3.getMessage(), e3);
            attribute = "OEBPS/content.opf";
        }
        return StringUtil.m161902g(attribute) ? "OEBPS/content.opf" : attribute;
    }

    /* JADX INFO: renamed from: b */
    private void m161846b(EpubBook epubBook, Resources resources) {
        resources.m161821s("mimetype");
    }

    /* JADX INFO: renamed from: c */
    private EpubBook m161847c(EpubBook epubBook) {
        BookProcessor bookProcessor = this.f184265a;
        return bookProcessor != null ? bookProcessor.mo161839a(epubBook) : epubBook;
    }

    /* JADX INFO: renamed from: d */
    private Resource m161848d(Resource resource, EpubBook epubBook) {
        return NCXDocument.m161857a(epubBook, this);
    }

    /* JADX INFO: renamed from: e */
    private Resource m161849e(String str, EpubBook epubBook, Resources resources) {
        Resource resourceM161821s = resources.m161821s(str);
        try {
            PackageDocumentReader.m161876e(resourceM161821s, this, epubBook, resources);
        } catch (Exception e3) {
            f184264b.mo165239a(e3.getMessage(), e3);
        }
        return resourceM161821s;
    }

    /* JADX INFO: renamed from: f */
    public EpubBook m161850f(Resources resources) {
        return m161851g(resources, new EpubBook());
    }

    /* JADX INFO: renamed from: g */
    public EpubBook m161851g(Resources resources, EpubBook epubBook) {
        if (epubBook == null) {
            epubBook = new EpubBook();
        }
        m161846b(epubBook, resources);
        Resource resourceM161849e = m161849e(m161845a(resources), epubBook, resources);
        epubBook.m161754o(resourceM161849e);
        epubBook.m161753n(m161848d(resourceM161849e, epubBook));
        return m161847c(epubBook);
    }

    /* JADX INFO: renamed from: h */
    public EpubBook m161852h(ZipFile zipFile, String str) {
        return m161853i(zipFile, str, Arrays.asList(MediatypeService.f184294s));
    }

    /* JADX INFO: renamed from: i */
    public EpubBook m161853i(ZipFile zipFile, String str, List list) {
        return m161850f(ResourcesLoader.m161882a(zipFile, str, list));
    }
}
