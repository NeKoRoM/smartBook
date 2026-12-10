package nl.siegmann.epublib.util;

import java.io.InputStream;
import java.io.Reader;
import javax.xml.parsers.DocumentBuilder;
import net.p414sf.jazzlib.ZipEntry;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.epub.EpubProcessorSupport;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceUtil {
    /* JADX INFO: renamed from: a */
    public static Resource m161892a(ZipEntry zipEntry, InputStream inputStream) {
        return new Resource(inputStream, zipEntry.m161696i());
    }

    /* JADX INFO: renamed from: b */
    public static Document m161893b(Resource resource) {
        return m161894c(resource, EpubProcessorSupport.m161854a());
    }

    /* JADX INFO: renamed from: c */
    public static Document m161894c(Resource resource, DocumentBuilder documentBuilder) {
        InputSource inputSourceM161895d = m161895d(resource);
        if (inputSourceM161895d == null) {
            return null;
        }
        return documentBuilder.parse(inputSourceM161895d);
    }

    /* JADX INFO: renamed from: d */
    public static InputSource m161895d(Resource resource) {
        Reader readerM161797f;
        if (resource == null || (readerM161797f = resource.m161797f()) == null) {
            return null;
        }
        return new InputSource(readerM161797f);
    }
}
