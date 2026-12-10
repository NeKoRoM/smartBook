package com.applovin.impl.sdk;

import com.applovin.impl.C4407go;
import com.applovin.impl.C5097sj;
import com.applovin.impl.InterfaceC4465i8;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.applovin.impl.sdk.b */
/* JADX INFO: loaded from: classes11.dex */
public class C4994b {

    /* JADX INFO: renamed from: a */
    private final C5018j f58197a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f58198b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f58199c;

    /* JADX INFO: renamed from: d */
    private C4407go f58200d;

    private C4994b(InterfaceC4465i8 interfaceC4465i8, C4958a.a aVar, C5018j c5018j) {
        this.f58198b = new WeakReference(interfaceC4465i8);
        this.f58199c = new WeakReference(aVar);
        this.f58197a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    public static C4994b m51809a(InterfaceC4465i8 interfaceC4465i8, C4958a.a aVar, C5018j c5018j) {
        C4994b c4994b = new C4994b(interfaceC4465i8, aVar, c5018j);
        c4994b.m51813a(interfaceC4465i8.getTimeToLiveMillis());
        return c4994b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m51811c() {
        m51815d();
        this.f58197a.m52056f().m51609a(this);
    }

    /* JADX INFO: renamed from: a */
    public void m51812a() {
        C4407go c4407go = this.f58200d;
        if (c4407go != null) {
            c4407go.m48325a();
            this.f58200d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51813a(long j3) {
        m51812a();
        if (((Boolean) this.f58197a.m52027a(C5097sj.f58921c1)).booleanValue() || !this.f58197a.m52055e0().isApplicationPaused()) {
            this.f58200d = C4407go.m48314a(j3, this.f58197a, new Runnable() { // from class: com.applovin.impl.sdk.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58137b.m51811c();
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4465i8 m51814b() {
        return (InterfaceC4465i8) this.f58198b.get();
    }

    /* JADX INFO: renamed from: d */
    public void m51815d() {
        m51812a();
        InterfaceC4465i8 interfaceC4465i8M51814b = m51814b();
        if (interfaceC4465i8M51814b == null) {
            return;
        }
        interfaceC4465i8M51814b.setExpired();
        C4958a.a aVar = (C4958a.a) this.f58199c.get();
        if (aVar == null) {
            return;
        }
        aVar.onAdExpired(interfaceC4465i8M51814b);
    }
}
