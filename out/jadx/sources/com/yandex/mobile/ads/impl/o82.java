package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class o82 implements n82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n82 f156213a;

    /* JADX INFO: renamed from: b */
    private boolean f156214b;

    /* JADX INFO: renamed from: c */
    private boolean f156215c;

    public o82(@NotNull C22705wo videoTracker) {
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f156213a = videoTracker;
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137442a() {
        this.f156213a.mo137442a();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137443a(float f3) {
        this.f156213a.mo137443a(f3);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137444a(float f3, long j3) {
        this.f156213a.mo137444a(f3, j3);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137445a(@NotNull View view, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        this.f156213a.mo137445a(view, friendlyOverlays);
        this.f156214b = false;
        this.f156215c = false;
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137446a(@NotNull c52 error) {
        Intrinsics.m151744j(error, "error");
        this.f156213a.mo137446a(error);
        mo137458k();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137447a(@NotNull n82.EnumC22114a quartile) {
        Intrinsics.m151744j(quartile, "quartile");
        this.f156213a.mo137447a(quartile);
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137448a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
        this.f156213a.mo137448a(assetName);
        mo137455h();
        mo137461n();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: b */
    public final void mo137449b() {
        this.f156213a.mo137449b();
        mo137458k();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: c */
    public final void mo137450c() {
        this.f156213a.mo137450c();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: d */
    public final void mo137451d() {
        this.f156213a.mo137451d();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: e */
    public final void mo137452e() {
        this.f156213a.mo137452e();
        mo137458k();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: f */
    public final void mo137453f() {
        this.f156213a.mo137453f();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: g */
    public final void mo137454g() {
        this.f156213a.mo137454g();
        mo137458k();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: h */
    public final void mo137455h() {
        if (this.f156214b) {
            return;
        }
        this.f156214b = true;
        this.f156213a.mo137455h();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: i */
    public final void mo137456i() {
        this.f156213a.mo137456i();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: j */
    public final void mo137457j() {
        this.f156213a.mo137457j();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: k */
    public final void mo137458k() {
        this.f156213a.mo137458k();
        this.f156214b = false;
        this.f156215c = false;
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: l */
    public final void mo137459l() {
        this.f156213a.mo137459l();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: m */
    public final void mo137460m() {
        this.f156213a.mo137460m();
        mo137455h();
        mo137461n();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: n */
    public final void mo137461n() {
        if (this.f156215c) {
            return;
        }
        this.f156215c = true;
        this.f156213a.mo137461n();
    }
}
