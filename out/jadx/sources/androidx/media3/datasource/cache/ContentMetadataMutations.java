package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public class ContentMetadataMutations {

    /* JADX INFO: renamed from: a */
    private final Map f40284a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final List f40285b = new ArrayList();

    /* JADX INFO: renamed from: a */
    private ContentMetadataMutations m33304a(String str, Object obj) {
        this.f40284a.put((String) Assertions.m32644e(str), Assertions.m32644e(obj));
        this.f40285b.remove(str);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public static ContentMetadataMutations m33305g(ContentMetadataMutations contentMetadataMutations, long j3) {
        return contentMetadataMutations.m33310e("exo_len", j3);
    }

    /* JADX INFO: renamed from: h */
    public static ContentMetadataMutations m33306h(ContentMetadataMutations contentMetadataMutations, Uri uri) {
        return uri == null ? contentMetadataMutations.m33309d("exo_redir") : contentMetadataMutations.m33311f("exo_redir", uri.toString());
    }

    /* JADX INFO: renamed from: b */
    public Map m33307b() {
        HashMap map = new HashMap(this.f40284a);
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
    public List m33308c() {
        return Collections.unmodifiableList(new ArrayList(this.f40285b));
    }

    /* JADX INFO: renamed from: d */
    public ContentMetadataMutations m33309d(String str) {
        this.f40285b.add(str);
        this.f40284a.remove(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public ContentMetadataMutations m33310e(String str, long j3) {
        return m33304a(str, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: f */
    public ContentMetadataMutations m33311f(String str, String str2) {
        return m33304a(str, str2);
    }
}
