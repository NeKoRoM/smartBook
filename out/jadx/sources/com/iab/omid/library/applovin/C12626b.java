package com.iab.omid.library.applovin;

import android.content.Context;
import com.iab.omid.library.applovin.internal.C12633a;
import com.iab.omid.library.applovin.internal.C12634b;
import com.iab.omid.library.applovin.internal.C12639g;
import com.iab.omid.library.applovin.internal.C12641i;
import com.iab.omid.library.applovin.utils.C12649a;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12653e;
import com.iab.omid.library.applovin.utils.C12655g;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.b */
/* JADX INFO: loaded from: classes14.dex */
public class C12626b {

    /* JADX INFO: renamed from: a */
    private boolean f94549a;

    /* JADX INFO: renamed from: b */
    private void m89219b(Context context) {
        C12655g.m89373a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    String m89220a() {
        return "1.4.12-Applovin";
    }

    /* JADX INFO: renamed from: a */
    void m89221a(Context context) {
        m89219b(context);
        if (m89223b()) {
            return;
        }
        m89222a(true);
        C12641i.m89296c().m89297a(context);
        C12634b.m89246g().m89258a(context);
        C12649a.m89336a(context);
        C12651c.m89344a(context);
        C12653e.m89367a(context);
        C12639g.m89275b().m89277a(context);
        C12633a.m89240a().m89242a(context);
    }

    /* JADX INFO: renamed from: a */
    void m89222a(boolean z2) {
        this.f94549a = z2;
    }

    /* JADX INFO: renamed from: b */
    boolean m89223b() {
        return this.f94549a;
    }

    /* JADX INFO: renamed from: c */
    void m89224c() {
        C12655g.m89370a();
        C12633a.m89240a().m89245d();
    }
}
