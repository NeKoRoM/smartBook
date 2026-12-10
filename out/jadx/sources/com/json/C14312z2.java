package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Calendar;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.z2 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019R\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0019¨\u0006\u001e"}, m150671d2 = {"Lcom/ironsource/z2;", "", "Lcom/ironsource/tr;", "a", "Lcom/ironsource/tr;", "e", "()Lcom/ironsource/tr;", "recordType", "Lcom/ironsource/we;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/we;", "()Lcom/ironsource/we;", "adProvider", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "adInstanceId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "f", "()J", "timestamp", "", "()Ljava/util/Map;", "asFullHistoryMap", "asCurrentlyLoadedAdsMap", "<init>", "(Lcom/ironsource/tr;Lcom/ironsource/we;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14312z2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final EnumC14115tr recordType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final EnumC14213we adProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String adInstanceId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long timestamp;

    public C14312z2(@NotNull EnumC14115tr recordType, @NotNull EnumC14213we adProvider, @NotNull String adInstanceId) {
        Intrinsics.m151744j(recordType, "recordType");
        Intrinsics.m151744j(adProvider, "adProvider");
        Intrinsics.m151744j(adInstanceId, "adInstanceId");
        this.recordType = recordType;
        this.adProvider = adProvider;
        this.adInstanceId = adInstanceId;
        this.timestamp = Calendar.getInstance().getTimeInMillis() / ((long) 1000);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdInstanceId() {
        return this.adInstanceId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC14213we getAdProvider() {
        return this.adProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, Object> m99097c() {
        return MapsKt.m151210o(TuplesKt.m150704a(C14107tj.SESSION_HISTORY_KEY_AD_PROVIDER, Integer.valueOf(this.adProvider.getId())), TuplesKt.m150704a("ts", String.valueOf(this.timestamp)));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Map<String, Object> m99098d() {
        return MapsKt.m151210o(TuplesKt.m150704a(C14107tj.SESSION_HISTORY_KEY_AD_ID, this.adInstanceId), TuplesKt.m150704a(C14107tj.SESSION_HISTORY_KEY_AD_PROVIDER, Integer.valueOf(this.adProvider.getId())), TuplesKt.m150704a("ts", String.valueOf(this.timestamp)), TuplesKt.m150704a("rt", Integer.valueOf(this.recordType.ordinal())));
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC14115tr getRecordType() {
        return this.recordType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }
}
