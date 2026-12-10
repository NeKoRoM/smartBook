package com.kursx.smartbook.home.raffle;

import androidx.compose.animation.AbstractC0536a;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b \u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b!\u0010\u0010¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/RaffleDto;", "", "", "id", "winner", "", "participation", "", "participants", "link", "name", "build", "receiveDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "g", "Z", "e", "()Z", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "getBuild", "f", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class RaffleDto {

    @SerializedName("build")
    private final int build;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("link")
    @NotNull
    private final String link;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("participants")
    private final int participants;

    @SerializedName("participation")
    private final boolean participation;

    @SerializedName("receiveDate")
    @Nullable
    private final String receiveDate;

    @SerializedName("winner")
    @Nullable
    private final String winner;

    public RaffleDto(String id, String str, boolean z2, int i3, String link, String name, int i4, String str2) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(name, "name");
        this.id = id;
        this.winner = str;
        this.participation = z2;
        this.participants = i3;
        this.link = link;
        this.name = name;
        this.build = i4;
        this.receiveDate = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getParticipants() {
        return this.participants;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getParticipation() {
        return this.participation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RaffleDto)) {
            return false;
        }
        RaffleDto raffleDto = (RaffleDto) other;
        return Intrinsics.m151739e(this.id, raffleDto.id) && Intrinsics.m151739e(this.winner, raffleDto.winner) && this.participation == raffleDto.participation && this.participants == raffleDto.participants && Intrinsics.m151739e(this.link, raffleDto.link) && Intrinsics.m151739e(this.name, raffleDto.name) && this.build == raffleDto.build && Intrinsics.m151739e(this.receiveDate, raffleDto.receiveDate);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getReceiveDate() {
        return this.receiveDate;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getWinner() {
        return this.winner;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.winner;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + AbstractC0536a.m3176a(this.participation)) * 31) + this.participants) * 31) + this.link.hashCode()) * 31) + this.name.hashCode()) * 31) + this.build) * 31;
        String str2 = this.receiveDate;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RaffleDto(id=" + this.id + ", winner=" + this.winner + ", participation=" + this.participation + ", participants=" + this.participants + ", link=" + this.link + ", name=" + this.name + ", build=" + this.build + ", receiveDate=" + this.receiveDate + ")";
    }
}
