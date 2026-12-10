package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.D8 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23413D8 {

    /* JADX INFO: renamed from: a */
    public final C24341oc f163106a;

    /* JADX INFO: renamed from: b */
    public final C24341oc f163107b;

    public C23413D8() {
        this(new C23796T7(), new C23535I9(), new C23983b());
    }

    public C23413D8(C23796T7 c23796t7, C23535I9 c23535i9, C23983b c23983b) {
        C24341oc c24341oc = new C24341oc(c23796t7);
        this.f163106a = c24341oc;
        c24341oc.m145617a(EnumC23438E8.NONE, c23796t7);
        c24341oc.m145617a(EnumC23438E8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, c23535i9);
        c24341oc.m145617a(EnumC23438E8.AES_VALUE_ENCRYPTION, c23983b);
        this.f163107b = new C24341oc(c23796t7);
    }
}
