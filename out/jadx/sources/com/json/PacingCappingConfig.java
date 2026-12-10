package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.pn, reason: from toString */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/pn;", "", "", "a", "Lcom/ironsource/g8;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "toString", "J", "timeInterval", "Lcom/ironsource/g8;", "unit", "<init>", "(JLcom/ironsource/g8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class PacingCappingConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long timeInterval;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final EnumC13507g8 unit;

    public PacingCappingConfig(long j3, @NotNull EnumC13507g8 unit) {
        Intrinsics.m151744j(unit, "unit");
        this.timeInterval = j3;
        this.unit = unit;
    }

    public /* synthetic */ PacingCappingConfig(long j3, EnumC13507g8 enumC13507g8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, (i3 & 2) != 0 ? EnumC13507g8.Second : enumC13507g8);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getTimeInterval() {
        return this.timeInterval;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC13507g8 getUnit() {
        return this.unit;
    }

    @NotNull
    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.timeInterval + " unit=" + this.unit + ')';
    }
}
