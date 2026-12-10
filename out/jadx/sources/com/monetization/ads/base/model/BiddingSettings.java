package com.monetization.ads.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/BiddingSettings;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class BiddingSettings implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BiddingSettings> CREATOR = new C17543a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final List<AdUnitIdBiddingSettings> adUnitIdBiddingSettingsList;

    /* JADX INFO: renamed from: c, reason: from toString */
    @Nullable
    private final MediationPrefetchSettings mediationPrefetchSettings;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.BiddingSettings$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C17543a implements Parcelable.Creator<BiddingSettings> {
        @Override // android.os.Parcelable.Creator
        public final BiddingSettings createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(AdUnitIdBiddingSettings.CREATOR.createFromParcel(parcel));
            }
            return new BiddingSettings(arrayList, parcel.readInt() == 0 ? null : MediationPrefetchSettings.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final BiddingSettings[] newArray(int i3) {
            return new BiddingSettings[i3];
        }
    }

    public BiddingSettings(@NotNull ArrayList adUnitIdBiddingSettingsList, @Nullable MediationPrefetchSettings mediationPrefetchSettings) {
        Intrinsics.m151744j(adUnitIdBiddingSettingsList, "adUnitIdBiddingSettingsList");
        this.adUnitIdBiddingSettingsList = adUnitIdBiddingSettingsList;
        this.mediationPrefetchSettings = mediationPrefetchSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<AdUnitIdBiddingSettings> m116045c() {
        return this.adUnitIdBiddingSettingsList;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final MediationPrefetchSettings getMediationPrefetchSettings() {
        return this.mediationPrefetchSettings;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiddingSettings)) {
            return false;
        }
        BiddingSettings biddingSettings = (BiddingSettings) obj;
        return Intrinsics.m151739e(this.adUnitIdBiddingSettingsList, biddingSettings.adUnitIdBiddingSettingsList) && Intrinsics.m151739e(this.mediationPrefetchSettings, biddingSettings.mediationPrefetchSettings);
    }

    public final int hashCode() {
        int iHashCode = this.adUnitIdBiddingSettingsList.hashCode() * 31;
        MediationPrefetchSettings mediationPrefetchSettings = this.mediationPrefetchSettings;
        return iHashCode + (mediationPrefetchSettings == null ? 0 : mediationPrefetchSettings.hashCode());
    }

    @NotNull
    public final String toString() {
        return "BiddingSettings(adUnitIdBiddingSettingsList=" + this.adUnitIdBiddingSettingsList + ", mediationPrefetchSettings=" + this.mediationPrefetchSettings + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        List<AdUnitIdBiddingSettings> list = this.adUnitIdBiddingSettingsList;
        out.writeInt(list.size());
        Iterator<AdUnitIdBiddingSettings> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i3);
        }
        MediationPrefetchSettings mediationPrefetchSettings = this.mediationPrefetchSettings;
        if (mediationPrefetchSettings == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            mediationPrefetchSettings.writeToParcel(out, i3);
        }
    }
}
