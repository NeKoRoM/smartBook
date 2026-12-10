package com.monetization.ads.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.monetization.ads.common.AdImpressionData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/MediationNetwork;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class MediationNetwork implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MediationNetwork> CREATOR = new C17545a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String adapter;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final Map<String, String> networkData;

    /* JADX INFO: renamed from: d, reason: from toString */
    @Nullable
    private final List<String> impressionTrackingUrls;

    /* JADX INFO: renamed from: e, reason: from toString */
    @Nullable
    private final List<String> clickTrackingUrls;

    /* JADX INFO: renamed from: f, reason: from toString */
    @Nullable
    private final List<String> adResponseTrackingUrls;

    /* JADX INFO: renamed from: g, reason: from toString */
    @Nullable
    private final AdImpressionData adImpressionData;

    /* JADX INFO: renamed from: h, reason: from toString */
    @Nullable
    private final Map<String, String> biddingInfo;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.MediationNetwork$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C17545a implements Parcelable.Creator<MediationNetwork> {
        @Override // android.os.Parcelable.Creator
        public final MediationNetwork createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            AdImpressionData adImpressionDataCreateFromParcel = parcel.readInt() == 0 ? null : AdImpressionData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i5 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new MediationNetwork(string, linkedHashMap2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, adImpressionDataCreateFromParcel, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final MediationNetwork[] newArray(int i3) {
            return new MediationNetwork[i3];
        }
    }

    public MediationNetwork(@NotNull String adapter, @NotNull Map<String, String> networkData, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable AdImpressionData adImpressionData, @Nullable Map<String, String> map) {
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(networkData, "networkData");
        this.adapter = adapter;
        this.networkData = networkData;
        this.impressionTrackingUrls = list;
        this.clickTrackingUrls = list2;
        this.adResponseTrackingUrls = list3;
        this.adImpressionData = adImpressionData;
        this.biddingInfo = map;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AdImpressionData getAdImpressionData() {
        return this.adImpressionData;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final List<String> m116050d() {
        return this.adResponseTrackingUrls;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAdapter() {
        return this.adapter;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediationNetwork)) {
            return false;
        }
        MediationNetwork mediationNetwork = (MediationNetwork) obj;
        return Intrinsics.m151739e(this.adapter, mediationNetwork.adapter) && Intrinsics.m151739e(this.networkData, mediationNetwork.networkData) && Intrinsics.m151739e(this.impressionTrackingUrls, mediationNetwork.impressionTrackingUrls) && Intrinsics.m151739e(this.clickTrackingUrls, mediationNetwork.clickTrackingUrls) && Intrinsics.m151739e(this.adResponseTrackingUrls, mediationNetwork.adResponseTrackingUrls) && Intrinsics.m151739e(this.adImpressionData, mediationNetwork.adImpressionData) && Intrinsics.m151739e(this.biddingInfo, mediationNetwork.biddingInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Map<String, String> m116052f() {
        return this.biddingInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final List<String> m116053g() {
        return this.clickTrackingUrls;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final List<String> m116054h() {
        return this.impressionTrackingUrls;
    }

    public final int hashCode() {
        int iHashCode = (this.networkData.hashCode() + (this.adapter.hashCode() * 31)) * 31;
        List<String> list = this.impressionTrackingUrls;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.clickTrackingUrls;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.adResponseTrackingUrls;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        AdImpressionData adImpressionData = this.adImpressionData;
        int iHashCode5 = (iHashCode4 + (adImpressionData == null ? 0 : adImpressionData.hashCode())) * 31;
        Map<String, String> map = this.biddingInfo;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final Map<String, String> m116055i() {
        return this.networkData;
    }

    @NotNull
    public final String toString() {
        return "MediationNetwork(adapter=" + this.adapter + ", networkData=" + this.networkData + ", impressionTrackingUrls=" + this.impressionTrackingUrls + ", clickTrackingUrls=" + this.clickTrackingUrls + ", adResponseTrackingUrls=" + this.adResponseTrackingUrls + ", adImpressionData=" + this.adImpressionData + ", biddingInfo=" + this.biddingInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.adapter);
        Map<String, String> map = this.networkData;
        out.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            out.writeString(entry.getKey());
            out.writeString(entry.getValue());
        }
        out.writeStringList(this.impressionTrackingUrls);
        out.writeStringList(this.clickTrackingUrls);
        out.writeStringList(this.adResponseTrackingUrls);
        AdImpressionData adImpressionData = this.adImpressionData;
        if (adImpressionData == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            adImpressionData.writeToParcel(out, i3);
        }
        Map<String, String> map2 = this.biddingInfo;
        if (map2 == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            out.writeString(entry2.getKey());
            out.writeString(entry2.getValue());
        }
    }
}
