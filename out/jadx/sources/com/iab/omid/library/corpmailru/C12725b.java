package com.iab.omid.library.corpmailru;

import android.content.Context;
import com.iab.omid.library.corpmailru.p204b.C12727b;
import com.iab.omid.library.corpmailru.p204b.C12729d;
import com.iab.omid.library.corpmailru.p204b.C12731f;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12741e;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b */
/* JADX INFO: loaded from: classes9.dex */
public class C12725b {

    /* JADX INFO: renamed from: a */
    private boolean f94809a;

    /* JADX INFO: renamed from: b */
    private void m89705b(Context context) {
        C12741e.m89796a(context, "Application Context cannot be null");
    }

    /* JADX INFO: renamed from: a */
    public String m89706a() {
        return "1.3.20-Corpmailru";
    }

    /* JADX INFO: renamed from: a */
    public void m89707a(Context context) {
        m89705b(context);
        if (m89709b()) {
            return;
        }
        m89708a(true);
        C12731f.m89750a().m89752a(context);
        C12727b.m89717a().m89720a(context);
        C12738b.m89776a(context);
        C12729d.m89730a().m89731a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m89708a(boolean z2) {
        this.f94809a = z2;
    }

    /* JADX INFO: renamed from: b */
    public boolean m89709b() {
        return this.f94809a;
    }
}
