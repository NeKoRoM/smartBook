package androidx.compose.foundation.text.selection;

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
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SimpleLayoutKt {
    /* JADX INFO: renamed from: a */
    public static final void m8923a(final Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-2105228848);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2105228848, i5, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:31)");
            }
            SimpleLayoutKt$SimpleLayout$1 simpleLayoutKt$SimpleLayout$1 = new MeasurePolicy() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$1
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    final ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    Integer numValueOf = 0;
                    for (int i7 = 0; i7 < size; i7++) {
                        arrayList.add(((Measurable) list.get(i7)).mo19637f0(j3));
                    }
                    int size2 = arrayList.size();
                    Integer numValueOf2 = numValueOf;
                    for (int i8 = 0; i8 < size2; i8++) {
                        numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((Placeable) arrayList.get(i8)).getWidth()));
                    }
                    int iIntValue = numValueOf2.intValue();
                    int size3 = arrayList.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((Placeable) arrayList.get(i9)).getHeight()));
                    }
                    return AbstractC1627e.m19872b(measureScope, iIntValue, numValueOf.intValue(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m8924b(Placeable.PlacementScope placementScope) {
                            List list2 = arrayList;
                            int size4 = list2.size();
                            for (int i10 = 0; i10 < size4; i10++) {
                                Placeable.PlacementScope.m19798i(placementScope, (Placeable) list2.get(i10), 0, 0, 0.0f, 4, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m8924b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: c */
                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: d */
                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: g */
                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i7);
                }
            };
            int i7 = ((i5 >> 3) & 14) | 384 | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i8 = ((i7 << 6) & 896) | 6;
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
            Updater.m15877e(composerM15873a, simpleLayoutKt$SimpleLayout$1, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i8 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8925b(Composer composer2, int i9) {
                    SimpleLayoutKt.m8923a(modifier, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m8925b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
