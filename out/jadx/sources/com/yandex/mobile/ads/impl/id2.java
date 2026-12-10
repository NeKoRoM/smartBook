package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdTheme;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class id2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ck1 f153737a;

    public /* synthetic */ id2() {
        this(new ck1());
    }

    @JvmOverloads
    public id2(@NotNull ck1 requestedAdThemeFactory) {
        Intrinsics.m151744j(requestedAdThemeFactory, "requestedAdThemeFactory");
        this.f153737a = requestedAdThemeFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22422s6 m137430a(@NotNull String adUnitId, @NotNull AdRequest adRequest) {
        bk1 bk1VarM134961a;
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(adRequest, "adRequest");
        AdTheme preferredTheme = adRequest.getPreferredTheme();
        if (preferredTheme != null) {
            this.f153737a.getClass();
            bk1VarM134961a = ck1.m134961a(preferredTheme);
        } else {
            bk1VarM134961a = null;
        }
        return new C22422s6.a(adUnitId).m140637a(adRequest.getCom.ironsource.mediationsdk.IronSourceSegment.AGE java.lang.String()).m140645d(adRequest.getBiddingData()).m140644c(adRequest.getGender()).m140643b(adRequest.getContextQuery()).m140638a(adRequest.getContextTags()).m140635a(adRequest.getLocation()).m140639a(adRequest.getParameters()).m140636a(bk1VarM134961a).m140641a();
    }
}
