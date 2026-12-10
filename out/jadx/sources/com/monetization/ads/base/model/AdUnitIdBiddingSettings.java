package com.monetization.ads.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.impl.C22677w8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/AdUnitIdBiddingSettings;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class AdUnitIdBiddingSettings implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AdUnitIdBiddingSettings> CREATOR = new C17542a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final List<MediationNetwork> mediationNetworks;

    /* JADX INFO: renamed from: d, reason: from toString */
    @NotNull
    private final String rawData;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.AdUnitIdBiddingSettings$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17542a implements Parcelable.Creator<AdUnitIdBiddingSettings> {
        @Override // android.os.Parcelable.Creator
        public final AdUnitIdBiddingSettings createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(MediationNetwork.CREATOR.createFromParcel(parcel));
            }
            return new AdUnitIdBiddingSettings(string, parcel.readString(), arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final AdUnitIdBiddingSettings[] newArray(int i3) {
            return new AdUnitIdBiddingSettings[i3];
        }
    }

    public AdUnitIdBiddingSettings(@NotNull String adUnitId, @NotNull String rawData, @NotNull ArrayList mediationNetworks) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(mediationNetworks, "mediationNetworks");
        Intrinsics.m151744j(rawData, "rawData");
        this.adUnitId = adUnitId;
        this.mediationNetworks = mediationNetworks;
        this.rawData = rawData;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRawData() {
        return this.rawData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m116043e() {
        return this.adUnitId;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdUnitIdBiddingSettings)) {
            return false;
        }
        AdUnitIdBiddingSettings adUnitIdBiddingSettings = (AdUnitIdBiddingSettings) obj;
        return Intrinsics.m151739e(this.adUnitId, adUnitIdBiddingSettings.adUnitId) && Intrinsics.m151739e(this.mediationNetworks, adUnitIdBiddingSettings.mediationNetworks) && Intrinsics.m151739e(this.rawData, adUnitIdBiddingSettings.rawData);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<MediationNetwork> m116044f() {
        return this.mediationNetworks;
    }

    public final int hashCode() {
        return this.rawData.hashCode() + C22677w8.m142350a(this.mediationNetworks, this.adUnitId.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "AdUnitIdBiddingSettings(adUnitId=" + this.adUnitId + ", mediationNetworks=" + this.mediationNetworks + ", rawData=" + this.rawData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.adUnitId);
        List<MediationNetwork> list = this.mediationNetworks;
        out.writeInt(list.size());
        Iterator<MediationNetwork> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i3);
        }
        out.writeString(this.rawData);
    }
}
