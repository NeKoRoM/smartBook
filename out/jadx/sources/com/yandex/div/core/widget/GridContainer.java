package com.yandex.div.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.internal.widget.DivViewGroup;
import com.yandex.div.logging.Severity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0011\u0018\u0000 P2\u00020\u0001:\u0007QRSTUVWB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0015J7\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0015J\u001f\u0010(\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0015JG\u0010+\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010.J/\u00102\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J/\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0011J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u0011J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010.J\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010\u0011R\u0018\u0010>\u001a\u00060;R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010I\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010.\"\u0004\bG\u0010HR\u0011\u0010K\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bJ\u0010.R\u0014\u0010M\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010.R\u0014\u0010O\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010.¨\u0006X"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer;", "Lcom/yandex/div/internal/widget/DivViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "child", "", "onViewAdded", "(Landroid/view/View;)V", "onViewRemoved", "requestLayout", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "widthSpec", "heightSpec", "t", "parentWidthSpec", "parentHeightSpec", "childWidth", "childHeight", "s", "(Landroid/view/View;IIII)V", "w", "v", "cellWidth", "cellHeight", "u", "(Landroid/view/View;IIIIII)V", "m", "()I", C13832nb.f102296q, "cellLeft", "gravity", CampaignEx.JSON_KEY_AD_K, "(IIII)I", "cellTop", "l", "r", CampaignEx.JSON_KEY_AD_Q, "o", TtmlNode.TAG_P, "x", "Lcom/yandex/div/core/widget/GridContainer$Grid;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/widget/GridContainer$Grid;", "grid", "f", "I", "lastLayoutHashCode", "g", "Z", "initialized", "value", "getColumnCount", "setColumnCount", "(I)V", "columnCount", "getRowCount", "rowCount", "getPaddingHorizontal", "paddingHorizontal", "getPaddingVertical", "paddingVertical", "h", "Cell", "CellProjection", "Companion", "Grid", "Line", "SizeConstraint", "SpannedCellComparator", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SuppressLint({"RtlHardcoded"})
@SourceDebugExtension
public class GridContainer extends DivViewGroup {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Grid grid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int lastLayoutHashCode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$Cell;", "", "", "viewIndex", "columnIndex", "rowIndex", "columnSpan", "rowSpan", "<init>", "(IIIII)V", "a", "I", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setColumnSpan", "(I)V", "f", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static final class Cell {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int viewIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int columnIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int rowIndex;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int columnSpan;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int rowSpan;

        public Cell(int i3, int i4, int i5, int i6, int i7) {
            this.viewIndex = i3;
            this.columnIndex = i4;
            this.rowIndex = i5;
            this.columnSpan = i6;
            this.rowSpan = i7;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColumnIndex() {
            return this.columnIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getColumnSpan() {
            return this.columnSpan;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getRowIndex() {
            return this.rowIndex;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getRowSpan() {
            return this.rowSpan;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getViewIndex() {
            return this.viewIndex;
        }

        /* JADX INFO: renamed from: f */
        public final void m122615f(int i3) {
            this.rowSpan = i3;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$CellProjection;", "", "", "index", "contentSize", "marginStart", "marginEnd", TtmlNode.TAG_SPAN, "", "weight", "<init>", "(IIIIIF)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "c", "getMarginStart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMarginEnd", "e", "f", "F", "()F", "size", "specificSize", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class CellProjection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int contentSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int marginStart;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int marginEnd;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int span;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final float weight;

        public CellProjection(int i3, int i4, int i5, int i6, int i7, float f3) {
            this.index = i3;
            this.contentSize = i4;
            this.marginStart = i5;
            this.marginEnd = i6;
            this.span = i7;
            this.weight = f3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getContentSize() {
            return this.contentSize;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: c */
        public final int m122618c() {
            return this.contentSize + this.marginStart + this.marginEnd;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getSpan() {
            return this.span;
        }

        /* JADX INFO: renamed from: e */
        public final int m122620e() {
            return m122618c() / this.span;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\rJ%\u0010\u0013\u001a\u00020\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001cR*\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010/\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0014\u00100\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010#R\u0014\u00104\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010#R\u0011\u00106\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b5\u0010#R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b7\u0010\rR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b9\u0010\rR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b;\u0010\rR\u0011\u0010>\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b=\u0010#R\u0011\u0010@\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b?\u0010#¨\u0006A"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$Grid;", "", "<init>", "(Lcom/yandex/div/core/widget/GridContainer;)V", "", "Lcom/yandex/div/core/widget/GridContainer$Cell;", "", "w", "(Ljava/util/List;)I", "Lcom/yandex/div/core/widget/GridContainer$Line;", "lines", "f", "g", "()Ljava/util/List;", "s", "u", "Lcom/yandex/div/core/widget/GridContainer$SizeConstraint;", "constraint", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;Lcom/yandex/div/core/widget/GridContainer$SizeConstraint;)V", "e", "(Ljava/util/List;)V", "r", "()V", CampaignEx.JSON_KEY_AD_Q, "widthSpec", "v", "(I)I", "heightSpec", "t", "value", "a", "I", "i", "()I", "x", "(I)V", "columnCount", "Lcom/yandex/div/core/widget/Resettable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/widget/Resettable;", "_cells", "c", "_columns", "_rows", "Lcom/yandex/div/core/widget/GridContainer$SizeConstraint;", "widthConstraint", "heightConstraint", TtmlNode.TAG_P, "width", CampaignEx.JSON_KEY_AD_K, "height", C13832nb.f102296q, "rowCount", "h", "cells", "j", "columns", "o", "rows", "m", "measuredWidth", "l", "measuredHeight", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    final class Grid {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int columnCount = 1;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Resettable _cells = new Resettable(new Function0<List<? extends Cell>>() { // from class: com.yandex.div.core.widget.GridContainer$Grid$_cells$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f134248g.m122628g();
            }
        });

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Resettable _columns = new Resettable(new Function0<List<? extends Line>>() { // from class: com.yandex.div.core.widget.GridContainer$Grid$_columns$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f134249g.m122631s();
            }
        });

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Resettable _rows = new Resettable(new Function0<List<? extends Line>>() { // from class: com.yandex.div.core.widget.GridContainer$Grid$_rows$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f134250g.m122632u();
            }
        });

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final SizeConstraint widthConstraint;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final SizeConstraint heightConstraint;

        public Grid() {
            int i3 = 0;
            int i4 = 3;
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.widthConstraint = new SizeConstraint(i3, i3, i4, defaultConstructorMarker);
            this.heightConstraint = new SizeConstraint(i3, i3, i4, defaultConstructorMarker);
        }

        /* JADX INFO: renamed from: d */
        private final void m122625d(List lines, SizeConstraint constraint) {
            int size = lines.size();
            float weight = 0.0f;
            float fMax = 0.0f;
            int size2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Line line = (Line) lines.get(i3);
                if (line.m122653h()) {
                    weight += line.getWeight();
                    fMax = Math.max(fMax, line.getSize() / line.getWeight());
                } else {
                    size2 += line.getSize();
                }
                line.getSize();
            }
            int size3 = lines.size();
            int iCeil = 0;
            for (int i4 = 0; i4 < size3; i4++) {
                Line line2 = (Line) lines.get(i4);
                iCeil += line2.m122653h() ? (int) Math.ceil(line2.getWeight() * fMax) : line2.getSize();
            }
            float fMax2 = Math.max(0, Math.max(constraint.getMin(), iCeil) - size2) / weight;
            int size4 = lines.size();
            for (int i5 = 0; i5 < size4; i5++) {
                Line line3 = (Line) lines.get(i5);
                if (line3.m122653h()) {
                    int iCeil2 = (int) Math.ceil(line3.getWeight() * fMax2);
                    Line.m122646g(line3, iCeil2 - line3.m122648b(), iCeil2, 0.0f, 4, null);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private final void m122626e(List lines) {
            int size = lines.size();
            int size2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Line line = (Line) lines.get(i3);
                line.m122654i(size2);
                size2 += line.getSize();
            }
        }

        /* JADX INFO: renamed from: f */
        private final int m122627f(List lines) {
            if (lines.isEmpty()) {
                return 0;
            }
            Line line = (Line) kotlin.collections.CollectionsKt.m151093G0(lines);
            return line.getOffset() + line.getSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final List m122628g() {
            Integer numValueOf;
            int i3;
            int i4;
            int i5 = 1;
            if (GridContainer.this.getChildCount() == 0) {
                return kotlin.collections.CollectionsKt.m151042n();
            }
            int i6 = this.columnCount;
            ArrayList arrayList = new ArrayList(GridContainer.this.getChildCount());
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            GridContainer gridContainer = GridContainer.this;
            int childCount = gridContainer.getChildCount();
            int i7 = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View child = gridContainer.getChildAt(i8);
                if (child.getVisibility() != 8) {
                    Intrinsics.m151743i(child, "child");
                    Integer numB1 = ArraysKt.m150967b1(iArr2);
                    int iIntValue = numB1 != null ? numB1.intValue() : 0;
                    int iB0 = ArraysKt.m150924B0(iArr2, iIntValue);
                    int i9 = i7 + iIntValue;
                    IntRange intRangeU = RangesKt.m151920u(0, i6);
                    int first = intRangeU.getFirst();
                    int last = intRangeU.getLast();
                    if (first <= last) {
                        while (true) {
                            iArr2[first] = Math.max(0, iArr2[first] - iIntValue);
                            if (first == last) {
                                break;
                            }
                            first += i5;
                        }
                    }
                    DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
                    ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                    Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                    int iMin = Math.min(divLayoutParams.m123692a(), i6 - iB0);
                    int iM123698g = divLayoutParams.m123698g();
                    arrayList.add(new Cell(i8, iB0, i9, iMin, iM123698g));
                    int i10 = iB0 + iMin;
                    int i11 = iB0;
                    while (i11 < i10) {
                        if (iArr2[i11] > 0) {
                            Object obj = arrayList.get(iArr[i11]);
                            Intrinsics.m151743i(obj, "cells[cellIndices[i]]");
                            Cell cell = (Cell) obj;
                            int columnIndex = cell.getColumnIndex();
                            int columnSpan = cell.getColumnSpan() + columnIndex;
                            while (columnIndex < columnSpan) {
                                int i12 = iArr2[columnIndex];
                                iArr2[columnIndex] = 0;
                                columnIndex++;
                            }
                            i4 = 1;
                            cell.m122615f(i9 - cell.getRowIndex());
                        } else {
                            i4 = 1;
                        }
                        iArr[i11] = i8;
                        iArr2[i11] = iM123698g;
                        i11 += i4;
                    }
                    i3 = 1;
                    i7 = i9;
                } else {
                    i3 = 1;
                }
                i8 += i3;
                i5 = 1;
            }
            int i13 = 1;
            if (i6 == 0) {
                numValueOf = null;
            } else {
                int i14 = iArr2[0];
                int iU0 = ArraysKt.m151004u0(iArr2);
                if (iU0 == 0) {
                    numValueOf = Integer.valueOf(i14);
                } else {
                    int iMax = Math.max(1, i14);
                    IntIterator it = new IntRange(1, iU0).iterator();
                    while (it.hasNext()) {
                        int i15 = iArr2[it.mo2657a()];
                        int iMax2 = Math.max(i13, i15);
                        if (iMax > iMax2) {
                            i14 = i15;
                            iMax = iMax2;
                        }
                        i13 = 1;
                    }
                    numValueOf = Integer.valueOf(i14);
                }
            }
            int rowIndex = ((Cell) kotlin.collections.CollectionsKt.m151093G0(arrayList)).getRowIndex() + (numValueOf != null ? numValueOf.intValue() : 1);
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Cell cell2 = (Cell) arrayList.get(i16);
                if (cell2.getRowIndex() + cell2.getRowSpan() > rowIndex) {
                    cell2.m122615f(rowIndex - cell2.getRowIndex());
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: k */
        private final int m122629k() {
            return m122627f(m122640o());
        }

        /* JADX INFO: renamed from: p */
        private final int m122630p() {
            return m122627f(m122636j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public final List m122631s() {
            int size;
            float weight;
            int i3;
            int i4;
            int i5 = this.columnCount;
            SizeConstraint sizeConstraint = this.widthConstraint;
            List list = (List) this._cells.m122718a();
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.add(new Line());
            }
            GridContainer gridContainer = GridContainer.this;
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Cell cell = (Cell) list.get(i7);
                View child = gridContainer.getChildAt(cell.getViewIndex());
                Intrinsics.m151743i(child, "child");
                DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                CellProjection cellProjection = new CellProjection(cell.getColumnIndex(), child.getMeasuredWidth(), ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin, cell.getColumnSpan(), GridContainerKt.m122661c(divLayoutParams));
                if (cellProjection.getSpan() == 1) {
                    ((Line) arrayList.get(cellProjection.getIndex())).m122652f(cellProjection.getContentSize(), cellProjection.m122618c(), cellProjection.getWeight());
                } else {
                    int span = cellProjection.getSpan() - 1;
                    float weight2 = cellProjection.getWeight() / cellProjection.getSpan();
                    if (span >= 0) {
                        while (true) {
                            Line.m122646g((Line) arrayList.get(cellProjection.getIndex() + i4), 0, 0, weight2, 3, null);
                            i4 = i4 != span ? i4 + 1 : 0;
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            GridContainer gridContainer2 = GridContainer.this;
            int size3 = list.size();
            for (int i8 = 0; i8 < size3; i8++) {
                Cell cell2 = (Cell) list.get(i8);
                View child2 = gridContainer2.getChildAt(cell2.getViewIndex());
                Intrinsics.m151743i(child2, "child");
                DivViewGroup.Companion companion2 = DivViewGroup.INSTANCE;
                ViewGroup.LayoutParams layoutParams2 = child2.getLayoutParams();
                Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams2 = (DivLayoutParams) layoutParams2;
                CellProjection cellProjection2 = new CellProjection(cell2.getColumnIndex(), child2.getMeasuredWidth(), ((ViewGroup.MarginLayoutParams) divLayoutParams2).leftMargin, ((ViewGroup.MarginLayoutParams) divLayoutParams2).rightMargin, cell2.getColumnSpan(), GridContainerKt.m122661c(divLayoutParams2));
                if (cellProjection2.getSpan() > 1) {
                    arrayList2.add(cellProjection2);
                }
            }
            kotlin.collections.CollectionsKt.m151059D(arrayList2, SpannedCellComparator.f134257b);
            int size4 = arrayList2.size();
            for (int i9 = 0; i9 < size4; i9++) {
                CellProjection cellProjection3 = (CellProjection) arrayList2.get(i9);
                int index = cellProjection3.getIndex();
                int index2 = (cellProjection3.getIndex() + cellProjection3.getSpan()) - 1;
                int iM122618c = cellProjection3.m122618c();
                if (index <= index2) {
                    int i10 = index;
                    size = iM122618c;
                    weight = 0.0f;
                    i3 = 0;
                    while (true) {
                        Line line = (Line) arrayList.get(i10);
                        iM122618c -= line.getSize();
                        if (line.m122653h()) {
                            weight += line.getWeight();
                        } else {
                            if (line.getContentSize() == 0) {
                                i3++;
                            }
                            size -= line.getSize();
                        }
                        if (i10 == index2) {
                            break;
                        }
                        i10++;
                    }
                } else {
                    size = iM122618c;
                    weight = 0.0f;
                    i3 = 0;
                }
                if (weight > 0.0f) {
                    if (index <= index2) {
                        while (true) {
                            Line line2 = (Line) arrayList.get(index);
                            if (line2.m122653h()) {
                                int iCeil = (int) Math.ceil((line2.getWeight() / weight) * size);
                                Line.m122646g(line2, iCeil - line2.m122648b(), iCeil, 0.0f, 4, null);
                            }
                            if (index != index2) {
                                index++;
                            }
                        }
                    }
                } else if (iM122618c > 0 && index <= index2) {
                    while (true) {
                        Line line3 = (Line) arrayList.get(index);
                        if (i3 <= 0) {
                            int span2 = iM122618c / cellProjection3.getSpan();
                            Line.m122646g(line3, line3.getContentSize() + span2, line3.getSize() + span2, 0.0f, 4, null);
                        } else if (line3.getContentSize() == 0 && !line3.m122653h()) {
                            int i11 = iM122618c / i3;
                            Line.m122646g(line3, line3.getContentSize() + i11, line3.getSize() + i11, 0.0f, 4, null);
                        }
                        if (index != index2) {
                            index++;
                        }
                    }
                }
            }
            m122625d(arrayList, sizeConstraint);
            m122626e(arrayList);
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public final List m122632u() {
            int size;
            float weight;
            int i3;
            int i4;
            int iM122639n = m122639n();
            SizeConstraint sizeConstraint = this.heightConstraint;
            List list = (List) this._cells.m122718a();
            ArrayList arrayList = new ArrayList(iM122639n);
            for (int i5 = 0; i5 < iM122639n; i5++) {
                arrayList.add(new Line());
            }
            GridContainer gridContainer = GridContainer.this;
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Cell cell = (Cell) list.get(i6);
                View child = gridContainer.getChildAt(cell.getViewIndex());
                Intrinsics.m151743i(child, "child");
                DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                CellProjection cellProjection = new CellProjection(cell.getRowIndex(), child.getMeasuredHeight(), ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin, ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin, cell.getRowSpan(), GridContainerKt.m122662d(divLayoutParams));
                if (cellProjection.getSpan() == 1) {
                    ((Line) arrayList.get(cellProjection.getIndex())).m122652f(cellProjection.getContentSize(), cellProjection.m122618c(), cellProjection.getWeight());
                } else {
                    int span = cellProjection.getSpan() - 1;
                    float weight2 = cellProjection.getWeight() / cellProjection.getSpan();
                    if (span >= 0) {
                        while (true) {
                            Line.m122646g((Line) arrayList.get(cellProjection.getIndex() + i4), 0, 0, weight2, 3, null);
                            i4 = i4 != span ? i4 + 1 : 0;
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            GridContainer gridContainer2 = GridContainer.this;
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                Cell cell2 = (Cell) list.get(i7);
                View child2 = gridContainer2.getChildAt(cell2.getViewIndex());
                Intrinsics.m151743i(child2, "child");
                DivViewGroup.Companion companion2 = DivViewGroup.INSTANCE;
                ViewGroup.LayoutParams layoutParams2 = child2.getLayoutParams();
                Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams2 = (DivLayoutParams) layoutParams2;
                CellProjection cellProjection2 = new CellProjection(cell2.getRowIndex(), child2.getMeasuredHeight(), ((ViewGroup.MarginLayoutParams) divLayoutParams2).topMargin, ((ViewGroup.MarginLayoutParams) divLayoutParams2).bottomMargin, cell2.getRowSpan(), GridContainerKt.m122662d(divLayoutParams2));
                if (cellProjection2.getSpan() > 1) {
                    arrayList2.add(cellProjection2);
                }
            }
            kotlin.collections.CollectionsKt.m151059D(arrayList2, SpannedCellComparator.f134257b);
            int size4 = arrayList2.size();
            for (int i8 = 0; i8 < size4; i8++) {
                CellProjection cellProjection3 = (CellProjection) arrayList2.get(i8);
                int index = cellProjection3.getIndex();
                int index2 = (cellProjection3.getIndex() + cellProjection3.getSpan()) - 1;
                int iM122618c = cellProjection3.m122618c();
                if (index <= index2) {
                    int i9 = index;
                    size = iM122618c;
                    weight = 0.0f;
                    i3 = 0;
                    while (true) {
                        Line line = (Line) arrayList.get(i9);
                        iM122618c -= line.getSize();
                        if (line.m122653h()) {
                            weight += line.getWeight();
                        } else {
                            if (line.getContentSize() == 0) {
                                i3++;
                            }
                            size -= line.getSize();
                        }
                        if (i9 == index2) {
                            break;
                        }
                        i9++;
                    }
                } else {
                    size = iM122618c;
                    weight = 0.0f;
                    i3 = 0;
                }
                if (weight > 0.0f) {
                    if (index <= index2) {
                        while (true) {
                            Line line2 = (Line) arrayList.get(index);
                            if (line2.m122653h()) {
                                int iCeil = (int) Math.ceil((line2.getWeight() / weight) * size);
                                Line.m122646g(line2, iCeil - line2.m122648b(), iCeil, 0.0f, 4, null);
                            }
                            if (index != index2) {
                                index++;
                            }
                        }
                    }
                } else if (iM122618c > 0 && index <= index2) {
                    while (true) {
                        Line line3 = (Line) arrayList.get(index);
                        if (i3 <= 0) {
                            int span2 = iM122618c / cellProjection3.getSpan();
                            Line.m122646g(line3, line3.getContentSize() + span2, line3.getSize() + span2, 0.0f, 4, null);
                        } else if (line3.getContentSize() == 0 && !line3.m122653h()) {
                            int i10 = iM122618c / i3;
                            Line.m122646g(line3, line3.getContentSize() + i10, line3.getSize() + i10, 0.0f, 4, null);
                        }
                        if (index != index2) {
                            index++;
                        }
                    }
                }
            }
            m122625d(arrayList, sizeConstraint);
            m122626e(arrayList);
            return arrayList;
        }

        /* JADX INFO: renamed from: w */
        private final int m122633w(List list) {
            if (list.isEmpty()) {
                return 0;
            }
            Cell cell = (Cell) kotlin.collections.CollectionsKt.m151093G0(list);
            return cell.getRowSpan() + cell.getRowIndex();
        }

        /* JADX INFO: renamed from: h */
        public final List m122634h() {
            return (List) this._cells.m122718a();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getColumnCount() {
            return this.columnCount;
        }

        /* JADX INFO: renamed from: j */
        public final List m122636j() {
            return (List) this._columns.m122718a();
        }

        /* JADX INFO: renamed from: l */
        public final int m122637l() {
            if (this._rows.m122719b()) {
                return m122627f((List) this._rows.m122718a());
            }
            return 0;
        }

        /* JADX INFO: renamed from: m */
        public final int m122638m() {
            if (this._columns.m122719b()) {
                return m122627f((List) this._columns.m122718a());
            }
            return 0;
        }

        /* JADX INFO: renamed from: n */
        public final int m122639n() {
            return m122633w(m122634h());
        }

        /* JADX INFO: renamed from: o */
        public final List m122640o() {
            return (List) this._rows.m122718a();
        }

        /* JADX INFO: renamed from: q */
        public final void m122641q() {
            this._columns.m122720c();
            this._rows.m122720c();
        }

        /* JADX INFO: renamed from: r */
        public final void m122642r() {
            this._cells.m122720c();
            m122641q();
        }

        /* JADX INFO: renamed from: t */
        public final int m122643t(int heightSpec) {
            this.heightConstraint.m122657c(heightSpec);
            return Math.max(this.heightConstraint.getMin(), Math.min(m122629k(), this.heightConstraint.getMax()));
        }

        /* JADX INFO: renamed from: v */
        public final int m122644v(int widthSpec) {
            this.widthConstraint.m122657c(widthSpec);
            return Math.max(this.widthConstraint.getMin(), Math.min(m122630p(), this.widthConstraint.getMax()));
        }

        /* JADX INFO: renamed from: x */
        public final void m122645x(int i3) {
            if (i3 <= 0 || this.columnCount == i3) {
                return;
            }
            this.columnCount = i3;
            m122642r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\f\u0010\u000fR$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0015\u0010\u000fR$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$Line;", "", "<init>", "()V", "", "contentSize", "size", "", "weight", "", "f", "(IIF)V", "a", "I", "c", "()I", "i", "(I)V", "offset", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "e", "()F", "marginSize", "", "h", "()Z", "isFlexible", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static final class Line {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int offset;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int contentSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int size;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private float weight;

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m122646g(Line line, int i3, int i4, float f3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i3 = 0;
            }
            if ((i5 & 2) != 0) {
                i4 = 0;
            }
            if ((i5 & 4) != 0) {
                f3 = 0.0f;
            }
            line.m122652f(i3, i4, f3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getContentSize() {
            return this.contentSize;
        }

        /* JADX INFO: renamed from: b */
        public final int m122648b() {
            return this.size - this.contentSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* JADX INFO: renamed from: f */
        public final void m122652f(int contentSize, int size, float weight) {
            this.contentSize = Math.max(this.contentSize, contentSize);
            this.size = Math.max(this.size, size);
            this.weight = Math.max(this.weight, weight);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m122653h() {
            return this.weight > 0.0f;
        }

        /* JADX INFO: renamed from: i */
        public final void m122654i(int i3) {
            this.offset = i3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\nR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\f\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$SizeConstraint;", "", "", "min", AppLovinMediationProvider.MAX, "<init>", "(II)V", "measureSpec", "", "c", "(I)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "setMin", "setMax", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private static final class SizeConstraint {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int min;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int max;

        public SizeConstraint(int i3, int i4) {
            this.min = i3;
            this.max = i4;
        }

        public /* synthetic */ SizeConstraint(int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i3, (i5 & 2) != 0 ? 32768 : i4);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMax() {
            return this.max;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMin() {
            return this.min;
        }

        /* JADX INFO: renamed from: c */
        public final void m122657c(int measureSpec) {
            int mode = View.MeasureSpec.getMode(measureSpec);
            int size = View.MeasureSpec.getSize(measureSpec);
            if (mode == Integer.MIN_VALUE) {
                this.min = 0;
                this.max = size;
            } else if (mode == 0) {
                this.min = 0;
                this.max = 32768;
            } else {
                if (mode != 1073741824) {
                    return;
                }
                this.min = size;
                this.max = size;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/widget/GridContainer$SpannedCellComparator;", "Ljava/util/Comparator;", "Lcom/yandex/div/core/widget/GridContainer$CellProjection;", "Lkotlin/Comparator;", "<init>", "()V", "lhs", "rhs", "", "a", "(Lcom/yandex/div/core/widget/GridContainer$CellProjection;Lcom/yandex/div/core/widget/GridContainer$CellProjection;)I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class SpannedCellComparator implements Comparator<CellProjection> {

        /* JADX INFO: renamed from: b */
        public static final SpannedCellComparator f134257b = new SpannedCellComparator();

        private SpannedCellComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CellProjection lhs, CellProjection rhs) {
            Intrinsics.m151744j(lhs, "lhs");
            Intrinsics.m151744j(rhs, "rhs");
            if (lhs.m122620e() < rhs.m122620e()) {
                return 1;
            }
            return lhs.m122620e() > rhs.m122620e() ? -1 : 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridContainer(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.grid = new Grid();
        if (isInEditMode()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f131665o, i3, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ntainer, defStyleAttr, 0)");
            try {
                setColumnCount(typedArrayObtainStyledAttributes.getInt(R.styleable.f131667q, 1));
                setGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.f131666p, 8388659));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.initialized = true;
    }

    private final int getPaddingHorizontal() {
        return getPaddingLeft() + getPaddingRight();
    }

    private final int getPaddingVertical() {
        return getPaddingTop() + getPaddingBottom();
    }

    /* JADX INFO: renamed from: k */
    private final int m122596k(int cellLeft, int cellWidth, int childWidth, int gravity) {
        int i3 = gravity & 7;
        if (i3 != 1) {
            return i3 != 5 ? cellLeft : (cellLeft + cellWidth) - childWidth;
        }
        return cellLeft + ((cellWidth - childWidth) / 2);
    }

    /* JADX INFO: renamed from: l */
    private final int m122597l(int cellTop, int cellHeight, int childHeight, int gravity) {
        int i3 = gravity & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        if (i3 != 16) {
            return i3 != 80 ? cellTop : (cellTop + cellHeight) - childHeight;
        }
        return cellTop + ((cellHeight - childHeight) / 2);
    }

    /* JADX INFO: renamed from: m */
    private final int m122598m() {
        int gravity = getGravity() & 7;
        int iM122638m = this.grid.m122638m();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (gravity != 1) {
            return gravity != 5 ? getPaddingLeft() : (getPaddingLeft() + measuredWidth) - iM122638m;
        }
        return getPaddingLeft() + ((measuredWidth - iM122638m) / 2);
    }

    /* JADX INFO: renamed from: n */
    private final int m122599n() {
        int gravity = getGravity() & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        int iM122637l = this.grid.m122637l();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        if (gravity != 16) {
            return gravity != 80 ? getPaddingTop() : (getPaddingTop() + measuredHeight) - iM122637l;
        }
        return getPaddingTop() + ((measuredHeight - iM122637l) / 2);
    }

    /* JADX INFO: renamed from: o */
    private final void m122600o() {
        int i3 = this.lastLayoutHashCode;
        if (i3 == 0) {
            m122609x();
            this.lastLayoutHashCode = m122601p();
        } else if (i3 != m122601p()) {
            m122603r();
            m122600o();
        }
    }

    /* JADX INFO: renamed from: p */
    private final int m122601p() {
        int childCount = getChildCount();
        int iHashCode = 223;
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                iHashCode = (iHashCode * 31) + ((DivLayoutParams) layoutParams).hashCode();
            }
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: q */
    private final void m122602q() {
        this.grid.m122641q();
    }

    /* JADX INFO: renamed from: r */
    private final void m122603r() {
        this.lastLayoutHashCode = 0;
        this.grid.m122642r();
    }

    /* JADX INFO: renamed from: s */
    private final void m122604s(View child, int parentWidthSpec, int parentHeightSpec, int childWidth, int childHeight) {
        DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
        int minimumWidth = child.getMinimumWidth();
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        int iM123710a = companion.m123710a(parentWidthSpec, 0, childWidth, minimumWidth, ((DivLayoutParams) layoutParams).getMaxWidth());
        int minimumHeight = child.getMinimumHeight();
        ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        child.measure(iM123710a, companion.m123710a(parentHeightSpec, 0, childHeight, minimumHeight, ((DivLayoutParams) layoutParams2).getMaxHeight()));
    }

    /* JADX INFO: renamed from: t */
    private final void m122605t(int widthSpec, int heightSpec) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                int i4 = ((ViewGroup.MarginLayoutParams) divLayoutParams).width;
                int i5 = i4 == -1 ? 0 : i4;
                int i6 = ((ViewGroup.MarginLayoutParams) divLayoutParams).height;
                m122604s(child, widthSpec, heightSpec, i5, i6 == -1 ? 0 : i6);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m122606u(View child, int parentWidthSpec, int parentHeightSpec, int childWidth, int childHeight, int cellWidth, int cellHeight) {
        int iM123710a;
        int iM123710a2;
        if (childWidth == -1) {
            iM123710a = View.MeasureSpec.makeMeasureSpec(cellWidth, 1073741824);
        } else {
            DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
            int minimumWidth = child.getMinimumWidth();
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            iM123710a = companion.m123710a(parentWidthSpec, 0, childWidth, minimumWidth, ((DivLayoutParams) layoutParams).getMaxWidth());
        }
        if (childHeight == -1) {
            iM123710a2 = View.MeasureSpec.makeMeasureSpec(cellHeight, 1073741824);
        } else {
            DivViewGroup.Companion companion2 = DivViewGroup.INSTANCE;
            int minimumHeight = child.getMinimumHeight();
            ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
            Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            iM123710a2 = companion2.m123710a(parentHeightSpec, 0, childHeight, minimumHeight, ((DivLayoutParams) layoutParams2).getMaxHeight());
        }
        child.measure(iM123710a, iM123710a2);
    }

    /* JADX INFO: renamed from: v */
    private final void m122607v(int widthSpec, int heightSpec) {
        List listM122634h = this.grid.m122634h();
        List listM122636j = this.grid.m122636j();
        List listM122640o = this.grid.m122640o();
        int childCount = getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View child = getChildAt(i4);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                if (((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1) {
                    Cell cell = (Cell) listM122634h.get(i3);
                    Line line = (Line) listM122636j.get((cell.getColumnIndex() + cell.getColumnSpan()) - 1);
                    int offset = ((line.getOffset() + line.getSize()) - ((Line) listM122636j.get(cell.getColumnIndex())).getOffset()) - divLayoutParams.m123694c();
                    Line line2 = (Line) listM122640o.get((cell.getRowIndex() + cell.getRowSpan()) - 1);
                    m122606u(child, widthSpec, heightSpec, ((ViewGroup.MarginLayoutParams) divLayoutParams).width, ((ViewGroup.MarginLayoutParams) divLayoutParams).height, offset, ((line2.getOffset() + line2.getSize()) - ((Line) listM122640o.get(cell.getRowIndex())).getOffset()) - divLayoutParams.m123699h());
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m122608w(int widthSpec, int heightSpec) {
        List listM122634h = this.grid.m122634h();
        List listM122636j = this.grid.m122636j();
        int childCount = getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View child = getChildAt(i4);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                if (((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1) {
                    Cell cell = (Cell) listM122634h.get(i3);
                    Line line = (Line) listM122636j.get((cell.getColumnIndex() + cell.getColumnSpan()) - 1);
                    m122606u(child, widthSpec, heightSpec, ((ViewGroup.MarginLayoutParams) divLayoutParams).width, ((ViewGroup.MarginLayoutParams) divLayoutParams).height, ((line.getOffset() + line.getSize()) - ((Line) listM122636j.get(cell.getColumnIndex())).getOffset()) - divLayoutParams.m123694c(), 0);
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m122609x() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            Intrinsics.m151743i(child, "child");
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            if (divLayoutParams.m123692a() < 0 || divLayoutParams.m123698g() < 0) {
                throw new IllegalStateException("Negative spans are not supported.");
            }
            if (GridContainerKt.m122661c(divLayoutParams) < 0.0f || GridContainerKt.m122662d(divLayoutParams) < 0.0f) {
                throw new IllegalStateException("Negative weights are not supported.");
            }
        }
    }

    public final int getColumnCount() {
        return this.grid.getColumnCount();
    }

    public final int getRowCount() {
        return this.grid.m122639n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m122600o();
        List listM122636j = this.grid.m122636j();
        List listM122640o = this.grid.m122640o();
        List listM122634h = this.grid.m122634h();
        int iM122598m = m122598m();
        int iM122599n = m122599n();
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        while (i3 < childCount) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                Cell cell = (Cell) listM122634h.get(i4);
                int offset = ((Line) listM122636j.get(cell.getColumnIndex())).getOffset() + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin;
                int offset2 = ((Line) listM122640o.get(cell.getRowIndex())).getOffset() + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
                Line line = (Line) listM122636j.get((cell.getColumnIndex() + cell.getColumnSpan()) - 1);
                int offset3 = ((line.getOffset() + line.getSize()) - offset) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin;
                Line line2 = (Line) listM122640o.get((cell.getRowIndex() + cell.getRowSpan()) - 1);
                int offset4 = ((line2.getOffset() + line2.getSize()) - offset2) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin;
                int iM122596k = m122596k(offset, offset3, child.getMeasuredWidth(), divLayoutParams.getGravity()) + iM122598m;
                int iM122597l = m122597l(offset2, offset4, child.getMeasuredHeight(), divLayoutParams.getGravity()) + iM122599n;
                child.layout(iM122596k, iM122597l, child.getMeasuredWidth() + iM122596k, child.getMeasuredHeight() + iM122597l);
                i4++;
            }
            i3++;
            listM122634h = listM122634h;
            listM122636j = listM122636j;
            listM122640o = listM122640o;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        KLog kLog = KLog.f135483a;
        if (kLog.m123249a(Severity.INFO)) {
            kLog.m123250b(4, "GridContainer", "onLayout() performed in " + jElapsedRealtime2 + " ms");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m122600o();
        m122602q();
        int paddingHorizontal = getPaddingHorizontal();
        int paddingVertical = getPaddingVertical();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(widthMeasureSpec - paddingHorizontal), View.MeasureSpec.getMode(widthMeasureSpec));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(heightMeasureSpec - paddingVertical), View.MeasureSpec.getMode(heightMeasureSpec));
        m122605t(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iM122644v = this.grid.m122644v(iMakeMeasureSpec);
        m122608w(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iM122643t = this.grid.m122643t(iMakeMeasureSpec2);
        m122607v(iMakeMeasureSpec, iMakeMeasureSpec2);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iM122644v + paddingHorizontal, getSuggestedMinimumWidth()), widthMeasureSpec, 0), View.resolveSizeAndState(Math.max(iM122643t + paddingVertical, getSuggestedMinimumHeight()), heightMeasureSpec, 0));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        KLog kLog = KLog.f135483a;
        if (kLog.m123249a(Severity.INFO)) {
            kLog.m123250b(4, "GridContainer", "onMeasure() performed in " + jElapsedRealtime2 + " ms");
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        Intrinsics.m151744j(child, "child");
        super.onViewAdded(child);
        m122603r();
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        Intrinsics.m151744j(child, "child");
        super.onViewRemoved(child);
        m122603r();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.initialized) {
            m122602q();
        }
    }

    public final void setColumnCount(int i3) {
        this.grid.m122645x(i3);
        m122603r();
        requestLayout();
    }
}
