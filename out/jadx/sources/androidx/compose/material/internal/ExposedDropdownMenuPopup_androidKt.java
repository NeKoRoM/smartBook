package androidx.compose.material.internal;

import android.view.View;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.AlphaKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntRectKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a<\u0010\u0007\u001a\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\" \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u0017\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00058\nX\u008a\u0084\u0002"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/PopupPositionProvider;", "popupPositionProvider", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalPopupTestTag", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalPopupTestTag", "currentContent", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExposedDropdownMenuPopup_androidKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f15465a = CompositionLocalKt.m15172e(null, new Function0<String>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$LocalPopupTestTag$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final void m10513a(Function0 function0, final PopupPositionProvider popupPositionProvider, final Function2 function2, Composer composer, final int i3, final int i4) {
        Function0 function1;
        int i5;
        Composer composer2;
        Object obj;
        final Function0 function3;
        Composer composer3;
        Composer composerMo14944y = composer.mo14944y(-707851182);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            function1 = function0;
        } else if ((i3 & 6) == 0) {
            function1 = function0;
            i5 = (composerMo14944y.mo14911N(function1) ? 4 : 2) | i3;
        } else {
            function1 = function0;
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(popupPositionProvider) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        int i7 = i5;
        if ((i7 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            function3 = function1;
            composer3 = composerMo14944y;
        } else {
            final Function0 function4 = i6 != 0 ? null : function1;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-707851182, i7, -1, "androidx.compose.material.internal.ExposedDropdownMenuPopup (ExposedDropdownMenuPopup.android.kt:83)");
            }
            View view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            final String str = (String) composerMo14944y.mo14900C(f15465a);
            final LayoutDirection layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            CompositionContext compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            final State stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i7 >> 6) & 14);
            UUID uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                final PopupLayout popupLayout = new PopupLayout(function4, str, view, density, popupPositionProvider, uuid);
                popupLayout.m10537n(compositionContextM14894d, ComposableLambdaKt.m16514c(580081703, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10522b(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.mo14921b()) {
                            composer4.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(580081703, i8, -1, "androidx.compose.material.internal.ExposedDropdownMenuPopup.<anonymous>.<anonymous>.<anonymous> (ExposedDropdownMenuPopup.android.kt:101)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10523b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m10523b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        boolean zMo14911N = composer4.mo14911N(popupLayout);
                        final PopupLayout popupLayout2 = popupLayout;
                        Object objMo14909L2 = composer4.mo14909L();
                        if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10524b(long j3) {
                                    popupLayout2.m168191setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                    popupLayout2.m10541t();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m10524b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer4.mo14902E(objMo14909L2);
                        }
                        Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L2), popupLayout.getCanCalculatePosition() ? 1.0f : 0.0f);
                        final State state = stateM15832o;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1347607057, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10525b(Composer composer5, int i9) {
                                if ((i9 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1347607057, i9, -1, "androidx.compose.material.internal.ExposedDropdownMenuPopup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExposedDropdownMenuPopup.android.kt:112)");
                                }
                                ExposedDropdownMenuPopup_androidKt.m10514b(state).invoke(composer5, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m10525b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer4, 54);
                        ExposedDropdownMenuPopup_androidKt$SimpleStack$1 exposedDropdownMenuPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                int i9;
                                int i10;
                                int size = list.size();
                                if (size == 0) {
                                    return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m10527b(Placeable.PlacementScope placementScope) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m10527b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                int i11 = 0;
                                if (size == 1) {
                                    final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.2
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10528b(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m10528b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                final ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    arrayList.add(((Measurable) list.get(i12)).mo19637f0(j3));
                                }
                                int iP = CollectionsKt.m151044p(arrayList);
                                if (iP >= 0) {
                                    int iMax = 0;
                                    int iMax2 = 0;
                                    while (true) {
                                        Placeable placeable = (Placeable) arrayList.get(i11);
                                        iMax = Math.max(iMax, placeable.getWidth());
                                        iMax2 = Math.max(iMax2, placeable.getHeight());
                                        if (i11 == iP) {
                                            break;
                                        }
                                        i11++;
                                    }
                                    i9 = iMax;
                                    i10 = iMax2;
                                } else {
                                    i9 = 0;
                                    i10 = 0;
                                }
                                return AbstractC1627e.m19872b(measureScope, i9, i10, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10529b(Placeable.PlacementScope placementScope) {
                                        int iP2 = CollectionsKt.m151044p(arrayList);
                                        if (iP2 < 0) {
                                            return;
                                        }
                                        int i13 = 0;
                                        while (true) {
                                            Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i13), 0, 0, 0.0f, 4, null);
                                            if (i13 == iP2) {
                                                return;
                                            } else {
                                                i13++;
                                            }
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m10529b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i9);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i9);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i9);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i9);
                            }
                        };
                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM17106a);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer4.mo14928i();
                        if (composer4.getInserting()) {
                            composer4.mo14915R(function0M19969a);
                        } else {
                            composer4.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer4);
                        Updater.m15877e(composerM15873a, exposedDropdownMenuPopup_androidKt$SimpleStack$1, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        composableLambdaM16516e.invoke(composer4, 6);
                        composer4.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m10522b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                Composer composer4 = composerMo14944y;
                composer4.mo14902E(popupLayout);
                composer2 = composer4;
                obj = popupLayout;
            } else {
                composer2 = composerMo14944y;
                obj = objMo14909L;
            }
            final PopupLayout popupLayout2 = (PopupLayout) obj;
            int i8 = i7 & 14;
            boolean zMo14911N = composer2.mo14911N(popupLayout2) | (i8 == 4) | composer2.mo14935p(str) | composer2.mo14935p(layoutDirection);
            Object objMo14909L2 = composer2.mo14909L();
            if (zMo14911N || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout2.m10539p();
                        popupLayout2.m10540s(function4, str, layoutDirection);
                        final PopupLayout popupLayout3 = popupLayout2;
                        return new DisposableEffectResult() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                popupLayout3.m20774e();
                                popupLayout3.m10535l();
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            EffectsKt.m15217b(popupLayout2, (Function1) objMo14909L2, composer2, 0);
            boolean zMo14911N2 = composer2.mo14911N(popupLayout2) | (i8 == 4) | composer2.mo14935p(str) | composer2.mo14935p(layoutDirection);
            Object objMo14909L3 = composer2.mo14909L();
            if (zMo14911N2 || objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168189invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168189invoke() {
                        popupLayout2.m10540s(function4, str, layoutDirection);
                    }
                };
                composer2.mo14902E(objMo14909L3);
            }
            EffectsKt.m15222g((Function0) objMo14909L3, composer2, 0);
            boolean zMo14911N3 = composer2.mo14911N(popupLayout2) | ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            Object objMo14909L4 = composer2.mo14909L();
            if (zMo14911N3 || objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout2.setPositionProvider(popupPositionProvider);
                        popupLayout2.m10541t();
                        return new DisposableEffectResult() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L4);
            }
            EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composer2, (i7 >> 3) & 14);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zMo14911N4 = composer2.mo14911N(popupLayout2);
            Object objMo14909L5 = composer2.mo14909L();
            if (zMo14911N4 || objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10518b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                        Intrinsics.m151741g(layoutCoordinatesMo19643B);
                        long jMo19651a = layoutCoordinatesMo19643B.mo19651a();
                        long jM19661f = LayoutCoordinatesKt.m19661f(layoutCoordinatesMo19643B);
                        popupLayout2.m10538o(IntRectKt.m23629a(IntOffsetKt.m23610a(MathKt.m151831d(Offset.m17462m(jM19661f)), MathKt.m151831d(Offset.m17463n(jM19661f))), jMo19651a));
                        popupLayout2.m10541t();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m10518b((LayoutCoordinates) obj2);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L5);
            }
            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L5);
            boolean zMo14911N5 = composer2.mo14911N(popupLayout2) | composer2.mo14935p(layoutDirection);
            Object objMo14909L6 = composer2.mo14909L();
            if (zMo14911N5 || objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new MeasurePolicy() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        popupLayout2.setParentLayoutDirection(layoutDirection);
                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10519b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m10519b((Placeable.PlacementScope) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i9);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i9);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i9);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i9) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i9);
                    }
                };
                composer2.mo14902E(objMo14909L6);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L6;
            int iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a);
            } else {
                composer2.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a, measurePolicy, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function3 = function4;
            composer3 = composer2;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10520b(Composer composer5, int i9) {
                    ExposedDropdownMenuPopup_androidKt.m10513a(function3, popupPositionProvider, function2, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m10520b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function2 m10514b(State state) {
        return (Function2) state.getValue();
    }
}
