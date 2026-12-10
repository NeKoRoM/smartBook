package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.utils.C12839f;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.a */
/* JADX INFO: loaded from: classes12.dex */
public class C12817a implements C12820d.a {

    /* JADX INFO: renamed from: f */
    private static C12817a f95055f = new C12817a(new C12820d());

    /* JADX INFO: renamed from: a */
    protected C12839f f95056a = new C12839f();

    /* JADX INFO: renamed from: b */
    private Date f95057b;

    /* JADX INFO: renamed from: c */
    private boolean f95058c;

    /* JADX INFO: renamed from: d */
    private C12820d f95059d;

    /* JADX INFO: renamed from: e */
    private boolean f95060e;

    private C12817a(C12820d c12820d) {
        this.f95059d = c12820d;
    }

    /* JADX INFO: renamed from: a */
    public static C12817a m90160a() {
        return f95055f;
    }

    /* JADX INFO: renamed from: c */
    private void m90161c() {
        if (!this.f95058c || this.f95057b == null) {
            return;
        }
        Iterator<C12809a> it = C12819c.m90169c().m90170a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m90248a(m90164b());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90162a(@NonNull Context context) {
        if (this.f95058c) {
            return;
        }
        this.f95059d.m90178a(context);
        this.f95059d.m90179a(this);
        this.f95059d.m90182e();
        this.f95060e = this.f95059d.m90181c();
        this.f95058c = true;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C12820d.a
    /* JADX INFO: renamed from: a */
    public void mo90163a(boolean z2) {
        if (!this.f95060e && z2) {
            m90165d();
        }
        this.f95060e = z2;
    }

    /* JADX INFO: renamed from: b */
    public Date m90164b() {
        Date date = this.f95057b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m90165d() {
        Date dateM90298a = this.f95056a.m90298a();
        Date date = this.f95057b;
        if (date == null || dateM90298a.after(date)) {
            this.f95057b = dateM90298a;
            m90161c();
        }
    }
}
