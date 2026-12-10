package nl.siegmann.epublib.domain;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.IOUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes3.dex */
public class LazyResource extends Resource {

    /* JADX INFO: renamed from: l */
    private static final Logger f183987l = LoggerFactory.m165259i(LazyResource.class);

    /* JADX INFO: renamed from: j */
    private String f183988j;

    /* JADX INFO: renamed from: k */
    private long f183989k;

    public LazyResource(String str, long j3, String str2) {
        super(null, null, str2, MediatypeService.m161884a(str2));
        this.f183988j = str;
        this.f183989k = j3;
    }

    /* JADX INFO: renamed from: n */
    private InputStream m161768n() throws IOException {
        ZipFile zipFile = new ZipFile(this.f183988j);
        ZipEntry entry = zipFile.getEntry(this.f184247f);
        if (entry != null) {
            return new ResourceInputStream(zipFile.getInputStream(entry), zipFile);
        }
        zipFile.close();
        throw new IllegalStateException("Cannot find entry " + this.f184247f + " in epub file " + this.f183988j);
    }

    @Override // nl.siegmann.epublib.domain.Resource
    /* JADX INFO: renamed from: a */
    public byte[] mo161769a() throws IOException {
        if (this.f184250i == null) {
            f183987l.mo165240b("Initializing lazy resource " + this.f183988j + "#" + m161793b());
            InputStream inputStreamM161768n = m161768n();
            byte[] bArrM161891d = IOUtil.m161891d(inputStreamM161768n, (int) this.f183989k);
            if (bArrM161891d == null) {
                throw new IOException("Could not load the contents of entry " + m161793b() + " from epub file " + this.f183988j);
            }
            this.f184250i = bArrM161891d;
            inputStreamM161768n.close();
        }
        return this.f184250i;
    }
}
