package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public static final ExtractorsFactory f75287a = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.d
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AbstractC9870e.m69458b();
        }
    };

    /* JADX INFO: renamed from: a */
    Extractor[] mo69324a(Uri uri, Map map);

    Extractor[] createExtractors();
}
