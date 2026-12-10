package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.La */
/* JADX INFO: loaded from: classes8.dex */
public class C20129La {

    /* JADX INFO: renamed from: a */
    private C20600dn f145580a;

    @VisibleForTesting
    C20129La(C20600dn c20600dn) {
        this.f145580a = c20600dn;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20228P9<C20537bg> m130690a() {
        return new C20178N9(new C20103K9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20228P9<C20565cg> m130691b() {
        return new C20178N9(new C21012t3(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public InterfaceC20228P9<C20593dg> m130692c() {
        return new C20178N9(new C20153M9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceC20228P9<C20647fg> m130693d() {
        return new C20178N9(new C20203O9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public InterfaceC20228P9<C20674gg> m130694e() {
        return new C20178N9(new C20008Ge(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: f */
    public InterfaceC20228P9<C20674gg.a> m130695f() {
        return new C20178N9(new C20208Oe(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC20228P9<C20701hg> m130696g() {
        return new C20178N9(new C20277R9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public InterfaceC20228P9<C20755jg> m130697h() {
        return new C20178N9(new C20327T9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC20228P9<C20782kg> m130698i() {
        return new C20178N9(new C20352U9(), new C20627en(AESEncrypter.DEFAULT_ALGORITHM, this.f145580a.m131987b(), this.f145580a.m131986a()));
    }
}
