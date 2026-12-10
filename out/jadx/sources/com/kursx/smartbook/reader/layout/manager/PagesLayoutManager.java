package com.kursx.smartbook.reader.layout.manager;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.reader.layout.manager.PagesLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0002tuB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ#\u0010\"\u001a\u00020\u00052\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,J'\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u0010!\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0007¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0007¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0007¢\u0006\u0004\bA\u0010=J\u000f\u0010B\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bB\u0010@J\u000f\u0010C\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bC\u0010@J\u000f\u0010D\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020'¢\u0006\u0004\bF\u0010)J\r\u0010G\u001a\u00020'¢\u0006\u0004\bG\u0010)J7\u0010N\u001a\u00020'2\u0006\u0010H\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020'2\u0006\u0010M\u001a\u00020'H\u0016¢\u0006\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\r0Sj\b\u0012\u0004\u0012\u00020\r`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010QR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010QR\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010QR0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR:\u0010m\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010r\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010G\u001a\u0004\bo\u0010)\"\u0004\bp\u0010q¨\u0006w²\u0006\u000e\u0010v\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$SmoothScroller$ScrollVectorProvider;", "<init>", "()V", "", "P", "", "startAdapterIndex", "startX", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager$Column;", "O", "(IILandroidx/recyclerview/widget/RecyclerView$Recycler;)Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager$Column;", "endX", "M", "offset", "N", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)I", "L", "S", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)V", "R", "column", "d0", "(Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager$Column;)V", "Landroid/view/View;", "b0", "()Landroid/view/View;", "V", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V", "dx", "scrollHorizontallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I", "", "canScrollHorizontally", "()Z", C14170v8.h.f104147L, "scrollToPosition", "(I)V", "recyclerView", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "(I)Landroid/graphics/PointF;", "Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onSaveInstanceState", "()Landroid/os/Parcelable;", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "generateDefaultLayoutParams", "()Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "c0", "()I", "W", "X", "()Ljava/lang/Integer;", "Y", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "Q", "()Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager$Column;", "a0", "Z", "parent", "child", "Landroid/graphics/Rect;", "rect", "immediate", "focusedChildVisible", "requestChildRectangleOnScreen", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z", "h", "I", "mMaxItemsInLine", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "currentColumns", "j", "firstItemAdapterIndex", CampaignEx.JSON_KEY_AD_K, "firstColumnXPosition", "l", "currentPosition", "Lkotlin/Function1;", "m", "Lkotlin/jvm/functions/Function1;", "getFirstItemAdapterIndexChanged", "()Lkotlin/jvm/functions/Function1;", "g0", "(Lkotlin/jvm/functions/Function1;)V", "firstItemAdapterIndexChanged", "Lkotlin/Function2;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function2;", "getParagraphMovedToTheNeighbourPage", "()Lkotlin/jvm/functions/Function2;", "h0", "(Lkotlin/jvm/functions/Function2;)V", "paragraphMovedToTheNeighbourPage", "o", "getScroll", "i0", "(Z)V", "scroll", TtmlNode.TAG_P, "Column", "Companion", "newLast", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagesLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int firstItemAdapterIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Function1 firstItemAdapterIndexChanged;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Function2 paragraphMovedToTheNeighbourPage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int mMaxItemsInLine = -1;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ArrayList currentColumns = new ArrayList();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int firstColumnXPosition = -1;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean scroll = true;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005R'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0019j\b\u0012\u0004\u0012\u00020\u0006`\u001a8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0019j\b\u0012\u0004\u0012\u00020\u0002`\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\"\u0010$\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0005R\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b%\u0010\u0005R\u0011\u0010(\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010\u0017R\u0011\u0010*\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b)\u0010\u0017¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/reader/layout/manager/PagesLayoutManager$Column;", "", "", "firstPositionIndex", "<init>", "(I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "height", "width", "", "a", "(Landroid/view/View;II)V", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;III)V", "offset", "j", "", "toString", "()Ljava/lang/String;", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "setFirstPositionIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "i", "()Ljava/util/ArrayList;", AdUnitActivity.EXTRA_VIEWS, "c", "e", "heights", "h", "l", "start", CampaignEx.JSON_KEY_AD_K, TtmlNode.END, "f", "itemsCount", "g", "lastPositionIndex", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Column {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int firstPositionIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ArrayList views = new ArrayList();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final ArrayList heights = new ArrayList();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int start;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int end;

        public Column(int i3) {
            this.firstPositionIndex = i3;
        }

        /* JADX INFO: renamed from: a */
        public final void m105618a(View view, int height, int width) {
            Intrinsics.m151744j(view, "view");
            this.views.add(view);
            this.heights.add(Integer.valueOf(height));
            this.end = this.start + width;
        }

        /* JADX INFO: renamed from: b */
        public final void m105619b(View view, int height, int width, int index) {
            Intrinsics.m151744j(view, "view");
            this.views.add(0, view);
            this.heights.add(0, Integer.valueOf(height));
            this.start = this.end - width;
            this.firstPositionIndex = index;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getFirstPositionIndex() {
            return this.firstPositionIndex;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final ArrayList getHeights() {
            return this.heights;
        }

        /* JADX INFO: renamed from: f */
        public final int m105623f() {
            return this.views.size();
        }

        /* JADX INFO: renamed from: g */
        public final int m105624g() {
            return (this.firstPositionIndex + m105623f()) - 1;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ArrayList getViews() {
            return this.views;
        }

        /* JADX INFO: renamed from: j */
        public final void m105627j(int offset) {
            this.start += offset;
            this.end += offset;
        }

        /* JADX INFO: renamed from: k */
        public final void m105628k(int i3) {
            this.end = i3;
        }

        /* JADX INFO: renamed from: l */
        public final void m105629l(int i3) {
            this.start = i3;
        }

        public String toString() {
            return this.firstPositionIndex + ": " + this.start + "-" + this.end + " (" + m105623f() + ")";
        }
    }

    /* JADX INFO: renamed from: L */
    private final int m105594L(int offset, RecyclerView.Recycler recycler) {
        Column column = (Column) CollectionsKt.m151093G0(this.currentColumns);
        int iMin = Math.min(column.getEnd() - getWidth(), offset);
        int iM105614c0 = m105614c0() + 1;
        int end = column.getEnd();
        while (iM105614c0 < getItemCount() && iMin < offset) {
            Column columnM105597O = m105597O(iM105614c0, end, recycler);
            this.currentColumns.add(columnM105597O);
            int end2 = columnM105597O.getEnd();
            int end3 = columnM105597O.getEnd() - getWidth();
            iM105614c0 += columnM105597O.m105623f();
            end = end2;
            iMin = end3;
        }
        while (this.currentColumns.size() > 3) {
            m105600S(offset, recycler);
        }
        return Math.min(iMin, offset);
    }

    /* JADX INFO: renamed from: M */
    private final Column m105595M(int startAdapterIndex, int endX, RecyclerView.Recycler recycler) {
        int i3;
        Column column = new Column(startAdapterIndex);
        column.m105628k(endX);
        int i4 = 0;
        while (startAdapterIndex >= 0) {
            View viewM40092o = recycler.m40092o(startAdapterIndex);
            Intrinsics.m151743i(viewM40092o, "getViewForPosition(...)");
            addView(viewM40092o, 0);
            measureChildWithMargins(viewM40092o, 0, 0);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewM40092o);
            if (column.m105623f() == this.mMaxItemsInLine || (i3 = i4 + decoratedMeasuredHeight) >= getHeight() - getPaddingBottom()) {
                if (i4 != 0) {
                    detachAndScrapView(viewM40092o, recycler);
                    break;
                }
                column.m105619b(viewM40092o, decoratedMeasuredHeight, getWidth(), startAdapterIndex);
                break;
            }
            column.m105619b(viewM40092o, decoratedMeasuredHeight, getWidth(), startAdapterIndex);
            startAdapterIndex--;
            i4 = i3;
        }
        m105603d0(column);
        return column;
    }

    /* JADX INFO: renamed from: N */
    private final int m105596N(int offset, RecyclerView.Recycler recycler) {
        Object obj = this.currentColumns.get(0);
        Intrinsics.m151743i(obj, "get(...)");
        Column column = (Column) obj;
        int start = column.getStart();
        if (start < offset) {
            start = offset;
        }
        int iM105609W = m105609W() - 1;
        int start2 = column.getStart();
        while (iM105609W >= 0 && start > offset) {
            Column columnM105595M = m105595M(iM105609W, start2, recycler);
            this.currentColumns.add(0, columnM105595M);
            int start3 = columnM105595M.getStart();
            int start4 = columnM105595M.getStart();
            iM105609W -= columnM105595M.m105623f();
            start2 = start3;
            start = start4;
        }
        if (this.currentColumns.size() > 3) {
            m105599R(offset, recycler);
        }
        return start < offset ? offset : start;
    }

    /* JADX INFO: renamed from: O */
    private final Column m105597O(int startAdapterIndex, int startX, RecyclerView.Recycler recycler) {
        int i3;
        Column column = new Column(startAdapterIndex);
        column.m105629l(startX);
        column.m105628k(startX);
        int i4 = 0;
        while (startAdapterIndex < getItemCount()) {
            View viewM40092o = recycler.m40092o(startAdapterIndex);
            Intrinsics.m151743i(viewM40092o, "getViewForPosition(...)");
            addView(viewM40092o);
            measureChildWithMargins(viewM40092o, 0, 0);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewM40092o);
            if (column.m105623f() == this.mMaxItemsInLine || (i3 = i4 + decoratedMeasuredHeight) >= getHeight() - getPaddingBottom()) {
                if (i4 != 0) {
                    detachAndScrapView(viewM40092o, recycler);
                    break;
                }
                column.m105618a(viewM40092o, decoratedMeasuredHeight, getWidth());
                break;
            }
            column.m105618a(viewM40092o, decoratedMeasuredHeight, getWidth());
            startAdapterIndex++;
            i4 = i3;
        }
        m105603d0(column);
        return column;
    }

    /* JADX INFO: renamed from: P */
    private final void m105598P() {
        Integer numM105607T = m105607T();
        if (numM105607T == null || this.currentPosition == numM105607T.intValue()) {
            return;
        }
        int iIntValue = numM105607T.intValue();
        this.currentPosition = iIntValue;
        Function1 function1 = this.firstItemAdapterIndexChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iIntValue));
        }
    }

    /* JADX INFO: renamed from: R */
    private final void m105599R(int offset, RecyclerView.Recycler recycler) {
        Column column = (Column) CollectionsKt.m151093G0(this.currentColumns);
        while (column != null) {
            if (column.getStart() - offset > getWidth()) {
                int iM105623f = column.m105623f();
                for (int i3 = 0; i3 < iM105623f; i3++) {
                    View childAt = getChildAt(getChildCount() - 1);
                    Intrinsics.m151741g(childAt);
                    removeAndRecycleView(childAt, recycler);
                }
                this.currentColumns.remove(column);
                column = (Column) CollectionsKt.m151095I0(this.currentColumns);
            } else {
                column = null;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private final void m105600S(int offset, RecyclerView.Recycler recycler) {
        Column column = (Column) this.currentColumns.get(0);
        while (column != null) {
            if (column.getEnd() - offset < 0) {
                int iM105623f = column.m105623f();
                for (int i3 = 0; i3 < iM105623f; i3++) {
                    removeAndRecycleView(m105601V(), recycler);
                }
                this.currentColumns.remove(column);
                column = (Column) CollectionsKt.m151152w0(this.currentColumns);
            } else {
                column = null;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    private final View m105601V() {
        View childAt = getChildAt(0);
        Intrinsics.m151741g(childAt);
        return childAt;
    }

    /* JADX INFO: renamed from: b0 */
    private final View m105602b0() {
        View childAt = getChildAt(getChildCount() - 1);
        Intrinsics.m151741g(childAt);
        return childAt;
    }

    /* JADX INFO: renamed from: d0 */
    private final void m105603d0(Column column) {
        int iM105623f = column.m105623f();
        int i3 = 0;
        int i4 = 0;
        while (i3 < iM105623f) {
            Object obj = column.getViews().get(i3);
            Intrinsics.m151743i(obj, "get(...)");
            View view = (View) obj;
            Object obj2 = column.getHeights().get(i3);
            Intrinsics.m151743i(obj2, "get(...)");
            int iIntValue = i4 + ((Number) obj2).intValue();
            layoutDecoratedWithMargins(view, column.getStart(), i4, column.getEnd(), iIntValue);
            i3++;
            i4 = iIntValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Integer m105604e0(PagesLayoutManager pagesLayoutManager) {
        return pagesLayoutManager.m105608U();
    }

    /* JADX INFO: renamed from: f0 */
    private static final Integer m105605f0(Lazy lazy) {
        return (Integer) lazy.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final Column m105606Q() {
        Object next;
        Iterator it = this.currentColumns.iterator();
        while (it.hasNext()) {
            next = it.next();
            int i3 = (-getWidth()) / 2;
            int width = getWidth() / 2;
            int start = ((Column) next).getStart();
            if (i3 <= start && start <= width) {
                return (Column) next;
            }
        }
        next = null;
        return (Column) next;
    }

    /* JADX INFO: renamed from: T */
    public final Integer m105607T() {
        Column columnM105606Q = m105606Q();
        if (columnM105606Q != null) {
            return Integer.valueOf(columnM105606Q.getFirstPositionIndex());
        }
        return null;
    }

    /* JADX INFO: renamed from: U */
    public final Integer m105608U() {
        Column columnM105606Q = m105606Q();
        if (columnM105606Q != null) {
            return Integer.valueOf(columnM105606Q.m105624g());
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final int m105609W() {
        return getPosition(m105601V());
    }

    /* JADX INFO: renamed from: X */
    public final Integer m105610X() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return Integer.valueOf(getPosition(childAt));
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final int m105611Y() {
        for (Column column : this.currentColumns) {
            int i3 = (-getWidth()) / 2;
            int width = getWidth() / 2;
            int start = column.getStart();
            if (i3 <= start && start <= width) {
                return column.getFirstPositionIndex();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m105612Z() {
        Integer numM105607T = m105607T();
        return numM105607T != null && numM105607T.intValue() == 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m105613a0() {
        Integer numM105608U = m105608U();
        return numM105608U != null && numM105608U.intValue() == getItemCount() - 1;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m105614c0() {
        return getPosition(m105602b0());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int targetPosition) {
        if (getChildCount() == 0) {
            return null;
        }
        return new PointF(targetPosition < m105609W() ? -1 : 1, 0.0f);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m105615g0(Function1 function1) {
        this.firstItemAdapterIndexChanged = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m105616h0(Function2 function2) {
        this.paragraphMovedToTheNeighbourPage = function2;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m105617i0(boolean z2) {
        this.scroll = z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int end;
        Intrinsics.m151744j(recycler, "recycler");
        Intrinsics.m151744j(state, "state");
        String strE0 = CollectionsKt.m151091E0(this.currentColumns, null, null, null, 0, null, null, 63, null);
        Column columnM105606Q = m105606Q();
        int i3 = -1;
        Integer num = (Integer) ((columnM105606Q == null || columnM105606Q.m105623f() <= 1) ? TuplesKt.m150704a(-1, -1) : TuplesKt.m150704a(Integer.valueOf(m105611Y()), m105608U())).getSecond();
        if (this.firstColumnXPosition == -1) {
            this.firstColumnXPosition = 0;
        }
        int end2 = this.firstColumnXPosition;
        detachAndScrapAttachedViews(recycler);
        this.currentColumns.clear();
        int iM105623f = this.firstItemAdapterIndex;
        while (iM105623f < getItemCount()) {
            columnM105606Q = m105597O(iM105623f, end2, recycler);
            this.currentColumns.add(columnM105606Q);
            end2 = columnM105606Q.getEnd();
            if (columnM105606Q.getEnd() > getWidth()) {
                break;
            } else {
                iM105623f += columnM105606Q.m105623f();
            }
        }
        if (this.firstItemAdapterIndex > 0 && columnM105606Q != null && (end = columnM105606Q.getEnd() - getWidth()) < 0) {
            scrollHorizontallyBy(end, recycler, state);
        }
        m105598P();
        Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: o0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PagesLayoutManager.m105604e0(this.f184322b);
            }
        });
        int i4 = 0;
        for (Column column : this.currentColumns) {
            int i5 = (-getWidth()) / 2;
            int width = getWidth() / 2;
            int start = column.getStart();
            if (i5 <= start && start <= width) {
                i3 = i4;
                break;
            }
            i4++;
        }
        if (!Intrinsics.m151739e(strE0, "") && !Intrinsics.m151739e(strE0, CollectionsKt.m151091E0(this.currentColumns, null, null, null, 0, null, null, 63, null)) && m105605f0(lazyB) != null && !Intrinsics.m151739e(num, m105605f0(lazyB))) {
            Column column2 = (Column) CollectionsKt.m151154x0(this.currentColumns, i3 - 1);
            Column column3 = (Column) CollectionsKt.m151154x0(this.currentColumns, i3 + 1);
            Function2 function2 = this.paragraphMovedToTheNeighbourPage;
            if (function2 != null) {
                function2.invoke(column2, column3);
            }
        }
        this.scroll = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.m151744j(state, "state");
        Bundle bundle = (Bundle) state;
        this.firstItemAdapterIndex = bundle.getInt("TAG_FIRST_ITEM_ADAPTER_INDEX");
        this.firstColumnXPosition = bundle.getInt("TAG_FIRST_LINE_START_POSITION");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putInt("TAG_FIRST_ITEM_ADAPTER_INDEX", this.firstItemAdapterIndex);
        bundle.putInt("TAG_FIRST_LINE_START_POSITION", this.firstColumnXPosition);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView parent, View child, Rect rect, boolean immediate, boolean focusedChildVisible) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(child, "child");
        Intrinsics.m151744j(rect, "rect");
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.m151744j(recycler, "recycler");
        Intrinsics.m151744j(state, "state");
        if (getChildCount() <= 0 || dx == 0) {
            return 0;
        }
        int iM105594L = dx > 0 ? m105594L(dx, recycler) : m105596N(dx, recycler);
        if (iM105594L != 0) {
            int size = this.currentColumns.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Column) this.currentColumns.get(i3)).m105627j(-iM105594L);
            }
            offsetChildrenHorizontal(-iM105594L);
        }
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.firstColumnXPosition = getDecoratedLeft(childAt);
            this.firstItemAdapterIndex = getPosition(childAt);
        }
        m105598P();
        return iM105594L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        this.scroll = true;
        if (position < 0 || position > getItemCount() - 1) {
            return;
        }
        this.firstItemAdapterIndex = position;
        this.firstColumnXPosition = -1;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        Intrinsics.m151744j(state, "state");
        this.scroll = true;
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(position);
        startSmoothScroll(linearSmoothScroller);
    }
}
