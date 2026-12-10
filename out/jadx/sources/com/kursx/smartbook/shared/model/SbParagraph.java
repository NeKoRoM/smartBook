package com.kursx.smartbook.shared.model;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/shared/model/SbParagraph;", "Ljava/io/Serializable;", "", "from", "to", "img", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "a", "toString", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setImg", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SbParagraph implements Serializable {

    @SerializedName("en")
    @Nullable
    private final String from;

    @SerializedName("img")
    @Nullable
    private String img;

    @SerializedName("ru")
    @Nullable
    private String to;

    public SbParagraph(String str, String str2, String str3) {
        this.from = str;
        this.to = str2;
        this.img = str3;
    }

    public /* synthetic */ SbParagraph(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: a */
    public final String m108882a() {
        String str = this.from;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: c */
    public final String m108884c() {
        String str = this.to;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    public final void m108885d(String to) {
        Intrinsics.m151744j(to, "to");
        this.to = to;
    }

    public String toString() {
        return "from=" + this.from + ", to=" + this.to;
    }
}
