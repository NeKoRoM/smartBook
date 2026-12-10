package com.yandex.mobile.ads.impl;

import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.os */
/* JADX INFO: loaded from: classes7.dex */
public final class C22208os implements n82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21625fs f156452a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l82 f156453b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final t62 f156454c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ak0 f156455d;

    /* JADX INFO: renamed from: e */
    private boolean f156456e;

    public C22208os(@NotNull C21625fs creative, @NotNull l82 eventsTracker, @NotNull t62 videoEventUrlsTracker) {
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(eventsTracker, "eventsTracker");
        Intrinsics.m151744j(videoEventUrlsTracker, "videoEventUrlsTracker");
        this.f156452a = creative;
        this.f156453b = eventsTracker;
        this.f156454c = videoEventUrlsTracker;
        this.f156455d = new ak0(new C21686gs());
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137442a() {
        this.f156453b.m138497a(this.f156452a, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137443a(float f3) {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137444a(float f3, long j3) {
        if (this.f156456e) {
            return;
        }
        this.f156456e = true;
        this.f156453b.m138497a(this.f156452a, "start");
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
        Intrinsics.m151744j(error, "error");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137447a(@NotNull n82.EnumC22114a quartile) {
        String str;
        Intrinsics.m151744j(quartile, "quartile");
        int iOrdinal = quartile.ordinal();
        if (iOrdinal == 0) {
            str = "firstQuartile";
        } else if (iOrdinal == 1) {
            str = CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "thirdQuartile";
        }
        this.f156453b.m138497a(this.f156452a, str);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137448a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
        if (!this.f156456e) {
            this.f156456e = true;
            this.f156453b.m138497a(this.f156452a, "start");
        }
        this.f156454c.m141022a(this.f156455d.m134008a(this.f156452a, assetName).m137690b(), null);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: b */
    public final void mo137449b() {
        this.f156453b.m138497a(this.f156452a, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: c */
    public final void mo137450c() {
        this.f156453b.m138497a(this.f156452a, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: d */
    public final void mo137451d() {
        this.f156453b.m138497a(this.f156452a, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: e */
    public final void mo137452e() {
        this.f156453b.m138497a(this.f156452a, "skip");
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
        this.f156453b.m138497a(this.f156452a, "creativeView");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: i */
    public final void mo137456i() {
        C21625fs creative = this.f156452a;
        Intrinsics.m151744j(creative, "creative");
        this.f156453b.m138497a(new C21952ks(creative), "creativeRenderingStart");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: j */
    public final void mo137457j() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: k */
    public final void mo137458k() {
        this.f156456e = false;
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: l */
    public final void mo137459l() {
        this.f156453b.m138497a(this.f156452a, CampaignEx.JSON_NATIVE_VIDEO_MUTE);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: m */
    public final void mo137460m() {
        if (!this.f156456e) {
            this.f156456e = true;
            this.f156453b.m138497a(this.f156452a, "start");
        }
        this.f156453b.m138497a(this.f156452a, "clickTracking");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: n */
    public final void mo137461n() {
    }
}
