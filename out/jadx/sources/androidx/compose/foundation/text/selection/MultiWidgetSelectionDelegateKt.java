package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.unit.IntSize;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a6\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u0010*\u00020\u000b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\fj\b\u0012\u0004\u0012\u00020\u0006`\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u001a#\u0010\u001c\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"\u001a\"\u0010#\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "Landroidx/compose/ui/geometry/Offset;", "localPosition", "previousHandlePosition", "", "selectableId", "", "a", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;Landroidx/compose/ui/text/TextLayoutResult;JJJ)V", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "selectableIdOrderingComparator", "currentSelectableId", "", "currentTextLength", "e", "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Ljava/util/Comparator;JI)I", C14170v8.h.f104147L, "Landroidx/compose/ui/geometry/Rect;", "bounds", "Landroidx/compose/foundation/text/selection/Direction;", "f", "(JLandroidx/compose/ui/geometry/Rect;)Landroidx/compose/foundation/text/selection/Direction;", "g", "anchorSelectableId", "c", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;JJ)Landroidx/compose/foundation/text/selection/Direction;", "currentDirection", "otherDirection", "", "h", "(Landroidx/compose/foundation/text/selection/Direction;Landroidx/compose/foundation/text/selection/Direction;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLandroidx/compose/ui/text/TextLayoutResult;)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MultiWidgetSelectionDelegateKt {
    /* JADX INFO: renamed from: a */
    public static final void m8629a(SelectionLayoutBuilder selectionLayoutBuilder, TextLayoutResult textLayoutResult, long j3, long j4, long j5) {
        Direction directionM8630b;
        Direction direction;
        Direction direction2;
        Direction direction3;
        Direction direction4;
        int iM8633e;
        int iM8633e2;
        Selection.AnchorInfo start;
        Selection.AnchorInfo end;
        Rect rect = new Rect(0.0f, 0.0f, IntSize.m23637g(textLayoutResult.getSize()), IntSize.m23636f(textLayoutResult.getSize()));
        Direction directionM8634f = m8634f(j3, rect);
        Direction directionM8635g = m8635g(j3, rect);
        if (selectionLayoutBuilder.getIsStartHandle()) {
            Selection previousSelection = selectionLayoutBuilder.getPreviousSelection();
            directionM8630b = m8630b(directionM8634f, directionM8635g, selectionLayoutBuilder, j5, previousSelection != null ? previousSelection.getEnd() : null);
            direction3 = directionM8630b;
            direction4 = direction3;
            direction = directionM8634f;
            direction2 = directionM8635g;
        } else {
            Selection previousSelection2 = selectionLayoutBuilder.getPreviousSelection();
            directionM8630b = m8630b(directionM8634f, directionM8635g, selectionLayoutBuilder, j5, previousSelection2 != null ? previousSelection2.getStart() : null);
            direction = directionM8630b;
            direction2 = direction;
            direction3 = directionM8634f;
            direction4 = directionM8635g;
        }
        if (m8636h(SelectionLayoutKt.m8766f(directionM8634f, directionM8635g), directionM8630b)) {
            int length = textLayoutResult.getLayoutInput().getText().length();
            if (selectionLayoutBuilder.getIsStartHandle()) {
                int iM8632d = m8632d(j3, textLayoutResult);
                Selection previousSelection3 = selectionLayoutBuilder.getPreviousSelection();
                iM8633e2 = iM8632d;
                iM8633e = (previousSelection3 == null || (end = previousSelection3.getEnd()) == null) ? iM8632d : m8633e(end, selectionLayoutBuilder.getSelectableIdOrderingComparator(), j5, length);
            } else {
                int iM8632d2 = m8632d(j3, textLayoutResult);
                Selection previousSelection4 = selectionLayoutBuilder.getPreviousSelection();
                iM8633e = iM8632d2;
                iM8633e2 = (previousSelection4 == null || (start = previousSelection4.getStart()) == null) ? iM8632d2 : m8633e(start, selectionLayoutBuilder.getSelectableIdOrderingComparator(), j5, length);
            }
            selectionLayoutBuilder.m8753a(j5, iM8633e2, direction, direction2, iM8633e, direction3, direction4, OffsetKt.m17478d(j4) ? -1 : m8632d(j4, textLayoutResult), textLayoutResult);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final Direction m8630b(Direction direction, Direction direction2, SelectionLayoutBuilder selectionLayoutBuilder, long j3, Selection.AnchorInfo anchorInfo) {
        Direction directionM8631c;
        return (anchorInfo == null || (directionM8631c = m8631c(selectionLayoutBuilder, anchorInfo.getSelectableId(), j3)) == null) ? SelectionLayoutKt.m8766f(direction, direction2) : directionM8631c;
    }

    /* JADX INFO: renamed from: c */
    private static final Direction m8631c(SelectionLayoutBuilder selectionLayoutBuilder, long j3, long j4) {
        int iCompare = selectionLayoutBuilder.getSelectableIdOrderingComparator().compare(Long.valueOf(j3), Long.valueOf(j4));
        if (iCompare < 0) {
            return Direction.BEFORE;
        }
        return iCompare > 0 ? Direction.AFTER : Direction.ON;
    }

    /* JADX INFO: renamed from: d */
    private static final int m8632d(long j3, TextLayoutResult textLayoutResult) {
        if (Offset.m17463n(j3) <= 0.0f) {
            return 0;
        }
        return Offset.m17463n(j3) >= textLayoutResult.getMultiParagraph().getHeight() ? textLayoutResult.getLayoutInput().getText().length() : textLayoutResult.m22370x(j3);
    }

    /* JADX INFO: renamed from: e */
    private static final int m8633e(Selection.AnchorInfo anchorInfo, Comparator comparator, long j3, int i3) {
        int iCompare = comparator.compare(Long.valueOf(anchorInfo.getSelectableId()), Long.valueOf(j3));
        if (iCompare < 0) {
            return 0;
        }
        return iCompare > 0 ? i3 : anchorInfo.getOffset();
    }

    /* JADX INFO: renamed from: f */
    private static final Direction m8634f(long j3, Rect rect) {
        if (Offset.m17462m(j3) < rect.m17496o()) {
            return Direction.BEFORE;
        }
        return Offset.m17462m(j3) > rect.m17497p() ? Direction.AFTER : Direction.ON;
    }

    /* JADX INFO: renamed from: g */
    private static final Direction m8635g(long j3, Rect rect) {
        if (Offset.m17463n(j3) < rect.m17499r()) {
            return Direction.BEFORE;
        }
        return Offset.m17463n(j3) > rect.m17490i() ? Direction.AFTER : Direction.ON;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m8636h(Direction direction, Direction direction2) {
        return direction == Direction.ON || direction != direction2;
    }
}
