package com.yandex.div.internal.widget.indicator;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams;", "", "Animation", "ItemPlacement", "ItemSize", "Shape", "Style", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class IndicatorParams {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum Animation {
        SCALE,
        WORM,
        SLIDER
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "", "Default", "Stretch", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement$Default;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement$Stretch;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface ItemPlacement {

        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement$Default;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "", "spaceBetweenCenters", "<init>", "(F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Default implements ItemPlacement {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final float spaceBetweenCenters;

            public Default(float f3) {
                this.spaceBetweenCenters = f3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final float getSpaceBetweenCenters() {
                return this.spaceBetweenCenters;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Default) && Float.compare(this.spaceBetweenCenters, ((Default) other).spaceBetweenCenters) == 0;
            }

            public int hashCode() {
                return Float.floatToIntBits(this.spaceBetweenCenters);
            }

            public String toString() {
                return "Default(spaceBetweenCenters=" + this.spaceBetweenCenters + ')';
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement$Stretch;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "", "itemSpacing", "", "maxVisibleItems", "<init>", "(FI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Stretch implements ItemPlacement {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final float itemSpacing;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final int maxVisibleItems;

            public Stretch(float f3, int i3) {
                this.itemSpacing = f3;
                this.maxVisibleItems = i3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final float getItemSpacing() {
                return this.itemSpacing;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getMaxVisibleItems() {
                return this.maxVisibleItems;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Stretch)) {
                    return false;
                }
                Stretch stretch = (Stretch) other;
                return Float.compare(this.itemSpacing, stretch.itemSpacing) == 0 && this.maxVisibleItems == stretch.maxVisibleItems;
            }

            public int hashCode() {
                return (Float.floatToIntBits(this.itemSpacing) * 31) + this.maxVisibleItems;
            }

            public String toString() {
                return "Stretch(itemSpacing=" + this.itemSpacing + ", maxVisibleItems=" + this.maxVisibleItems + ')';
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "width", "a", "height", "Circle", "RoundedRect", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class ItemSize {

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "", "radius", "<init>", "(F)V", "c", "(F)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "setRadius", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Circle extends ItemSize {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private float radius;

            public Circle(float f3) {
                super(null);
                this.radius = f3;
            }

            /* JADX INFO: renamed from: c */
            public final Circle m123788c(float radius) {
                return new Circle(radius);
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Circle) && Float.compare(this.radius, ((Circle) other).radius) == 0;
            }

            public int hashCode() {
                return Float.floatToIntBits(this.radius);
            }

            public String toString() {
                return "Circle(radius=" + this.radius + ')';
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001a¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "", "itemWidth", "itemHeight", "cornerRadius", "<init>", "(FFF)V", "c", "(FFF)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "g", "()F", "setItemWidth", "(F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "setItemHeight", "e", "setCornerRadius", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class RoundedRect extends ItemSize {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private float itemWidth;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private float itemHeight;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private float cornerRadius;

            public RoundedRect(float f3, float f4, float f5) {
                super(null);
                this.itemWidth = f3;
                this.itemHeight = f4;
                this.cornerRadius = f5;
            }

            /* JADX INFO: renamed from: d */
            public static /* synthetic */ RoundedRect m123790d(RoundedRect roundedRect, float f3, float f4, float f5, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    f3 = roundedRect.itemWidth;
                }
                if ((i3 & 2) != 0) {
                    f4 = roundedRect.itemHeight;
                }
                if ((i3 & 4) != 0) {
                    f5 = roundedRect.cornerRadius;
                }
                return roundedRect.m123791c(f3, f4, f5);
            }

            /* JADX INFO: renamed from: c */
            public final RoundedRect m123791c(float itemWidth, float itemHeight, float cornerRadius) {
                return new RoundedRect(itemWidth, itemHeight, cornerRadius);
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final float getCornerRadius() {
                return this.cornerRadius;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RoundedRect)) {
                    return false;
                }
                RoundedRect roundedRect = (RoundedRect) other;
                return Float.compare(this.itemWidth, roundedRect.itemWidth) == 0 && Float.compare(this.itemHeight, roundedRect.itemHeight) == 0 && Float.compare(this.cornerRadius, roundedRect.cornerRadius) == 0;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final float getItemHeight() {
                return this.itemHeight;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final float getItemWidth() {
                return this.itemWidth;
            }

            public int hashCode() {
                return (((Float.floatToIntBits(this.itemWidth) * 31) + Float.floatToIntBits(this.itemHeight)) * 31) + Float.floatToIntBits(this.cornerRadius);
            }

            public String toString() {
                return "RoundedRect(itemWidth=" + this.itemWidth + ", itemHeight=" + this.itemHeight + ", cornerRadius=" + this.cornerRadius + ')';
            }
        }

        private ItemSize() {
        }

        public /* synthetic */ ItemSize(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m123786a() {
            if (this instanceof RoundedRect) {
                return ((RoundedRect) this).getItemHeight();
            }
            if (this instanceof Circle) {
                return ((Circle) this).getRadius() * 2;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: b */
        public final float m123787b() {
            if (this instanceof RoundedRect) {
                return ((RoundedRect) this).getItemWidth();
            }
            if (this instanceof Circle) {
                return ((Circle) this).getRadius() * 2;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "", "<init>", "()V", "", "c", "()I", "color", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "itemSize", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "borderWidth", "a", "borderColor", "Circle", "RoundedRect", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape$Circle;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape$RoundedRect;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class Shape {

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape$Circle;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "", "color", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "itemSize", "<init>", "(ILcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "e", "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$Circle;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Circle extends Shape {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final int color;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final ItemSize.Circle itemSize;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Circle(int i3, ItemSize.Circle itemSize) {
                super(null);
                Intrinsics.m151744j(itemSize, "itemSize");
                this.color = i3;
                this.itemSize = itemSize;
            }

            @Override // com.yandex.div.internal.widget.indicator.IndicatorParams.Shape
            /* JADX INFO: renamed from: c, reason: from getter */
            public int getColor() {
                return this.color;
            }

            @Override // com.yandex.div.internal.widget.indicator.IndicatorParams.Shape
            /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
            public ItemSize.Circle mo123798d() {
                return this.itemSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Circle)) {
                    return false;
                }
                Circle circle = (Circle) other;
                return this.color == circle.color && Intrinsics.m151739e(this.itemSize, circle.itemSize);
            }

            public int hashCode() {
                return (this.color * 31) + this.itemSize.hashCode();
            }

            public String toString() {
                return "Circle(color=" + this.color + ", itemSize=" + this.itemSize + ')';
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u000f¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape$RoundedRect;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "", "color", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "itemSize", "", "strokeWidth", "strokeColor", "<init>", "(ILcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;FI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "e", "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize$RoundedRect;", "F", "g", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class RoundedRect extends Shape {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final int color;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final ItemSize.RoundedRect itemSize;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final float strokeWidth;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final int strokeColor;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RoundedRect(int i3, ItemSize.RoundedRect itemSize, float f3, int i4) {
                super(null);
                Intrinsics.m151744j(itemSize, "itemSize");
                this.color = i3;
                this.itemSize = itemSize;
                this.strokeWidth = f3;
                this.strokeColor = i4;
            }

            @Override // com.yandex.div.internal.widget.indicator.IndicatorParams.Shape
            /* JADX INFO: renamed from: c, reason: from getter */
            public int getColor() {
                return this.color;
            }

            @Override // com.yandex.div.internal.widget.indicator.IndicatorParams.Shape
            /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
            public ItemSize.RoundedRect mo123798d() {
                return this.itemSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RoundedRect)) {
                    return false;
                }
                RoundedRect roundedRect = (RoundedRect) other;
                return this.color == roundedRect.color && Intrinsics.m151739e(this.itemSize, roundedRect.itemSize) && Float.compare(this.strokeWidth, roundedRect.strokeWidth) == 0 && this.strokeColor == roundedRect.strokeColor;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getStrokeColor() {
                return this.strokeColor;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final float getStrokeWidth() {
                return this.strokeWidth;
            }

            public int hashCode() {
                return (((((this.color * 31) + this.itemSize.hashCode()) * 31) + Float.floatToIntBits(this.strokeWidth)) * 31) + this.strokeColor;
            }

            public String toString() {
                return "RoundedRect(color=" + this.color + ", itemSize=" + this.itemSize + ", strokeWidth=" + this.strokeWidth + ", strokeColor=" + this.strokeColor + ')';
            }
        }

        private Shape() {
        }

        public /* synthetic */ Shape(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m123795a() {
            if (this instanceof RoundedRect) {
                return ((RoundedRect) this).getStrokeColor();
            }
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public final float m123796b() {
            if (this instanceof RoundedRect) {
                return ((RoundedRect) this).getStrokeWidth();
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: c */
        public abstract int getColor();

        /* JADX INFO: renamed from: d */
        public abstract ItemSize mo123798d();
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", "animation", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "activeShape", "inactiveShape", "minimumShape", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "itemsPlacement", "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemPlacement;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Style {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Animation animation;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Shape activeShape;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Shape inactiveShape;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Shape minimumShape;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final ItemPlacement itemsPlacement;

        public Style(Animation animation, Shape activeShape, Shape inactiveShape, Shape minimumShape, ItemPlacement itemsPlacement) {
            Intrinsics.m151744j(animation, "animation");
            Intrinsics.m151744j(activeShape, "activeShape");
            Intrinsics.m151744j(inactiveShape, "inactiveShape");
            Intrinsics.m151744j(minimumShape, "minimumShape");
            Intrinsics.m151744j(itemsPlacement, "itemsPlacement");
            this.animation = animation;
            this.activeShape = activeShape;
            this.inactiveShape = inactiveShape;
            this.minimumShape = minimumShape;
            this.itemsPlacement = itemsPlacement;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Shape getActiveShape() {
            return this.activeShape;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Animation getAnimation() {
            return this.animation;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Shape getInactiveShape() {
            return this.inactiveShape;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ItemPlacement getItemsPlacement() {
            return this.itemsPlacement;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Shape getMinimumShape() {
            return this.minimumShape;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Style)) {
                return false;
            }
            Style style = (Style) other;
            return this.animation == style.animation && Intrinsics.m151739e(this.activeShape, style.activeShape) && Intrinsics.m151739e(this.inactiveShape, style.inactiveShape) && Intrinsics.m151739e(this.minimumShape, style.minimumShape) && Intrinsics.m151739e(this.itemsPlacement, style.itemsPlacement);
        }

        public int hashCode() {
            return (((((((this.animation.hashCode() * 31) + this.activeShape.hashCode()) * 31) + this.inactiveShape.hashCode()) * 31) + this.minimumShape.hashCode()) * 31) + this.itemsPlacement.hashCode();
        }

        public String toString() {
            return "Style(animation=" + this.animation + ", activeShape=" + this.activeShape + ", inactiveShape=" + this.inactiveShape + ", minimumShape=" + this.minimumShape + ", itemsPlacement=" + this.itemsPlacement + ')';
        }
    }
}
