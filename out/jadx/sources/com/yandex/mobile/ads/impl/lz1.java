package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class lz1 implements t71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hg0 f155283a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jg0 f155284b;

    /* JADX INFO: renamed from: c */
    private boolean f155285c;

    /* JADX INFO: renamed from: d */
    private int f155286d;

    /* JADX INFO: renamed from: e */
    private boolean f155287e;

    /* JADX INFO: renamed from: f */
    private boolean f155288f;

    public lz1(@NotNull hg0 impressionReporter, @NotNull jg0 impressionTrackingReportTypes) {
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(impressionTrackingReportTypes, "impressionTrackingReportTypes");
        this.f155283a = impressionReporter;
        this.f155284b = impressionTrackingReportTypes;
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135555a(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f155283a.m136995a(adResponse);
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135556a(@NotNull lr1 showNoticeType) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        if (this.f155285c) {
            return;
        }
        this.f155285c = true;
        this.f155283a.m136992a(this.f155284b.m137764c());
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135557a(@NotNull lr1 showNoticeType, @NotNull c22 validationResult) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        Intrinsics.m151744j(validationResult, "validationResult");
        int i3 = this.f155286d + 1;
        this.f155286d = i3;
        if (i3 == 20) {
            this.f155287e = true;
            this.f155283a.m136997b(this.f155284b.m137763b(), validationResult);
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135558a(@NotNull lr1 showNoticeType, @NotNull List<? extends lr1> notTrackedShowNoticeTypes) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        Intrinsics.m151744j(notTrackedShowNoticeTypes, "notTrackedShowNoticeTypes");
        if (this.f155288f) {
            return;
        }
        this.f155288f = true;
        this.f155283a.m136994a(this.f155284b.m137765d(), MapsKt.m151196g(TuplesKt.m150704a("failure_tracked", Boolean.valueOf(this.f155287e))));
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135559a(@NotNull List<z71> forcedFailures) {
        Intrinsics.m151744j(forcedFailures, "forcedFailures");
        z71 z71Var = (z71) CollectionsKt.m151152w0(forcedFailures);
        if (z71Var == null) {
            return;
        }
        this.f155283a.m136993a(this.f155284b.m137762a(), z71Var.m143521b());
    }

    @Override // com.yandex.mobile.ads.impl.t71
    public final void invalidate() {
        this.f155285c = false;
        this.f155286d = 0;
        this.f155287e = false;
        this.f155288f = false;
    }
}
