package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes7.dex */
public final class r40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21747hq f157550a;

    /* JADX INFO: renamed from: b */
    private final long f157551b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22156o0.a f157552c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final FalseClick f157553d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Map<String, Object> f157554e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final C21576f f157555f;

    public r40(@NotNull EnumC21747hq adType, long j3, @NotNull C22156o0.a activityInteractionType, @Nullable FalseClick falseClick, @NotNull Map<String, ? extends Object> reportData, @Nullable C21576f c21576f) {
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(activityInteractionType, "activityInteractionType");
        Intrinsics.m151744j(reportData, "reportData");
        this.f157550a = adType;
        this.f157551b = j3;
        this.f157552c = activityInteractionType;
        this.f157553d = falseClick;
        this.f157554e = reportData;
        this.f157555f = c21576f;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21576f m140233a() {
        return this.f157555f;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22156o0.a m140234b() {
        return this.f157552c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final EnumC21747hq m140235c() {
        return this.f157550a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final FalseClick m140236d() {
        return this.f157553d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, Object> m140237e() {
        return this.f157554e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) obj;
        return this.f157550a == r40Var.f157550a && this.f157551b == r40Var.f157551b && this.f157552c == r40Var.f157552c && Intrinsics.m151739e(this.f157553d, r40Var.f157553d) && Intrinsics.m151739e(this.f157554e, r40Var.f157554e) && Intrinsics.m151739e(this.f157555f, r40Var.f157555f);
    }

    /* JADX INFO: renamed from: f */
    public final long m140238f() {
        return this.f157551b;
    }

    public final int hashCode() {
        int iHashCode = (this.f157552c.hashCode() + ((AbstractC3742q.m42684a(this.f157551b) + (this.f157550a.hashCode() * 31)) * 31)) * 31;
        FalseClick falseClick = this.f157553d;
        int iHashCode2 = (this.f157554e.hashCode() + ((iHashCode + (falseClick == null ? 0 : falseClick.hashCode())) * 31)) * 31;
        C21576f c21576f = this.f157555f;
        return iHashCode2 + (c21576f != null ? c21576f.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "FalseClickData(adType=" + this.f157550a + ", startTime=" + this.f157551b + ", activityInteractionType=" + this.f157552c + ", falseClick=" + this.f157553d + ", reportData=" + this.f157554e + ", abExperiments=" + this.f157555f + ")";
    }
}
