package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.uk, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\n\u001a\u00020\bHÆ\u0003J;\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\bHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/ironsource/uk;", "", "Lcom/ironsource/gh;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "instanceType", "adSourceNameForEvents", "loadTimeoutInMills", "isOneFlow", "isMultipleAdObjects", "toString", "", "hashCode", "other", "equals", "Lcom/ironsource/gh;", "g", "()Lcom/ironsource/gh;", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "J", "h", "()J", "Z", "j", "()Z", "i", "<init>", "(Lcom/ironsource/gh;Ljava/lang/String;JZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class LoadTaskConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final EnumC13516gh instanceType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String adSourceNameForEvents;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long loadTimeoutInMills;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isOneFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean isMultipleAdObjects;

    public LoadTaskConfig(@NotNull EnumC13516gh instanceType, @NotNull String adSourceNameForEvents, long j3, boolean z2, boolean z3) {
        Intrinsics.m151744j(instanceType, "instanceType");
        Intrinsics.m151744j(adSourceNameForEvents, "adSourceNameForEvents");
        this.instanceType = instanceType;
        this.adSourceNameForEvents = adSourceNameForEvents;
        this.loadTimeoutInMills = j3;
        this.isOneFlow = z2;
        this.isMultipleAdObjects = z3;
    }

    public /* synthetic */ LoadTaskConfig(EnumC13516gh enumC13516gh, String str, long j3, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC13516gh, str, j3, z2, (i3 & 16) != 0 ? true : z3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ LoadTaskConfig m98525a(LoadTaskConfig loadTaskConfig, EnumC13516gh enumC13516gh, String str, long j3, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            enumC13516gh = loadTaskConfig.instanceType;
        }
        if ((i3 & 2) != 0) {
            str = loadTaskConfig.adSourceNameForEvents;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            j3 = loadTaskConfig.loadTimeoutInMills;
        }
        long j4 = j3;
        if ((i3 & 8) != 0) {
            z2 = loadTaskConfig.isOneFlow;
        }
        boolean z4 = z2;
        if ((i3 & 16) != 0) {
            z3 = loadTaskConfig.isMultipleAdObjects;
        }
        return loadTaskConfig.m98527a(enumC13516gh, str2, j4, z4, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC13516gh getInstanceType() {
        return this.instanceType;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LoadTaskConfig m98527a(@NotNull EnumC13516gh instanceType, @NotNull String adSourceNameForEvents, long loadTimeoutInMills, boolean isOneFlow, boolean isMultipleAdObjects) {
        Intrinsics.m151744j(instanceType, "instanceType");
        Intrinsics.m151744j(adSourceNameForEvents, "adSourceNameForEvents");
        return new LoadTaskConfig(instanceType, adSourceNameForEvents, loadTimeoutInMills, isOneFlow, isMultipleAdObjects);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdSourceNameForEvents() {
        return this.adSourceNameForEvents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLoadTimeoutInMills() {
        return this.loadTimeoutInMills;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsOneFlow() {
        return this.isOneFlow;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsMultipleAdObjects() {
        return this.isMultipleAdObjects;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadTaskConfig)) {
            return false;
        }
        LoadTaskConfig loadTaskConfig = (LoadTaskConfig) other;
        return this.instanceType == loadTaskConfig.instanceType && Intrinsics.m151739e(this.adSourceNameForEvents, loadTaskConfig.adSourceNameForEvents) && this.loadTimeoutInMills == loadTaskConfig.loadTimeoutInMills && this.isOneFlow == loadTaskConfig.isOneFlow && this.isMultipleAdObjects == loadTaskConfig.isMultipleAdObjects;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m98532f() {
        return this.adSourceNameForEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final EnumC13516gh m98533g() {
        return this.instanceType;
    }

    /* JADX INFO: renamed from: h */
    public final long m98534h() {
        return this.loadTimeoutInMills;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((this.instanceType.hashCode() * 31) + this.adSourceNameForEvents.hashCode()) * 31) + AbstractC3742q.m42684a(this.loadTimeoutInMills)) * 31;
        boolean z2 = this.isOneFlow;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        boolean z3 = this.isMultipleAdObjects;
        return i3 + (z3 ? 1 : z3);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m98535i() {
        return this.isMultipleAdObjects;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m98536j() {
        return this.isOneFlow;
    }

    @NotNull
    public String toString() {
        return "LoadTaskConfig(instanceType=" + this.instanceType + ", adSourceNameForEvents=" + this.adSourceNameForEvents + ", loadTimeoutInMills=" + this.loadTimeoutInMills + ", isOneFlow=" + this.isOneFlow + ", isMultipleAdObjects=" + this.isMultipleAdObjects + ')';
    }
}
