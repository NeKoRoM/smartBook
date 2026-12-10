package com.monetization.ads.base.model.reward;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/model/reward/ServerSideReward;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class ServerSideReward implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ServerSideReward> CREATOR = new C17558a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String rewardUrl;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.reward.ServerSideReward$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C17558a implements Parcelable.Creator<ServerSideReward> {
        @Override // android.os.Parcelable.Creator
        public final ServerSideReward createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ServerSideReward(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ServerSideReward[] newArray(int i3) {
            return new ServerSideReward[i3];
        }
    }

    public ServerSideReward(@NotNull String rewardUrl) {
        Intrinsics.m151744j(rewardUrl, "rewardUrl");
        this.rewardUrl = rewardUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRewardUrl() {
        return this.rewardUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ServerSideReward) && Intrinsics.m151739e(this.rewardUrl, ((ServerSideReward) obj).rewardUrl);
    }

    public final int hashCode() {
        return this.rewardUrl.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ServerSideReward(rewardUrl=" + this.rewardUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.rewardUrl);
    }
}
