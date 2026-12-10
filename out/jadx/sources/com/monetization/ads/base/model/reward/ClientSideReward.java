package com.monetization.ads.base.model.reward;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/reward/ClientSideReward;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class ClientSideReward implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ClientSideReward> CREATOR = new C17555a();

    /* JADX INFO: renamed from: b, reason: from toString */
    private final int rewardAmount;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final String rewardType;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.reward.ClientSideReward$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17555a implements Parcelable.Creator<ClientSideReward> {
        @Override // android.os.Parcelable.Creator
        public final ClientSideReward createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ClientSideReward(parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ClientSideReward[] newArray(int i3) {
            return new ClientSideReward[i3];
        }
    }

    public ClientSideReward(int i3, @NotNull String rewardType) {
        Intrinsics.m151744j(rewardType, "rewardType");
        this.rewardAmount = i3;
        this.rewardType = rewardType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRewardType() {
        return this.rewardType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientSideReward)) {
            return false;
        }
        ClientSideReward clientSideReward = (ClientSideReward) obj;
        return this.rewardAmount == clientSideReward.rewardAmount && Intrinsics.m151739e(this.rewardType, clientSideReward.rewardType);
    }

    public final int hashCode() {
        return this.rewardType.hashCode() + (this.rewardAmount * 31);
    }

    @NotNull
    public final String toString() {
        return "ClientSideReward(rewardAmount=" + this.rewardAmount + ", rewardType=" + this.rewardType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(this.rewardAmount);
        out.writeString(this.rewardType);
    }
}
