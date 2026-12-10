package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21645g3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21747hq f152627a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f152628b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21879jo f152629c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22735x8 f152630d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ns1 f152631e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C22422s6 f152632f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private s41 f152633g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private p41 f152634h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private g12.EnumC21642a f152635i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private String f152636j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private String f152637k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private String f152638l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private Integer f152639m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private MediationNetwork f152640n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private String f152641o;

    /* JADX INFO: renamed from: p */
    private boolean f152642p;

    /* JADX INFO: renamed from: q */
    private int f152643q;

    /* JADX INFO: renamed from: r */
    private int f152644r;

    public /* synthetic */ C21645g3(EnumC21747hq enumC21747hq, lo1 lo1Var) {
        this(enumC21747hq, lo1Var, new C21879jo(), new C22735x8(), new ns1());
    }

    @JvmOverloads
    public C21645g3(@NotNull EnumC21747hq adType, @NotNull lo1 sdkEnvironmentModule, @NotNull C21879jo commonAdRequestConfiguration, @NotNull C22735x8 adUnitIdConfigurator, @NotNull ns1 sizeInfoConfigurator) {
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(commonAdRequestConfiguration, "commonAdRequestConfiguration");
        Intrinsics.m151744j(adUnitIdConfigurator, "adUnitIdConfigurator");
        Intrinsics.m151744j(sizeInfoConfigurator, "sizeInfoConfigurator");
        this.f152627a = adType;
        this.f152628b = sdkEnvironmentModule;
        this.f152629c = commonAdRequestConfiguration;
        this.f152630d = adUnitIdConfigurator;
        this.f152631e = sizeInfoConfigurator;
        this.f152642p = true;
        this.f152644r = wd0.f160488a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22422s6 m136541a() {
        return this.f152632f;
    }

    /* JADX INFO: renamed from: a */
    public final void m136542a(int i3) {
        this.f152643q = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m136543a(@Nullable MediationNetwork mediationNetwork) {
        this.f152640n = mediationNetwork;
    }

    /* JADX INFO: renamed from: a */
    public final void m136544a(@NotNull b20 configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        this.f152629c.m137809a(configuration);
    }

    /* JADX INFO: renamed from: a */
    public final void m136545a(@Nullable g12.EnumC21642a enumC21642a) {
        this.f152635i = enumC21642a;
    }

    /* JADX INFO: renamed from: a */
    public final void m136546a(@Nullable ms1 ms1Var) {
        this.f152631e.m139221a(ms1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m136547a(@Nullable p41 p41Var) {
        this.f152634h = p41Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m136548a(@Nullable s41 s41Var) {
        this.f152633g = s41Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m136549a(@Nullable C22422s6 c22422s6) {
        this.f152632f = c22422s6;
    }

    /* JADX INFO: renamed from: a */
    public final void m136550a(@NotNull C22737xa configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        this.f152629c.m137810a(configuration);
    }

    /* JADX INFO: renamed from: a */
    public final void m136551a(@Nullable Integer num) {
        this.f152639m = num;
    }

    /* JADX INFO: renamed from: a */
    public final void m136552a(@Nullable String str) {
        this.f152630d.m142677a(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m136553a(boolean z2) {
        this.f152642p = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC21747hq m136554b() {
        return this.f152627a;
    }

    /* JADX INFO: renamed from: b */
    public final void m136555b(@Nullable String str) {
        this.f152636j = str;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136556c() {
        return this.f152630d.m142676a();
    }

    /* JADX INFO: renamed from: c */
    public final void m136557c(@Nullable String str) {
        this.f152641o = str;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Integer m136558d() {
        return this.f152639m;
    }

    /* JADX INFO: renamed from: d */
    public final void m136559d(@Nullable String str) {
        this.f152637k = str;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C22737xa m136560e() {
        return this.f152629c.m137808a();
    }

    /* JADX INFO: renamed from: e */
    public final void m136561e(@Nullable String str) {
        this.f152638l = str;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m136562f() {
        return this.f152636j;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final C21879jo m136563g() {
        return this.f152629c;
    }

    /* JADX INFO: renamed from: h */
    public final int m136564h() {
        return this.f152644r;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final MediationNetwork m136565i() {
        return this.f152640n;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m136566j() {
        return this.f152641o;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final b20 m136567k() {
        return this.f152629c.m137811b();
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final String m136568l() {
        return this.f152637k;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final List<String> m136569m() {
        return this.f152629c.m137812c();
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final String m136570n() {
        return this.f152638l;
    }

    /* JADX INFO: renamed from: o */
    public final int m136571o() {
        return this.f152643q;
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final p41 m136572p() {
        return this.f152634h;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final lo1 m136573q() {
        return this.f152628b;
    }

    @Nullable
    /* JADX INFO: renamed from: r */
    public final ms1 m136574r() {
        return this.f152631e.m139220a();
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final s41 m136575s() {
        return this.f152633g;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public final g12.EnumC21642a m136576t() {
        return this.f152635i;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m136577u() {
        return this.f152642p;
    }
}
