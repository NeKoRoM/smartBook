package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class o52 implements r52.InterfaceC22355a, g52.InterfaceC21651a {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ KProperty<Object>[] f156172k = {Reflection.m151771f(new MutablePropertyReference1Impl(o52.class, "adParameterManager", "getAdParameterManager()Lcom/monetization/ads/video/render/report/VideoAdRenderingResultReporter$ResponseReportParameterManager;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(o52.class, "requestParameterManager", "getRequestParameterManager()Lcom/monetization/ads/video/render/report/VideoAdRenderingResultReporter$RequestReportParameterManager;", 0))};

    /* JADX INFO: renamed from: l */
    private static final long f156173l = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f156174a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n82 f156175b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final oa1 f156176c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final r52 f156177d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final g52 f156178e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final q52 f156179f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final h72 f156180g;

    /* JADX INFO: renamed from: h */
    private boolean f156181h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final m52 f156182i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final n52 f156183j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o52(Context context, C21645g3 c21645g3, C21976l7 c21976l7, i42 i42Var, C22874z4 c22874z4, v52 v52Var, t82 t82Var, v72 v72Var, o82 o82Var) {
        this(context, c21645g3, c21976l7, i42Var, c22874z4, v52Var, t82Var, v72Var, o82Var, oa1.C22172a.m139398a(false));
        int i3 = oa1.f156222a;
    }

    public o52(@NotNull Context context, @NotNull C21645g3 adConfiguration, @Nullable C21976l7 c21976l7, @NotNull i42 videoAdInfo, @NotNull C22874z4 adLoadingPhasesManager, @NotNull v52 videoAdStatusController, @NotNull t82 videoViewProvider, @NotNull v72 renderValidator, @NotNull o82 videoTracker, @NotNull oa1 pausableTimer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(videoAdStatusController, "videoAdStatusController");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(renderValidator, "renderValidator");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        this.f156174a = adLoadingPhasesManager;
        this.f156175b = videoTracker;
        this.f156176c = pausableTimer;
        this.f156177d = new r52(renderValidator, this);
        this.f156178e = new g52(videoAdStatusController, this);
        this.f156179f = new q52(context, adConfiguration, c21976l7, adLoadingPhasesManager);
        this.f156180g = new h72(videoAdInfo, videoViewProvider);
        Delegates delegates = Delegates.f175996a;
        this.f156182i = new m52(this);
        this.f156183j = new n52(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m139356b(o52 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m139359a(new c52(c52.EnumC21389a.f150792i, new C21436cy()));
    }

    @Override // com.yandex.mobile.ads.impl.r52.InterfaceC22355a
    /* JADX INFO: renamed from: a */
    public final void mo139358a() {
        this.f156177d.m140253b();
        C22874z4 c22874z4 = this.f156174a;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161272s;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f156175b.mo137456i();
        this.f156178e.m136604a();
        this.f156176c.mo139396a(f156173l, new qa1() { // from class: com.yandex.mobile.ads.impl.xo2
            @Override // com.yandex.mobile.ads.impl.qa1
            /* JADX INFO: renamed from: a */
            public final void mo136581a() {
                o52.m139356b(this.f161023a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m139359a(@NotNull c52 error) {
        Intrinsics.m151744j(error, "error");
        this.f156177d.m140253b();
        this.f156178e.m136605b();
        this.f156176c.stop();
        if (this.f156181h) {
            return;
        }
        this.f156181h = true;
        String lowerCase = error.m134714a().name().toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        String message = error.m134715b().getMessage();
        if (message == null) {
            message = "";
        }
        this.f156179f.m139967a(lowerCase, message);
    }

    /* JADX INFO: renamed from: a */
    public final void m139360a(@Nullable q52.InterfaceC22293a interfaceC22293a) {
        this.f156183j.setValue(this, f156172k[1], interfaceC22293a);
    }

    /* JADX INFO: renamed from: a */
    public final void m139361a(@Nullable q52.InterfaceC22294b interfaceC22294b) {
        this.f156182i.setValue(this, f156172k[0], interfaceC22294b);
    }

    @Override // com.yandex.mobile.ads.impl.g52.InterfaceC21651a
    /* JADX INFO: renamed from: b */
    public final void mo136606b() {
        this.f156179f.m139968b(this.f156180g.m136911a());
        this.f156174a.m143497a(EnumC22809y4.f161272s);
        if (this.f156181h) {
            return;
        }
        this.f156181h = true;
        this.f156179f.m139964a();
    }

    /* JADX INFO: renamed from: c */
    public final void m139362c() {
        this.f156177d.m140253b();
        this.f156178e.m136605b();
        this.f156176c.stop();
    }

    /* JADX INFO: renamed from: d */
    public final void m139363d() {
        this.f156177d.m140253b();
        this.f156178e.m136605b();
        this.f156176c.stop();
    }

    /* JADX INFO: renamed from: e */
    public final void m139364e() {
        this.f156181h = false;
        this.f156179f.m139968b(null);
        this.f156177d.m140253b();
        this.f156178e.m136605b();
        this.f156176c.stop();
    }

    /* JADX INFO: renamed from: f */
    public final void m139365f() {
        this.f156177d.m140252a();
    }
}
