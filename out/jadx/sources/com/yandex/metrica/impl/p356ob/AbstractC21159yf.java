package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yf */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC21159yf implements InterfaceC20034Hf, InterfaceC20889of {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f149268a;

    /* JADX INFO: renamed from: b */
    private final int f149269b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC21060uo<String> f149270c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final AbstractC20943qf f149271d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private C20066Im f149272e = AbstractC21193zm.m133544a();

    AbstractC21159yf(int i3, @NonNull String str, @NonNull InterfaceC21060uo<String> interfaceC21060uo, @NonNull AbstractC20943qf abstractC20943qf) {
        this.f149269b = i3;
        this.f149268a = str;
        this.f149270c = interfaceC21060uo;
        this.f149271d = abstractC20943qf;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C20509ag.a m133436a() {
        C20509ag.a aVar = new C20509ag.a();
        aVar.f147012c = this.f149269b;
        aVar.f147011b = this.f149268a.getBytes();
        aVar.f147014e = new C20509ag.c();
        aVar.f147013d = new C20509ag.b();
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m133437a(@NonNull C20066Im c20066Im) {
        this.f149272e = c20066Im;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public AbstractC20943qf m133438b() {
        return this.f149271d;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m133439c() {
        return this.f149268a;
    }

    /* JADX INFO: renamed from: d */
    public int m133440d() {
        return this.f149269b;
    }

    /* JADX INFO: renamed from: e */
    protected boolean m133441e() {
        C21006so c21006soMo130566a = this.f149270c.mo130566a(this.f149268a);
        if (c21006soMo130566a.m132998b()) {
            return true;
        }
        if (!this.f149272e.m133570c()) {
            return false;
        }
        this.f149272e.m133568c("Attribute " + this.f149268a + " of type " + C19984Ff.m130306a(this.f149269b) + " is skipped because " + c21006soMo130566a.m132997a());
        return false;
    }
}
