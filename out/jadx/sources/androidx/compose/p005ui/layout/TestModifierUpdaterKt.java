package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/layout/TestModifierUpdater;", "", "onAttached", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TestModifierUpdaterKt {
    /* JADX INFO: renamed from: a */
    public static final void m19857a(final Function1 function1, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1673066036);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function1) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1673066036, i4, -1, "androidx.compose.ui.layout.TestModifierUpdaterLayout (TestModifierUpdater.kt:49)");
            }
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            TestModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1 testModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1 = new MeasurePolicy() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m19860b(Placeable.PlacementScope placementScope) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m19860b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i5);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: c */
                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i5);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: d */
                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i5);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: g */
                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i5);
                }
            };
            Function0 function0M20242a = LayoutNode.INSTANCE.m20242a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14899B();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M20242a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Updater.m15877e(composerM15873a, testModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1, companion.m19971c());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15876d(composerM15873a, new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m19858b(LayoutNode layoutNode) {
                    function1.invoke(new TestModifierUpdater(layoutNode));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m19858b((LayoutNode) obj);
                    return Unit.f175455a;
                }
            });
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m19859b(Composer composer2, int i5) {
                    TestModifierUpdaterKt.m19857a(function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m19859b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
