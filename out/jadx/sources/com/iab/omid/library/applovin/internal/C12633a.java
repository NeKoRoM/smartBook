package com.iab.omid.library.applovin.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.utils.C12654f;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.a */
/* JADX INFO: loaded from: classes12.dex */
public class C12633a implements C12636d.a {

    /* JADX INFO: renamed from: f */
    private static C12633a f94562f = new C12633a(new C12636d());

    /* JADX INFO: renamed from: a */
    protected C12654f f94563a = new C12654f();

    /* JADX INFO: renamed from: b */
    private Date f94564b;

    /* JADX INFO: renamed from: c */
    private boolean f94565c;

    /* JADX INFO: renamed from: d */
    private C12636d f94566d;

    /* JADX INFO: renamed from: e */
    private boolean f94567e;

    private C12633a(C12636d c12636d) {
        this.f94566d = c12636d;
    }

    /* JADX INFO: renamed from: a */
    public static C12633a m89240a() {
        return f94562f;
    }

    /* JADX INFO: renamed from: c */
    private void m89241c() {
        if (!this.f94565c || this.f94564b == null) {
            return;
        }
        Iterator<C12625a> it = C12635c.m89249c().m89250a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89321a(m89244b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89242a(@NonNull Context context) {
        if (this.f94565c) {
            return;
        }
        this.f94566d.m89258a(context);
        this.f94566d.m89259a(this);
        this.f94566d.m89262e();
        this.f94567e = this.f94566d.m89261c();
        this.f94565c = true;
    }

    @Override // com.iab.omid.library.applovin.internal.C12636d.a
    /* JADX INFO: renamed from: a */
    public void mo89243a(boolean z2) {
        if (!this.f94567e && z2) {
            m89245d();
        }
        this.f94567e = z2;
    }

    /* JADX INFO: renamed from: b */
    public Date m89244b() {
        Date date = this.f94564b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m89245d() {
        Date dateM89369a = this.f94563a.m89369a();
        Date date = this.f94564b;
        if (date == null || dateM89369a.after(date)) {
            this.f94564b = dateM89369a;
            m89241c();
        }
    }
}
