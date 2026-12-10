package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.utils.C12701f;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12681a implements C12684d.a {

    /* JADX INFO: renamed from: f */
    private static C12681a f94692f = new C12681a(new C12684d());

    /* JADX INFO: renamed from: a */
    protected C12701f f94693a = new C12701f();

    /* JADX INFO: renamed from: b */
    private Date f94694b;

    /* JADX INFO: renamed from: c */
    private boolean f94695c;

    /* JADX INFO: renamed from: d */
    private C12684d f94696d;

    /* JADX INFO: renamed from: e */
    private boolean f94697e;

    private C12681a(C12684d c12684d) {
        this.f94696d = c12684d;
    }

    /* JADX INFO: renamed from: a */
    public static C12681a m89484a() {
        return f94692f;
    }

    /* JADX INFO: renamed from: c */
    private void m89485c() {
        if (!this.f94695c || this.f94694b == null) {
            return;
        }
        Iterator<C12673a> it = C12683c.m89493c().m89494a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89559a(m89488b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89486a(@NonNull Context context) {
        if (this.f94695c) {
            return;
        }
        this.f94696d.m89502a(context);
        this.f94696d.m89503a(this);
        this.f94696d.m89506e();
        this.f94697e = this.f94696d.m89505c();
        this.f94695c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.C12684d.a
    /* JADX INFO: renamed from: a */
    public void mo89487a(boolean z2) {
        if (!this.f94697e && z2) {
            m89489d();
        }
        this.f94697e = z2;
    }

    /* JADX INFO: renamed from: b */
    public Date m89488b() {
        Date date = this.f94694b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m89489d() {
        Date dateM89606a = this.f94693a.m89606a();
        Date date = this.f94694b;
        if (date == null || dateM89606a.after(date)) {
            this.f94694b = dateM89606a;
            m89485c();
        }
    }
}
