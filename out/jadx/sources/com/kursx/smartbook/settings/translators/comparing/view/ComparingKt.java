package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.settings.translators.comparing.ComparingState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "state", "Lkotlin/Function0;", "", "onCheckClick", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "settings_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComparingKt {
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x0103  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:73:0x017a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01be  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m107888b(final ComparingState state, final Function0 onCheckClick, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        Density density;
        Object objMo14909L;
        Composer.Companion companion;
        final Measurer measurer;
        Object objMo14909L2;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objMo14909L3;
        final MutableState mutableState;
        Object objMo14909L4;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objMo14909L5;
        final MutableState mutableState2;
        final int i6;
        boolean zMo14911N;
        Object objMo14909L6;
        Object objMo14909L7;
        boolean zMo14911N2;
        Object objMo14909L8;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(onCheckClick, "onCheckClick");
        Composer composerMo14944y = composer.mo14944y(-950674698);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(state) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onCheckClick) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-950674698, i5, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTesting (Comparing.kt:32)");
                }
                Modifier modifierM3852b = BackgroundKt.m3852b(SizeKt.m5460f(modifier3, 0.0f, 1, null), ColorResources_androidKt.m21586a(R.color.f114190b, composerMo14944y, 0), null, 2, null);
                composerMo14944y.mo14936q(-1003410150);
                composerMo14944y.mo14936q(212064437);
                composerMo14944y.mo14933n();
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new Measurer(density);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                measurer = (Measurer) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new ConstraintLayoutScope();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableState = (MutableState) objMo14909L3;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objMo14909L4;
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableState2 = (MutableState) objMo14909L5;
                i6 = 257;
                zMo14911N = composerMo14944y.mo14911N(measurer) | composerMo14944y.mo14940u(257);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = new MeasurePolicy() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                            mutableState2.getValue();
                            long jM24131x = measurer.m24131x(j3, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, i6);
                            mutableState.getValue();
                            int iM23637g = IntSize.m23637g(jM24131x);
                            int iM23636f = IntSize.m23636f(jM24131x);
                            final Measurer measurer2 = measurer;
                            return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m107891b(Placeable.PlacementScope placementScope) {
                                    measurer2.m24130w(placementScope, list);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m107891b((Placeable.PlacementScope) obj);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                if (objMo14909L7 == companion.m14946a()) {
                    objMo14909L7 = new Function0<Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168398invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168398invoke() {
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.m24042l(true);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                final Function0 function0 = (Function0) objMo14909L7;
                zMo14911N2 = composerMo14944y.mo14911N(measurer);
                objMo14909L8 = composerMo14944y.mo14909L();
                if (zMo14911N2 || objMo14909L8 == companion.m14946a()) {
                    objMo14909L8 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m107892b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.m24265a(semanticsPropertyReceiver, measurer);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m107892b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L8);
                }
                Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM3852b, false, (Function1) objMo14909L8, 1, null);
                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m107893b(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:454)");
                        }
                        mutableState2.setValue(Unit.f175455a);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.mo23983e();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer2.mo14936q(-2079361603);
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesM24021h = constraintLayoutScope2.m24021h();
                        ConstrainedLayoutReference constrainedLayoutReferenceM24024a = constrainedLayoutReferencesM24021h.m24024a();
                        ConstrainedLayoutReference constrainedLayoutReferenceM24025b = constrainedLayoutReferencesM24021h.m24025b();
                        ConstrainedLayoutReference constrainedLayoutReferenceM24026c = constrainedLayoutReferencesM24021h.m24026c();
                        ConstrainedLayoutReference constrainedLayoutReferenceM24027d = constrainedLayoutReferencesM24021h.m24027d();
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        composer2.mo14936q(-1313998731);
                        Object objMo14909L9 = composer2.mo14909L();
                        Composer.Companion companion3 = Composer.INSTANCE;
                        if (objMo14909L9 == companion3.m14946a()) {
                            objMo14909L9 = ComparingKt$TranslatorsTesting$1$1$1.f116813b;
                            composer2.mo14902E(objMo14909L9);
                        }
                        composer2.mo14933n();
                        ComparingAnswersKt.m107872b(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24024a, (Function1) objMo14909L9), state, composer2, 0, 0);
                        composer2.mo14936q(-1313989351);
                        boolean zMo14935p = composer2.mo14935p(constrainedLayoutReferenceM24024a);
                        Object objMo14909L10 = composer2.mo14909L();
                        if (zMo14935p || objMo14909L10 == companion3.m14946a()) {
                            objMo14909L10 = new ComparingKt$TranslatorsTesting$1$2$1(constrainedLayoutReferenceM24024a);
                            composer2.mo14902E(objMo14909L10);
                        }
                        composer2.mo14933n();
                        Modifier modifierM24019f = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24025b, (Function1) objMo14909L10);
                        ComparingState comparingState = state;
                        ComparingSourceKt.m107903b(modifierM24019f, comparingState, !comparingState.getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String() && state.getAnswers().size() <= 5, composer2, 0, 0);
                        composer2.mo14936q(-1313978273);
                        boolean zMo14935p2 = composer2.mo14935p(constrainedLayoutReferenceM24025b) | composer2.mo14935p(constrainedLayoutReferenceM24026c);
                        Object objMo14909L11 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L11 == companion3.m14946a()) {
                            objMo14909L11 = new ComparingKt$TranslatorsTesting$1$3$1(constrainedLayoutReferenceM24025b, constrainedLayoutReferenceM24026c);
                            composer2.mo14902E(objMo14909L11);
                        }
                        composer2.mo14933n();
                        Modifier modifierM24019f2 = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24027d, (Function1) objMo14909L11);
                        composer2.mo14936q(-1313969632);
                        boolean zMo14911N3 = composer2.mo14911N(state);
                        Object objMo14909L12 = composer2.mo14909L();
                        if (zMo14911N3 || objMo14909L12 == companion3.m14946a()) {
                            objMo14909L12 = new ComparingKt$TranslatorsTesting$1$4$1(state);
                            composer2.mo14902E(objMo14909L12);
                        }
                        composer2.mo14933n();
                        LazyDslKt.m5702b(modifierM24019f2, null, null, false, null, null, null, false, (Function1) objMo14909L12, composer2, 0, 254);
                        String strM21601a = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117788k0, composer2, 0);
                        composer2.mo14936q(-1313956018);
                        Object objMo14909L13 = composer2.mo14909L();
                        if (objMo14909L13 == companion3.m14946a()) {
                            objMo14909L13 = ComparingKt$TranslatorsTesting$1$5$1.f116823b;
                            composer2.mo14902E(objMo14909L13);
                        }
                        composer2.mo14933n();
                        ButtonsKt.m110994f(strM21601a, PaddingKt.m5393k(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24026c, (Function1) objMo14909L13), C1840Dp.m23553h(10), 0.0f, 2, null), onCheckClick, composer2, 0, 0);
                        composer2.mo14933n();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.m15222g(function0, composer2, 6);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m107893b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                modifier4 = modifier3;
                LayoutKt.m19672a(modifierM21748d, composableLambdaM16516e, measurePolicy, composerMo14944y, 48, 0);
                composerMo14944y.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ComparingKt.m107889c(state, onCheckClick, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i5 & 147) == 146) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-950674698, i5, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTesting (Comparing.kt:32)");
            }
            Modifier modifierM3852b2 = BackgroundKt.m3852b(SizeKt.m5460f(modifier3, 0.0f, 1, null), ColorResources_androidKt.m21586a(R.color.f114190b, composerMo14944y, 0), null, 2, null);
            composerMo14944y.mo14936q(-1003410150);
            composerMo14944y.mo14936q(212064437);
            composerMo14944y.mo14933n();
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new Measurer(density);
                composerMo14944y.mo14902E(objMo14909L);
            }
            measurer = (Measurer) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new ConstraintLayoutScope();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableState = (MutableState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L5);
            }
            mutableState2 = (MutableState) objMo14909L5;
            i6 = 257;
            zMo14911N = composerMo14944y.mo14911N(measurer) | composerMo14944y.mo14940u(257);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L6 = new MeasurePolicy() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                        mutableState2.getValue();
                        long jM24131x = measurer.m24131x(j3, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, i6);
                        mutableState.getValue();
                        int iM23637g = IntSize.m23637g(jM24131x);
                        int iM23636f = IntSize.m23636f(jM24131x);
                        final Measurer measurer2 = measurer;
                        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m107891b(Placeable.PlacementScope placementScope) {
                                measurer2.m24130w(placementScope, list);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m107891b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                objMo14909L6 = new MeasurePolicy() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                        mutableState2.getValue();
                        long jM24131x = measurer.m24131x(j3, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, i6);
                        mutableState.getValue();
                        int iM23637g = IntSize.m23637g(jM24131x);
                        int iM23636f = IntSize.m23636f(jM24131x);
                        final Measurer measurer2 = measurer;
                        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m107891b(Placeable.PlacementScope placementScope) {
                                measurer2.m24130w(placementScope, list);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m107891b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            MeasurePolicy measurePolicy2 = (MeasurePolicy) objMo14909L6;
            objMo14909L7 = composerMo14944y.mo14909L();
            if (objMo14909L7 == companion.m14946a()) {
                objMo14909L7 = new Function0<Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168398invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168398invoke() {
                        MutableState mutableState3 = mutableState;
                        mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                        constraintSetForInlineDsl.m24042l(true);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            final Function0 function1 = (Function0) objMo14909L7;
            zMo14911N2 = composerMo14944y.mo14911N(measurer);
            objMo14909L8 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L8 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m107892b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, measurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m107892b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m107892b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, measurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m107892b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            Modifier modifierM21748d2 = SemanticsModifierKt.m21748d(modifierM3852b2, false, (Function1) objMo14909L8, 1, null);
            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m107893b(Composer composer2, int i8) {
                    if ((i8 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:454)");
                    }
                    mutableState2.setValue(Unit.f175455a);
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo23983e();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.mo14936q(-2079361603);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesM24021h = constraintLayoutScope2.m24021h();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24024a = constrainedLayoutReferencesM24021h.m24024a();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24025b = constrainedLayoutReferencesM24021h.m24025b();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24026c = constrainedLayoutReferencesM24021h.m24026c();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24027d = constrainedLayoutReferencesM24021h.m24027d();
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    composer2.mo14936q(-1313998731);
                    Object objMo14909L9 = composer2.mo14909L();
                    Composer.Companion companion3 = Composer.INSTANCE;
                    if (objMo14909L9 == companion3.m14946a()) {
                        objMo14909L9 = ComparingKt$TranslatorsTesting$1$1$1.f116813b;
                        composer2.mo14902E(objMo14909L9);
                    }
                    composer2.mo14933n();
                    ComparingAnswersKt.m107872b(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24024a, (Function1) objMo14909L9), state, composer2, 0, 0);
                    composer2.mo14936q(-1313989351);
                    boolean zMo14935p = composer2.mo14935p(constrainedLayoutReferenceM24024a);
                    Object objMo14909L10 = composer2.mo14909L();
                    if (zMo14935p || objMo14909L10 == companion3.m14946a()) {
                        objMo14909L10 = new ComparingKt$TranslatorsTesting$1$2$1(constrainedLayoutReferenceM24024a);
                        composer2.mo14902E(objMo14909L10);
                    }
                    composer2.mo14933n();
                    Modifier modifierM24019f = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24025b, (Function1) objMo14909L10);
                    ComparingState comparingState = state;
                    ComparingSourceKt.m107903b(modifierM24019f, comparingState, !comparingState.getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String() && state.getAnswers().size() <= 5, composer2, 0, 0);
                    composer2.mo14936q(-1313978273);
                    boolean zMo14935p2 = composer2.mo14935p(constrainedLayoutReferenceM24025b) | composer2.mo14935p(constrainedLayoutReferenceM24026c);
                    Object objMo14909L11 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L11 == companion3.m14946a()) {
                        objMo14909L11 = new ComparingKt$TranslatorsTesting$1$3$1(constrainedLayoutReferenceM24025b, constrainedLayoutReferenceM24026c);
                        composer2.mo14902E(objMo14909L11);
                    }
                    composer2.mo14933n();
                    Modifier modifierM24019f2 = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24027d, (Function1) objMo14909L11);
                    composer2.mo14936q(-1313969632);
                    boolean zMo14911N3 = composer2.mo14911N(state);
                    Object objMo14909L12 = composer2.mo14909L();
                    if (zMo14911N3 || objMo14909L12 == companion3.m14946a()) {
                        objMo14909L12 = new ComparingKt$TranslatorsTesting$1$4$1(state);
                        composer2.mo14902E(objMo14909L12);
                    }
                    composer2.mo14933n();
                    LazyDslKt.m5702b(modifierM24019f2, null, null, false, null, null, null, false, (Function1) objMo14909L12, composer2, 0, 254);
                    String strM21601a = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117788k0, composer2, 0);
                    composer2.mo14936q(-1313956018);
                    Object objMo14909L13 = composer2.mo14909L();
                    if (objMo14909L13 == companion3.m14946a()) {
                        objMo14909L13 = ComparingKt$TranslatorsTesting$1$5$1.f116823b;
                        composer2.mo14902E(objMo14909L13);
                    }
                    composer2.mo14933n();
                    ButtonsKt.m110994f(strM21601a, PaddingKt.m5393k(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24026c, (Function1) objMo14909L13), C1840Dp.m23553h(10), 0.0f, 2, null), onCheckClick, composer2, 0, 0);
                    composer2.mo14933n();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        EffectsKt.m15222g(function1, composer2, 6);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m107893b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            modifier4 = modifier3;
            LayoutKt.m19672a(modifierM21748d2, composableLambdaM16516e2, measurePolicy2, composerMo14944y, 48, 0);
            composerMo14944y.mo14933n();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-950674698, i5, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTesting (Comparing.kt:32)");
            }
            Modifier modifierM3852b3 = BackgroundKt.m3852b(SizeKt.m5460f(modifier3, 0.0f, 1, null), ColorResources_androidKt.m21586a(R.color.f114190b, composerMo14944y, 0), null, 2, null);
            composerMo14944y.mo14936q(-1003410150);
            composerMo14944y.mo14936q(212064437);
            composerMo14944y.mo14933n();
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new Measurer(density);
                composerMo14944y.mo14902E(objMo14909L);
            }
            measurer = (Measurer) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new ConstraintLayoutScope();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableState = (MutableState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L5);
            }
            mutableState2 = (MutableState) objMo14909L5;
            i6 = 257;
            zMo14911N = composerMo14944y.mo14911N(measurer) | composerMo14944y.mo14940u(257);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L6 = new MeasurePolicy() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                        mutableState2.getValue();
                        long jM24131x = measurer.m24131x(j3, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, i6);
                        mutableState.getValue();
                        int iM23637g = IntSize.m23637g(jM24131x);
                        int iM23636f = IntSize.m23636f(jM24131x);
                        final Measurer measurer2 = measurer;
                        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m107891b(Placeable.PlacementScope placementScope) {
                                measurer2.m24130w(placementScope, list);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m107891b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                objMo14909L6 = new MeasurePolicy() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                        mutableState2.getValue();
                        long jM24131x = measurer.m24131x(j3, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, i6);
                        mutableState.getValue();
                        int iM23637g = IntSize.m23637g(jM24131x);
                        int iM23636f = IntSize.m23636f(jM24131x);
                        final Measurer measurer2 = measurer;
                        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m107891b(Placeable.PlacementScope placementScope) {
                                measurer2.m24130w(placementScope, list);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m107891b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            MeasurePolicy measurePolicy3 = (MeasurePolicy) objMo14909L6;
            objMo14909L7 = composerMo14944y.mo14909L();
            if (objMo14909L7 == companion.m14946a()) {
                objMo14909L7 = new Function0<Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168398invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168398invoke() {
                        MutableState mutableState3 = mutableState;
                        mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                        constraintSetForInlineDsl.m24042l(true);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            final Function0 function2 = (Function0) objMo14909L7;
            zMo14911N2 = composerMo14944y.mo14911N(measurer);
            objMo14909L8 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L8 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m107892b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, measurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m107892b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m107892b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, measurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m107892b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            Modifier modifierM21748d3 = SemanticsModifierKt.m21748d(modifierM3852b3, false, (Function1) objMo14909L8, 1, null);
            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m107893b(Composer composer2, int i8) {
                    if ((i8 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:454)");
                    }
                    mutableState2.setValue(Unit.f175455a);
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo23983e();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.mo14936q(-2079361603);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesM24021h = constraintLayoutScope2.m24021h();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24024a = constrainedLayoutReferencesM24021h.m24024a();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24025b = constrainedLayoutReferencesM24021h.m24025b();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24026c = constrainedLayoutReferencesM24021h.m24026c();
                    ConstrainedLayoutReference constrainedLayoutReferenceM24027d = constrainedLayoutReferencesM24021h.m24027d();
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    composer2.mo14936q(-1313998731);
                    Object objMo14909L9 = composer2.mo14909L();
                    Composer.Companion companion3 = Composer.INSTANCE;
                    if (objMo14909L9 == companion3.m14946a()) {
                        objMo14909L9 = ComparingKt$TranslatorsTesting$1$1$1.f116813b;
                        composer2.mo14902E(objMo14909L9);
                    }
                    composer2.mo14933n();
                    ComparingAnswersKt.m107872b(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24024a, (Function1) objMo14909L9), state, composer2, 0, 0);
                    composer2.mo14936q(-1313989351);
                    boolean zMo14935p = composer2.mo14935p(constrainedLayoutReferenceM24024a);
                    Object objMo14909L10 = composer2.mo14909L();
                    if (zMo14935p || objMo14909L10 == companion3.m14946a()) {
                        objMo14909L10 = new ComparingKt$TranslatorsTesting$1$2$1(constrainedLayoutReferenceM24024a);
                        composer2.mo14902E(objMo14909L10);
                    }
                    composer2.mo14933n();
                    Modifier modifierM24019f = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24025b, (Function1) objMo14909L10);
                    ComparingState comparingState = state;
                    ComparingSourceKt.m107903b(modifierM24019f, comparingState, !comparingState.getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String() && state.getAnswers().size() <= 5, composer2, 0, 0);
                    composer2.mo14936q(-1313978273);
                    boolean zMo14935p2 = composer2.mo14935p(constrainedLayoutReferenceM24025b) | composer2.mo14935p(constrainedLayoutReferenceM24026c);
                    Object objMo14909L11 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L11 == companion3.m14946a()) {
                        objMo14909L11 = new ComparingKt$TranslatorsTesting$1$3$1(constrainedLayoutReferenceM24025b, constrainedLayoutReferenceM24026c);
                        composer2.mo14902E(objMo14909L11);
                    }
                    composer2.mo14933n();
                    Modifier modifierM24019f2 = constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24027d, (Function1) objMo14909L11);
                    composer2.mo14936q(-1313969632);
                    boolean zMo14911N3 = composer2.mo14911N(state);
                    Object objMo14909L12 = composer2.mo14909L();
                    if (zMo14911N3 || objMo14909L12 == companion3.m14946a()) {
                        objMo14909L12 = new ComparingKt$TranslatorsTesting$1$4$1(state);
                        composer2.mo14902E(objMo14909L12);
                    }
                    composer2.mo14933n();
                    LazyDslKt.m5702b(modifierM24019f2, null, null, false, null, null, null, false, (Function1) objMo14909L12, composer2, 0, 254);
                    String strM21601a = StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117788k0, composer2, 0);
                    composer2.mo14936q(-1313956018);
                    Object objMo14909L13 = composer2.mo14909L();
                    if (objMo14909L13 == companion3.m14946a()) {
                        objMo14909L13 = ComparingKt$TranslatorsTesting$1$5$1.f116823b;
                        composer2.mo14902E(objMo14909L13);
                    }
                    composer2.mo14933n();
                    ButtonsKt.m110994f(strM21601a, PaddingKt.m5393k(constraintLayoutScope2.m24019f(companion2, constrainedLayoutReferenceM24026c, (Function1) objMo14909L13), C1840Dp.m23553h(10), 0.0f, 2, null), onCheckClick, composer2, 0, 0);
                    composer2.mo14933n();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        EffectsKt.m15222g(function2, composer2, 6);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m107893b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            modifier4 = modifier3;
            LayoutKt.m19672a(modifierM21748d3, composableLambdaM16516e3, measurePolicy3, composerMo14944y, 48, 0);
            composerMo14944y.mo14933n();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComparingKt.m107889c(state, onCheckClick, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m107889c(ComparingState comparingState, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m107888b(comparingState, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
