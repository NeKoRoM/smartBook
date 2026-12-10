package com.kursx.smartbook.server.yandex;

import com.google.gson.annotations.SerializedName;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YSynonym;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "c", "setText", "(Ljava/lang/String;)V", "pos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setPos", IronSourceSegment.GENDER, "a", "setGen", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class YSynonym {

    @SerializedName(IronSourceSegment.GENDER)
    @Nullable
    private String gen;

    @SerializedName("pos")
    @Nullable
    private String pos;

    @SerializedName("text")
    @NotNull
    private String text;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGen() {
        return this.gen;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YSynonym)) {
            return false;
        }
        YSynonym ySynonym = (YSynonym) other;
        return Intrinsics.m151739e(this.text, ySynonym.text) && Intrinsics.m151739e(this.pos, ySynonym.pos) && Intrinsics.m151739e(this.gen, ySynonym.gen);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.pos;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gen;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "YSynonym(text=" + this.text + ", pos=" + this.pos + ", gen=" + this.gen + ")";
    }
}
