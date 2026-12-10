package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21234a0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f149661a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f149662b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ij1 f149663c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final g41 f149664d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final a21 f149665e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final k01 f149666f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final r21 f149667g;

    public C21234a0(@NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull C22634vm reporter, @NotNull g41 nativeOpenUrlHandlerCreator, @NotNull a21 nativeAdViewAdapter, @NotNull k01 nativeAdEventController, @Nullable r21 r21Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeOpenUrlHandlerCreator, "nativeOpenUrlHandlerCreator");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        this.f149661a = adConfiguration;
        this.f149662b = adResponse;
        this.f149663c = reporter;
        this.f149664d = nativeOpenUrlHandlerCreator;
        this.f149665e = nativeAdViewAdapter;
        this.f149666f = nativeAdEventController;
        this.f149667g = r21Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC22867z<? extends InterfaceC22723x> m133661a(@NotNull Context context, @NotNull InterfaceC22723x action) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(action, "action");
        f41 f41VarM136587a = this.f149664d.m136587a(this.f149663c);
        String strMo134098a = action.mo134098a();
        switch (strMo134098a.hashCode()) {
            case -1895850168:
                if (strMo134098a.equals("social_action")) {
                    C21976l7<?> c21976l7 = this.f149662b;
                    C21645g3 c21645g3 = this.f149661a;
                    r21 r21Var = this.f149667g;
                    c21645g3.m136573q().mo138628e();
                    ef2 ef2Var = ef2.f151931a;
                    c21645g3.m136573q().getClass();
                    nr1 nr1Var = new nr1(context, c21976l7, c21645g3, r21Var, C22622vb.m141970a(context, ef2Var, kd2.f154614a));
                    C21645g3 c21645g4 = this.f149661a;
                    C21976l7<?> c21976l8 = this.f149662b;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
                    return new bu1(nr1Var, new ju1(this.f149661a, new uz0(context, c21645g4, c21976l8, applicationContext), this.f149666f, this.f149665e, this.f149664d, new ou1()));
                }
                return null;
            case -1422015845:
                if (strMo134098a.equals("adtune")) {
                    return new C21592fa(new C22048ma(this.f149666f, f41VarM136587a), new C22428s8(context, this.f149661a), this.f149663c);
                }
                return null;
            case -191501435:
                if (strMo134098a.equals("feedback")) {
                    return new u60(new d70(this.f149661a, this.f149663c, this.f149665e, this.f149666f, new c70()));
                }
                return null;
            case 94756344:
                if (strMo134098a.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                    return new C21417cn(this.f149663c, this.f149666f);
                }
                return null;
            case 629233382:
                if (strMo134098a.equals("deeplink")) {
                    return new C21699gw(new C21816iw(this.f149663c, f41VarM136587a, this.f149666f, new ce1()));
                }
                return null;
            default:
                return null;
        }
    }
}
