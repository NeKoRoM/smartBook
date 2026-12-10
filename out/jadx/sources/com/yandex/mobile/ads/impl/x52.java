package com.yandex.mobile.ads.impl;

import android.view.View;
import com.google.api.Service;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x52 implements n82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v32 f160780a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l82 f160781b;

    public x52(@NotNull v32 videoAd, @NotNull l82 eventsTracker) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(eventsTracker, "eventsTracker");
        this.f160780a = videoAd;
        this.f160781b = eventsTracker;
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137442a() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137443a(float f3) {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137444a(float f3, long j3) {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137445a(@NotNull View view, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137446a(@NotNull c52 error) {
        int i3;
        Intrinsics.m151744j(error, "error");
        switch (error.m134714a().ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 25:
            case 26:
                i3 = 405;
                break;
            case 7:
                i3 = 402;
                break;
            case 8:
            case 12:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                i3 = 900;
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 20:
            case 21:
            case 22:
            case 24:
            case 27:
                i3 = CommonGatewayClient.CODE_400;
                break;
            case 19:
                i3 = 401;
                break;
            case 23:
                i3 = 403;
                break;
            case 29:
                i3 = 901;
                break;
            case 30:
                i3 = 902;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.f160781b.m138498a(this.f160780a, "error", MapsKt.m151196g(TuplesKt.m150704a("[ERRORCODE]", String.valueOf(i3))));
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137447a(@NotNull n82.EnumC22114a quartile) {
        Intrinsics.m151744j(quartile, "quartile");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137448a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: b */
    public final void mo137449b() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: c */
    public final void mo137450c() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: d */
    public final void mo137451d() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: e */
    public final void mo137452e() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: f */
    public final void mo137453f() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: g */
    public final void mo137454g() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: h */
    public final void mo137455h() {
        this.f160781b.m138497a(this.f160780a, "render_impression");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: i */
    public final void mo137456i() {
        v32 videoAd = this.f160780a;
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f160781b.m138497a(new f42(videoAd), "renderingStart");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: j */
    public final void mo137457j() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: k */
    public final void mo137458k() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: l */
    public final void mo137459l() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: m */
    public final void mo137460m() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: n */
    public final void mo137461n() {
        this.f160781b.m138497a(this.f160780a, "impression");
    }
}
