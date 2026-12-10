package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w9 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22678w9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f160453a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oa2 f160454b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f160455c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22109n5 f160456d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final j72 f160457e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final e30 f160458f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22678w9(Context context, ze2 ze2Var, fe2 fe2Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, ze2Var, fe2Var, applicationContext, new C22109n5(), new j72(), new e30());
    }

    @JvmOverloads
    public C22678w9(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull fe2 vmapRequestConfig, @NotNull Context applicationContext, @NotNull C22109n5 adPlayerCreator, @NotNull j72 videoPlayerCreator, @NotNull e30 exoPlayerListenerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(vmapRequestConfig, "vmapRequestConfig");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(adPlayerCreator, "adPlayerCreator");
        Intrinsics.m151744j(videoPlayerCreator, "videoPlayerCreator");
        Intrinsics.m151744j(exoPlayerListenerCreator, "exoPlayerListenerCreator");
        this.f160453a = sdkEnvironmentModule;
        this.f160454b = vmapRequestConfig;
        this.f160455c = applicationContext;
        this.f160456d = adPlayerCreator;
        this.f160457e = videoPlayerCreator;
        this.f160458f = exoPlayerListenerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ui0 m142358a() {
        Context context = this.f160455c;
        lo1 lo1Var = this.f160453a;
        vn0 vn0Var = new vn0(context, lo1Var, this.f160454b, new vh0(context, lo1Var));
        C21980l8 adStateDataController = new C21980l8(new C22113n8(null), new C21714h5(null), new C22420s4());
        tc1 tc1Var = new tc1();
        q62 q62Var = new q62(C16907C.TIME_UNSET);
        h30 h30Var = new h30();
        rc1 playerStateController = new rc1(tc1Var, q62Var, h30Var, new xc1(h30Var), new hc1(h30Var));
        q62 q62VarM140287a = playerStateController.m140287a();
        h30 h30VarM140289c = playerStateController.m140289c();
        sd1 positionProviderHolder = new sd1(null, null);
        C22353r5 adPlayerEventsController = new C22353r5(new C21849j8(new n40(positionProviderHolder, q62VarM140287a)));
        m72 videoPlayerEventsController = new m72();
        C21934kj bindingControllerHolder = new C21934kj(null);
        this.f160458f.getClass();
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(videoPlayerEventsController, "videoEventsController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        C22113n8 c22113n8M138494b = adStateDataController.m138494b();
        C21714h5 c21714h5M138495c = adStateDataController.m138495c();
        h30 h30VarM140289c2 = playerStateController.m140289c();
        q62 q62VarM140287a2 = playerStateController.m140287a();
        C21517e3 c21517e3 = new C21517e3(bindingControllerHolder, adStateDataController, playerStateController, adPlayerEventsController, adStateDataController.m138494b(), adStateDataController.m138495c(), playerStateController.m140289c(), playerStateController.m140291e(), playerStateController.m140290d(), new C21971l5());
        n62 n62Var = new n62(c21714h5M138495c, q62VarM140287a2, positionProviderHolder, videoPlayerEventsController, new l62(positionProviderHolder, q62VarM140287a2));
        pc1 pc1Var = new pc1(c22113n8M138494b, c21517e3, n62Var, adPlayerEventsController);
        ec1 ec1Var = new ec1(c21714h5M138495c, positionProviderHolder, q62VarM140287a2, pc1Var, new sn0(positionProviderHolder, q62VarM140287a2));
        jc1 jc1Var = new jc1(c22113n8M138494b, adPlayerEventsController, new C22820y9());
        n40 n40Var = new n40(positionProviderHolder, q62VarM140287a2);
        C21521e5 c21521e5 = new C21521e5(adStateDataController, n40Var, n62Var, adStateDataController.m138494b(), adStateDataController.m138495c());
        C21714h5 c21714h5M138495c2 = adStateDataController.m138495c();
        C22420s4 c22420s4M138493a = adStateDataController.m138493a();
        tc1 tc1VarM140290d = playerStateController.m140290d();
        sb1 sb1Var = new sb1(bindingControllerHolder, playerStateController, adStateDataController, n62Var, n40Var, c21517e3, c21521e5, c21714h5M138495c2, c22420s4M138493a, tc1VarM140290d, playerStateController.m140289c(), new e82(tc1VarM140290d, n62Var));
        c30 c30Var = new c30(bindingControllerHolder, h30VarM140289c2, ec1Var, pc1Var, jc1Var, new dy1(c21714h5M138495c, playerStateController, new C21255aa(bindingControllerHolder, c21714h5M138495c, q62VarM140287a2, positionProviderHolder), sb1Var, playerStateController.m140290d(), playerStateController.m140287a(), new d12()), sb1Var);
        C21839j5 c21839j5 = new C21839j5(q62VarM140287a, new C22477t2(q62VarM140287a));
        this.f160456d.getClass();
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        C22113n8 c22113n8M138494b2 = adStateDataController.m138494b();
        C21714h5 c21714h5M138495c3 = adStateDataController.m138495c();
        q62 q62VarM140287a3 = playerStateController.m140287a();
        h30 h30VarM140289c3 = playerStateController.m140289c();
        lf1 lf1Var = new lf1(new C21974l6(c22113n8M138494b2, playerStateController, playerStateController.m140290d(), playerStateController.m140289c()));
        h30VarM140289c3.m136894a(lf1Var);
        C22605v5 c22605v5 = new C22605v5(adStateDataController, new C22670w3(q62VarM140287a3, c21714h5M138495c3, new C22477t2(q62VarM140287a3)), new pj0());
        C22113n8 c22113n8M138494b3 = adStateDataController.m138494b();
        C22420s4 c22420s4M138493a2 = adStateDataController.m138493a();
        tc1 tc1VarM140290d2 = playerStateController.m140290d();
        hc1 hc1VarM140288b = playerStateController.m140288b();
        C22292q5 c22292q5 = new C22292q5(adStateDataController, playerStateController);
        int i3 = oj0.f156346f;
        q20 q20Var = new q20(c22113n8M138494b2, playerStateController, lf1Var, c22605v5, new C22483t5(adStateDataController, playerStateController, adPlayerEventsController, c22113n8M138494b3, c22420s4M138493a2, tc1VarM140290d2, hc1VarM140288b, c22292q5, oj0.C22192a.m139485a()), adPlayerEventsController, playerStateController.m140290d(), playerStateController.m140291e());
        this.f160457e.getClass();
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoPlayerEventsController, "videoPlayerEventsController");
        C22113n8 c22113n8M138494b4 = adStateDataController.m138494b();
        h30 h30VarM140289c4 = playerStateController.m140289c();
        lf1 lf1Var2 = new lf1(new t72(c22113n8M138494b4, playerStateController, positionProviderHolder, playerStateController.m140287a(), playerStateController.m140290d()));
        h30VarM140289c4.m136894a(lf1Var2);
        gq1 gq1Var = new gq1(lf1Var2, playerStateController.m140291e(), videoPlayerEventsController);
        Context context2 = this.f160455c;
        lo1 lo1Var2 = this.f160453a;
        Context applicationContext = context2.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        return new ui0(adStateDataController, c21839j5, new C21800ij(context2, lo1Var2, q20Var, gq1Var, applicationContext), bindingControllerHolder, vn0Var, playerStateController, new v20(bindingControllerHolder, adStateDataController, adPlayerEventsController, h30VarM140289c, this.f160453a.mo138625b(), adStateDataController.m138494b(), adStateDataController.m138493a(), adStateDataController.m138495c(), new C22820y9(), new Handler(Looper.getMainLooper())), positionProviderHolder, c30Var, new w32(), adStateDataController.m138494b(), adStateDataController.m138495c(), playerStateController.m140289c(), playerStateController.m140290d());
    }
}
