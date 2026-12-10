package com.kursx.smartbook.server.yandex;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YExample;", "", "", "c", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "source", "Ljava/lang/String;", "a", "setSource", "(Ljava/lang/String;)V", "", "Lcom/kursx/smartbook/server/yandex/YTranslation;", "tr", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "setTr", "(Ljava/util/List;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class YExample {

    @SerializedName("text")
    @NotNull
    private String source;

    @SerializedName("tr")
    @NotNull
    private List<YTranslation> tr;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getTr() {
        return this.tr;
    }

    /* JADX INFO: renamed from: c */
    public final String m106580c() {
        String strM106590f;
        YTranslation yTranslation = (YTranslation) CollectionsKt.m151154x0(this.tr, 0);
        return (yTranslation == null || (strM106590f = yTranslation.getText()) == null) ? "" : strM106590f;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YExample)) {
            return false;
        }
        YExample yExample = (YExample) other;
        return Intrinsics.m151739e(this.source, yExample.source) && Intrinsics.m151739e(this.tr, yExample.tr);
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.tr.hashCode();
    }

    public String toString() {
        return "YExample(source=" + this.source + ", tr=" + this.tr + ")";
    }
}
