package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.common.AdTheme;
import com.yandex.mobile.ads.impl.C22422s6;
import com.yandex.mobile.ads.impl.bk1;
import com.yandex.mobile.ads.impl.ck1;
import com.yandex.mobile.ads.impl.q11;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.f */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C22921f {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ck1 f162160a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q11 f162161b;

    public /* synthetic */ C22921f() {
        this(new ck1(), new q11());
    }

    @JvmOverloads
    public C22921f(@NotNull ck1 requestedAdThemeFactory, @NotNull q11 adRequestReadyResponseProvider) {
        Intrinsics.m151744j(requestedAdThemeFactory, "requestedAdThemeFactory");
        Intrinsics.m151744j(adRequestReadyResponseProvider, "adRequestReadyResponseProvider");
        this.f162160a = requestedAdThemeFactory;
        this.f162161b = adRequestReadyResponseProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22422s6 m143653a(@NotNull NativeAdRequestConfiguration adRequestConfiguration) {
        bk1 bk1VarM134961a;
        Intrinsics.m151744j(adRequestConfiguration, "nativeAdConfiguration");
        AdTheme preferredTheme = adRequestConfiguration.getPreferredTheme();
        if (preferredTheme != null) {
            this.f162160a.getClass();
            bk1VarM134961a = ck1.m134961a(preferredTheme);
        } else {
            bk1VarM134961a = null;
        }
        this.f162161b.getClass();
        Intrinsics.m151744j(adRequestConfiguration, "adRequestConfiguration");
        return new C22422s6.a(adRequestConfiguration.getAdUnitId()).m140637a(adRequestConfiguration.getAge()).m140645d(adRequestConfiguration.getBiddingData()).m140644c(adRequestConfiguration.getGender()).m140643b(adRequestConfiguration.getContextQuery()).m140638a(adRequestConfiguration.getContextTags()).m140635a(adRequestConfiguration.getLocation()).m140639a(adRequestConfiguration.getParameters()).m140636a(bk1VarM134961a).m140640a(adRequestConfiguration.getShouldLoadImagesAutomatically()).m140642b().m140641a();
    }
}
