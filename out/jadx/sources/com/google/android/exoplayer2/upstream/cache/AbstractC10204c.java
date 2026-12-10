package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.c */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC10204c {
    /* JADX INFO: renamed from: a */
    public static long m73558a(ContentMetadata contentMetadata) {
        return contentMetadata.get("exo_len", -1L);
    }

    /* JADX INFO: renamed from: b */
    public static Uri m73559b(ContentMetadata contentMetadata) {
        String str = contentMetadata.get("exo_redir", (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
