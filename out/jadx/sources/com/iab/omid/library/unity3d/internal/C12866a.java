package com.iab.omid.library.unity3d.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.utils.C12886f;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12866a implements C12869d.a {

    /* JADX INFO: renamed from: f */
    private static C12866a f95191f = new C12866a(new C12869d());

    /* JADX INFO: renamed from: a */
    protected C12886f f95192a = new C12886f();

    /* JADX INFO: renamed from: b */
    private Date f95193b;

    /* JADX INFO: renamed from: c */
    private boolean f95194c;

    /* JADX INFO: renamed from: d */
    private C12869d f95195d;

    /* JADX INFO: renamed from: e */
    private boolean f95196e;

    private C12866a(C12869d c12869d) {
        this.f95195d = c12869d;
    }

    /* JADX INFO: renamed from: a */
    public static C12866a m90416a() {
        return f95191f;
    }

    /* JADX INFO: renamed from: c */
    private void m90417c() {
        if (!this.f95194c || this.f95193b == null) {
            return;
        }
        Iterator<C12858a> it = C12868c.m90425c().m90426a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90490a(m90420b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90418a(@NonNull Context context) {
        if (this.f95194c) {
            return;
        }
        this.f95195d.m90434a(context);
        this.f95195d.m90435a(this);
        this.f95195d.m90438e();
        this.f95196e = this.f95195d.m90437c();
        this.f95194c = true;
    }

    @Override // com.iab.omid.library.unity3d.internal.C12869d.a
    /* JADX INFO: renamed from: a */
    public void mo90419a(boolean z2) {
        if (!this.f95196e && z2) {
            m90421d();
        }
        this.f95196e = z2;
    }

    /* JADX INFO: renamed from: b */
    public Date m90420b() {
        Date date = this.f95193b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m90421d() {
        Date dateM90537a = this.f95192a.m90537a();
        Date date = this.f95193b;
        if (date == null || dateM90537a.after(date)) {
            this.f95193b = dateM90537a;
            m90417c();
        }
    }
}
