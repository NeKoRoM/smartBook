package com.iab.omid.library.ironsrc;

import android.content.Context;
import com.iab.omid.library.ironsrc.internal.C12769a;
import com.iab.omid.library.ironsrc.internal.C12770b;
import com.iab.omid.library.ironsrc.internal.C12774f;
import com.iab.omid.library.ironsrc.internal.C12776h;
import com.iab.omid.library.ironsrc.utils.C12784a;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12788e;
import com.iab.omid.library.ironsrc.utils.C12790g;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.b */
/* JADX INFO: loaded from: classes13.dex */
public class C12762b {

    /* JADX INFO: renamed from: a */
    private boolean f94918a;

    /* JADX INFO: renamed from: b */
    private void m89907b(Context context) {
        C12790g.m90054a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    String m89908a() {
        return "1.4.2-Ironsrc";
    }

    /* JADX INFO: renamed from: a */
    void m89909a(Context context) {
        m89907b(context);
        if (m89911b()) {
            return;
        }
        m89910a(true);
        C12776h.m89978c().m89979a(context);
        C12770b.m89934g().m89946a(context);
        C12784a.m90018a(context);
        C12786c.m90026a(context);
        C12788e.m90048a(context);
        C12774f.m89956b().m89958a(context);
        C12769a.m89928a().m89930a(context);
    }

    /* JADX INFO: renamed from: a */
    void m89910a(boolean z2) {
        this.f94918a = z2;
    }

    /* JADX INFO: renamed from: b */
    boolean m89911b() {
        return this.f94918a;
    }

    /* JADX INFO: renamed from: c */
    void m89912c() {
        C12790g.m90051a();
        C12769a.m89928a().m89933d();
    }
}
