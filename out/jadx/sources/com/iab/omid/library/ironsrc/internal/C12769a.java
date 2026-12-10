package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.utils.C12789f;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.a */
/* JADX INFO: loaded from: classes9.dex */
public class C12769a implements C12772d.a {

    /* JADX INFO: renamed from: f */
    private static C12769a f94931f = new C12769a(new C12772d());

    /* JADX INFO: renamed from: a */
    protected C12789f f94932a = new C12789f();

    /* JADX INFO: renamed from: b */
    private Date f94933b;

    /* JADX INFO: renamed from: c */
    private boolean f94934c;

    /* JADX INFO: renamed from: d */
    private C12772d f94935d;

    /* JADX INFO: renamed from: e */
    private boolean f94936e;

    private C12769a(C12772d c12772d) {
        this.f94935d = c12772d;
    }

    /* JADX INFO: renamed from: a */
    public static C12769a m89928a() {
        return f94931f;
    }

    /* JADX INFO: renamed from: c */
    private void m89929c() {
        if (!this.f94934c || this.f94933b == null) {
            return;
        }
        Iterator<C12761a> it = C12771c.m89937c().m89938a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90003a(m89932b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89930a(@NonNull Context context) {
        if (this.f94934c) {
            return;
        }
        this.f94935d.m89946a(context);
        this.f94935d.m89947a(this);
        this.f94935d.m89950e();
        this.f94936e = this.f94935d.m89949c();
        this.f94934c = true;
    }

    @Override // com.iab.omid.library.ironsrc.internal.C12772d.a
    /* JADX INFO: renamed from: a */
    public void mo89931a(boolean z2) {
        if (!this.f94936e && z2) {
            m89933d();
        }
        this.f94936e = z2;
    }

    /* JADX INFO: renamed from: b */
    public Date m89932b() {
        Date date = this.f94933b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m89933d() {
        Date dateM90050a = this.f94932a.m90050a();
        Date date = this.f94933b;
        if (date == null || dateM90050a.after(date)) {
            this.f94933b = dateM90050a;
            m89929c();
        }
    }
}
