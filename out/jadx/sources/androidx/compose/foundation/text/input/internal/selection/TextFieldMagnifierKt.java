package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "selectionState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/ui/unit/IntSize;", "magnifierSize", "Landroidx/compose/ui/geometry/Offset;", "a", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldMagnifierKt {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11087a;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11087a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m8139a(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, long j3) {
        int iM22395n;
        long jM8280X = textFieldSelectionState.m8280X();
        if (OffsetKt.m17478d(jM8280X) || transformedTextFieldState.m8061l().length() == 0) {
            return Offset.INSTANCE.m17473b();
        }
        long selection = transformedTextFieldState.m8061l().getSelection();
        Handle handleM8279V = textFieldSelectionState.m8279V();
        int i3 = handleM8279V == null ? -1 : WhenMappings.f11087a[handleM8279V.ordinal()];
        if (i3 == -1) {
            return Offset.INSTANCE.m17473b();
        }
        if (i3 == 1 || i3 == 2) {
            iM22395n = TextRange.m22395n(selection);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iM22395n = TextRange.m22390i(selection);
        }
        TextLayoutResult textLayoutResultM8027f = textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return Offset.INSTANCE.m17473b();
        }
        float fM17462m = Offset.m17462m(jM8280X);
        int iM22363q = textLayoutResultM8027f.m22363q(iM22395n);
        float fM22365s = textLayoutResultM8027f.m22365s(iM22363q);
        float fM22366t = textLayoutResultM8027f.m22366t(iM22363q);
        float fL = RangesKt.m151911l(fM17462m, Math.min(fM22365s, fM22366t), Math.max(fM22365s, fM22366t));
        if (!IntSize.m23635e(j3, IntSize.INSTANCE.m23641a()) && Math.abs(fM17462m - fL) > IntSize.m23637g(j3) / 2) {
            return Offset.INSTANCE.m17473b();
        }
        float fM22368v = textLayoutResultM8027f.m22368v(iM22363q);
        long jM17475a = OffsetKt.m17475a(fL, ((textLayoutResultM8027f.m22360m(iM22363q) - fM22368v) / 2) + fM22368v);
        LayoutCoordinates layoutCoordinatesM8030j = textLayoutState.m8030j();
        if (layoutCoordinatesM8030j != null) {
            if (!layoutCoordinatesM8030j.mo19647P()) {
                layoutCoordinatesM8030j = null;
            }
            if (layoutCoordinatesM8030j != null) {
                jM17475a = TextLayoutStateKt.m8040a(jM17475a, SelectionManagerKt.m8877i(layoutCoordinatesM8030j));
            }
        }
        return TextLayoutStateKt.m8042c(textLayoutState, jM17475a);
    }
}
