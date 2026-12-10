package com.kursx.smartbook.server.yandex;

import com.google.gson.annotations.SerializedName;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR*\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001e¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YTranslation;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "f", "setText", "(Ljava/lang/String;)V", "pos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setPos", IronSourceSegment.GENDER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setGen", "", "Lcom/kursx/smartbook/server/yandex/YSynonym;", "syn", "Ljava/util/List;", "e", "()Ljava/util/List;", "setSyn", "(Ljava/util/List;)V", "Lcom/kursx/smartbook/server/yandex/YMean;", "mean", "c", "setMean", "Lcom/kursx/smartbook/server/yandex/YExample;", "ex", "a", "setEx", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class YTranslation {

    @SerializedName("ex")
    @Nullable
    private List<YExample> ex;

    @SerializedName(IronSourceSegment.GENDER)
    @Nullable
    private String gen;

    @SerializedName("mean")
    @Nullable
    private List<YMean> mean;

    @SerializedName("pos")
    @Nullable
    private String pos;

    @SerializedName("syn")
    @Nullable
    private List<YSynonym> syn;

    @SerializedName("text")
    @NotNull
    private String text;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEx() {
        return this.ex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGen() {
        return this.gen;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getMean() {
        return this.mean;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getSyn() {
        return this.syn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YTranslation)) {
            return false;
        }
        YTranslation yTranslation = (YTranslation) other;
        return Intrinsics.m151739e(this.text, yTranslation.text) && Intrinsics.m151739e(this.pos, yTranslation.pos) && Intrinsics.m151739e(this.gen, yTranslation.gen) && Intrinsics.m151739e(this.syn, yTranslation.syn) && Intrinsics.m151739e(this.mean, yTranslation.mean) && Intrinsics.m151739e(this.ex, yTranslation.ex);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.pos;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gen;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<YSynonym> list = this.syn;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<YMean> list2 = this.mean;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<YExample> list3 = this.ex;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "YTranslation(text=" + this.text + ", pos=" + this.pos + ", gen=" + this.gen + ", syn=" + this.syn + ", mean=" + this.mean + ", ex=" + this.ex + ")";
    }
}
