package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class DefaultContentMetadata implements ContentMetadata {

    /* JADX INFO: renamed from: c */
    public static final DefaultContentMetadata f40286c = new DefaultContentMetadata(Collections.emptyMap());

    /* JADX INFO: renamed from: a */
    private int f40287a;

    /* JADX INFO: renamed from: b */
    private final Map f40288b;

    public DefaultContentMetadata(Map map) {
        this.f40288b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    private static void m33312a(HashMap map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), m33314e(entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: b */
    private static Map m33313b(Map map, ContentMetadataMutations contentMetadataMutations) {
        HashMap map2 = new HashMap(map);
        m33316g(map2, contentMetadataMutations.m33308c());
        m33312a(map2, contentMetadataMutations.m33307b());
        return map2;
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m33314e(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charsets.f85968c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: f */
    private static boolean m33315f(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static void m33316g(HashMap map, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            map.remove(list.get(i3));
        }
    }

    /* JADX INFO: renamed from: c */
    public DefaultContentMetadata m33317c(ContentMetadataMutations contentMetadataMutations) {
        Map mapM33313b = m33313b(this.f40288b, contentMetadataMutations);
        return m33315f(this.f40288b, mapM33313b) ? this : new DefaultContentMetadata(mapM33313b);
    }

    /* JADX INFO: renamed from: d */
    public Set m33318d() {
        return this.f40288b.entrySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DefaultContentMetadata.class != obj.getClass()) {
            return false;
        }
        return m33315f(this.f40288b, ((DefaultContentMetadata) obj).f40288b);
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final long get(String str, long j3) {
        byte[] bArr = (byte[]) this.f40288b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j3;
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final String get(String str, String str2) {
        byte[] bArr = (byte[]) this.f40288b.get(str);
        return bArr != null ? new String(bArr, Charsets.f85968c) : str2;
    }

    public int hashCode() {
        if (this.f40287a == 0) {
            int iHashCode = 0;
            for (Map.Entry entry : this.f40288b.entrySet()) {
                iHashCode += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f40287a = iHashCode;
        }
        return this.f40287a;
    }
}
