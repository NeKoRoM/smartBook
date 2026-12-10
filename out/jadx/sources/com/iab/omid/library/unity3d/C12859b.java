package com.iab.omid.library.unity3d;

import android.content.Context;
import com.iab.omid.library.unity3d.internal.C12866a;
import com.iab.omid.library.unity3d.internal.C12867b;
import com.iab.omid.library.unity3d.internal.C12871f;
import com.iab.omid.library.unity3d.internal.C12873h;
import com.iab.omid.library.unity3d.utils.C12881a;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12885e;
import com.iab.omid.library.unity3d.utils.C12887g;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.b */
/* JADX INFO: loaded from: classes11.dex */
public class C12859b {

    /* JADX INFO: renamed from: a */
    private boolean f95178a;

    /* JADX INFO: renamed from: b */
    private void m90395b(Context context) {
        C12887g.m90541a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    String m90396a() {
        return "1.4.9-Unity3d";
    }

    /* JADX INFO: renamed from: a */
    void m90397a(Context context) {
        m90395b(context);
        if (m90399b()) {
            return;
        }
        m90398a(true);
        C12873h.m90465c().m90466a(context);
        C12867b.m90422g().m90434a(context);
        C12881a.m90505a(context);
        C12883c.m90513a(context);
        C12885e.m90535a(context);
        C12871f.m90444b().m90446a(context);
        C12866a.m90416a().m90418a(context);
    }

    /* JADX INFO: renamed from: a */
    void m90398a(boolean z2) {
        this.f95178a = z2;
    }

    /* JADX INFO: renamed from: b */
    boolean m90399b() {
        return this.f95178a;
    }

    /* JADX INFO: renamed from: c */
    void m90400c() {
        C12887g.m90538a();
        C12866a.m90416a().m90421d();
    }
}
