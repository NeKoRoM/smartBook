package io.appmetrica.analytics.impl;

import android.content.ContentValues;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J8 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23558J8 {

    /* JADX INFO: renamed from: a */
    public final String f163434a;

    /* JADX INFO: renamed from: b */
    public String f163435b;

    /* JADX INFO: renamed from: c */
    public final Long f163436c;

    /* JADX INFO: renamed from: d */
    public final Long f163437d;

    /* JADX INFO: renamed from: e */
    public final Long f163438e;

    /* JADX INFO: renamed from: f */
    public final Long f163439f;

    /* JADX INFO: renamed from: g */
    public final C24206j7 f163440g;

    /* JADX INFO: renamed from: h */
    public final EnumC23871Wa f163441h;

    /* JADX INFO: renamed from: i */
    public final Integer f163442i;

    /* JADX INFO: renamed from: j */
    public final String f163443j;

    /* JADX INFO: renamed from: k */
    public final Integer f163444k;

    /* JADX INFO: renamed from: l */
    public final Integer f163445l;

    /* JADX INFO: renamed from: m */
    public final String f163446m;

    /* JADX INFO: renamed from: n */
    public final String f163447n;

    /* JADX INFO: renamed from: o */
    public final EnumC23438E8 f163448o;

    /* JADX INFO: renamed from: p */
    public final EnumC23967aa f163449p;

    /* JADX INFO: renamed from: q */
    public final EnumC24234k9 f163450q;

    /* JADX INFO: renamed from: r */
    public final Boolean f163451r;

    /* JADX INFO: renamed from: s */
    public final Integer f163452s;

    /* JADX INFO: renamed from: t */
    public final byte[] f163453t;

    /* JADX WARN: Multi-variable type inference failed */
    public C23558J8(ContentValues contentValues) {
        C24098f7 model = new C24125g7(null, 1, 0 == true ? 1 : 0).toModel(contentValues);
        this.f163434a = model.m145118a().m145069j();
        this.f163435b = model.m145118a().m145075p();
        this.f163436c = model.m145120c();
        this.f163437d = model.m145119b();
        this.f163438e = model.m145118a().m145070k();
        this.f163439f = model.m145121d();
        this.f163440g = model.m145118a().m145068i();
        this.f163441h = model.m145122e();
        this.f163442i = model.m145118a().m145063d();
        this.f163443j = model.m145118a().m145065f();
        this.f163444k = model.m145118a().m145074o();
        this.f163445l = model.m145118a().m145062c();
        this.f163446m = model.m145118a().m145061b();
        this.f163447n = model.m145118a().m145072m();
        EnumC23438E8 enumC23438E8M145064e = model.m145118a().m145064e();
        this.f163448o = enumC23438E8M145064e == null ? EnumC23438E8.m144090a(null) : enumC23438E8M145064e;
        EnumC23967aa enumC23967aaM145067h = model.m145118a().m145067h();
        this.f163449p = enumC23967aaM145067h == null ? EnumC23967aa.m144869a(null) : enumC23967aaM145067h;
        this.f163450q = model.m145118a().m145073n();
        this.f163451r = model.m145118a().m145060a();
        this.f163452s = model.m145118a().m145071l();
        this.f163453t = model.m145118a().m145066g();
    }
}
