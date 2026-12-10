package com.kursx.smartbook.home_new;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "home_new_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExpandItemKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01de  */
    /* JADX WARN: Code duplicated, block: B:62:0x0284  */
    /* JADX WARN: Code duplicated, block: B:65:0x028d  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m103557b(final Function0 onClick, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        final Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-135179133);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(onClick) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = 2 & i4;
        if (i6 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i5 & 19) == 18 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-135179133, i5, -1, "com.kursx.smartbook.home_new.ExpandItem (ExpandItem.kt:32)");
                }
                float f3 = 4;
                Modifier modifierM5395m = PaddingKt.m5395m(PaddingKt.m5395m(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(f3), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(8), 7, null);
                Alignment.Companion companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                function0M19969a = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                Alignment.Vertical verticalM16917i = companion.m16917i();
                Modifier modifierMo5089a = boxScopeInstance.mo5089a(Modifier.INSTANCE, companion.m16913e());
                float f4 = 12;
                Modifier modifierM3908f = BorderKt.m3908f(ClipKt.m17131a(modifierMo5089a, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4))), C1840Dp.m23553h((float) 0.4d), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4)));
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM3908f, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103559b(Modifier composed, Composer composer3, int i7) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClick;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103560b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103560b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103559b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Modifier modifierM5395m2 = PaddingKt.m5395m(modifierM16932c, C1840Dp.m23553h(f4), 0.0f, C1840Dp.m23553h(f3), 0.0f, 10, null);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composerMo14944y, 48);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
                function0M19969a2 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                function2M19970b2 = companion2.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                TextKt.m13179c(StringResKt.m109986d(StringRes.show_more, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
                composer2 = composerMo14944y;
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_expand, composerMo14944y, 6), composerMo14944y, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composerMo14944y, 48 | VectorPainter.f27333n, 60);
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ExpandItemKt.m103558c(onClick, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i5 & 19) == 18) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-135179133, i5, -1, "com.kursx.smartbook.home_new.ExpandItem (ExpandItem.kt:32)");
            }
            float f5 = 4;
            Modifier modifierM5395m3 = PaddingKt.m5395m(PaddingKt.m5395m(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(f5), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(8), 7, null);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            function0M19969a = companion4.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion4.m19973e());
            function2M19970b = companion4.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion4.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            Alignment.Vertical verticalM16917i2 = companion3.m16917i();
            Modifier modifierMo5089a2 = boxScopeInstance2.mo5089a(Modifier.INSTANCE, companion3.m16913e());
            float f6 = 12;
            Modifier modifierM3908f2 = BorderKt.m3908f(ClipKt.m17131a(modifierMo5089a2, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f6))), C1840Dp.m23553h((float) 0.4d), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f6)));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifierM3908f2, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103559b(Modifier composed, Composer composer3, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClick;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103560b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103560b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103559b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m4 = PaddingKt.m5395m(modifierM16932c2, C1840Dp.m23553h(f6), 0.0f, C1840Dp.m23553h(f5), 0.0f, 10, null);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i2, composerMo14944y, 48);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m4);
            function0M19969a2 = companion4.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion4.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion4.m19973e());
            function2M19970b2 = companion4.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e4, companion4.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.show_more, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_expand, composerMo14944y, 6), composerMo14944y, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composerMo14944y, 48 | VectorPainter.f27333n, 60);
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-135179133, i5, -1, "com.kursx.smartbook.home_new.ExpandItem (ExpandItem.kt:32)");
            }
            float f7 = 4;
            Modifier modifierM5395m5 = PaddingKt.m5395m(PaddingKt.m5395m(SizeKt.m5462h(modifier3, 0.0f, 1, null), 0.0f, C1840Dp.m23553h(f7), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(8), 7, null);
            Alignment.Companion companion5 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion5.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m5);
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            function0M19969a = companion6.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion6.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion6.m19973e());
            function2M19970b = companion6.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion6.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            Alignment.Vertical verticalM16917i3 = companion5.m16917i();
            Modifier modifierMo5089a3 = boxScopeInstance3.mo5089a(Modifier.INSTANCE, companion5.m16913e());
            float f8 = 12;
            Modifier modifierM3908f3 = BorderKt.m3908f(ClipKt.m17131a(modifierMo5089a3, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8))), C1840Dp.m23553h((float) 0.4d), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8)));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifierM3908f3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103559b(Modifier composed, Composer composer3, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClick;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.ExpandItemKt$ExpandItem$lambda$1$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103560b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103560b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103559b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m6 = PaddingKt.m5395m(modifierM16932c3, C1840Dp.m23553h(f8), 0.0f, C1840Dp.m23553h(f7), 0.0f, 10, null);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i3, composerMo14944y, 48);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m6);
            function0M19969a2 = companion6.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion6.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion6.m19973e());
            function2M19970b2 = companion6.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e6, companion6.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.show_more, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_expand, composerMo14944y, 6), composerMo14944y, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composerMo14944y, 48 | VectorPainter.f27333n, 60);
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExpandItemKt.m103558c(onClick, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m103558c(Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103557b(function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
