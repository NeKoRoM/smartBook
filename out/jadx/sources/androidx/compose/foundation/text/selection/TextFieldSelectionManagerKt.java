package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"", "isStartHandle", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "direction", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "manager", "", "a", "(ZLandroidx/compose/ui/text/style/ResolvedTextDirection;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "c", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Z)Z", "Landroidx/compose/ui/unit/IntSize;", "magnifierSize", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;J)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldSelectionManagerKt {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11883a;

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
            f11883a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9000a(final boolean z2, final ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1344558920);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(resolvedTextDirection) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(textFieldSelectionManager) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1344558920, i4, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1000)");
            }
            int i5 = i4 & 14;
            boolean zMo14935p = (i5 == 4) | composerMo14944y.mo14935p(textFieldSelectionManager);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = textFieldSelectionManager.m8970Q(z2);
                composerMo14944y.mo14902E(objMo14909L);
            }
            TextDragObserver textDragObserver = (TextDragObserver) objMo14909L;
            boolean zMo14911N = composerMo14944y.mo14911N(textFieldSelectionManager) | (i5 == 4);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1
                    @Override // androidx.compose.foundation.text.selection.OffsetProvider
                    /* JADX INFO: renamed from: a */
                    public final long mo6951a() {
                        return textFieldSelectionManager.m8960G(z2);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            OffsetProvider offsetProvider = (OffsetProvider) objMo14909L2;
            boolean zM22394m = TextRange.m22394m(textFieldSelectionManager.m8968O().getSelection());
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zMo14911N2 = composerMo14944y.mo14911N(textDragObserver);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1(textDragObserver, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            AndroidSelectionHandles_androidKt.m8519b(offsetProvider, z2, resolvedTextDirection, zM22394m, 0L, SuspendingPointerInputFilterKt.m19501d(companion, textDragObserver, (Function2) objMo14909L3), composerMo14944y, (i4 << 3) & 1008, 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9004b(Composer composer2, int i6) {
                    TextFieldSelectionManagerKt.m9000a(z2, resolvedTextDirection, textFieldSelectionManager, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9004b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final long m9001b(TextFieldSelectionManager textFieldSelectionManager, long j3) {
        int iM22395n;
        TextLayoutResultProxy textLayoutResultProxyM7146j;
        TextDelegate textDelegate;
        AnnotatedString text;
        Offset offsetM8954A = textFieldSelectionManager.m8954A();
        if (offsetM8954A == null) {
            return Offset.INSTANCE.m17473b();
        }
        long packedValue = offsetM8954A.getPackedValue();
        AnnotatedString annotatedStringM8967N = textFieldSelectionManager.m8967N();
        if (annotatedStringM8967N == null || annotatedStringM8967N.length() == 0) {
            return Offset.INSTANCE.m17473b();
        }
        Handle handleM8956C = textFieldSelectionManager.m8956C();
        int i3 = handleM8956C == null ? -1 : WhenMappings.f11883a[handleM8956C.ordinal()];
        if (i3 == -1) {
            return Offset.INSTANCE.m17473b();
        }
        if (i3 == 1 || i3 == 2) {
            iM22395n = TextRange.m22395n(textFieldSelectionManager.m8968O().getSelection());
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iM22395n = TextRange.m22390i(textFieldSelectionManager.m8968O().getSelection());
        }
        LegacyTextFieldState state = textFieldSelectionManager.getState();
        if (state == null || (textLayoutResultProxyM7146j = state.m7146j()) == null) {
            return Offset.INSTANCE.m17473b();
        }
        LegacyTextFieldState state2 = textFieldSelectionManager.getState();
        if (state2 == null || (textDelegate = state2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return Offset.INSTANCE.m17473b();
        }
        int iM = RangesKt.m151912m(textFieldSelectionManager.getOffsetMapping().mo7407b(iM22395n), 0, text.length());
        float fM17462m = Offset.m17462m(textLayoutResultProxyM7146j.m7350j(packedValue));
        TextLayoutResult value = textLayoutResultProxyM7146j.getValue();
        int iM22363q = value.m22363q(iM);
        float fM22365s = value.m22365s(iM22363q);
        float fM22366t = value.m22366t(iM22363q);
        float fL = RangesKt.m151911l(fM17462m, Math.min(fM22365s, fM22366t), Math.max(fM22365s, fM22366t));
        if (!IntSize.m23635e(j3, IntSize.INSTANCE.m23641a()) && Math.abs(fM17462m - fL) > IntSize.m23637g(j3) / 2) {
            return Offset.INSTANCE.m17473b();
        }
        float fM22368v = value.m22368v(iM22363q);
        return OffsetKt.m17475a(fL, ((value.m22360m(iM22363q) - fM22368v) / 2) + fM22368v);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9002c(TextFieldSelectionManager textFieldSelectionManager, boolean z2) {
        LayoutCoordinates layoutCoordinatesM7145i;
        Rect rectM8877i;
        LegacyTextFieldState state = textFieldSelectionManager.getState();
        if (state == null || (layoutCoordinatesM7145i = state.m7145i()) == null || (rectM8877i = SelectionManagerKt.m8877i(layoutCoordinatesM7145i)) == null) {
            return false;
        }
        return SelectionManagerKt.m8872d(rectM8877i, textFieldSelectionManager.m8960G(z2));
    }
}
