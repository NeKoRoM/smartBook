package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.yandex.div.R;
import com.yandex.div.core.DivConfiguration;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156603a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f156604b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final lt1 f156605c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final o50 f156606d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Lazy f156607e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p50$a */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C22228a extends Lambda implements Function0<n50> {
        C22228a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return p50.m139744a(p50.this);
        }
    }

    public /* synthetic */ p50(Context context, hj1 hj1Var) {
        this(context, hj1Var, new lt1(), new o50());
    }

    public p50(@NotNull Context appContext, @NotNull hj1 reporter, @NotNull lt1 sliderDivConfigurationCreator, @NotNull o50 feedDivContextFactory) {
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(sliderDivConfigurationCreator, "sliderDivConfigurationCreator");
        Intrinsics.m151744j(feedDivContextFactory, "feedDivContextFactory");
        this.f156603a = appContext;
        this.f156604b = reporter;
        this.f156605c = sliderDivConfigurationCreator;
        this.f156606d = feedDivContextFactory;
        this.f156607e = LazyKt.m150666b(new C22228a());
    }

    /* JADX INFO: renamed from: a */
    public static final n50 m139744a(p50 p50Var) {
        kt1 sliderAdsBindingExtensionHandler = new kt1(p50Var.f156604b);
        lt1 lt1Var = p50Var.f156605c;
        Context context = p50Var.f156603a;
        lt1Var.getClass();
        DivConfiguration configuration = lt1.m138652a(context, sliderAdsBindingExtensionHandler);
        ContextThemeWrapper baseContext = new ContextThemeWrapper(p50Var.f156603a, R.style.f131637a);
        p50Var.f156606d.getClass();
        Intrinsics.m151744j(baseContext, "baseContext");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(sliderAdsBindingExtensionHandler, "sliderAdsBindingExtensionHandler");
        return new n50(baseContext, configuration, sliderAdsBindingExtensionHandler);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final n50 m139745a() {
        return (n50) this.f156607e.getValue();
    }
}
