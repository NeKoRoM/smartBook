package com.yandex.mobile.ads.impl;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a8 */
/* JADX INFO: loaded from: classes.dex */
public final class C21252a8 {

    /* JADX INFO: renamed from: a */
    private final ha1 f149822a;

    /* JADX INFO: renamed from: b */
    private final WebView f149823b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f149824c;

    /* JADX INFO: renamed from: d */
    private final HashMap f149825d;

    /* JADX INFO: renamed from: e */
    private final String f149826e;

    /* JADX INFO: renamed from: f */
    private final String f149827f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f149828g;

    /* JADX INFO: renamed from: h */
    private final EnumC21315b8 f149829h;

    private C21252a8(ha1 ha1Var, String str, List list) {
        EnumC21315b8 enumC21315b8 = EnumC21315b8.f150230d;
        ArrayList arrayList = new ArrayList();
        this.f149824c = arrayList;
        this.f149825d = new HashMap();
        this.f149822a = ha1Var;
        this.f149823b = null;
        this.f149826e = str;
        this.f149829h = enumC21315b8;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n32 n32Var = (n32) it.next();
                this.f149825d.put(UUID.randomUUID().toString(), n32Var);
            }
        }
        this.f149828g = null;
        this.f149827f = null;
    }

    /* JADX INFO: renamed from: a */
    public static C21252a8 m133854a(ha1 ha1Var, String str, List list) {
        if (list != null) {
            return new C21252a8(ha1Var, str, list);
        }
        throw new IllegalArgumentException("VerificationScriptResources is null");
    }

    /* JADX INFO: renamed from: a */
    public final EnumC21315b8 m133855a() {
        return this.f149829h;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m133856b() {
        return this.f149828g;
    }

    /* JADX INFO: renamed from: c */
    public final String m133857c() {
        return this.f149827f;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, n32> m133858d() {
        return Collections.unmodifiableMap(this.f149825d);
    }

    /* JADX INFO: renamed from: e */
    public final String m133859e() {
        return this.f149826e;
    }

    /* JADX INFO: renamed from: f */
    public final ha1 m133860f() {
        return this.f149822a;
    }

    /* JADX INFO: renamed from: g */
    public final List<n32> m133861g() {
        return Collections.unmodifiableList(this.f149824c);
    }

    /* JADX INFO: renamed from: h */
    public final WebView m133862h() {
        return this.f149823b;
    }
}
