package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.C12681a;
import com.iab.omid.library.bytedance2.internal.C12682b;
import com.iab.omid.library.bytedance2.internal.C12686f;
import com.iab.omid.library.bytedance2.internal.C12688h;
import com.iab.omid.library.bytedance2.utils.C12696a;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12700e;
import com.iab.omid.library.bytedance2.utils.C12702g;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.b */
/* JADX INFO: loaded from: classes2.dex */
public class C12674b {

    /* JADX INFO: renamed from: a */
    private boolean f94679a;

    /* JADX INFO: renamed from: b */
    private void m89463b(Context context) {
        C12702g.m89610a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    String m89464a() {
        return "1.4.4-Bytedance2";
    }

    /* JADX INFO: renamed from: a */
    void m89465a(Context context) {
        m89463b(context);
        if (m89467b()) {
            return;
        }
        m89466a(true);
        C12688h.m89534c().m89535a(context);
        C12682b.m89490g().m89502a(context);
        C12696a.m89574a(context);
        C12698c.m89582a(context);
        C12700e.m89604a(context);
        C12686f.m89512b().m89514a(context);
        C12681a.m89484a().m89486a(context);
    }

    /* JADX INFO: renamed from: a */
    void m89466a(boolean z2) {
        this.f94679a = z2;
    }

    /* JADX INFO: renamed from: b */
    boolean m89467b() {
        return this.f94679a;
    }

    /* JADX INFO: renamed from: c */
    void m89468c() {
        C12702g.m89607a();
        C12681a.m89484a().m89489d();
    }
}
