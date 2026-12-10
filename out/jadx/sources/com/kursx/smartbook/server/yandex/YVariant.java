package com.kursx.smartbook.server.yandex;

import com.google.gson.annotations.SerializedName;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R2\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u0015R$\u0010!\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u0015R$\u0010$\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u0015¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YVariant;", "", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/yandex/YTranslation;", "Lkotlin/collections/ArrayList;", "f", "()Ljava/util/ArrayList;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setText", "(Ljava/lang/String;)V", "tr", "Ljava/util/ArrayList;", "e", "setTr", "(Ljava/util/ArrayList;)V", "pos", "c", "setPos", "ts", "g", "setTs", "fl", "a", "setFl", IronSourceSegment.GENDER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setGen", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class YVariant {

    @SerializedName("fl")
    @Nullable
    private String fl;

    @SerializedName(IronSourceSegment.GENDER)
    @Nullable
    private String gen;

    @SerializedName("pos")
    @NotNull
    private String pos;

    @SerializedName("text")
    @NotNull
    private String text;

    @SerializedName("tr")
    @NotNull
    private ArrayList<YTranslation> tr;

    @SerializedName("ts")
    @Nullable
    private String ts;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFl() {
        return this.fl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGen() {
        return this.gen;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ArrayList getTr() {
        return this.tr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YVariant)) {
            return false;
        }
        YVariant yVariant = (YVariant) other;
        return Intrinsics.m151739e(this.text, yVariant.text) && Intrinsics.m151739e(this.tr, yVariant.tr) && Intrinsics.m151739e(this.pos, yVariant.pos) && Intrinsics.m151739e(this.ts, yVariant.ts) && Intrinsics.m151739e(this.fl, yVariant.fl) && Intrinsics.m151739e(this.gen, yVariant.gen);
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m106596f() {
        return this.tr;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTs() {
        return this.ts;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.tr.hashCode()) * 31) + this.pos.hashCode()) * 31;
        String str = this.ts;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gen;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "YVariant(text=" + this.text + ", tr=" + this.tr + ", pos=" + this.pos + ", ts=" + this.ts + ", fl=" + this.fl + ", gen=" + this.gen + ")";
    }
}
