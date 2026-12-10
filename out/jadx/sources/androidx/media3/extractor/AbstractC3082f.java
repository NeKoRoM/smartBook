package androidx.media3.extractor;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: androidx.media3.extractor.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3082f {
    static {
        ExtractorsFactory extractorsFactory = ExtractorsFactory.f44030a;
    }

    /* JADX INFO: renamed from: a */
    public static Extractor[] m37407a(ExtractorsFactory extractorsFactory, Uri uri, Map map) {
        return extractorsFactory.createExtractors();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m37408b() {
        return new Extractor[0];
    }
}
