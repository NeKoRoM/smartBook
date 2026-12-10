package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.k0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b0\u00101J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\n\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\n\u0010\u001aR\"\u0010!\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\n\u0010 R\"\u0010'\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\n\u0010&R\u0011\u0010(\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\u0019R\u0011\u0010-\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010,R\u0011\u0010/\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010\u0019¨\u00062"}, m150671d2 = {"Lcom/ironsource/k0;", "", "other", "", "equals", "", "hashCode", "", "toString", "Lcom/ironsource/mi;", "a", C14170v8.h.f104193p0, "Lcom/ironsource/mi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/mi;", "Lcom/ironsource/we;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/we;", "e", "()Lcom/ironsource/we;", "(Lcom/ironsource/we;)V", "adProvider", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "advertiserBundleId", "Lcom/ironsource/j1;", "Lcom/ironsource/j1;", "f", "()Lcom/ironsource/j1;", "(Lcom/ironsource/j1;)V", "adStatus", "", "D", "j", "()D", "(D)V", "lastStatusUpdateTimeStamp", InterfaceC14040f.b.AD_ID, "g", "adUnitId", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "i", "instanceId", "<init>", "(Lcom/ironsource/mi;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class C13646k0 {

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final String f100885g = "0";

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final String f100886h = "0";

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final String f100887i = "0";

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final String f100888j = "0";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13802mi adInstance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private EnumC14213we adProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private String advertiserBundleId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private EnumC13610j1 adStatus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private double lastStatusUpdateTimeStamp;

    public C13646k0(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        this.adInstance = adInstance;
        this.adProvider = EnumC14213we.UnknownProvider;
        this.advertiserBundleId = "0";
        this.adStatus = EnumC13610j1.LOAD_REQUEST;
        this.lastStatusUpdateTimeStamp = new Date().getTime() / 1000.0d;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C13646k0 m95577a(C13646k0 c13646k0, C13802mi c13802mi, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c13802mi = c13646k0.adInstance;
        }
        return c13646k0.m95578a(c13802mi);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C13646k0 m95578a(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        return new C13646k0(adInstance);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13802mi getAdInstance() {
        return this.adInstance;
    }

    /* JADX INFO: renamed from: a */
    public final void m95580a(double d3) {
        this.lastStatusUpdateTimeStamp = d3;
    }

    /* JADX INFO: renamed from: a */
    public final void m95581a(@NotNull EnumC13610j1 enumC13610j1) {
        Intrinsics.m151744j(enumC13610j1, "<set-?>");
        this.adStatus = enumC13610j1;
    }

    /* JADX INFO: renamed from: a */
    public final void m95582a(@NotNull EnumC14213we enumC14213we) {
        Intrinsics.m151744j(enumC14213we, "<set-?>");
        this.adProvider = enumC14213we;
    }

    /* JADX INFO: renamed from: a */
    public final void m95583a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.advertiserBundleId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final IronSource.AD_UNIT m95584b() {
        if (this.adInstance.m96970i()) {
            return IronSource.AD_UNIT.BANNER;
        }
        return this.adInstance.m96975n() ? IronSource.AD_UNIT.REWARDED_VIDEO : IronSource.AD_UNIT.INTERSTITIAL;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m95585c() {
        String strM96966e = this.adInstance.m96966e();
        Intrinsics.m151743i(strM96966e, "adInstance.id");
        return strM96966e;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C13802mi m95586d() {
        return this.adInstance;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC14213we getAdProvider() {
        return this.adProvider;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C13646k0)) {
            return false;
        }
        C13646k0 c13646k0 = (C13646k0) other;
        return Intrinsics.m151739e(m95585c(), c13646k0.m95585c()) && Intrinsics.m151739e(m95589g(), c13646k0.m95589g()) && m95584b() == c13646k0.m95584b() && Intrinsics.m151739e(m95591i(), c13646k0.m95591i()) && this.adProvider == c13646k0.adProvider && Intrinsics.m151739e(this.advertiserBundleId, c13646k0.advertiserBundleId) && this.adStatus == c13646k0.adStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final EnumC13610j1 getAdStatus() {
        return this.adStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m95589g() {
        String strM96964c = this.adInstance.m96964c();
        return strM96964c == null ? "0" : strM96964c;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getAdvertiserBundleId() {
        return this.advertiserBundleId;
    }

    public int hashCode() {
        return Objects.hash(m95585c(), m95589g(), m95584b(), m95591i(), this.adProvider, this.advertiserBundleId, this.adStatus, Double.valueOf(this.lastStatusUpdateTimeStamp));
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final String m95591i() {
        String strM96968g = this.adInstance.m96968g();
        Intrinsics.m151743i(strM96968g, "adInstance.name");
        return strM96968g;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final double getLastStatusUpdateTimeStamp() {
        return this.lastStatusUpdateTimeStamp;
    }

    @NotNull
    public String toString() {
        String string = new JSONObject().put(InterfaceC14040f.b.AD_ID, m95585c()).put("advertiserBundleId", this.advertiserBundleId).put("adProvider", this.adProvider.ordinal()).put("adStatus", this.adStatus.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.lastStatusUpdateTimeStamp).put("adUnitId", m95589g()).put(ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, m95584b().toString()).put("instanceId", m95591i()).toString();
        Intrinsics.m151743i(string, "JSONObject()\n        .pu…ceId)\n        .toString()");
        return string;
    }
}
