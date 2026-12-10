package com.iab.omid.library.bytedance2.internal;

import android.annotation.SuppressLint;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.b */
/* JADX INFO: loaded from: classes7.dex */
public class C12682b extends C12684d {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C12682b f94698d = new C12682b();

    private C12682b() {
    }

    /* JADX INFO: renamed from: g */
    public static C12682b m89490g() {
        return f94698d;
    }

    @Override // com.iab.omid.library.bytedance2.internal.C12684d
    /* JADX INFO: renamed from: b */
    public void mo89491b(boolean z2) {
        Iterator<C12673a> it = C12683c.m89493c().m89496b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89561a(z2);
        }
    }

    @Override // com.iab.omid.library.bytedance2.internal.C12684d
    /* JADX INFO: renamed from: d */
    public boolean mo89492d() {
        Iterator<C12673a> it = C12683c.m89493c().m89494a().iterator();
        while (it.hasNext()) {
            View viewM89452c = it.next().m89452c();
            if (viewM89452c != null && viewM89452c.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
