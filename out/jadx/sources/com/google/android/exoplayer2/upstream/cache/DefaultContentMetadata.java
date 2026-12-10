package com.google.android.exoplayer2.upstream.cache;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class DefaultContentMetadata implements ContentMetadata {

    /* JADX INFO: renamed from: c */
    public static final DefaultContentMetadata f80323c = new DefaultContentMetadata(Collections.emptyMap());

    /* JADX INFO: renamed from: a */
    private int f80324a;

    /* JADX INFO: renamed from: b */
    private final Map f80325b;

    public DefaultContentMetadata(Map map) {
        this.f80325b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    private static void m73523a(HashMap map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), m73525e(entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: b */
    private static Map m73524b(Map map, ContentMetadataMutations contentMetadataMutations) {
        HashMap map2 = new HashMap(map);
        m73527g(map2, contentMetadataMutations.m73519c());
        m73523a(map2, contentMetadataMutations.m73518b());
        return map2;
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m73525e(Object obj) {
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
    private static boolean m73526f(Map map, Map map2) {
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
    private static void m73527g(HashMap map, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            map.remove(list.get(i3));
        }
    }

    /* JADX INFO: renamed from: c */
    public DefaultContentMetadata m73528c(ContentMetadataMutations contentMetadataMutations) {
        Map mapM73524b = m73524b(this.f80325b, contentMetadataMutations);
        return m73526f(this.f80325b, mapM73524b) ? this : new DefaultContentMetadata(mapM73524b);
    }

    /* JADX INFO: renamed from: d */
    public Set m73529d() {
        return this.f80325b.entrySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DefaultContentMetadata.class != obj.getClass()) {
            return false;
        }
        return m73526f(this.f80325b, ((DefaultContentMetadata) obj).f80325b);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    public final long get(String str, long j3) {
        byte[] bArr = (byte[]) this.f80325b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j3;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    public final String get(String str, String str2) {
        byte[] bArr = (byte[]) this.f80325b.get(str);
        return bArr != null ? new String(bArr, Charsets.f85968c) : str2;
    }

    public int hashCode() {
        if (this.f80324a == 0) {
            int iHashCode = 0;
            for (Map.Entry entry : this.f80325b.entrySet()) {
                iHashCode += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f80324a = iHashCode;
        }
        return this.f80324a;
    }
}
