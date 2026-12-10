package com.iab.omid.library.mmadbridge.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.b */
/* JADX INFO: loaded from: classes.dex */
public class C12818b extends C12820d {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12818b f95061d = new C12818b();

    private C12818b() {
    }

    /* JADX INFO: renamed from: g */
    public static C12818b m90166g() {
        return f95061d;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C12820d
    /* JADX INFO: renamed from: b */
    public void mo90167b(boolean z2) {
        Iterator<C12809a> it = C12819c.m90169c().m90172b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90250a(z2);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C12820d
    /* JADX INFO: renamed from: d */
    public boolean mo90168d() {
        Iterator<C12809a> it = C12819c.m90169c().m90170a().iterator();
        while (it.hasNext()) {
            View viewM90128c = it.next().m90128c();
            if (viewM90128c != null && viewM90128c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
