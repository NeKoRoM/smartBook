package nl.siegmann.epublib.epub;

import java.util.Comparator;
import nl.siegmann.epublib.domain.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes9.dex */
public class PackageDocumentWriter extends PackageDocumentBase {

    /* JADX INFO: renamed from: a */
    private static final Logger f184274a = LoggerFactory.m165259i(PackageDocumentWriter.class);

    /* JADX INFO: renamed from: nl.siegmann.epublib.epub.PackageDocumentWriter$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C253711 implements Comparator<Resource> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Resource resource, Resource resource2) {
            return resource.m161794c().compareToIgnoreCase(resource2.m161794c());
        }
    }
}
