package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.unit.IntSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00000\t0\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a*\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u000e*\u00020\fH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001e\u0010 \u001a\u00020\u001f*\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!\"\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/Selection;", "lhs", "rhs", "h", "(Landroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/Selection;)Landroidx/compose/foundation/text/selection/Selection;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "e", "(Ljava/util/List;)Ljava/util/List;", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/Selectable;", "selectableSubSelectionPairs", "Landroidx/compose/ui/layout/LayoutCoordinates;", "containerCoordinates", "Landroidx/compose/ui/geometry/Rect;", "g", "(Ljava/util/List;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/foundation/text/selection/SelectionManager;", "manager", "Landroidx/compose/ui/unit/IntSize;", "magnifierSize", "Landroidx/compose/ui/geometry/Offset;", "c", "(Landroidx/compose/foundation/text/selection/SelectionManager;J)J", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "anchor", "f", "(Landroidx/compose/foundation/text/selection/SelectionManager;JLandroidx/compose/foundation/text/selection/Selection$AnchorInfo;)J", "i", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "offset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/geometry/Rect;J)Z", "a", "Landroidx/compose/ui/geometry/Rect;", "invertedInfiniteRect", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionManagerKt {

    /* JADX INFO: renamed from: a */
    private static final Rect f11788a = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11789a;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11789a = iArr;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final long m8871c(SelectionManager selectionManager, long j3) {
        Selection selectionM8818D = selectionManager.m8818D();
        if (selectionM8818D == null) {
            return Offset.INSTANCE.m17473b();
        }
        Handle handleM8847w = selectionManager.m8847w();
        int i3 = handleM8847w == null ? -1 : WhenMappings.f11789a[handleM8847w.ordinal()];
        if (i3 == -1) {
            return Offset.INSTANCE.m17473b();
        }
        if (i3 == 1) {
            return m8874f(selectionManager, j3, selectionM8818D.getStart());
        }
        if (i3 == 2) {
            return m8874f(selectionManager, j3, selectionM8818D.getEnd());
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8872d(Rect rect, long j3) {
        float fM17496o = rect.m17496o();
        float fM17497p = rect.m17497p();
        float fM17462m = Offset.m17462m(j3);
        if (fM17496o <= fM17462m && fM17462m <= fM17497p) {
            float fM17499r = rect.m17499r();
            float fM17490i = rect.m17490i();
            float fM17463n = Offset.m17463n(j3);
            if (fM17499r <= fM17463n && fM17463n <= fM17490i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final List m8873e(List list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : CollectionsKt.m151045q(CollectionsKt.m151148u0(list), CollectionsKt.m151093G0(list));
    }

    /* JADX INFO: renamed from: f */
    private static final long m8874f(SelectionManager selectionManager, long j3, Selection.AnchorInfo anchorInfo) {
        LayoutCoordinates layoutCoordinatesM8843r;
        LayoutCoordinates layoutCoordinatesMo8628q;
        int offset;
        float fL;
        Selectable selectableM8842q = selectionManager.m8842q(anchorInfo);
        if (selectableM8842q != null && (layoutCoordinatesM8843r = selectionManager.m8843r()) != null && (layoutCoordinatesMo8628q = selectableM8842q.mo8628q()) != null && (offset = anchorInfo.getOffset()) <= selectableM8842q.mo8622g()) {
            Offset offsetM8844t = selectionManager.m8844t();
            Intrinsics.m151741g(offsetM8844t);
            float fM17462m = Offset.m17462m(layoutCoordinatesMo8628q.mo19645K(layoutCoordinatesM8843r, offsetM8844t.getPackedValue()));
            long jMo8627l = selectableM8842q.mo8627l(offset);
            if (TextRange.m22389h(jMo8627l)) {
                fL = selectableM8842q.mo8618b(offset);
            } else {
                float fMo8618b = selectableM8842q.mo8618b(TextRange.m22395n(jMo8627l));
                float fMo8619c = selectableM8842q.mo8619c(TextRange.m22390i(jMo8627l) - 1);
                fL = RangesKt.m151911l(fM17462m, Math.min(fMo8618b, fMo8619c), Math.max(fMo8618b, fMo8619c));
            }
            if (fL == -1.0f) {
                return Offset.INSTANCE.m17473b();
            }
            if (!IntSize.m23635e(j3, IntSize.INSTANCE.m23641a()) && Math.abs(fM17462m - fL) > IntSize.m23637g(j3) / 2) {
                return Offset.INSTANCE.m17473b();
            }
            float fMo8623h = selectableM8842q.mo8623h(offset);
            return fMo8623h == -1.0f ? Offset.INSTANCE.m17473b() : layoutCoordinatesM8843r.mo19645K(layoutCoordinatesMo8628q, OffsetKt.m17475a(fL, fMo8623h));
        }
        return Offset.INSTANCE.m17473b();
    }

    /* JADX INFO: renamed from: g */
    public static final Rect m8875g(List list, LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesMo8628q;
        int[] iArr;
        if (list.isEmpty()) {
            return f11788a;
        }
        Rect rect = f11788a;
        float fMin = rect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
        float top = rect.getTop();
        float fMax = rect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
        float bottom = rect.getBottom();
        int size = list.size();
        char c3 = 0;
        int i3 = 0;
        while (i3 < size) {
            Pair pair = (Pair) list.get(i3);
            Selectable selectable = (Selectable) pair.getFirst();
            Selection selection = (Selection) pair.getSecond();
            int offset = selection.getStart().getOffset();
            int offset2 = selection.getEnd().getOffset();
            if (offset != offset2 && (layoutCoordinatesMo8628q = selectable.mo8628q()) != null) {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c3] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c3] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                Rect rect2 = f11788a;
                float fMin2 = rect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
                float top2 = rect2.getTop();
                float fMax2 = rect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
                float bottom2 = rect2.getBottom();
                int length = iArr.length;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = length;
                    Rect rectMo8620e = selectable.mo8620e(iArr[i4]);
                    fMin2 = Math.min(fMin2, rectMo8620e.m17496o());
                    top2 = Math.min(top2, rectMo8620e.m17499r());
                    fMax2 = Math.max(fMax2, rectMo8620e.m17497p());
                    bottom2 = Math.max(bottom2, rectMo8620e.m17490i());
                    i4++;
                    length = i5;
                }
                long jM17475a = OffsetKt.m17475a(fMin2, top2);
                long jM17475a2 = OffsetKt.m17475a(fMax2, bottom2);
                long jMo19645K = layoutCoordinates.mo19645K(layoutCoordinatesMo8628q, jM17475a);
                long jMo19645K2 = layoutCoordinates.mo19645K(layoutCoordinatesMo8628q, jM17475a2);
                fMin = Math.min(fMin, Offset.m17462m(jMo19645K));
                top = Math.min(top, Offset.m17463n(jMo19645K));
                fMax = Math.max(fMax, Offset.m17462m(jMo19645K2));
                bottom = Math.max(bottom, Offset.m17463n(jMo19645K2));
            }
            i3++;
            size = size;
            c3 = 0;
        }
        return new Rect(fMin, top, fMax, bottom);
    }

    /* JADX INFO: renamed from: h */
    public static final Selection m8876h(Selection selection, Selection selection2) {
        Selection selectionM8656f;
        return (selection == null || (selectionM8656f = selection.m8656f(selection2)) == null) ? selection2 : selectionM8656f;
    }

    /* JADX INFO: renamed from: i */
    public static final Rect m8877i(LayoutCoordinates layoutCoordinates) {
        Rect rectM19658c = LayoutCoordinatesKt.m19658c(layoutCoordinates);
        return RectKt.m17509a(layoutCoordinates.mo19648Q(rectM19658c.m17501t()), layoutCoordinates.mo19648Q(rectM19658c.m17493l()));
    }
}
