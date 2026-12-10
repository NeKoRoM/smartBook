package com.iab.omid.library.unity3d.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.unity3d.adsession.C12858a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.b */
/* JADX INFO: loaded from: classes.dex */
public class C12867b extends C12869d {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12867b f95197d = new C12867b();

    private C12867b() {
    }

    /* JADX INFO: renamed from: g */
    public static C12867b m90422g() {
        return f95197d;
    }

    @Override // com.iab.omid.library.unity3d.internal.C12869d
    /* JADX INFO: renamed from: b */
    public void mo90423b(boolean z2) {
        Iterator<C12858a> it = C12868c.m90425c().m90428b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90492a(z2);
        }
    }

    @Override // com.iab.omid.library.unity3d.internal.C12869d
    /* JADX INFO: renamed from: d */
    public boolean mo90424d() {
        Iterator<C12858a> it = C12868c.m90425c().m90426a().iterator();
        while (it.hasNext()) {
            View viewM90384c = it.next().m90384c();
            if (viewM90384c != null && viewM90384c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
