package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.impl.y90;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i90<T extends y90<T>> extends lc0 {

    /* JADX INFO: renamed from: A */
    @Nullable
    private c90<T> f153659A;

    /* JADX INFO: renamed from: B */
    @Nullable
    private c90<T> f153660B;

    /* JADX INFO: renamed from: C */
    @Nullable
    private T f153661C;

    /* JADX INFO: renamed from: w */
    @NotNull
    private final j90<T> f153662w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final s90<T> f153663x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final oc0 f153664y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final e90 f153665z;

    public /* synthetic */ i90(Context context, C21645g3 c21645g3, lo1 lo1Var, j90 j90Var, C22874z4 c22874z4, s90 s90Var, oc0 oc0Var) {
        this(context, c21645g3, lo1Var, j90Var, c22874z4, s90Var, oc0Var, new e90(lo1Var));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i90(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull lo1 sdkEnvironmentModule, @NotNull j90<T> fullScreenLoadEventListener, @NotNull C22874z4 adLoadingPhasesManager, @NotNull s90<T> fullscreenAdContentFactory, @NotNull oc0 htmlAdResponseReportManager, @NotNull e90 adResponseControllerFactoryCreator) {
        super(context, adConfiguration, adLoadingPhasesManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(fullScreenLoadEventListener, "fullScreenLoadEventListener");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(fullscreenAdContentFactory, "fullscreenAdContentFactory");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(adResponseControllerFactoryCreator, "adResponseControllerFactoryCreator");
        this.f153662w = fullScreenLoadEventListener;
        this.f153663x = fullscreenAdContentFactory;
        this.f153664y = htmlAdResponseReportManager;
        this.f153665z = adResponseControllerFactoryCreator;
        m134459a(C21590f8.f152312a.m135467a());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract c90<T> mo133929a(@NotNull d90 d90Var);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public void mo133680a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        super.mo133680a((C21976l7<T>) adResponse);
        this.f153664y.m139404a(adResponse);
        this.f153664y.m139403a(m134469e());
        c90<T> c90VarMo133929a = mo133929a(this.f153665z.m135731a(adResponse));
        this.f153660B = this.f153659A;
        this.f153659A = c90VarMo133929a;
        this.f153661C = (T) this.f153663x.mo136747a(adResponse, m134469e(), c90VarMo133929a);
        Context contextM139722a = C22219p0.m139722a();
        if (contextM139722a != null) {
            dl0.m135495a(new Object[0]);
        }
        if (contextM139722a == null) {
            contextM139722a = m134474j();
        }
        c90VarMo133929a.mo116356a(contextM139722a, adResponse);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    protected final void mo133678a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f153662w.mo137005a(error);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: d */
    public final void mo134468d() {
        if (C21850j9.m137715a((InterfaceC21875jm) this)) {
            return;
        }
        Context contextM134474j = m134474j();
        c90[] c90VarArr = {this.f153660B, this.f153659A};
        for (int i3 = 0; i3 < 2; i3++) {
            c90 c90Var = c90VarArr[i3];
            if (c90Var != null) {
                c90Var.mo116355a(contextM134474j);
            }
        }
        super.mo134468d();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: p */
    protected final void mo134480p() {
        C22224p3 error = C22485t6.m141007o();
        Intrinsics.m151744j(error, "error");
        this.f153662w.mo137005a(error);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: q */
    protected final void mo134481q() {
        T t2 = this.f153661C;
        if (t2 != null) {
            this.f153662w.mo137007a(t2);
        } else {
            this.f153662w.mo137005a(C22485t6.m141003k());
        }
    }
}
