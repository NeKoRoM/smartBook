package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.e */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC9870e {
    static {
        ExtractorsFactory extractorsFactory = ExtractorsFactory.f75287a;
    }

    /* JADX INFO: renamed from: a */
    public static Extractor[] m69457a(ExtractorsFactory extractorsFactory, Uri uri, Map map) {
        return extractorsFactory.createExtractors();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m69458b() {
        return new Extractor[0];
    }
}
