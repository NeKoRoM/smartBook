package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdSize;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.c6 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019B\t\b\u0010¢\u0006\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m150671d2 = {"Lcom/ironsource/c6;", "Lcom/ironsource/b1;", "Lcom/unity3d/mediation/LevelPlayAdSize;", "f", "Lcom/unity3d/mediation/LevelPlayAdSize;", "g", "()Lcom/unity3d/mediation/LevelPlayAdSize;", C14170v8.h.f104151O, "", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "autoRefresh", "", "Ljava/lang/Long;", "i", "()Ljava/lang/Long;", "refreshInterval", "", "adUnitId", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/ts;", "testSuiteLoadAdConfig", "<init>", "(Ljava/lang/String;Lcom/ironsource/mediationsdk/model/Placement;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/Boolean;Ljava/lang/Long;Lcom/ironsource/ts;)V", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13350c6 extends C13309b1 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final LevelPlayAdSize adSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final Boolean autoRefresh;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final Long refreshInterval;

    public C13350c6() {
        this("", null, null, null, null, null, 62, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13350c6(@NotNull String adUnitId, @Nullable Placement placement, @NotNull LevelPlayAdSize adSize, @Nullable Boolean bool, @Nullable Long l2, @Nullable C14116ts c14116ts) {
        super(IronSource.AD_UNIT.BANNER, adUnitId, placement, c14116ts);
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(adSize, "adSize");
        this.adSize = adSize;
        this.autoRefresh = bool;
        this.refreshInterval = l2;
    }

    public /* synthetic */ C13350c6(String str, Placement placement, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l2, C14116ts c14116ts, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : placement, (i3 & 4) != 0 ? LevelPlayAdSize.BANNER : levelPlayAdSize, (i3 & 8) != 0 ? null : bool, (i3 & 16) != 0 ? null : l2, (i3 & 32) == 0 ? c14116ts : null);
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final LevelPlayAdSize getAdSize() {
        return this.adSize;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getAutoRefresh() {
        return this.autoRefresh;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getRefreshInterval() {
        return this.refreshInterval;
    }
}
