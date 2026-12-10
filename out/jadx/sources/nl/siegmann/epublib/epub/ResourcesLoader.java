package nl.siegmann.epublib.epub;

import java.util.Collection;
import java.util.Enumeration;
import java.util.List;
import net.p414sf.jazzlib.ZipEntry;
import net.p414sf.jazzlib.ZipFile;
import nl.siegmann.epublib.domain.LazyResource;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.domain.Resources;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.CollectionUtil;
import nl.siegmann.epublib.util.ResourceUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes9.dex */
public class ResourcesLoader {

    /* JADX INFO: renamed from: a */
    private static final Logger f184275a = LoggerFactory.m165259i(ResourcesLoader.class);

    /* JADX INFO: renamed from: a */
    public static Resources m161882a(ZipFile zipFile, String str, List list) {
        Resources resources = new Resources();
        Enumeration enumerationM161715c = zipFile.m161715c();
        if (enumerationM161715c == null) {
            return resources;
        }
        while (enumerationM161715c.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) enumerationM161715c.nextElement();
            if (zipEntry != null && !zipEntry.m161698m()) {
                String strM161696i = zipEntry.m161696i();
                Resource lazyResource = m161883b(strM161696i, list) ? new LazyResource(zipFile.m161717f(), zipEntry.m161697l(), strM161696i) : ResourceUtil.m161892a(zipEntry, zipFile.m161716e(zipEntry));
                if (lazyResource.m161796e() == MediatypeService.f184276a) {
                    lazyResource.m161801k(str);
                }
                resources.m161811a(lazyResource);
            }
        }
        return resources;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m161883b(String str, Collection collection) {
        if (CollectionUtil.m161887a(collection)) {
            return false;
        }
        return collection.contains(MediatypeService.m161884a(str));
    }
}
