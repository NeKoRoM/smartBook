package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x9 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22736x9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f160802a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oa2 f160803b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f160804c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22163o5 f160805d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final k72 f160806e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final f30 f160807f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22736x9(Context context, ze2 ze2Var, fe2 fe2Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, ze2Var, fe2Var, applicationContext, new C22163o5(), new k72(), new f30());
    }

    @JvmOverloads
    public C22736x9(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull fe2 vmapRequestConfig, @NotNull Context applicationContext, @NotNull C22163o5 adPlayerCreator, @NotNull k72 videoPlayerCreator, @NotNull f30 exoPlayerListenerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(vmapRequestConfig, "vmapRequestConfig");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(adPlayerCreator, "adPlayerCreator");
        Intrinsics.m151744j(videoPlayerCreator, "videoPlayerCreator");
        Intrinsics.m151744j(exoPlayerListenerCreator, "exoPlayerListenerCreator");
        this.f160802a = sdkEnvironmentModule;
        this.f160803b = vmapRequestConfig;
        this.f160804c = applicationContext;
        this.f160805d = adPlayerCreator;
        this.f160806e = videoPlayerCreator;
        this.f160807f = exoPlayerListenerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ti0 m142686a() {
        Context context = this.f160804c;
        lo1 lo1Var = this.f160802a;
        un0 un0Var = new un0(context, lo1Var, this.f160803b, new vh0(context, lo1Var));
        C22046m8 adStateDataController = new C22046m8(new C22169o8(null), new C21771i5(null), new C22481t4());
        uc1 uc1Var = new uc1();
        r62 r62Var = new r62(C16907C.TIME_UNSET);
        i30 i30Var = new i30();
        sc1 playerStateController = new sc1(uc1Var, r62Var, i30Var, new yc1(i30Var), new ic1(i30Var));
        r62 r62VarM140687a = playerStateController.m140687a();
        i30 i30VarM140689c = playerStateController.m140689c();
        td1 positionProviderHolder = new td1(null, null);
        C22421s5 adPlayerEventsController = new C22421s5(new C21911k8(new o40(positionProviderHolder, r62VarM140687a)));
        l72 videoPlayerEventsController = new l72();
        C22007lj bindingControllerHolder = new C22007lj(null);
        this.f160807f.getClass();
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(videoPlayerEventsController, "videoEventsController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        C22169o8 c22169o8M138815b = adStateDataController.m138815b();
        C21771i5 c21771i5M138816c = adStateDataController.m138816c();
        i30 i30VarM140689c2 = playerStateController.m140689c();
        r62 r62VarM140687a2 = playerStateController.m140687a();
        C21582f3 c21582f3 = new C21582f3(bindingControllerHolder, adStateDataController, playerStateController, adPlayerEventsController, adStateDataController.m138815b(), adStateDataController.m138816c(), playerStateController.m140689c(), playerStateController.m140691e(), playerStateController.m140690d(), new C22043m5());
        o62 o62Var = new o62(c21771i5M138816c, r62VarM140687a2, positionProviderHolder, videoPlayerEventsController, new m62(positionProviderHolder, r62VarM140687a2));
        qc1 qc1Var = new qc1(c22169o8M138815b, c21582f3, o62Var, adPlayerEventsController);
        fc1 fc1Var = new fc1(c21771i5M138816c, positionProviderHolder, r62VarM140687a2, qc1Var, new tn0(positionProviderHolder, r62VarM140687a2));
        kc1 kc1Var = new kc1(c22169o8M138815b, adPlayerEventsController, new C22880z9());
        o40 o40Var = new o40(positionProviderHolder, r62VarM140687a2);
        C21584f5 c21584f5 = new C21584f5(adStateDataController, o40Var, o62Var, adStateDataController.m138815b(), adStateDataController.m138816c());
        C21771i5 c21771i5M138816c2 = adStateDataController.m138816c();
        C22481t4 c22481t4M138814a = adStateDataController.m138814a();
        uc1 uc1VarM140690d = playerStateController.m140690d();
        tb1 tb1Var = new tb1(bindingControllerHolder, playerStateController, adStateDataController, o62Var, o40Var, c21582f3, c21584f5, c21771i5M138816c2, c22481t4M138814a, uc1VarM140690d, playerStateController.m140689c(), new f82(uc1VarM140690d, o62Var));
        d30 d30Var = new d30(bindingControllerHolder, i30VarM140689c2, fc1Var, qc1Var, kc1Var, new ey1(c21771i5M138816c, playerStateController, new C21319ba(bindingControllerHolder, c21771i5M138816c, r62VarM140687a2, positionProviderHolder), tb1Var, playerStateController.m140690d(), playerStateController.m140687a(), new e12()), tb1Var);
        C21904k5 c21904k5 = new C21904k5(r62VarM140687a, new C22535u2(r62VarM140687a));
        this.f160805d.getClass();
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        C22169o8 c22169o8M138815b2 = adStateDataController.m138815b();
        C21771i5 c21771i5M138816c3 = adStateDataController.m138816c();
        r62 r62VarM140687a3 = playerStateController.m140687a();
        i30 i30VarM140689c3 = playerStateController.m140689c();
        mf1 mf1Var = new mf1(new C22044m6(c22169o8M138815b2, playerStateController, playerStateController.m140690d(), playerStateController.m140689c()));
        i30VarM140689c3.m137211a(mf1Var);
        C22673w5 c22673w5 = new C22673w5(adStateDataController, new C22727x3(r62VarM140687a3, c21771i5M138816c3, new C22535u2(r62VarM140687a3)), new pj0());
        C22169o8 c22169o8M138815b3 = adStateDataController.m138815b();
        C22481t4 c22481t4M138814a2 = adStateDataController.m138814a();
        uc1 uc1VarM140690d2 = playerStateController.m140690d();
        ic1 ic1VarM140688b = playerStateController.m140688b();
        C22227p5 c22227p5 = new C22227p5(adStateDataController, playerStateController);
        int i3 = oj0.f156346f;
        r20 r20Var = new r20(c22169o8M138815b2, playerStateController, mf1Var, c22673w5, new C22542u5(adStateDataController, playerStateController, adPlayerEventsController, c22169o8M138815b3, c22481t4M138814a2, uc1VarM140690d2, ic1VarM140688b, c22227p5, oj0.C22192a.m139485a()), adPlayerEventsController, playerStateController.m140690d(), playerStateController.m140691e());
        this.f160806e.getClass();
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoPlayerEventsController, "videoPlayerEventsController");
        C22169o8 c22169o8M138815b4 = adStateDataController.m138815b();
        i30 i30VarM140689c4 = playerStateController.m140689c();
        mf1 mf1Var2 = new mf1(new u72(c22169o8M138815b4, playerStateController, positionProviderHolder, playerStateController.m140687a(), playerStateController.m140690d()));
        i30VarM140689c4.m137211a(mf1Var2);
        hq1 hq1Var = new hq1(mf1Var2, playerStateController.m140691e(), videoPlayerEventsController);
        Context context2 = this.f160804c;
        lo1 lo1Var2 = this.f160802a;
        Context applicationContext = context2.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        return new ti0(adStateDataController, c21904k5, new C21871jj(context2, lo1Var2, r20Var, hq1Var, applicationContext), bindingControllerHolder, un0Var, playerStateController, new w20(bindingControllerHolder, adStateDataController, adPlayerEventsController, i30VarM140689c, this.f160802a.mo138625b(), adStateDataController.m138815b(), adStateDataController.m138814a(), adStateDataController.m138816c(), new C22880z9(), new Handler(Looper.getMainLooper())), positionProviderHolder, d30Var, new w32(), adStateDataController.m138815b(), adStateDataController.m138816c(), playerStateController.m140689c(), playerStateController.m140690d());
    }
}
