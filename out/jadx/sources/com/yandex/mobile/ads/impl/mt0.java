package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.base.model.reward.RewardData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class mt0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f155697a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C21976l7<?> f155698b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final lt0 f155699c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final yu0 f155700d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final kl1 f155701e;

    public /* synthetic */ mt0(C21645g3 c21645g3, C21976l7 c21976l7) {
        this(c21645g3, c21976l7, new lt0(), new yu0(), new kl1());
    }

    public mt0(@NotNull C21645g3 adConfiguration, @Nullable C21976l7<?> c21976l7, @NotNull lt0 mediatedAdapterReportDataProvider, @NotNull yu0 mediationNetworkReportDataProvider, @NotNull kl1 rewardInfoProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mediatedAdapterReportDataProvider, "mediatedAdapterReportDataProvider");
        Intrinsics.m151744j(mediationNetworkReportDataProvider, "mediationNetworkReportDataProvider");
        Intrinsics.m151744j(rewardInfoProvider, "rewardInfoProvider");
        this.f155697a = adConfiguration;
        this.f155698b = c21976l7;
        this.f155699c = mediatedAdapterReportDataProvider;
        this.f155700d = mediationNetworkReportDataProvider;
        this.f155701e = rewardInfoProvider;
    }

    /* JADX INFO: renamed from: a */
    private final void m138971a(Context context, dj1.EnumC21483b enumC21483b, MediationNetwork mediationNetwork, String str, Map<String, ? extends Object> map) {
        ej1 ej1VarM138651a = this.f155699c.m138651a(this.f155698b, this.f155697a);
        this.f155700d.getClass();
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        ej1Var.m135833b(mediationNetwork.getAdapter(), "adapter");
        ej1Var.m135833b(mediationNetwork.m116055i(), "adapter_parameters");
        ej1 ej1VarM136204a = fj1.m136204a(ej1VarM138651a, ej1Var);
        ej1VarM136204a.m135831a(map);
        Map<String, Object> mapM135832b = ej1VarM136204a.m135832b();
        dj1 dj1Var = new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM136204a, enumC21483b, "reportType", mapM135832b, "reportData"));
        this.f155697a.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        this.f155697a.m136573q().getClass();
        C22622vb.m141970a(context, ef2Var, kd2.f154614a).mo137040a(dj1Var);
        new rv0(context).m140510a(enumC21483b, dj1Var.m135477b(), str, mediationNetwork.getAdImpressionData());
    }

    /* JADX INFO: renamed from: a */
    public final void m138972a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @Nullable C21976l7<?> c21976l7, @Nullable String str) {
        Map mapK;
        RewardData rewardDataM138400F;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        this.f155701e.getClass();
        Boolean boolValueOf = (c21976l7 == null || (rewardDataM138400F = c21976l7.m138400F()) == null) ? null : Boolean.valueOf(rewardDataM138400F.getServerSideRewardType());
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
        m138971a(context, dj1.EnumC21483b.f151540N, mediationNetwork, str, MapsKt.m151196g(TuplesKt.m150704a("reward_info", mapK)));
    }

    /* JADX INFO: renamed from: a */
    public final void m138973a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        m138971a(context, dj1.EnumC21483b.f151572v, mediationNetwork, str, MapsKt.m151206k());
    }

    /* JADX INFO: renamed from: a */
    public final void m138974a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151556f, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: b */
    public final void m138975b(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        m138971a(context, dj1.EnumC21483b.f151557g, mediationNetwork, str, MapsKt.m151206k());
    }

    /* JADX INFO: renamed from: b */
    public final void m138976b(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151572v, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: c */
    public final void m138977c(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151529C, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: d */
    public final void m138978d(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> reportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(reportData, "reportData");
        m138971a(context, dj1.EnumC21483b.f151574x, mediationNetwork, str, reportData);
        m138971a(context, dj1.EnumC21483b.f151575y, mediationNetwork, str, reportData);
    }

    /* JADX INFO: renamed from: e */
    public final void m138979e(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151528B, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: f */
    public final void m138980f(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151555e, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: g */
    public final void m138981g(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> additionalReportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        m138971a(context, dj1.EnumC21483b.f151558h, mediationNetwork, str, additionalReportData);
    }

    /* JADX INFO: renamed from: h */
    public final void m138982h(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Map<String, ? extends Object> reportData, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(reportData, "reportData");
        m138971a(context, dj1.EnumC21483b.f151559i, mediationNetwork, str, reportData);
    }
}
