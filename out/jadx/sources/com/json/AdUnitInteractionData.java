package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.b2, reason: from toString */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/b2;", "", "", "a", "impressionTimeout", "", "toString", "", "hashCode", "other", "", "equals", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "<init>", "(J)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AdUnitInteractionData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long impressionTimeout;

    public AdUnitInteractionData(long j3) {
        this.impressionTimeout = j3;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdUnitInteractionData m93617a(AdUnitInteractionData adUnitInteractionData, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = adUnitInteractionData.impressionTimeout;
        }
        return adUnitInteractionData.m93619a(j3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getImpressionTimeout() {
        return this.impressionTimeout;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdUnitInteractionData m93619a(long impressionTimeout) {
        return new AdUnitInteractionData(impressionTimeout);
    }

    /* JADX INFO: renamed from: b */
    public final long m93620b() {
        return this.impressionTimeout;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdUnitInteractionData) && this.impressionTimeout == ((AdUnitInteractionData) other).impressionTimeout;
    }

    public int hashCode() {
        return AbstractC3742q.m42684a(this.impressionTimeout);
    }

    @NotNull
    public String toString() {
        return "AdUnitInteractionData(impressionTimeout=" + this.impressionTimeout + ')';
    }
}
