package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.monetization.ads.common.AdImpressionData;
import com.yandex.mobile.ads.impl.y90;
import java.io.Serializable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y90<T extends y90<T>> extends az1 {

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C21645g3 f161325k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final v80 f161326l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final c90<T> f161327m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final C22226p4 f161328n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final n90 f161329o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final C22874z4 f161330p;

    /* JADX INFO: renamed from: q */
    @NotNull
    private final gw1 f161331q;

    /* JADX INFO: renamed from: r */
    @NotNull
    private final C22229p6 f161332r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private m90 f161333s;

    public /* synthetic */ y90(Context context, C21976l7 c21976l7, C21645g3 c21645g3, v80 v80Var, c90 c90Var, C22226p4 c22226p4) {
        n90 n90Var = new n90();
        C22874z4 c22874z4 = new C22874z4();
        int i3 = gw1.f153014d;
        gw1 gw1VarM136856a = gw1.C21703a.m136856a();
        oc0 oc0Var = new oc0();
        oc0Var.m139404a((C21976l7<String>) c21976l7);
        oc0Var.m139403a(c21645g3);
        this(context, c21976l7, c21645g3, v80Var, c90Var, c22226p4, n90Var, c22874z4, gw1VarM136856a, new C22229p6(context, c21976l7, c21645g3, c22874z4, oc0Var));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y90(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull C21645g3 adConfiguration, @NotNull v80 fullScreenAdVisibilityValidator, @NotNull c90<T> fullScreenController, @NotNull C22226p4 adInfoMapper, @NotNull n90 fullScreenTrackingController, @NotNull C22874z4 adLoadingPhasesManager, @NotNull gw1 strongReferenceKeepingManager, @NotNull C22229p6 adRenderingResultReporter) {
        super(context, fullScreenAdVisibilityValidator, adResponse, adConfiguration);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenAdVisibilityValidator, "fullScreenAdVisibilityValidator");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        Intrinsics.m151744j(adInfoMapper, "adInfoMapper");
        Intrinsics.m151744j(fullScreenTrackingController, "fullScreenTrackingController");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        Intrinsics.m151744j(adRenderingResultReporter, "adRenderingResultReporter");
        this.f161325k = adConfiguration;
        this.f161326l = fullScreenAdVisibilityValidator;
        this.f161327m = fullScreenController;
        this.f161328n = adInfoMapper;
        this.f161329o = fullScreenTrackingController;
        this.f161330p = adLoadingPhasesManager;
        this.f161331q = strongReferenceKeepingManager;
        this.f161332r = adRenderingResultReporter;
        C21964l1.f154844b.m138358a().m138357a("window_type_fullscreen", new C21514e1());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object m143111a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        m142781g();
        Result.Companion companion = Result.INSTANCE;
        Result.m150685b(ResultKt.m150694a(C21906k6.m137933a()));
        synchronized (this) {
        }
        C22874z4 c22874z4 = this.f161330p;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161259f;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        gw1 gw1Var = this.f161331q;
        hm0 hm0Var = hm0.f153261c;
        gw1Var.m136855b(hm0Var, this);
        Object objMo116354a = this.f161327m.mo116354a(mo136243o(), activity);
        if (Result.m150688e(objMo116354a) != null) {
            this.f161330p.m143497a(adLoadingPhaseType);
            if (!C21850j9.m137715a((InterfaceC21875jm) this)) {
                this.f161331q.m136854a(hm0Var, this);
                this.f161327m.mo116355a(m142779e());
                super.mo142777c();
            }
        }
        return objMo116354a;
    }

    @Override // com.yandex.mobile.ads.impl.az1, com.yandex.mobile.ads.impl.InterfaceC21837j3
    /* JADX INFO: renamed from: a */
    public void mo134130a(int i3, @Nullable Bundle bundle) {
        getClass().toString();
        dl0.m135499d(new Object[0]);
        Map<String, String> map = null;
        map = null;
        if (i3 == 0) {
            if (bundle != null) {
                Serializable serializable = bundle.getSerializable("extra_tracking_parameters");
                if (serializable instanceof Map) {
                    map = (Map) serializable;
                }
            }
            this.f161330p.m143497a(EnumC22809y4.f161259f);
            this.f161332r.m139748a();
            m143115q();
            n90 n90Var = this.f161329o;
            C21976l7<T> c21976l7M142778d = m142778d();
            n90Var.getClass();
            if (c21976l7M142778d == null || c21976l7M142778d.m138433v() != EnumC22707wp.f160603c) {
                m134131a(map);
                return;
            }
            return;
        }
        if (i3 == 16) {
            if (bundle == null) {
                mo135790a((AdImpressionData) null);
                return;
            } else {
                Parcelable parcelable = bundle.getParcelable("impression_data_key");
                mo135790a(parcelable instanceof AdImpressionData ? (AdImpressionData) parcelable : null);
                return;
            }
        }
        if (i3 == 17) {
            m90 m90Var = this.f161333s;
            if (m90Var != null) {
                m90Var.onAdClicked();
                return;
            }
            return;
        }
        if (i3 == 2) {
            this.f161326l.m141940a(0);
            m134134b(0);
        } else if (i3 == 3) {
            this.f161326l.m141940a(8);
            m134134b(8);
        } else if (i3 == 4) {
            m143114p();
        } else if (i3 != 5) {
            super.mo134130a(i3, bundle);
        }
    }

    @Override // com.yandex.mobile.ads.impl.eg0.InterfaceC21545a
    /* JADX INFO: renamed from: a */
    public final void mo135790a(@Nullable AdImpressionData adImpressionData) {
        m90 m90Var = this.f161333s;
        if (m90Var != null) {
            m90Var.mo137473a(adImpressionData);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143112a(@NotNull m90 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f161333s = listener;
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: a */
    protected final boolean mo134132a(int i3) {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: k */
    protected final boolean mo134136k() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: l */
    public final boolean mo134137l() {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final C21684gq m143113n() {
        C22226p4 c22226p4 = this.f161328n;
        Context context = m142779e();
        C21976l7<T> adResponse = m142778d();
        C21645g3 adConfiguration = this.f161325k;
        String adInfo = this.f161327m.getAdInfo();
        c22226p4.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        String strM138427p = adResponse.m138427p();
        if (strM138427p == null && (strM138427p = adConfiguration.m136556c()) == null) {
            strM138427p = "";
        }
        ms1 ms1VarM138403I = adResponse.m138403I();
        if (ms1VarM138403I.getWidth() == 0 || ms1VarM138403I.getHeight() == 0) {
            ms1VarM138403I = null;
        }
        return new C21684gq(strM138427p, ms1VarM138403I != null ? new C21528e8(ms1VarM138403I.mo138967c(context), ms1VarM138403I.mo138964a(context)) : null, adInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    protected abstract T mo136243o();

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onLeftApplication() {
        m90 m90Var = this.f161333s;
        if (m90Var != null) {
            m90Var.onAdClicked();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onReturnedToApplication() {
    }

    /* JADX INFO: renamed from: p */
    public final void m143114p() {
        m142782h();
        this.f161331q.m136854a(hm0.f153261c, this);
        m90 m90Var = this.f161333s;
        if (m90Var != null) {
            m90Var.onAdDismissed();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m143115q() {
        m90 m90Var = this.f161333s;
        if (m90Var != null) {
            m90Var.onAdShown();
        }
    }
}
