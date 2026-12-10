package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.applovin.adsession.C12625a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12634b extends C12636d {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12634b f94568d = new C12634b();

    private C12634b() {
    }

    /* JADX INFO: renamed from: g */
    public static C12634b m89246g() {
        return f94568d;
    }

    @Override // com.iab.omid.library.applovin.internal.C12636d
    /* JADX INFO: renamed from: b */
    public void mo89247b(boolean z2) {
        Iterator<C12625a> it = C12635c.m89249c().m89252b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89323a(z2);
        }
    }

    @Override // com.iab.omid.library.applovin.internal.C12636d
    /* JADX INFO: renamed from: d */
    public boolean mo89248d() {
        Iterator<C12625a> it = C12635c.m89249c().m89250a().iterator();
        while (it.hasNext()) {
            View viewM89208c = it.next().m89208c();
            if (viewM89208c != null && viewM89208c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
