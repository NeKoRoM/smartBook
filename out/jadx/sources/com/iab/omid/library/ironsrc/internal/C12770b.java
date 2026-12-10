package com.iab.omid.library.ironsrc.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.b */
/* JADX INFO: loaded from: classes10.dex */
public class C12770b extends C12772d {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12770b f94937d = new C12770b();

    private C12770b() {
    }

    /* JADX INFO: renamed from: g */
    public static C12770b m89934g() {
        return f94937d;
    }

    @Override // com.iab.omid.library.ironsrc.internal.C12772d
    /* JADX INFO: renamed from: b */
    public void mo89935b(boolean z2) {
        Iterator<C12761a> it = C12771c.m89937c().m89940b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90005a(z2);
        }
    }

    @Override // com.iab.omid.library.ironsrc.internal.C12772d
    /* JADX INFO: renamed from: d */
    public boolean mo89936d() {
        Iterator<C12761a> it = C12771c.m89937c().m89938a().iterator();
        while (it.hasNext()) {
            View viewM89896c = it.next().m89896c();
            if (viewM89896c != null && viewM89896c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
