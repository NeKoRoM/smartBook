package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class yn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22737xa f161492a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c20 f161493b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final eo1 f161494c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ao1 f161495d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final uj1 f161496e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final co1 f161497f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Context f161498g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yn1$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC22849a {
        /* JADX INFO: renamed from: a */
        void mo143280a(@NotNull sa2 sa2Var);

        /* JADX INFO: renamed from: a */
        void mo143281a(@NotNull un1 un1Var);
    }

    public /* synthetic */ yn1(Context context, hj1 hj1Var, C22737xa c22737xa, c20 c20Var) {
        eo1 eo1Var = new eo1(context, hj1Var);
        int i3 = ao1.f150020d;
        ao1 ao1VarM134064a = ao1.C21289a.m134064a();
        int i4 = uj1.f159247c;
        this(context, hj1Var, c22737xa, c20Var, eo1Var, ao1VarM134064a, uj1.C22563a.m141448a(), new co1());
    }

    public yn1(@NotNull Context context, @NotNull hj1 reporter, @NotNull C22737xa advertisingConfiguration, @NotNull c20 environmentController, @NotNull eo1 requestPolicy, @NotNull ao1 sdkConfigurationProvider, @NotNull uj1 requestManager, @NotNull co1 queryConfigurator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(environmentController, "environmentController");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(sdkConfigurationProvider, "sdkConfigurationProvider");
        Intrinsics.m151744j(requestManager, "requestManager");
        Intrinsics.m151744j(queryConfigurator, "queryConfigurator");
        this.f161492a = advertisingConfiguration;
        this.f161493b = environmentController;
        this.f161494c = requestPolicy;
        this.f161495d = sdkConfigurationProvider;
        this.f161496e = requestManager;
        this.f161497f = queryConfigurator;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f161498g = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m143278a() {
        uj1 uj1Var = this.f161496e;
        Context context = this.f161498g;
        uj1Var.getClass();
        uj1.m141443a(context, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m143279a(@NotNull rq1 sensitiveModeChecker, @NotNull zn1.C22901a.b listener) {
        String str;
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(listener, "listener");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(this.f161498g);
        if (un1VarM142488a != null && !this.f161494c.mo135883a()) {
            listener.mo143281a(un1VarM142488a);
            return;
        }
        fo1 fo1Var = new fo1(this.f161498g, this.f161495d, listener);
        b20 b20VarM134686c = this.f161493b.m134686c();
        Context context = this.f161498g;
        String strM134157a = b20VarM134686c.m134157a();
        if (strM134157a == null || strM134157a.length() == 0) {
            str = null;
        } else {
            String strM134982a = this.f161497f.m134982a(context, sensitiveModeChecker, this.f161492a, b20VarM134686c);
            StringBuilder sb = new StringBuilder();
            sb.append(strM134157a);
            if (!Intrinsics.m151739e(String.valueOf(StringsKt.m158065A1(sb)), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            }
            sb.append("v1/startup");
            sb.append("?");
            sb.append(strM134982a);
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            str = string;
        }
        if (str == null || str.length() == 0) {
            fo1Var.mo133953a((sa2) new C21898k3(EnumC22288q3.f157082i, null));
            return;
        }
        do1 request = new do1(this.f161498g, str, this.f161494c, b20VarM134686c.m134161c(), fo1Var);
        request.m138246b(this);
        uj1 uj1Var = this.f161496e;
        Context context2 = this.f161498g;
        synchronized (uj1Var) {
            Intrinsics.m151744j(context2, "context");
            Intrinsics.m151744j(request, "request");
            n71.m139058a(context2).m142443a(request);
        }
    }
}
