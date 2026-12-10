package com.yandex.mobile.ads.impl;

import com.json.C13832nb;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bm */
/* JADX INFO: loaded from: classes3.dex */
public final class C21353bm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150476a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Map<String, String> f150477b;

    public C21353bm(@NotNull String scheme, @NotNull Map<String, String> authParams) {
        String lowerCase;
        Intrinsics.m151744j(scheme, "scheme");
        Intrinsics.m151744j(authParams, "authParams");
        this.f150476a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale US = Locale.US;
                Intrinsics.m151743i(US, "US");
                lowerCase = key.toLowerCase(US);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.m151743i(mapUnmodifiableMap, "unmodifiableMap(...)");
        this.f150477b = mapUnmodifiableMap;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Charset m134533a() {
        String str = this.f150477b.get(C13832nb.f102271M);
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                Intrinsics.m151743i(charsetForName, "forName(...)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        Intrinsics.m151743i(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m134534b() {
        return this.f150477b.get("realm");
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m134535c() {
        return this.f150476a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C21353bm) {
            C21353bm c21353bm = (C21353bm) obj;
            if (Intrinsics.m151739e(c21353bm.f150476a, this.f150476a) && Intrinsics.m151739e(c21353bm.f150477b, this.f150477b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f150477b.hashCode() + C22159o3.m139341a(this.f150476a, 899, 31);
    }

    @NotNull
    public final String toString() {
        return this.f150476a + " authParams=" + this.f150477b;
    }
}
