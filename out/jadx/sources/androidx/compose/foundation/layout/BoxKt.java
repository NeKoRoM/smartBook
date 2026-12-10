package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\u0018\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\"0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e\"0\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e\"\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001a\u0010'\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010&\"\u001a\u0010+\u001a\u0004\u0018\u00010(*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0018\u0010.\u001a\u00020\u0000*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"", "propagateMinConstraints", "Ljava/util/HashMap;", "Landroidx/compose/ui/Alignment;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Lkotlin/collections/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)Ljava/util/HashMap;", "alignment", "h", "(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;", "j", "(Landroidx/compose/ui/Alignment;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/Placeable;", "placeable", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "", "boxWidth", "boxHeight", "", "i", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/unit/LayoutDirection;IILandroidx/compose/ui/Alignment;)V", "Landroidx/compose/ui/Modifier;", "modifier", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Ljava/util/HashMap;", "cache1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "cache2", "c", "Landroidx/compose/ui/layout/MeasurePolicy;", "DefaultBoxMeasurePolicy", "getEmptyBoxMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "EmptyBoxMeasurePolicy", "Landroidx/compose/foundation/layout/BoxChildDataNode;", "f", "(Landroidx/compose/ui/layout/Measurable;)Landroidx/compose/foundation/layout/BoxChildDataNode;", "boxChildDataNode", "g", "(Landroidx/compose/ui/layout/Measurable;)Z", "matchesParentSize", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BoxKt {

    /* JADX INFO: renamed from: a */
    private static final HashMap f7275a = m5076d(true);

    /* JADX INFO: renamed from: b */
    private static final HashMap f7276b = m5076d(false);

    /* JADX INFO: renamed from: c */
    private static final MeasurePolicy f7277c = new BoxMeasurePolicy(Alignment.INSTANCE.m16923o(), false);

    /* JADX INFO: renamed from: d */
    private static final MeasurePolicy f7278d = new MeasurePolicy() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1
        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: a */
        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
            return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1.1
                /* JADX INFO: renamed from: b */
                public final void m5084b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5084b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: b */
        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i3);
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: c */
        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i3);
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: d */
        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i3);
        }

        @Override // androidx.compose.p005ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: g */
        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i3);
        }
    };

    /* JADX INFO: renamed from: a */
    public static final void m5073a(final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-211209833);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-211209833, i4, -1, "androidx.compose.foundation.layout.Box (Box.kt:236)");
            }
            MeasurePolicy measurePolicy = f7278d;
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$Box$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5083b(Composer composer2, int i5) {
                    BoxKt.m5073a(modifier, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5083b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    private static final HashMap m5076d(boolean z2) {
        HashMap map = new HashMap(9);
        Alignment.Companion companion = Alignment.INSTANCE;
        m5077e(map, z2, companion.m16923o());
        m5077e(map, z2, companion.m16921m());
        m5077e(map, z2, companion.m16922n());
        m5077e(map, z2, companion.m16916h());
        m5077e(map, z2, companion.m16913e());
        m5077e(map, z2, companion.m16914f());
        m5077e(map, z2, companion.m16912d());
        m5077e(map, z2, companion.m16910b());
        m5077e(map, z2, companion.m16911c());
        return map;
    }

    /* JADX INFO: renamed from: e */
    private static final void m5077e(HashMap map, boolean z2, Alignment alignment) {
        map.put(alignment, new BoxMeasurePolicy(alignment, z2));
    }

    /* JADX INFO: renamed from: f */
    private static final BoxChildDataNode m5078f(Measurable measurable) {
        Object objMo19638v = measurable.getParentData();
        if (objMo19638v instanceof BoxChildDataNode) {
            return (BoxChildDataNode) objMo19638v;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m5079g(Measurable measurable) {
        BoxChildDataNode boxChildDataNodeM5078f = m5078f(measurable);
        if (boxChildDataNodeM5078f != null) {
            return boxChildDataNodeM5078f.getMatchParentSize();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final MeasurePolicy m5080h(Alignment alignment, boolean z2) {
        MeasurePolicy measurePolicy = (MeasurePolicy) (z2 ? f7275a : f7276b).get(alignment);
        return measurePolicy == null ? new BoxMeasurePolicy(alignment, z2) : measurePolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m5081i(Placeable.PlacementScope placementScope, Placeable placeable, Measurable measurable, LayoutDirection layoutDirection, int i3, int i4, Alignment alignment) {
        Alignment alignmentM5067r2;
        BoxChildDataNode boxChildDataNodeM5078f = m5078f(measurable);
        Placeable.PlacementScope.m19799k(placementScope, placeable, ((boxChildDataNodeM5078f == null || (alignmentM5067r2 = boxChildDataNodeM5078f.getAlignment()) == null) ? alignment : alignmentM5067r2).mo16908a(IntSizeKt.m23642a(placeable.getWidth(), placeable.getHeight()), IntSizeKt.m23642a(i3, i4), layoutDirection), 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public static final MeasurePolicy m5082j(Alignment alignment, boolean z2, Composer composer, int i3) {
        MeasurePolicy measurePolicy;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(56522820, i3, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:113)");
        }
        if (!Intrinsics.m151739e(alignment, Alignment.INSTANCE.m16923o()) || z2) {
            composer.mo14936q(-1710100211);
            boolean z3 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(alignment)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14938s(z2)) || (i3 & 48) == 32);
            Object objMo14909L = composer.mo14909L();
            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new BoxMeasurePolicy(alignment, z2);
                composer.mo14902E(objMo14909L);
            }
            measurePolicy = (BoxMeasurePolicy) objMo14909L;
            composer.mo14933n();
        } else {
            composer.mo14936q(-1710139705);
            composer.mo14933n();
            measurePolicy = f7277c;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return measurePolicy;
    }
}
