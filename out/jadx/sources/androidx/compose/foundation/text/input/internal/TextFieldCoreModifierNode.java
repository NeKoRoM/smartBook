package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt;
import androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNodeKt;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextPainter;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14207w8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BO\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001f\u001a\u00020\u001e*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J&\u0010!\u001a\u00020\u001e*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010 J\"\u0010&\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'J6\u0010.\u001a\u00020-*\u00020(2\u0006\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/J&\u00104\u001a\u00020-*\u0002002\u0006\u00101\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105J/\u00109\u001a\u00020-*\u0002002\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\"062\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u00020-*\u0002002\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\u00020-*\u000200H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020-H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bA\u0010@JU\u0010B\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bB\u0010\u0018J&\u0010C\u001a\u00020\u001e*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010 J\u0013\u0010E\u001a\u00020-*\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020-2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u00020-*\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010QR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010OR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001e\u0010g\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006v"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "", "isFocused", "isDragHovered", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/ui/graphics/Brush;", "cursorBrush", "writeable", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/Brush;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "J2", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "I2", "Landroidx/compose/ui/text/TextRange;", "currSelection", "", "currTextLayoutSize", "C2", "(JI)I", "Landroidx/compose/ui/unit/Density;", "containerSize", "textLayoutSize", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "", "M2", "(Landroidx/compose/ui/unit/Density;IIJLandroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "selection", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "F2", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/text/TextLayoutResult;)V", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/TextHighlightType;", "highlight", "E2", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lkotlin/Pair;Landroidx/compose/ui/text/TextLayoutResult;)V", "G2", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;)V", "D2", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "K2", "()V", "b2", "L2", "m", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "r", "Z", "s", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "u", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "v", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "w", "Landroidx/compose/ui/graphics/Brush;", "x", "y", "Landroidx/compose/foundation/ScrollState;", "z", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "A", "Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "cursorAnimation", "Lkotlinx/coroutines/Job;", "B", "Lkotlinx/coroutines/Job;", "changeObserverJob", "C", "Landroidx/compose/ui/text/TextRange;", "previousSelection", "Landroidx/compose/ui/geometry/Rect;", "D", "Landroidx/compose/ui/geometry/Rect;", "previousCursorRect", "E", "I", "previousTextLayoutSize", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "F", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "textFieldMagnifierNode", "H2", "()Z", "showCursor", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldCoreModifierNode extends DelegatingNode implements LayoutModifierNode, DrawModifierNode, CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Job changeObserverJob;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private TextRange previousSelection;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private int previousTextLayoutSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final TextFieldMagnifierNode textFieldMagnifierNode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isFocused;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean isDragHovered;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private TextLayoutState textLayoutState;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private TransformedTextFieldState textFieldState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private TextFieldSelectionState textFieldSelectionState;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Brush cursorBrush;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean writeable;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private ScrollState scrollState;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Orientation orientation;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final CursorAnimationState cursorAnimation = new CursorAnimationState();

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Rect previousCursorRect = new Rect(-1.0f, -1.0f, -1.0f, -1.0f);

    public TextFieldCoreModifierNode(boolean z2, boolean z3, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z4, ScrollState scrollState, Orientation orientation) {
        this.isFocused = z2;
        this.isDragHovered = z3;
        this.textLayoutState = textLayoutState;
        this.textFieldState = transformedTextFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = brush;
        this.writeable = z4;
        this.scrollState = scrollState;
        this.orientation = orientation;
        this.textFieldMagnifierNode = (TextFieldMagnifierNode) m20001r2(AndroidTextFieldMagnifier_androidKt.m8128a(this.textFieldState, this.textFieldSelectionState, this.textLayoutState, this.isFocused || this.isDragHovered));
    }

    /* JADX INFO: renamed from: C2 */
    private final int m7884C2(long currSelection, int currTextLayoutSize) {
        TextRange textRange = this.previousSelection;
        if (textRange == null || TextRange.m22390i(currSelection) != TextRange.m22390i(textRange.getPackedValue())) {
            return TextRange.m22390i(currSelection);
        }
        TextRange textRange2 = this.previousSelection;
        if (textRange2 == null || TextRange.m22395n(currSelection) != TextRange.m22395n(textRange2.getPackedValue())) {
            return TextRange.m22395n(currSelection);
        }
        if (currTextLayoutSize != this.previousTextLayoutSize) {
            return TextRange.m22395n(currSelection);
        }
        return -1;
    }

    /* JADX INFO: renamed from: D2 */
    private final void m7885D2(DrawScope drawScope) {
        float fM7641d = this.cursorAnimation.m7641d();
        if (fM7641d != 0.0f && m7889H2()) {
            Rect rectM8277T = this.textFieldSelectionState.m8277T();
            DrawScope.CC.m18467i(drawScope, this.cursorBrush, rectM8277T.m17500s(), rectM8277T.m17491j(), rectM8277T.m17503v(), 0, null, fM7641d, null, 0, 432, null);
        }
    }

    /* JADX INFO: renamed from: E2 */
    private final void m7886E2(DrawScope drawScope, Pair pair, TextLayoutResult textLayoutResult) {
        int value = ((TextHighlightType) pair.getFirst()).getValue();
        long packedValue = ((TextRange) pair.getSecond()).getPackedValue();
        if (TextRange.m22389h(packedValue)) {
            return;
        }
        Path pathM22372z = textLayoutResult.m22372z(TextRange.m22393l(packedValue), TextRange.m22392k(packedValue));
        if (!TextHighlightType.m7513f(value, TextHighlightType.INSTANCE.m7517a())) {
            DrawScope.CC.m18470l(drawScope, pathM22372z, ((SelectionColors) CompositionLocalConsumerModifierNodeKt.m19983a(this, TextSelectionColorsKt.m9024b())).getSelectionBackgroundColor(), 0.0f, null, null, 0, 60, null);
            return;
        }
        Brush brushM22426g = textLayoutResult.getLayoutInput().getStyle().m22426g();
        if (brushM22426g != null) {
            DrawScope.CC.m18469k(drawScope, pathM22372z, brushM22426g, 0.2f, null, null, 0, 56, null);
            return;
        }
        long jM22427h = textLayoutResult.getLayoutInput().getStyle().m22427h();
        if (jM22427h == 16) {
            jM22427h = Color.INSTANCE.m17837a();
        }
        long j3 = jM22427h;
        DrawScope.CC.m18470l(drawScope, pathM22372z, Color.m17826l(j3, Color.m17829o(j3) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: F2 */
    private final void m7887F2(DrawScope drawScope, long j3, TextLayoutResult textLayoutResult) {
        int iM22393l = TextRange.m22393l(j3);
        int iM22392k = TextRange.m22392k(j3);
        if (iM22393l != iM22392k) {
            DrawScope.CC.m18470l(drawScope, textLayoutResult.m22372z(iM22393l, iM22392k), ((SelectionColors) CompositionLocalConsumerModifierNodeKt.m19983a(this, TextSelectionColorsKt.m9024b())).getSelectionBackgroundColor(), 0.0f, null, null, 0, 60, null);
        }
    }

    /* JADX INFO: renamed from: G2 */
    private final void m7888G2(DrawScope drawScope, TextLayoutResult textLayoutResult) {
        TextPainter.f29895a.m22381a(drawScope.getDrawContext().mo18442e(), textLayoutResult);
    }

    /* JADX INFO: renamed from: H2 */
    private final boolean m7889H2() {
        return this.writeable && (this.isFocused || this.isDragHovered) && TextFieldCoreModifierKt.m7880e(this.cursorBrush);
    }

    /* JADX INFO: renamed from: I2 */
    private final MeasureResult m7890I2(final MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        final int iMin = Math.min(placeableMo19637f0.getWidth(), Constraints.m23518l(j3));
        return AbstractC1627e.m19872b(measureScope, iMin, placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7898b(Placeable.PlacementScope placementScope) {
                this.f10864g.m7893M2(measureScope, iMin, placeableMo19637f0.getWidth(), this.f10864g.textFieldState.m8061l().getSelection(), measureScope.getLayoutDirection());
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, -this.f10864g.scrollState.m4239m(), 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7898b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: J2 */
    private final MeasureResult m7891J2(final MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        final int iMin = Math.min(placeableMo19637f0.getHeight(), Constraints.m23517k(j3));
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), iMin, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7899b(Placeable.PlacementScope placementScope) {
                this.f10868g.m7893M2(measureScope, iMin, placeableMo19637f0.getHeight(), this.f10868g.textFieldState.m8061l().getSelection(), measureScope.getLayoutDirection());
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, -this.f10868g.scrollState.m4239m(), 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7899b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: K2 */
    private final void m7892K2() {
        this.changeObserverJob = BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new TextFieldCoreModifierNode$startCursorJob$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX INFO: renamed from: M2 */
    public final void m7893M2(Density density, int i3, int i4, long j3, LayoutDirection layoutDirection) {
        TextLayoutResult textLayoutResultM8027f;
        float f3;
        this.scrollState.m4240n(i4 - i3);
        int iM7884C2 = m7884C2(j3, i4);
        if (iM7884C2 < 0 || !m7889H2() || (textLayoutResultM8027f = this.textLayoutState.m8027f()) == null) {
            return;
        }
        Rect rectM22352e = textLayoutResultM8027f.m22352e(RangesKt.m151913n(iM7884C2, new IntRange(0, textLayoutResultM8027f.getLayoutInput().getText().length())));
        Rect rectM7879d = TextFieldCoreModifierKt.m7879d(density, rectM22352e, layoutDirection == LayoutDirection.Rtl, i4);
        if (rectM7879d.m17496o() == this.previousCursorRect.m17496o() && rectM7879d.m17499r() == this.previousCursorRect.m17499r() && i4 == this.previousTextLayoutSize) {
            return;
        }
        boolean z2 = this.orientation == Orientation.Vertical;
        float fM17499r = z2 ? rectM7879d.m17499r() : rectM7879d.m17496o();
        float fM17490i = z2 ? rectM7879d.m17490i() : rectM7879d.m17497p();
        int iM4239m = this.scrollState.m4239m();
        float f4 = iM4239m + i3;
        if (fM17490i > f4) {
            f3 = fM17490i - f4;
        } else {
            float f5 = iM4239m;
            if (fM17499r >= f5 || fM17490i - fM17499r <= i3) {
                f3 = (fM17499r >= f5 || fM17490i - fM17499r > ((float) i3)) ? 0.0f : fM17499r - f5;
            } else {
                f3 = fM17490i - f4;
            }
        }
        this.previousSelection = TextRange.m22383b(j3);
        this.previousCursorRect = rectM7879d;
        this.previousTextLayoutSize = i4;
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, CoroutineStart.UNDISPATCHED, new TextFieldCoreModifierNode$updateScrollState$1(this, f3, rectM22352e, null), 1, null);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20097a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20099c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    @Override // androidx.compose.p005ui.node.GlobalPositionAwareModifierNode
    /* JADX INFO: renamed from: K */
    public void mo4068K(LayoutCoordinates coordinates) {
        this.textLayoutState.m8033m(coordinates);
        this.textFieldMagnifierNode.mo6112K(coordinates);
    }

    /* JADX INFO: renamed from: L2 */
    public final void m7897L2(boolean isFocused, boolean isDragHovered, TextLayoutState textLayoutState, TransformedTextFieldState textFieldState, TextFieldSelectionState textFieldSelectionState, Brush cursorBrush, boolean writeable, ScrollState scrollState, Orientation orientation) {
        boolean zM7889H2 = m7889H2();
        boolean z2 = this.isFocused;
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        TextLayoutState textLayoutState2 = this.textLayoutState;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        ScrollState scrollState2 = this.scrollState;
        this.isFocused = isFocused;
        this.isDragHovered = isDragHovered;
        this.textLayoutState = textLayoutState;
        this.textFieldState = textFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = cursorBrush;
        this.writeable = writeable;
        this.scrollState = scrollState;
        this.orientation = orientation;
        this.textFieldMagnifierNode.mo8129x2(textFieldState, textFieldSelectionState, textLayoutState, isFocused || isDragHovered);
        if (!m7889H2()) {
            Job job = this.changeObserverJob;
            if (job != null) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
            this.changeObserverJob = null;
            this.cursorAnimation.m7640c();
        } else if (!z2 || !Intrinsics.m151739e(transformedTextFieldState, textFieldState) || !zM7889H2) {
            m7892K2();
        }
        if (Intrinsics.m151739e(transformedTextFieldState, textFieldState) && Intrinsics.m151739e(textLayoutState2, textLayoutState) && Intrinsics.m151739e(textFieldSelectionState2, textFieldSelectionState) && Intrinsics.m151739e(scrollState2, scrollState)) {
            return;
        }
        LayoutModifierNodeKt.m20113b(this);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.textFieldMagnifierNode.mo3785M(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        if (this.isFocused && m7889H2()) {
            m7892K2();
        }
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        return this.orientation == Orientation.Vertical ? m7891J2(measureScope, measurable, j3) : m7890I2(measureScope, measurable, j3);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        contentDrawScope.mo18457J0();
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return;
        }
        Pair highlight = textFieldCharSequenceM8061l.getHighlight();
        if (highlight != null) {
            m7886E2(contentDrawScope, highlight, textLayoutResultM8027f);
        }
        if (TextRange.m22389h(textFieldCharSequenceM8061l.getSelection())) {
            m7888G2(contentDrawScope, textLayoutResultM8027f);
            if (textFieldCharSequenceM8061l.m7477h()) {
                m7885D2(contentDrawScope);
            }
        } else {
            if (textFieldCharSequenceM8061l.m7477h()) {
                m7887F2(contentDrawScope, textFieldCharSequenceM8061l.getSelection(), textLayoutResultM8027f);
            }
            m7888G2(contentDrawScope, textLayoutResultM8027f);
        }
        this.textFieldMagnifierNode.mo2969t(contentDrawScope);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
