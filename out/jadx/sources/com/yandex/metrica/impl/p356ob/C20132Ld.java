package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ld */
/* JADX INFO: loaded from: classes14.dex */
public class C20132Ld extends AbstractC20344U1<C20891oh> {

    /* JADX INFO: renamed from: r */
    @NonNull
    private C20232Pd f145588r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final C20146M2 f145589s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private final C20355Uc f145590t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final C20027H8 f145591u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private final C20182Nd f145592v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private final InterfaceC20860nd f145593w;

    /* JADX INFO: renamed from: x */
    private long f145594x;

    /* JADX INFO: renamed from: y */
    private C20157Md f145595y;

    @VisibleForTesting
    C20132Ld(@NonNull Context context, @NonNull C20232Pd c20232Pd, @NonNull C20146M2 c20146m2, @NonNull InterfaceC20860nd interfaceC20860nd, @NonNull C20027H8 c20027h8, @NonNull C20891oh c20891oh, @NonNull C20182Nd c20182Nd) {
        super(c20891oh);
        this.f145588r = c20232Pd;
        this.f145589s = c20146m2;
        this.f145593w = interfaceC20860nd;
        this.f145590t = c20232Pd.m130957A();
        this.f145591u = c20027h8;
        this.f145592v = c20182Nd;
        m130709F();
        m131320a(this.f145588r.m130958B());
    }

    /* JADX INFO: renamed from: E */
    private boolean m130708E() {
        C20157Md c20157MdM130819a = this.f145592v.m130819a(this.f145590t.f146400d);
        this.f145595y = c20157MdM130819a;
        C20358Uf c20358Uf = c20157MdM130819a.f145693c;
        if (c20358Uf.f146415c.length == 0 && c20358Uf.f146414b.length == 0) {
            return false;
        }
        return m131400c(AbstractC20603e.m131990a(c20358Uf));
    }

    /* JADX INFO: renamed from: F */
    private void m130709F() {
        long jM130418f = this.f145591u.m130418f() + 1;
        this.f145594x = jM130418f;
        ((C20891oh) this.f146304j).m132735a(jM130418f);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: A */
    public boolean mo130710A() {
        return super.mo130710A() & (!m131332m());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1
    /* JADX INFO: renamed from: C */
    protected void mo130711C() {
        this.f145592v.m130820a(this.f145595y);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1
    /* JADX INFO: renamed from: D */
    protected void mo130712D() {
        this.f145592v.m130820a(this.f145595y);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: a */
    protected void mo130633a(@NonNull Uri.Builder builder) {
        ((C20891oh) this.f146304j).m132736a(builder, this.f145588r);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: b */
    public AbstractC20319T1.a mo130634b() {
        return AbstractC20319T1.a.LOCATION;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: b */
    protected void mo130635b(@Nullable Throwable th) {
        this.f145591u.m130409a(this.f145594x);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: j */
    public C19912Ci mo130636j() {
        return this.f145588r.m131974r();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: o */
    protected boolean mo130637o() {
        if (this.f145589s.m130772d() || TextUtils.isEmpty(this.f145588r.m131963g()) || TextUtils.isEmpty(this.f145588r.m131980x()) || C20345U2.m131423b(m131323c())) {
            return false;
        }
        return m130708E();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20344U1, com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: r */
    public boolean mo130638r() {
        boolean zMo130638r = super.mo130638r();
        this.f145591u.m130409a(this.f145594x);
        return zMo130638r;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: t */
    public void mo130640t() {
        this.f145593w.mo130033a();
    }
}
