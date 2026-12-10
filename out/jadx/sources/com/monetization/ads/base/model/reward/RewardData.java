package com.monetization.ads.base.model.reward;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.AbstractC0536a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/monetization/ads/base/model/reward/RewardData;", "Landroid/os/Parcelable;", "a", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class RewardData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RewardData> CREATOR = new C17557b();

    /* JADX INFO: renamed from: b, reason: from toString */
    private final boolean serverSideRewardType;

    /* JADX INFO: renamed from: c, reason: from toString */
    @Nullable
    private final ClientSideReward clientSideReward;

    /* JADX INFO: renamed from: d, reason: from toString */
    @Nullable
    private final ServerSideReward serverSideReward;

    /* JADX INFO: renamed from: com.monetization.ads.base.model.reward.RewardData$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17556a {

        /* JADX INFO: renamed from: a */
        private boolean f127333a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private ClientSideReward f127334b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private ServerSideReward f127335c;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C17556a m116073a(@Nullable ClientSideReward clientSideReward) {
            this.f127334b = clientSideReward;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C17556a m116074a(@Nullable ServerSideReward serverSideReward) {
            this.f127335c = serverSideReward;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C17556a m116075a(boolean z2) {
            this.f127333a = z2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final RewardData m116076a() {
            return new RewardData(this.f127333a, this.f127334b, this.f127335c);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.reward.RewardData$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C17557b implements Parcelable.Creator<RewardData> {
        @Override // android.os.Parcelable.Creator
        public final RewardData createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new RewardData(parcel.readInt() != 0, parcel.readInt() == 0 ? null : ClientSideReward.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ServerSideReward.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final RewardData[] newArray(int i3) {
            return new RewardData[i3];
        }
    }

    public RewardData(boolean z2, @Nullable ClientSideReward clientSideReward, @Nullable ServerSideReward serverSideReward) {
        this.serverSideRewardType = z2;
        this.clientSideReward = clientSideReward;
        this.serverSideReward = serverSideReward;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ClientSideReward getClientSideReward() {
        return this.clientSideReward;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ServerSideReward getServerSideReward() {
        return this.serverSideReward;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getServerSideRewardType() {
        return this.serverSideRewardType;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardData)) {
            return false;
        }
        RewardData rewardData = (RewardData) obj;
        return this.serverSideRewardType == rewardData.serverSideRewardType && Intrinsics.m151739e(this.clientSideReward, rewardData.clientSideReward) && Intrinsics.m151739e(this.serverSideReward, rewardData.serverSideReward);
    }

    public final int hashCode() {
        int iM3176a = AbstractC0536a.m3176a(this.serverSideRewardType) * 31;
        ClientSideReward clientSideReward = this.clientSideReward;
        int iHashCode = (iM3176a + (clientSideReward == null ? 0 : clientSideReward.hashCode())) * 31;
        ServerSideReward serverSideReward = this.serverSideReward;
        return iHashCode + (serverSideReward != null ? serverSideReward.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "RewardData(serverSideRewardType=" + this.serverSideRewardType + ", clientSideReward=" + this.clientSideReward + ", serverSideReward=" + this.serverSideReward + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(this.serverSideRewardType ? 1 : 0);
        ClientSideReward clientSideReward = this.clientSideReward;
        if (clientSideReward == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            clientSideReward.writeToParcel(out, i3);
        }
        ServerSideReward serverSideReward = this.serverSideReward;
        if (serverSideReward == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            serverSideReward.writeToParcel(out, i3);
        }
    }
}
