package ru.yoomoney.sdk.gui.widgetV2.card;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/card/ImageModel;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "url", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "loadingPlaceholderColor", "c", "textColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ImageModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer loadingPlaceholderColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Integer textColor;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getLoadingPlaceholderColor() {
        return this.loadingPlaceholderColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageModel)) {
            return false;
        }
        ImageModel imageModel = (ImageModel) other;
        return Intrinsics.m151739e(this.url, imageModel.url) && Intrinsics.m151739e(this.loadingPlaceholderColor, imageModel.loadingPlaceholderColor) && Intrinsics.m151739e(this.textColor, imageModel.textColor);
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        Integer num = this.loadingPlaceholderColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.textColor;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ImageModel(url=" + this.url + ", loadingPlaceholderColor=" + this.loadingPlaceholderColor + ", textColor=" + this.textColor + ')';
    }
}
