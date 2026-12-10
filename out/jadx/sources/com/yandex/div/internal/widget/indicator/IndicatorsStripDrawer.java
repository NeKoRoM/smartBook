package com.yandex.div.internal.widget.indicator;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.internal.widget.indicator.animations.IndicatorAnimator;
import com.yandex.div.internal.widget.indicator.forms.SingleIndicatorDrawer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001:\u0002>?B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010\u001cJ\u001d\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u00060/R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u00109\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00108R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00108R\u0016\u0010#\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00104R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00104R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00104R\u0016\u0010=\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00108¨\u0006@"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer;", "", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "styleParams", "Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;", "singleIndicatorDrawer", "Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", "animator", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;Landroid/view/View;)V", "", "j", "()V", "", C14170v8.h.f104147L, "", "positionOffset", "i", "(IF)V", "h", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "l", "(I)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "positionFraction", C13832nb.f102296q, "o", "(I)V", "Landroid/graphics/Canvas;", "canvas", "m", "(Landroid/graphics/Canvas;)V", "count", TtmlNode.TAG_P, "viewportWidth", "viewportHeight", CampaignEx.JSON_KEY_AD_K, "(II)V", "a", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;", "c", "Lcom/yandex/div/internal/widget/indicator/animations/IndicatorAnimator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", "Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$IndicatorsRibbon;", "e", "Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$IndicatorsRibbon;", "ribbon", "f", "I", "itemsCount", "g", "maxVisibleCount", "F", "baseYOffset", "spaceBetweenCenters", "itemWidthMultiplier", "selectedItemPosition", "selectedItemFraction", "Indicator", "IndicatorsRibbon", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class IndicatorsStripDrawer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IndicatorParams.Style styleParams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SingleIndicatorDrawer singleIndicatorDrawer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final IndicatorAnimator animator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final IndicatorsRibbon ribbon;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int itemsCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int maxVisibleCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float baseYOffset;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float spaceBetweenCenters;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float itemWidthMultiplier;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int viewportWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int viewportHeight;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int selectedItemPosition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float selectedItemFraction;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJB\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0011\u0010%\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010\u001f¨\u0006("}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$Indicator;", "", "", C14170v8.h.f104147L, "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "centerOffset", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "itemSize", "scaleFactor", "<init>", "(IZFLcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;F)V", "a", "(IZFLcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;F)Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$Indicator;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "e", "()Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "i", "f", TtmlNode.LEFT, "h", TtmlNode.RIGHT, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static final /* data */ class Indicator {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean active;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final float centerOffset;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final IndicatorParams.ItemSize itemSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final float scaleFactor;

        public Indicator(int i3, boolean z2, float f3, IndicatorParams.ItemSize itemSize, float f4) {
            Intrinsics.m151744j(itemSize, "itemSize");
            this.position = i3;
            this.active = z2;
            this.centerOffset = f3;
            this.itemSize = itemSize;
            this.scaleFactor = f4;
        }

        public /* synthetic */ Indicator(int i3, boolean z2, float f3, IndicatorParams.ItemSize itemSize, float f4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3, z2, f3, itemSize, (i4 & 16) != 0 ? 1.0f : f4);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Indicator m123824b(Indicator indicator, int i3, boolean z2, float f3, IndicatorParams.ItemSize itemSize, float f4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = indicator.position;
            }
            if ((i4 & 2) != 0) {
                z2 = indicator.active;
            }
            boolean z3 = z2;
            if ((i4 & 4) != 0) {
                f3 = indicator.centerOffset;
            }
            float f5 = f3;
            if ((i4 & 8) != 0) {
                itemSize = indicator.itemSize;
            }
            IndicatorParams.ItemSize itemSize2 = itemSize;
            if ((i4 & 16) != 0) {
                f4 = indicator.scaleFactor;
            }
            return indicator.m123825a(i3, z3, f5, itemSize2, f4);
        }

        /* JADX INFO: renamed from: a */
        public final Indicator m123825a(int position, boolean active, float centerOffset, IndicatorParams.ItemSize itemSize, float scaleFactor) {
            Intrinsics.m151744j(itemSize, "itemSize");
            return new Indicator(position, active, centerOffset, itemSize, scaleFactor);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getCenterOffset() {
            return this.centerOffset;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final IndicatorParams.ItemSize getItemSize() {
            return this.itemSize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Indicator)) {
                return false;
            }
            Indicator indicator = (Indicator) other;
            return this.position == indicator.position && this.active == indicator.active && Float.compare(this.centerOffset, indicator.centerOffset) == 0 && Intrinsics.m151739e(this.itemSize, indicator.itemSize) && Float.compare(this.scaleFactor, indicator.scaleFactor) == 0;
        }

        /* JADX INFO: renamed from: f */
        public final float m123829f() {
            return this.centerOffset - (this.itemSize.m123787b() / 2.0f);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: h */
        public final float m123831h() {
            return this.centerOffset + (this.itemSize.m123787b() / 2.0f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int i3 = this.position * 31;
            boolean z2 = this.active;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return ((((((i3 + r2) * 31) + Float.floatToIntBits(this.centerOffset)) * 31) + this.itemSize.hashCode()) * 31) + Float.floatToIntBits(this.scaleFactor);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final float getScaleFactor() {
            return this.scaleFactor;
        }

        public String toString() {
            return "Indicator(position=" + this.position + ", active=" + this.active + ", centerOffset=" + this.centerOffset + ", itemSize=" + this.itemSize + ", scaleFactor=" + this.scaleFactor + ')';
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$IndicatorsRibbon;", "", "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer;)V", "", "activePosition", "", "positionFraction", "", "Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$Indicator;", "f", "(IF)Ljava/util/List;", "a", "(IF)F", "", "viewportItems", "", "c", "(Ljava/util/List;)V", "absOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "item", "scaleFraction", "g", "(Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$Indicator;F)Lcom/yandex/div/internal/widget/indicator/IndicatorsStripDrawer$Indicator;", "e", "(IF)V", "Ljava/util/List;", "allItems", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "visibleItems", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class IndicatorsRibbon {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List allItems = new ArrayList();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List visibleItems = new ArrayList();

        public IndicatorsRibbon() {
        }

        /* JADX INFO: renamed from: a */
        private final float m123833a(int activePosition, float positionFraction) {
            float centerOffset;
            if (this.allItems.size() <= IndicatorsStripDrawer.this.maxVisibleCount) {
                return (IndicatorsStripDrawer.this.viewportWidth / 2.0f) - (((Indicator) CollectionsKt.m151093G0(this.allItems)).m123831h() / 2);
            }
            float f3 = IndicatorsStripDrawer.this.viewportWidth / 2.0f;
            if (ViewsKt.m120822f(IndicatorsStripDrawer.this.view)) {
                List list = this.allItems;
                centerOffset = (f3 - ((Indicator) list.get((list.size() - 1) - activePosition)).getCenterOffset()) + (IndicatorsStripDrawer.this.spaceBetweenCenters * positionFraction);
            } else {
                centerOffset = (f3 - ((Indicator) this.allItems.get(activePosition)).getCenterOffset()) - (IndicatorsStripDrawer.this.spaceBetweenCenters * positionFraction);
            }
            return IndicatorsStripDrawer.this.maxVisibleCount % 2 == 0 ? centerOffset + (IndicatorsStripDrawer.this.spaceBetweenCenters / 2) : centerOffset;
        }

        /* JADX INFO: renamed from: b */
        private final float m123834b(float absOffset) {
            float f3 = IndicatorsStripDrawer.this.spaceBetweenCenters + 0.0f;
            if (absOffset > f3) {
                absOffset = RangesKt.m151906g(IndicatorsStripDrawer.this.viewportWidth - absOffset, f3);
            }
            if (absOffset > f3) {
                return 1.0f;
            }
            return RangesKt.m151911l(absOffset / (f3 - 0.0f), 0.0f, 1.0f);
        }

        /* JADX INFO: renamed from: c */
        private final void m123835c(List viewportItems) {
            int iNextIndex;
            Indicator indicator;
            IndicatorsStripDrawer indicatorsStripDrawer = IndicatorsStripDrawer.this;
            int i3 = 0;
            int i4 = 0;
            for (Object obj : viewportItems) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.m151052x();
                }
                Indicator indicator2 = (Indicator) obj;
                float fM123834b = m123834b(indicator2.getCenterOffset());
                viewportItems.set(i4, (indicator2.getPosition() == 0 || indicator2.getPosition() == indicatorsStripDrawer.itemsCount + (-1) || indicator2.getActive()) ? Indicator.m123824b(indicator2, 0, false, 0.0f, null, fM123834b, 15, null) : m123837g(indicator2, fM123834b));
                i4 = i5;
            }
            Iterator it = viewportItems.iterator();
            int i6 = 0;
            while (true) {
                iNextIndex = -1;
                if (!it.hasNext()) {
                    i6 = -1;
                    break;
                } else if (((Indicator) it.next()).getScaleFactor() == 1.0f) {
                    break;
                } else {
                    i6++;
                }
            }
            Integer numValueOf = Integer.valueOf(i6);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                ListIterator listIterator = viewportItems.listIterator(viewportItems.size());
                while (listIterator.hasPrevious()) {
                    if (((Indicator) listIterator.previous()).getScaleFactor() == 1.0f) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(iNextIndex);
                Integer num = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
                if (num != null) {
                    int i7 = iIntValue - 1;
                    int iIntValue2 = num.intValue() + 1;
                    IndicatorsStripDrawer indicatorsStripDrawer2 = IndicatorsStripDrawer.this;
                    for (Object obj2 : viewportItems) {
                        int i8 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.m151052x();
                        }
                        Indicator indicator3 = (Indicator) obj2;
                        if (i3 < i7) {
                            Indicator indicator4 = (Indicator) CollectionsKt.m151154x0(viewportItems, i7);
                            if (indicator4 != null) {
                                viewportItems.set(i3, Indicator.m123824b(indicator3, 0, false, indicator3.getCenterOffset() - (indicatorsStripDrawer2.spaceBetweenCenters * (1.0f - indicator4.getScaleFactor())), null, 0.0f, 27, null));
                                if (i3 <= iIntValue2) {
                                }
                            }
                        } else if (i3 <= iIntValue2 && (indicator = (Indicator) CollectionsKt.m151154x0(viewportItems, iIntValue2)) != null) {
                            viewportItems.set(i3, Indicator.m123824b(indicator3, 0, false, indicator3.getCenterOffset() + (indicatorsStripDrawer2.spaceBetweenCenters * (1.0f - indicator.getScaleFactor())), null, 0.0f, 27, null));
                        }
                        i3 = i8;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: f */
        private final List m123836f(int activePosition, float positionFraction) {
            float fM123833a = m123833a(activePosition, positionFraction);
            List<Indicator> list = this.allItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Indicator indicator : list) {
                arrayList.add(Indicator.m123824b(indicator, 0, false, indicator.getCenterOffset() + fM123833a, null, 0.0f, 27, null));
            }
            List listR1 = CollectionsKt.m151143r1(arrayList);
            if (listR1.size() <= IndicatorsStripDrawer.this.maxVisibleCount) {
                return listR1;
            }
            final ClosedFloatingPointRange closedFloatingPointRangeB = RangesKt.m151901b(0.0f, IndicatorsStripDrawer.this.viewportWidth);
            int i3 = 0;
            if (closedFloatingPointRangeB.mo151865b(Float.valueOf(((Indicator) CollectionsKt.m151148u0(listR1)).m123829f()))) {
                float f3 = -((Indicator) CollectionsKt.m151148u0(listR1)).m123829f();
                for (Object obj : listR1) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.m151052x();
                    }
                    Indicator indicator2 = (Indicator) obj;
                    listR1.set(i3, Indicator.m123824b(indicator2, 0, false, indicator2.getCenterOffset() + f3, null, 0.0f, 27, null));
                    i3 = i4;
                }
            } else if (closedFloatingPointRangeB.mo151865b(Float.valueOf(((Indicator) CollectionsKt.m151093G0(listR1)).m123831h()))) {
                float fM123831h = IndicatorsStripDrawer.this.viewportWidth - ((Indicator) CollectionsKt.m151093G0(listR1)).m123831h();
                for (Object obj2 : listR1) {
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.m151052x();
                    }
                    Indicator indicator3 = (Indicator) obj2;
                    listR1.set(i3, Indicator.m123824b(indicator3, 0, false, indicator3.getCenterOffset() + fM123831h, null, 0.0f, 27, null));
                    i3 = i5;
                }
            }
            CollectionsKt.m151068M(listR1, new Function1<Indicator, Boolean>() { // from class: com.yandex.div.internal.widget.indicator.IndicatorsStripDrawer$IndicatorsRibbon$relayoutVisibleItems$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(IndicatorsStripDrawer.Indicator it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(!closedFloatingPointRangeB.mo151865b(Float.valueOf(it.getCenterOffset())));
                }
            });
            m123835c(listR1);
            return listR1;
        }

        /* JADX INFO: renamed from: g */
        private final Indicator m123837g(Indicator item, float scaleFraction) {
            IndicatorParams.ItemSize itemSize = item.getItemSize();
            float fM123787b = itemSize.m123787b() * scaleFraction;
            if (fM123787b <= IndicatorsStripDrawer.this.styleParams.getMinimumShape().getItemSize().m123787b()) {
                return Indicator.m123824b(item, 0, false, 0.0f, IndicatorsStripDrawer.this.styleParams.getMinimumShape().getItemSize(), scaleFraction, 7, null);
            }
            if (fM123787b >= itemSize.m123787b()) {
                return item;
            }
            if (itemSize instanceof IndicatorParams.ItemSize.RoundedRect) {
                IndicatorParams.ItemSize.RoundedRect roundedRect = (IndicatorParams.ItemSize.RoundedRect) itemSize;
                return Indicator.m123824b(item, 0, false, 0.0f, IndicatorParams.ItemSize.RoundedRect.m123790d(roundedRect, fM123787b, roundedRect.getItemHeight() * (fM123787b / roundedRect.getItemWidth()), 0.0f, 4, null), scaleFraction, 7, null);
            }
            if (itemSize instanceof IndicatorParams.ItemSize.Circle) {
                return Indicator.m123824b(item, 0, false, 0.0f, ((IndicatorParams.ItemSize.Circle) itemSize).m123788c((itemSize.m123787b() * scaleFraction) / 2.0f), scaleFraction, 7, null);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final List getVisibleItems() {
            return this.visibleItems;
        }

        /* JADX INFO: renamed from: e */
        public final void m123839e(int activePosition, float positionFraction) {
            this.allItems.clear();
            this.visibleItems.clear();
            if (IndicatorsStripDrawer.this.itemsCount <= 0) {
                return;
            }
            IntProgression intProgressionM120819c = ViewsKt.m120819c(IndicatorsStripDrawer.this.view, 0, IndicatorsStripDrawer.this.itemsCount);
            int first = intProgressionM120819c.getFirst();
            IndicatorsStripDrawer indicatorsStripDrawer = IndicatorsStripDrawer.this;
            Iterator<Integer> it = intProgressionM120819c.iterator();
            while (it.hasNext()) {
                int iMo2657a = ((IntIterator) it).mo2657a();
                IndicatorParams.ItemSize itemSizeM123818l = indicatorsStripDrawer.m123818l(iMo2657a);
                this.allItems.add(new Indicator(iMo2657a, iMo2657a == activePosition, iMo2657a == first ? itemSizeM123818l.m123787b() / 2.0f : ((Indicator) CollectionsKt.m151093G0(this.allItems)).getCenterOffset() + indicatorsStripDrawer.spaceBetweenCenters, itemSizeM123818l, 0.0f, 16, null));
            }
            this.visibleItems.addAll(m123836f(activePosition, positionFraction));
        }
    }

    public IndicatorsStripDrawer(IndicatorParams.Style styleParams, SingleIndicatorDrawer singleIndicatorDrawer, IndicatorAnimator animator, View view) {
        Intrinsics.m151744j(styleParams, "styleParams");
        Intrinsics.m151744j(singleIndicatorDrawer, "singleIndicatorDrawer");
        Intrinsics.m151744j(animator, "animator");
        Intrinsics.m151744j(view, "view");
        this.styleParams = styleParams;
        this.singleIndicatorDrawer = singleIndicatorDrawer;
        this.animator = animator;
        this.view = view;
        this.ribbon = new IndicatorsRibbon();
        this.baseYOffset = styleParams.getInactiveShape().getItemSize().m123787b();
        this.itemWidthMultiplier = 1.0f;
    }

    /* JADX INFO: renamed from: h */
    private final void m123815h() {
        IndicatorParams.ItemPlacement itemsPlacement = this.styleParams.getItemsPlacement();
        if (itemsPlacement instanceof IndicatorParams.ItemPlacement.Default) {
            this.spaceBetweenCenters = ((IndicatorParams.ItemPlacement.Default) itemsPlacement).getSpaceBetweenCenters();
            this.itemWidthMultiplier = 1.0f;
        } else if (itemsPlacement instanceof IndicatorParams.ItemPlacement.Stretch) {
            IndicatorParams.ItemPlacement.Stretch stretch = (IndicatorParams.ItemPlacement.Stretch) itemsPlacement;
            float itemSpacing = (this.viewportWidth + stretch.getItemSpacing()) / this.maxVisibleCount;
            this.spaceBetweenCenters = itemSpacing;
            this.itemWidthMultiplier = (itemSpacing - stretch.getItemSpacing()) / this.styleParams.getActiveShape().getItemSize().m123787b();
        }
        this.animator.mo123846a(this.spaceBetweenCenters);
    }

    /* JADX INFO: renamed from: i */
    private final void m123816i(int position, float positionOffset) {
        this.ribbon.m123839e(position, positionOffset);
    }

    /* JADX INFO: renamed from: j */
    private final void m123817j() {
        int maxVisibleItems;
        IndicatorParams.ItemPlacement itemsPlacement = this.styleParams.getItemsPlacement();
        if (itemsPlacement instanceof IndicatorParams.ItemPlacement.Default) {
            maxVisibleItems = (int) (this.viewportWidth / ((IndicatorParams.ItemPlacement.Default) itemsPlacement).getSpaceBetweenCenters());
        } else {
            if (!(itemsPlacement instanceof IndicatorParams.ItemPlacement.Stretch)) {
                throw new NoWhenBranchMatchedException();
            }
            maxVisibleItems = ((IndicatorParams.ItemPlacement.Stretch) itemsPlacement).getMaxVisibleItems();
        }
        this.maxVisibleCount = RangesKt.m151907h(maxVisibleItems, this.itemsCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final IndicatorParams.ItemSize m123818l(int position) {
        IndicatorParams.ItemSize itemSizeMo123852g = this.animator.mo123852g(position);
        if (this.itemWidthMultiplier == 1.0f || !(itemSizeMo123852g instanceof IndicatorParams.ItemSize.RoundedRect)) {
            return itemSizeMo123852g;
        }
        IndicatorParams.ItemSize.RoundedRect roundedRect = (IndicatorParams.ItemSize.RoundedRect) itemSizeMo123852g;
        IndicatorParams.ItemSize.RoundedRect roundedRectM123790d = IndicatorParams.ItemSize.RoundedRect.m123790d(roundedRect, roundedRect.getItemWidth() * this.itemWidthMultiplier, 0.0f, 0.0f, 6, null);
        this.animator.mo123850e(roundedRectM123790d.getItemWidth());
        return roundedRectM123790d;
    }

    /* JADX INFO: renamed from: k */
    public final void m123819k(int viewportWidth, int viewportHeight) {
        if (viewportWidth == 0 || viewportHeight == 0) {
            return;
        }
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
        m123817j();
        m123815h();
        this.baseYOffset = viewportHeight / 2.0f;
        m123816i(this.selectedItemPosition, this.selectedItemFraction);
    }

    /* JADX INFO: renamed from: m */
    public final void m123820m(Canvas canvas) {
        Object next;
        RectF rectFMo123849d;
        Intrinsics.m151744j(canvas, "canvas");
        for (Indicator indicator : this.ribbon.getVisibleItems()) {
            this.singleIndicatorDrawer.mo123862b(canvas, indicator.getCenterOffset(), this.baseYOffset, indicator.getItemSize(), this.animator.mo123855j(indicator.getPosition()), this.animator.mo123851f(indicator.getPosition()), this.animator.mo123853h(indicator.getPosition()));
        }
        Iterator it = this.ribbon.getVisibleItems().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Indicator) next).getActive());
        Indicator indicator2 = (Indicator) next;
        if (indicator2 == null || (rectFMo123849d = this.animator.mo123849d(indicator2.getCenterOffset(), this.baseYOffset, this.viewportWidth, ViewsKt.m120822f(this.view))) == null) {
            return;
        }
        this.singleIndicatorDrawer.mo123861a(canvas, rectFMo123849d);
    }

    /* JADX INFO: renamed from: n */
    public final void m123821n(int position, float positionFraction) {
        this.selectedItemPosition = position;
        this.selectedItemFraction = positionFraction;
        this.animator.mo123854i(position, positionFraction);
        m123816i(position, positionFraction);
    }

    /* JADX INFO: renamed from: o */
    public final void m123822o(int position) {
        this.selectedItemPosition = position;
        this.selectedItemFraction = 0.0f;
        this.animator.mo123847b(position);
        m123816i(position, 0.0f);
    }

    /* JADX INFO: renamed from: p */
    public final void m123823p(int count) {
        this.itemsCount = count;
        this.animator.mo123848c(count);
        m123817j();
        this.baseYOffset = this.viewportHeight / 2.0f;
    }
}
