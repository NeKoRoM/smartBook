package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ContentMetadataMutations {

    /* JADX INFO: renamed from: a */
    private final Map f80321a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final List f80322b = new ArrayList();

    /* JADX INFO: renamed from: a */
    private ContentMetadataMutations m73515a(String str, Object obj) {
        this.f80321a.put((String) Assertions.m73586e(str), Assertions.m73586e(obj));
        this.f80322b.remove(str);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public static ContentMetadataMutations m73516g(ContentMetadataMutations contentMetadataMutations, long j3) {
        return contentMetadataMutations.m73521e("exo_len", j3);
    }

    /* JADX INFO: renamed from: h */
    public static ContentMetadataMutations m73517h(ContentMetadataMutations contentMetadataMutations, Uri uri) {
        return uri == null ? contentMetadataMutations.m73520d("exo_redir") : contentMetadataMutations.m73522f("exo_redir", uri.toString());
    }

    /* JADX INFO: renamed from: b */
    public Map m73518b() {
        HashMap map = new HashMap(this.f80321a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: c */
    public List m73519c() {
        return Collections.unmodifiableList(new ArrayList(this.f80322b));
    }

    /* JADX INFO: renamed from: d */
    public ContentMetadataMutations m73520d(String str) {
        this.f80322b.add(str);
        this.f80321a.remove(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public ContentMetadataMutations m73521e(String str, long j3) {
        return m73515a(str, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: f */
    public ContentMetadataMutations m73522f(String str, String str2) {
        return m73515a(str, str2);
    }
}
