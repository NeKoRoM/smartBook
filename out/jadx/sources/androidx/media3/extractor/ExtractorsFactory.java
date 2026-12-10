package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public static final ExtractorsFactory f44030a = new ExtractorsFactory() { // from class: androidx.media3.extractor.e
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AbstractC3082f.m37408b();
        }
    };

    /* JADX INFO: renamed from: a */
    Extractor[] mo36365a(Uri uri, Map map);

    Extractor[] createExtractors();
}
