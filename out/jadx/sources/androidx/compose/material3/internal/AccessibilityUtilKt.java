package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\" \u0010\u0006\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0001\u0010\u0003\"\u001a\u0010\u000b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/unit/Dp;", "a", "F", "()F", "getHorizontalSemanticsBoundsPadding$annotations", "()V", "HorizontalSemanticsBoundsPadding", "Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "IncreaseHorizontalSemanticsBounds", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AccessibilityUtilKt {

    /* JADX INFO: renamed from: a */
    private static final float f22146a;

    /* JADX INFO: renamed from: b */
    private static final Modifier f22147b;

    static {
        float fM23553h = C1840Dp.m23553h(10);
        f22146a = fM23553h;
        f22147b = PaddingKt.m5393k(SemanticsModifierKt.m21747c(LayoutModifierKt.m19681a(Modifier.INSTANCE, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1
            /* JADX INFO: renamed from: b */
            public final MeasureResult m13639b(MeasureScope measureScope, Measurable measurable, long j3) {
                final int iMo4391b1 = measureScope.mo4391b1(AccessibilityUtilKt.m13637a());
                int i3 = iMo4391b1 * 2;
                final Placeable placeableMo19637f0 = measurable.mo19637f0(ConstraintsKt.m23544o(j3, i3, 0));
                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth() - i3, placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13640b(Placeable.PlacementScope placementScope) {
                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, -iMo4391b1, 0, 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13640b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m13639b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        }), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$2
            /* JADX INFO: renamed from: b */
            public final void m13641b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13641b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }), fM23553h, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public static final float m13637a() {
        return f22146a;
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m13638b() {
        return f22147b;
    }
}
