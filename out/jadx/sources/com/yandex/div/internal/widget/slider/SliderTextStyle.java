package com.yandex.div.internal.widget.slider;

import android.graphics.Typeface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderTextStyle;", "", "", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroid/graphics/Typeface;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "offsetX", "offsetY", "", "textColor", "<init>", "(FLandroid/graphics/Typeface;FFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class SliderTextStyle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float fontSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Typeface fontWeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float offsetX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float offsetY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final int textColor;

    public SliderTextStyle(float f3, Typeface fontWeight, float f4, float f5, int i3) {
        Intrinsics.m151744j(fontWeight, "fontWeight");
        this.fontSize = f3;
        this.fontWeight = fontWeight;
        this.offsetX = f4;
        this.offsetY = f5;
        this.textColor = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Typeface getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getOffsetX() {
        return this.offsetX;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getOffsetY() {
        return this.offsetY;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SliderTextStyle)) {
            return false;
        }
        SliderTextStyle sliderTextStyle = (SliderTextStyle) other;
        return Float.compare(this.fontSize, sliderTextStyle.fontSize) == 0 && Intrinsics.m151739e(this.fontWeight, sliderTextStyle.fontWeight) && Float.compare(this.offsetX, sliderTextStyle.offsetX) == 0 && Float.compare(this.offsetY, sliderTextStyle.offsetY) == 0 && this.textColor == sliderTextStyle.textColor;
    }

    public int hashCode() {
        return (((((((Float.floatToIntBits(this.fontSize) * 31) + this.fontWeight.hashCode()) * 31) + Float.floatToIntBits(this.offsetX)) * 31) + Float.floatToIntBits(this.offsetY)) * 31) + this.textColor;
    }

    public String toString() {
        return "SliderTextStyle(fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", textColor=" + this.textColor + ')';
    }
}
