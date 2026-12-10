package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q9 */
/* JADX INFO: loaded from: classes14.dex */
public class C20253Q9 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f145931a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC21152y8 f145932b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20228P9<AbstractC20603e> f145933c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20614ea<Object, AbstractC20603e> f145934d;

    public C20253Q9(@NonNull String str, @NonNull InterfaceC21152y8 interfaceC21152y8, @NonNull InterfaceC20228P9<AbstractC20603e> interfaceC20228P9, @NonNull InterfaceC20614ea<Object, AbstractC20603e> interfaceC20614ea) {
        this.f145931a = str;
        this.f145932b = interfaceC21152y8;
        this.f145933c = interfaceC20228P9;
        this.f145934d = interfaceC20614ea;
    }

    /* JADX INFO: renamed from: a */
    public void m130986a() {
        this.f145932b.mo130872b(this.f145931a);
    }

    /* JADX INFO: renamed from: a */
    public void m130987a(@NonNull Object obj) {
        this.f145932b.mo130870a(this.f145931a, this.f145933c.mo130689a(this.f145934d.mo130024b(obj)));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Object m130988b() {
        try {
            byte[] bArrMo130871a = this.f145932b.mo130871a(this.f145931a);
            return C20345U2.m131420a(bArrMo130871a) ? this.f145934d.mo130023a(this.f145933c.mo130370a()) : this.f145934d.mo130023a(this.f145933c.mo130371a(bArrMo130871a));
        } catch (Throwable unused) {
            return this.f145934d.mo130023a(this.f145933c.mo130370a());
        }
    }
}
