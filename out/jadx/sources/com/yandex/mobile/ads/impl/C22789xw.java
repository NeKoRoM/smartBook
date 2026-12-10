package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xw */
/* JADX INFO: loaded from: classes10.dex */
public final class C22789xw {

    /* JADX INFO: renamed from: c */
    public static final C22789xw f161082c = new C22789xw(Collections.emptyMap());

    /* JADX INFO: renamed from: a */
    private int f161083a;

    /* JADX INFO: renamed from: b */
    private final Map<String, byte[]> f161084b;

    public C22789xw() {
        this(Collections.emptyMap());
    }

    public C22789xw(Map<String, byte[]> map) {
        this.f161084b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public final C22789xw m142875a(C22456sp c22456sp) {
        byte[] bytes;
        HashMap map = new HashMap(this.f161084b);
        List<String> listM140799b = c22456sp.m140799b();
        for (int i3 = 0; i3 < listM140799b.size(); i3++) {
            map.remove(listM140799b.get(i3));
        }
        for (Map.Entry<String, Object> entry : c22456sp.m140798a().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                bytes = ByteBuffer.allocate(8).putLong(((Long) value).longValue()).array();
            } else if (value instanceof String) {
                bytes = ((String) value).getBytes(C21557em.f152019c);
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalArgumentException();
                }
                bytes = (byte[]) value;
            }
            map.put(key, bytes);
        }
        Map<String, byte[]> map2 = this.f161084b;
        if (map2.size() == map.size()) {
            for (Map.Entry<String, byte[]> entry2 : map2.entrySet()) {
                if (!Arrays.equals(entry2.getValue(), (byte[]) map.get(entry2.getKey()))) {
                }
            }
            return this;
        }
        return new C22789xw(map);
    }

    /* JADX INFO: renamed from: a */
    public final Set<Map.Entry<String, byte[]>> m142876a() {
        return this.f161084b.entrySet();
    }

    /* JADX INFO: renamed from: b */
    public final long m142877b() {
        byte[] bArr = this.f161084b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m142878c() {
        byte[] bArr = this.f161084b.get("exo_redir");
        if (bArr != null) {
            return new String(bArr, C21557em.f152019c);
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C22789xw.class != obj.getClass()) {
            return false;
        }
        Map<String, byte[]> map = this.f161084b;
        Map<String, byte[]> map2 = ((C22789xw) obj).f161084b;
        if (map.size() == map2.size()) {
            for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f161083a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f161084b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f161083a = iHashCode;
        }
        return this.f161083a;
    }
}
