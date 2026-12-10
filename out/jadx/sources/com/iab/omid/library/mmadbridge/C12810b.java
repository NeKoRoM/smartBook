package com.iab.omid.library.mmadbridge;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.C12817a;
import com.iab.omid.library.mmadbridge.internal.C12818b;
import com.iab.omid.library.mmadbridge.internal.C12823g;
import com.iab.omid.library.mmadbridge.internal.C12825i;
import com.iab.omid.library.mmadbridge.internal.C12826j;
import com.iab.omid.library.mmadbridge.utils.C12834a;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12838e;
import com.iab.omid.library.mmadbridge.utils.C12840g;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.b */
/* JADX INFO: loaded from: classes3.dex */
public class C12810b {

    /* JADX INFO: renamed from: a */
    private boolean f95042a;

    /* JADX INFO: renamed from: b */
    private void m90139b(Context context) {
        C12840g.m90302a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    String m90140a() {
        return "1.4.13-Mmadbridge";
    }

    /* JADX INFO: renamed from: a */
    void m90141a(Context context) {
        m90139b(context);
        if (m90143b()) {
            return;
        }
        m90142a(true);
        C12825i.m90217c().m90218a(context);
        C12818b.m90166g().m90178a(context);
        C12834a.m90264a(context);
        C12836c.m90272a(context);
        C12838e.m90296a(context);
        C12823g.m90195b().m90197a(context);
        C12817a.m90160a().m90162a(context);
        C12826j.m90224b().m90226a(context);
    }

    /* JADX INFO: renamed from: a */
    void m90142a(boolean z2) {
        this.f95042a = z2;
    }

    /* JADX INFO: renamed from: b */
    boolean m90143b() {
        return this.f95042a;
    }

    /* JADX INFO: renamed from: c */
    void m90144c() {
        C12840g.m90299a();
        C12817a.m90160a().m90165d();
    }
}
