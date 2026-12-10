package com.json;

import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.r1, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J/\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/r1;", "", "", "a", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/lj;", "c", "userId", "providerList", "publisherDataHolder", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "Lcom/ironsource/lj;", "e", "()Lcom/ironsource/lj;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/lj;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AdUnitCommonData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<NetworkSettings> providerList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13709lj publisherDataHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public AdUnitCommonData(@Nullable String str, @NotNull List<? extends NetworkSettings> providerList, @NotNull C13709lj publisherDataHolder) {
        Intrinsics.m151744j(providerList, "providerList");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
        this.userId = str;
        this.providerList = providerList;
        this.publisherDataHolder = publisherDataHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdUnitCommonData m97661a(AdUnitCommonData adUnitCommonData, String str, List list, C13709lj c13709lj, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = adUnitCommonData.userId;
        }
        if ((i3 & 2) != 0) {
            list = adUnitCommonData.providerList;
        }
        if ((i3 & 4) != 0) {
            c13709lj = adUnitCommonData.publisherDataHolder;
        }
        return adUnitCommonData.m97662a(str, list, c13709lj);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdUnitCommonData m97662a(@Nullable String userId, @NotNull List<? extends NetworkSettings> providerList, @NotNull C13709lj publisherDataHolder) {
        Intrinsics.m151744j(providerList, "providerList");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
        return new AdUnitCommonData(userId, providerList, publisherDataHolder);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<NetworkSettings> m97664b() {
        return this.providerList;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final C13709lj getPublisherDataHolder() {
        return this.publisherDataHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<NetworkSettings> m97666d() {
        return this.providerList;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C13709lj m97667e() {
        return this.publisherDataHolder;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitCommonData)) {
            return false;
        }
        AdUnitCommonData adUnitCommonData = (AdUnitCommonData) other;
        return Intrinsics.m151739e(this.userId, adUnitCommonData.userId) && Intrinsics.m151739e(this.providerList, adUnitCommonData.providerList) && Intrinsics.m151739e(this.publisherDataHolder, adUnitCommonData.publisherDataHolder);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m97668f() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.userId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.providerList.hashCode()) * 31) + this.publisherDataHolder.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdUnitCommonData(userId=" + this.userId + ", providerList=" + this.providerList + ", publisherDataHolder=" + this.publisherDataHolder + ')';
    }
}
