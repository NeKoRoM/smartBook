package com.monetization.ads.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/MediationData;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class MediationData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MediationData> CREATOR = new C17544a();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<MediationNetwork> f127304b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private Map<String, String> f127305c;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.MediationData$a */
    public static final class C17544a implements Parcelable.Creator<MediationData> {
        @Override // android.os.Parcelable.Creator
        public final MediationData createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(MediationNetwork.CREATOR.createFromParcel(parcel));
            }
            int i5 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new MediationData(arrayList, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final MediationData[] newArray(int i3) {
            return new MediationData[i3];
        }
    }

    public MediationData(@NotNull ArrayList mediationNetworks, @NotNull Map passbackParameters) {
        Intrinsics.m151744j(mediationNetworks, "mediationNetworks");
        Intrinsics.m151744j(passbackParameters, "passbackParameters");
        this.f127304b = mediationNetworks;
        this.f127305c = passbackParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<MediationNetwork> m116047c() {
        return this.f127304b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Map<String, String> m116048d() {
        return this.f127305c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        List<MediationNetwork> list = this.f127304b;
        out.writeInt(list.size());
        Iterator<MediationNetwork> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i3);
        }
        Map<String, String> map = this.f127305c;
        out.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            out.writeString(entry.getKey());
            out.writeString(entry.getValue());
        }
    }
}
