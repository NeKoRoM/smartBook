package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.reward.RewardData;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class in1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f153869a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22876z6 f153870b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22013lo f153871c;

    public /* synthetic */ in1(C21645g3 c21645g3) {
        this(c21645g3, new C22876z6(), new C22013lo());
    }

    public in1(@NotNull C21645g3 adConfiguration, @NotNull C22876z6 adRequestReportDataProvider, @NotNull C22013lo commonReportDataProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        this.f153869a = adConfiguration;
        this.f153870b = adRequestReportDataProvider;
        this.f153871c = commonReportDataProvider;
    }

    /* JADX INFO: renamed from: a */
    private final void m137550a(Context context, C21976l7<?> c21976l7, dj1.EnumC21483b enumC21483b, ej1 ej1Var) {
        fz0 fz0Var;
        tk1 tk1VarM136496g;
        ej1 ej1VarM143506a = this.f153870b.m143506a(this.f153869a.m136541a());
        ej1VarM143506a.m135833b(c21976l7.m138427p(), "ad_unit_id");
        ej1VarM143506a.m135833b(c21976l7.m138427p(), "block_id");
        String str = dj1.C21482a.f151526a;
        ej1VarM143506a.m135833b(str, "adapter");
        EnumC21747hq enumC21747hqM138425n = c21976l7.m138425n();
        ej1VarM143506a.m135833b(enumC21747hqM138425n != null ? enumC21747hqM138425n.m137087a() : null, "ad_type");
        Object objM138399E = c21976l7.m138399E();
        if (objM138399E instanceof s11) {
            List<fz0> listM140599e = ((s11) objM138399E).m140599e();
            String strM141125a = (listM140599e == null || (fz0Var = (fz0) CollectionsKt.m151152w0(listM140599e)) == null || (tk1VarM136496g = fz0Var.m136496g()) == null) ? null : tk1VarM136496g.m141125a();
            if (strM141125a == null) {
                strM141125a = "";
            }
            ej1VarM143506a.m135833b(strM141125a, "native_ad_type");
        }
        ej1VarM143506a.m135833b(c21976l7.m138424m(), "ad_source");
        ej1 ej1VarM136204a = fj1.m136204a(ej1VarM143506a, ej1Var);
        Map<String, Object> mapM135832b = ej1VarM136204a.m135832b();
        dj1 dj1Var = new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM136204a, enumC21483b, "reportType", mapM135832b, "reportData"));
        this.f153869a.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        this.f153869a.m136573q().getClass();
        C22622vb.m141970a(context, ef2Var, kd2.f154614a).mo137040a(dj1Var);
        new rv0(context).m140510a(enumC21483b, dj1Var.m135477b(), str, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m137551a(@NotNull Context context, @NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        ej1 ej1VarM138622a = this.f153871c.m138622a(adResponse, this.f153869a);
        ej1VarM138622a.m135833b(dj1.EnumC21484c.f151578c.m135480a(), "status");
        m137550a(context, adResponse, dj1.EnumC21483b.f151558h, ej1VarM138622a);
    }

    /* JADX INFO: renamed from: a */
    public final void m137552a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @Nullable n21 n21Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        ej1 ej1Var = new ej1((Map) null, 3);
        if (n21Var != null) {
            ej1Var.m135831a((Map<String, ? extends Object>) n21Var.m139012a());
        }
        m137550a(context, adResponse, dj1.EnumC21483b.f151557g, ej1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m137553a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @Nullable o21 o21Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        ej1 ej1Var = new ej1((Map) null, 3);
        if (o21Var != null) {
            ej1Var = o21Var.m139339a();
        }
        ej1Var.m135833b(dj1.EnumC21484c.f151578c.m135480a(), "status");
        m137550a(context, adResponse, dj1.EnumC21483b.f151558h, ej1Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m137554b(@NotNull Context context, @NotNull C21976l7<?> adResponse) {
        Map mapK;
        RewardData rewardDataM138400F;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Boolean boolValueOf = null;
        ej1 ej1Var = new ej1((Map) null, 3);
        if (adResponse != null && (rewardDataM138400F = adResponse.m138400F()) != null) {
            boolValueOf = Boolean.valueOf(rewardDataM138400F.getServerSideRewardType());
        }
        if (Intrinsics.m151739e(boolValueOf, Boolean.TRUE)) {
            mapK = MapsKt.m151196g(TuplesKt.m150704a("rewarding_side", "server_side"));
        } else if (Intrinsics.m151739e(boolValueOf, Boolean.FALSE)) {
            mapK = MapsKt.m151196g(TuplesKt.m150704a("rewarding_side", "client_side"));
        } else {
            if (boolValueOf != null) {
                throw new NoWhenBranchMatchedException();
            }
            mapK = MapsKt.m151206k();
        }
        ej1Var.m135833b(mapK, "reward_info");
        m137550a(context, adResponse, dj1.EnumC21483b.f151540N, ej1Var);
    }
}
