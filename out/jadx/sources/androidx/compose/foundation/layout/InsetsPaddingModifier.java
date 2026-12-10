package androidx.compose.foundation.layout;

import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1624b;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutModifier;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.modifier.ModifierLocalConsumer;
import androidx.compose.p005ui.modifier.ModifierLocalProvider;
import androidx.compose.p005ui.modifier.ModifierLocalReadScope;
import androidx.compose.p005ui.modifier.ProvidableModifierLocal;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR+\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"\"\u0004\b#\u0010\u0007R+\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\"\"\u0004\b%\u0010\u0007R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/foundation/layout/WindowInsets;", "insets", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "scope", "", "s1", "(Landroidx/compose/ui/modifier/ModifierLocalReadScope;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/WindowInsets;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/layout/WindowInsets;", "e", "unconsumedInsets", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "consumedInsets", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", C14170v8.h.f104159W, "value", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InsetsPaddingModifier implements LayoutModifier, ModifierLocalConsumer, ModifierLocalProvider<WindowInsets> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WindowInsets insets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState unconsumedInsets;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState consumedInsets;

    public InsetsPaddingModifier(WindowInsets windowInsets) {
        this.insets = windowInsets;
        this.unconsumedInsets = SnapshotStateKt__SnapshotStateKt.m15856e(windowInsets, null, 2, null);
        this.consumedInsets = SnapshotStateKt__SnapshotStateKt.m15856e(windowInsets, null, 2, null);
    }

    /* JADX INFO: renamed from: a */
    private final WindowInsets m5301a() {
        return (WindowInsets) this.consumedInsets.getValue();
    }

    /* JADX INFO: renamed from: b */
    private final WindowInsets m5302b() {
        return (WindowInsets) this.unconsumedInsets.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final void m5303d(WindowInsets windowInsets) {
        this.consumedInsets.setValue(windowInsets);
    }

    /* JADX INFO: renamed from: e */
    private final void m5304e(WindowInsets windowInsets) {
        this.unconsumedInsets.setValue(windowInsets);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2959D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19862a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2960I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19864c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
        return AbstractC1436b.m17024b(this, obj, function2);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalProvider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public WindowInsets getValue() {
        return m5301a();
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ boolean mo2731c0(Function1 function1) {
        return AbstractC1436b.m17023a(this, function1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof InsetsPaddingModifier) {
            return Intrinsics.m151739e(((InsetsPaddingModifier) other).insets, this.insets);
        }
        return false;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalProvider
    public ProvidableModifierLocal getKey() {
        return WindowInsetsPaddingKt.m5577b();
    }

    public int hashCode() {
        return this.insets.hashCode();
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2735m(MeasureScope measureScope, Measurable measurable, long j3) {
        final int iMo4982d = m5302b().mo4982d(measureScope, measureScope.getLayoutDirection());
        final int iMo4979a = m5302b().mo4979a(measureScope);
        int iMo4980b = m5302b().mo4980b(measureScope, measureScope.getLayoutDirection()) + iMo4982d;
        int iMo4981c = m5302b().mo4981c(measureScope) + iMo4979a;
        final Placeable placeableMo19637f0 = measurable.mo19637f0(ConstraintsKt.m23544o(j3, -iMo4980b, -iMo4981c));
        return AbstractC1627e.m19872b(measureScope, ConstraintsKt.m23538i(j3, placeableMo19637f0.getWidth() + iMo4980b), ConstraintsKt.m23537h(j3, placeableMo19637f0.getHeight() + iMo4981c), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5306b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, iMo4982d, iMo4979a, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5306b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalConsumer
    /* JADX INFO: renamed from: s1 */
    public void mo5110s1(ModifierLocalReadScope scope) {
        WindowInsets windowInsets = (WindowInsets) scope.mo2966p(WindowInsetsPaddingKt.m5577b());
        m5304e(WindowInsetsKt.m5557g(this.insets, windowInsets));
        m5303d(WindowInsetsKt.m5559i(windowInsets, this.insets));
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2961v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19865d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2962y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19863b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
