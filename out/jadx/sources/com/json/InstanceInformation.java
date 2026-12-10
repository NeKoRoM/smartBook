package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fh, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J)\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/fh;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "instanceId", "instanceType", "dynamicDemandSourceId", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "I", "f", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class InstanceInformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String instanceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int instanceType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String dynamicDemandSourceId;

    public InstanceInformation() {
        this(null, 0, null, 7, null);
    }

    public InstanceInformation(@NotNull String instanceId, int i3, @Nullable String str) {
        Intrinsics.m151744j(instanceId, "instanceId");
        this.instanceId = instanceId;
        this.instanceType = i3;
        this.dynamicDemandSourceId = str;
    }

    public /* synthetic */ InstanceInformation(String str, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InstanceInformation m94679a(InstanceInformation instanceInformation, String str, int i3, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = instanceInformation.instanceId;
        }
        if ((i4 & 2) != 0) {
            i3 = instanceInformation.instanceType;
        }
        if ((i4 & 4) != 0) {
            str2 = instanceInformation.dynamicDemandSourceId;
        }
        return instanceInformation.m94680a(str, i3, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InstanceInformation m94680a(@NotNull String instanceId, int instanceType, @Nullable String dynamicDemandSourceId) {
        Intrinsics.m151744j(instanceId, "instanceId");
        return new InstanceInformation(instanceId, instanceType, dynamicDemandSourceId);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getInstanceType() {
        return this.instanceType;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDynamicDemandSourceId() {
        return this.dynamicDemandSourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m94684d() {
        return this.dynamicDemandSourceId;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m94685e() {
        return this.instanceId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstanceInformation)) {
            return false;
        }
        InstanceInformation instanceInformation = (InstanceInformation) other;
        return Intrinsics.m151739e(this.instanceId, instanceInformation.instanceId) && this.instanceType == instanceInformation.instanceType && Intrinsics.m151739e(this.dynamicDemandSourceId, instanceInformation.dynamicDemandSourceId);
    }

    /* JADX INFO: renamed from: f */
    public final int m94686f() {
        return this.instanceType;
    }

    public int hashCode() {
        int iHashCode = ((this.instanceId.hashCode() * 31) + this.instanceType) * 31;
        String str = this.dynamicDemandSourceId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "InstanceInformation(instanceId=" + this.instanceId + ", instanceType=" + this.instanceType + ", dynamicDemandSourceId=" + this.dynamicDemandSourceId + ')';
    }
}
