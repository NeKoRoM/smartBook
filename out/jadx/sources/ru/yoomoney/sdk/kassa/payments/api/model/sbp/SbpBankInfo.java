package ru.yoomoney.sdk.kassa.payments.api.model.sbp;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/sbp/SbpBankInfo;", "", "memberId", "", "nameRus", "nameEng", "deeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeeplink", "()Ljava/lang/String;", "getMemberId", "getNameEng", "getNameRus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class SbpBankInfo {

    @NotNull
    private final String deeplink;

    @NotNull
    private final String memberId;

    @NotNull
    private final String nameEng;

    @NotNull
    private final String nameRus;

    public SbpBankInfo(@JsonProperty("member_id") @NotNull String memberId, @JsonProperty("name_rus") @NotNull String nameRus, @JsonProperty("name_eng") @NotNull String nameEng, @JsonProperty("deeplink") @NotNull String deeplink) {
        Intrinsics.m151744j(memberId, "memberId");
        Intrinsics.m151744j(nameRus, "nameRus");
        Intrinsics.m151744j(nameEng, "nameEng");
        Intrinsics.m151744j(deeplink, "deeplink");
        this.memberId = memberId;
        this.nameRus = nameRus;
        this.nameEng = nameEng;
        this.deeplink = deeplink;
    }

    public static /* synthetic */ SbpBankInfo copy$default(SbpBankInfo sbpBankInfo, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sbpBankInfo.memberId;
        }
        if ((i3 & 2) != 0) {
            str2 = sbpBankInfo.nameRus;
        }
        if ((i3 & 4) != 0) {
            str3 = sbpBankInfo.nameEng;
        }
        if ((i3 & 8) != 0) {
            str4 = sbpBankInfo.deeplink;
        }
        return sbpBankInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMemberId() {
        return this.memberId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameRus() {
        return this.nameRus;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameEng() {
        return this.nameEng;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final SbpBankInfo copy(@JsonProperty("member_id") @NotNull String memberId, @JsonProperty("name_rus") @NotNull String nameRus, @JsonProperty("name_eng") @NotNull String nameEng, @JsonProperty("deeplink") @NotNull String deeplink) {
        Intrinsics.m151744j(memberId, "memberId");
        Intrinsics.m151744j(nameRus, "nameRus");
        Intrinsics.m151744j(nameEng, "nameEng");
        Intrinsics.m151744j(deeplink, "deeplink");
        return new SbpBankInfo(memberId, nameRus, nameEng, deeplink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpBankInfo)) {
            return false;
        }
        SbpBankInfo sbpBankInfo = (SbpBankInfo) other;
        return Intrinsics.m151739e(this.memberId, sbpBankInfo.memberId) && Intrinsics.m151739e(this.nameRus, sbpBankInfo.nameRus) && Intrinsics.m151739e(this.nameEng, sbpBankInfo.nameEng) && Intrinsics.m151739e(this.deeplink, sbpBankInfo.deeplink);
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getMemberId() {
        return this.memberId;
    }

    @NotNull
    public final String getNameEng() {
        return this.nameEng;
    }

    @NotNull
    public final String getNameRus() {
        return this.nameRus;
    }

    public int hashCode() {
        return this.deeplink.hashCode() + C0229w3.m149a(this.nameEng, C0229w3.m149a(this.nameRus, this.memberId.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SbpBankInfo(memberId=");
        sb.append(this.memberId);
        sb.append(", nameRus=");
        sb.append(this.nameRus);
        sb.append(", nameEng=");
        sb.append(this.nameEng);
        sb.append(", deeplink=");
        return C0245y.m153a(sb, this.deeplink, ')');
    }
}
