package androidx.media3.datasource.cache;

import android.net.Uri;

/* JADX INFO: renamed from: androidx.media3.datasource.cache.c */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC2563c {
    /* JADX INFO: renamed from: a */
    public static long m33347a(ContentMetadata contentMetadata) {
        return contentMetadata.get("exo_len", -1L);
    }

    /* JADX INFO: renamed from: b */
    public static Uri m33348b(ContentMetadata contentMetadata) {
        String str = contentMetadata.get("exo_redir", (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
