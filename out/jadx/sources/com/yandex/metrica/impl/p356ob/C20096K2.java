package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K2 */
/* JADX INFO: loaded from: classes11.dex */
public class C20096K2 extends AbstractC20419X1<C20972rh, C21082vj> {

    /* JADX INFO: renamed from: o */
    private final C20311Si f145526o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private C21082vj f145527p;

    /* JADX INFO: renamed from: q */
    private EnumC20037Hi f145528q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20783kh f145529r;

    public C20096K2(C20311Si c20311Si, C20783kh c20783kh) {
        this(c20311Si, c20783kh, new C20972rh(new C20729ih()), new C20071J2());
    }

    @VisibleForTesting
    C20096K2(C20311Si c20311Si, C20783kh c20783kh, @NonNull C20972rh c20972rh, @NonNull C20071J2 c20071j2) {
        super(c20071j2, c20972rh);
        this.f145526o = c20311Si;
        this.f145529r = c20783kh;
        m131320a(c20783kh.m132508J());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo130632a() {
        return "Startup task for component: " + this.f145526o.m131303a().toString();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: a */
    protected void mo130633a(@NonNull Uri.Builder builder) {
        ((C20972rh) this.f146304j).m132889a(builder, this.f145529r);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: b */
    public AbstractC20319T1.a mo130634b() {
        return AbstractC20319T1.a.STARTUP;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: b */
    protected void mo130635b(@Nullable Throwable th) {
        this.f145528q = EnumC20037Hi.NETWORK;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @Nullable
    /* JADX INFO: renamed from: j */
    public C19912Ci mo130636j() {
        return this.f145529r.m131974r();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: o */
    protected boolean mo130637o() {
        m131318a("Accept-Encoding", "encrypted");
        return this.f145526o.m131310d();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: r */
    public boolean mo130638r() {
        C21082vj c21082vjM131583B = m131583B();
        this.f145527p = c21082vjM131583B;
        boolean z2 = c21082vjM131583B != null;
        if (!z2) {
            this.f145528q = EnumC20037Hi.PARSE;
        }
        return z2;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: s */
    public void mo130639s() {
        super.mo130639s();
        this.f145528q = EnumC20037Hi.NETWORK;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: t */
    protected void mo130640t() {
        Map<String, List<String>> map;
        C21082vj c21082vj = this.f145527p;
        if (c21082vj == null || (map = this.f146301g) == null) {
            return;
        }
        this.f145526o.m131306a(c21082vj, this.f145529r, map);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: y */
    protected void mo130641y() {
        if (this.f145528q == null) {
            this.f145528q = EnumC20037Hi.UNKNOWN;
        }
        this.f145526o.m131304a(this.f145528q);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: z */
    public boolean mo130642z() {
        return true;
    }
}
