package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ts */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0007\u0010\u000bR\u0016\u0010\r\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/ts;", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "networkSettings", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Ljava/lang/String;", "()Ljava/lang/String;", "mAdUnitId", "mAdNetworkName", "c", "Z", "mIsBiddingNetwork", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Boolean;", "mUseTestAds", "adNetworkName", "isBiddingNetwork", "useTestAds", "adUnitId", "<init>", "(Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14116ts {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String mAdUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String mAdNetworkName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean mIsBiddingNetwork;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final Boolean mUseTestAds;

    public C14116ts(@Nullable String str, boolean z2, @Nullable Boolean bool, @Nullable String str2) {
        this.mAdUnitId = str2;
        this.mAdNetworkName = str;
        this.mIsBiddingNetwork = z2;
        this.mUseTestAds = bool;
    }

    public /* synthetic */ C14116ts(String str, boolean z2, Boolean bool, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z2, (i3 & 4) != 0 ? Boolean.FALSE : bool, (i3 & 8) != 0 ? null : str2);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMAdUnitId() {
        return this.mAdUnitId;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m98457a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(networkSettings, "networkSettings");
        Intrinsics.m151744j(adUnit, "adUnit");
        String str = this.mAdNetworkName;
        if (str == null || str.length() == 0) {
            return true;
        }
        C14338zs c14338zs = C14338zs.f104944a;
        return Intrinsics.m151739e(c14338zs.m99237a(networkSettings), this.mAdNetworkName) && c14338zs.m99248a(networkSettings, adUnit) == this.mIsBiddingNetwork;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m98458b() {
        return Intrinsics.m151739e(this.mUseTestAds, Boolean.TRUE);
    }
}
