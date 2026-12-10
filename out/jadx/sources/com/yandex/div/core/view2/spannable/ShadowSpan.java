package com.yandex.div.core.view2.spannable;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/view2/spannable/ShadowSpan;", "Landroid/text/style/CharacterStyle;", "Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;", "shadow", "<init>", "(Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;)V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;", "ShadowParams", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ShadowSpan extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ShadowParams shadow;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;", "", "", "offsetX", "offsetY", "radius", "", "color", "<init>", "(FFFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class ShadowParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final float offsetX;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final float offsetY;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final float radius;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final int color;

        public ShadowParams(float f3, float f4, float f5, int i3) {
            this.offsetX = f3;
            this.offsetY = f4;
            this.radius = f5;
            this.color = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getOffsetX() {
            return this.offsetX;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getOffsetY() {
            return this.offsetY;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShadowParams)) {
                return false;
            }
            ShadowParams shadowParams = (ShadowParams) other;
            return Float.compare(this.offsetX, shadowParams.offsetX) == 0 && Float.compare(this.offsetY, shadowParams.offsetY) == 0 && Float.compare(this.radius, shadowParams.radius) == 0 && this.color == shadowParams.color;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.offsetX) * 31) + Float.floatToIntBits(this.offsetY)) * 31) + Float.floatToIntBits(this.radius)) * 31) + this.color;
        }

        public String toString() {
            return "ShadowParams(offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", radius=" + this.radius + ", color=" + this.color + ')';
        }
    }

    public ShadowSpan(ShadowParams shadow) {
        Intrinsics.m151744j(shadow, "shadow");
        this.shadow = shadow;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp) {
        ShadowParams shadowParams = this.shadow;
        if (tp != null) {
            tp.setShadowLayer(shadowParams.getRadius(), shadowParams.getOffsetX(), shadowParams.getOffsetY(), shadowParams.getColor());
        }
    }
}
