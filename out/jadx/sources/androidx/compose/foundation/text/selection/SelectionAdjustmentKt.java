package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\t*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\"\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "info", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "previousSelectionAnchor", "l", "(Landroidx/compose/foundation/text/selection/SelectionLayout;Landroidx/compose/foundation/text/selection/SelectableInfo;Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;)Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "", "currentRawOffset", "", "isStart", "j", "(Landroidx/compose/foundation/text/selection/SelectableInfo;IZ)Z", "currentLine", "currentOffset", "otherOffset", "crossed", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/text/selection/SelectableInfo;IIIZZ)Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/text/selection/BoundaryFunction;", "boundaryFunction", "Landroidx/compose/foundation/text/selection/Selection;", "e", "(Landroidx/compose/foundation/text/selection/SelectionLayout;Landroidx/compose/foundation/text/selection/BoundaryFunction;)Landroidx/compose/foundation/text/selection/Selection;", "slot", "f", "(Landroidx/compose/foundation/text/selection/SelectableInfo;ZZILandroidx/compose/foundation/text/selection/BoundaryFunction;)Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "h", "(Landroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/SelectionLayout;)Landroidx/compose/foundation/text/selection/Selection;", "i", "newOffset", "g", "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Landroidx/compose/foundation/text/selection/SelectableInfo;I)Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "currentRawLine", "anchorSnappedToWordBoundary", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SelectionAdjustmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Selection m8683e(SelectionLayout selectionLayout, BoundaryFunction boundaryFunction) {
        boolean z2 = selectionLayout.mo8604c() == CrossStatus.CROSSED;
        return new Selection(m8684f(selectionLayout.mo8608g(), z2, true, selectionLayout.getStartSlot(), boundaryFunction), m8684f(selectionLayout.mo8607f(), z2, false, selectionLayout.getEndSlot(), boundaryFunction), z2);
    }

    /* JADX INFO: renamed from: f */
    private static final Selection.AnchorInfo m8684f(SelectableInfo selectableInfo, boolean z2, boolean z3, int i3, BoundaryFunction boundaryFunction) {
        int rawStartHandleOffset = z3 ? selectableInfo.getRawStartHandleOffset() : selectableInfo.getRawEndHandleOffset();
        if (i3 != selectableInfo.getSlot()) {
            return selectableInfo.m8639a(rawStartHandleOffset);
        }
        long jMo8582a = boundaryFunction.mo8582a(selectableInfo, rawStartHandleOffset);
        return selectableInfo.m8639a(z2 ^ z3 ? TextRange.m22395n(jMo8582a) : TextRange.m22390i(jMo8582a));
    }

    /* JADX INFO: renamed from: g */
    private static final Selection.AnchorInfo m8685g(Selection.AnchorInfo anchorInfo, SelectableInfo selectableInfo, int i3) {
        return Selection.AnchorInfo.m8658b(anchorInfo, selectableInfo.getTextLayoutResult().m22350c(i3), i3, 0L, 4, null);
    }

    /* JADX INFO: renamed from: h */
    public static final Selection m8686h(Selection selection, SelectionLayout selectionLayout) {
        if (SelectionLayoutKt.m8764d(selection, selectionLayout)) {
            return (selectionLayout.getSize() > 1 || selectionLayout.getPreviousSelection() == null || selectionLayout.getInfo().m8640c().length() == 0) ? selection : m8687i(selection, selectionLayout);
        }
        return selection;
    }

    /* JADX INFO: renamed from: i */
    private static final Selection m8687i(Selection selection, SelectionLayout selectionLayout) {
        SelectableInfo selectableInfoMo8603b = selectionLayout.getInfo();
        String strM8640c = selectableInfoMo8603b.m8640c();
        int rawStartHandleOffset = selectableInfoMo8603b.getRawStartHandleOffset();
        int length = strM8640c.length();
        if (rawStartHandleOffset == 0) {
            int iM7224a = StringHelpers_androidKt.m7224a(strM8640c, 0);
            return selectionLayout.getIsStartHandle() ? Selection.m8651b(selection, m8685g(selection.getStart(), selectableInfoMo8603b, iM7224a), null, true, 2, null) : Selection.m8651b(selection, null, m8685g(selection.getEnd(), selectableInfoMo8603b, iM7224a), false, 1, null);
        }
        if (rawStartHandleOffset == length) {
            int iM7225b = StringHelpers_androidKt.m7225b(strM8640c, length);
            return selectionLayout.getIsStartHandle() ? Selection.m8651b(selection, m8685g(selection.getStart(), selectableInfoMo8603b, iM7225b), null, false, 2, null) : Selection.m8651b(selection, null, m8685g(selection.getEnd(), selectableInfoMo8603b, iM7225b), true, 1, null);
        }
        Selection selectionMo8605d = selectionLayout.getPreviousSelection();
        boolean z2 = selectionMo8605d != null && selectionMo8605d.getHandlesCrossed();
        int iM7225b2 = selectionLayout.getIsStartHandle() ^ z2 ? StringHelpers_androidKt.m7225b(strM8640c, rawStartHandleOffset) : StringHelpers_androidKt.m7224a(strM8640c, rawStartHandleOffset);
        return selectionLayout.getIsStartHandle() ? Selection.m8651b(selection, m8685g(selection.getStart(), selectableInfoMo8603b, iM7225b2), null, z2, 2, null) : Selection.m8651b(selection, null, m8685g(selection.getEnd(), selectableInfoMo8603b, iM7225b2), z2, 1, null);
    }

    /* JADX INFO: renamed from: j */
    private static final boolean m8688j(SelectableInfo selectableInfo, int i3, boolean z2) {
        if (selectableInfo.getRawPreviousHandleOffset() == -1) {
            return true;
        }
        if (i3 == selectableInfo.getRawPreviousHandleOffset()) {
            return false;
        }
        if (z2 ^ (selectableInfo.m8641d() == CrossStatus.CROSSED)) {
            if (i3 < selectableInfo.getRawPreviousHandleOffset()) {
                return true;
            }
        } else if (i3 > selectableInfo.getRawPreviousHandleOffset()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Selection.AnchorInfo m8689k(SelectableInfo selectableInfo, int i3, int i4, int i5, boolean z2, boolean z3) {
        int iM22367u;
        int iM22345p;
        long jM22348C = selectableInfo.getTextLayoutResult().m22348C(i4);
        if (selectableInfo.getTextLayoutResult().m22363q(TextRange.m22395n(jM22348C)) == i3) {
            iM22367u = TextRange.m22395n(jM22348C);
        } else {
            iM22367u = i3 >= selectableInfo.getTextLayoutResult().m22361n() ? selectableInfo.getTextLayoutResult().m22367u(selectableInfo.getTextLayoutResult().m22361n() - 1) : selectableInfo.getTextLayoutResult().m22367u(i3);
        }
        if (selectableInfo.getTextLayoutResult().m22363q(TextRange.m22390i(jM22348C)) == i3) {
            iM22345p = TextRange.m22390i(jM22348C);
        } else {
            iM22345p = i3 >= selectableInfo.getTextLayoutResult().m22361n() ? TextLayoutResult.m22345p(selectableInfo.getTextLayoutResult(), selectableInfo.getTextLayoutResult().m22361n() - 1, false, 2, null) : TextLayoutResult.m22345p(selectableInfo.getTextLayoutResult(), i3, false, 2, null);
        }
        if (iM22367u == i5) {
            return selectableInfo.m8639a(iM22345p);
        }
        if (iM22345p == i5) {
            return selectableInfo.m8639a(iM22367u);
        }
        if (!(z2 ^ z3) ? i4 >= iM22367u : i4 > iM22345p) {
            iM22367u = iM22345p;
        }
        return selectableInfo.m8639a(iM22367u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Selection.AnchorInfo m8690l(final SelectionLayout selectionLayout, final SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        final int rawStartHandleOffset = selectionLayout.getIsStartHandle() ? selectableInfo.getRawStartHandleOffset() : selectableInfo.getRawEndHandleOffset();
        if ((selectionLayout.getIsStartHandle() ? selectionLayout.getStartSlot() : selectionLayout.getEndSlot()) != selectableInfo.getSlot()) {
            return selectableInfo.m8639a(rawStartHandleOffset);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazyA = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Integer>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(selectableInfo.getTextLayoutResult().m22363q(rawStartHandleOffset));
            }
        });
        final int rawEndHandleOffset = selectionLayout.getIsStartHandle() ? selectableInfo.getRawEndHandleOffset() : selectableInfo.getRawStartHandleOffset();
        final int i3 = rawStartHandleOffset;
        Lazy lazyA2 = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Selection.AnchorInfo>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Selection.AnchorInfo invoke() {
                return SelectionAdjustmentKt.m8689k(selectableInfo, SelectionAdjustmentKt.m8691m(lazyA), i3, rawEndHandleOffset, selectionLayout.getIsStartHandle(), selectionLayout.mo8604c() == CrossStatus.CROSSED);
            }
        });
        if (selectableInfo.getSelectableId() != anchorInfo.getSelectableId()) {
            return m8692n(lazyA2);
        }
        int rawPreviousHandleOffset = selectableInfo.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return anchorInfo;
        }
        if (m8691m(lazyA) != selectableInfo.getTextLayoutResult().m22363q(rawPreviousHandleOffset)) {
            return m8692n(lazyA2);
        }
        int offset = anchorInfo.getOffset();
        long jM22348C = selectableInfo.getTextLayoutResult().m22348C(offset);
        if (m8688j(selectableInfo, rawStartHandleOffset, selectionLayout.getIsStartHandle())) {
            return (offset == TextRange.m22395n(jM22348C) || offset == TextRange.m22390i(jM22348C)) ? m8692n(lazyA2) : selectableInfo.m8639a(rawStartHandleOffset);
        }
        return selectableInfo.m8639a(rawStartHandleOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final int m8691m(Lazy lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: renamed from: n */
    private static final Selection.AnchorInfo m8692n(Lazy lazy) {
        return (Selection.AnchorInfo) lazy.getValue();
    }
}
