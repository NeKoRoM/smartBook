package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sp */
/* JADX INFO: loaded from: classes12.dex */
public final class C22456sp {

    /* JADX INFO: renamed from: a */
    private final HashMap f158416a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final ArrayList f158417b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static void m140796a(C22456sp c22456sp, long j3) {
        c22456sp.f158416a.put("exo_len", Long.valueOf(j3));
        c22456sp.f158417b.remove("exo_len");
    }

    /* JADX INFO: renamed from: a */
    public static void m140797a(C22456sp c22456sp, @Nullable Uri uri) {
        if (uri == null) {
            c22456sp.f158417b.add("exo_redir");
            c22456sp.f158416a.remove("exo_redir");
            return;
        }
        String string = uri.toString();
        HashMap map = c22456sp.f158416a;
        string.getClass();
        map.put("exo_redir", string);
        c22456sp.f158417b.remove("exo_redir");
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m140798a() {
        HashMap map = new HashMap(this.f158416a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m140799b() {
        return Collections.unmodifiableList(new ArrayList(this.f158417b));
    }
}
