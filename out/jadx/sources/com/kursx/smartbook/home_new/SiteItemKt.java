package com.kursx.smartbook.home_new;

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
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"", "site", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "home_new_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SiteItemKt {
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0289  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m103592b(final String site, final Function0 onClick, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(site, "site");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-715582936);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(site) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClick) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i5;
            if ((i6 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-715582936, i6, -1, "com.kursx.smartbook.home_new.SiteItem (SiteItem.kt:28)");
                }
                Modifier modifierM5391i = PaddingKt.m5391i(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(16));
                Alignment.Companion companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i);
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
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierMo5089a = boxScopeInstance.mo5089a(companion3, companion.m16914f());
                float f3 = 8;
                Modifier modifierM17131a = ClipKt.m17131a(modifierMo5089a, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3)));
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM17131a, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103594b(Modifier composed, Composer composer3, int i8) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i8, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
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
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103595b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103595b();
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
                        return m103594b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Modifier modifierM5395m = PaddingKt.m5395m(modifierM16932c, C1840Dp.m23553h(f3), 0.0f, 0.0f, 0.0f, 14, null);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composerMo14944y, 48);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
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
                Modifier modifier5 = modifier3;
                TextKt.m13179c(site, PaddingKt.m5395m(companion3, 0.0f, 0.0f, C1840Dp.m23553h(4), 0.0f, 11, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, TextUnitKt.m23667f(0), null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (i6 & 14) | 12782640, 6, 129872);
                composer2 = composerMo14944y;
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_small_next, composer2, 6), composer2, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composer2, VectorPainter.f27333n | 48, 60);
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SiteItemKt.m103593c(site, onClick, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i5;
        if ((i6 & 147) == 146) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-715582936, i6, -1, "com.kursx.smartbook.home_new.SiteItem (SiteItem.kt:28)");
            }
            Modifier modifierM5391i2 = PaddingKt.m5391i(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(16));
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i2);
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            function0M19969a = companion5.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion5.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion5.m19973e());
            function2M19970b = companion5.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion5.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            Alignment.Vertical verticalM16917i2 = companion4.m16917i();
            Modifier.Companion companion6 = Modifier.INSTANCE;
            Modifier modifierMo5089a2 = boxScopeInstance2.mo5089a(companion6, companion4.m16914f());
            float f4 = 8;
            Modifier modifierM17131a2 = ClipKt.m17131a(modifierMo5089a2, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4)));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifierM17131a2, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103594b(Modifier composed, Composer composer3, int i8) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i8, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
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
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103595b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103595b();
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
                    return m103594b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m2 = PaddingKt.m5395m(modifierM16932c2, C1840Dp.m23553h(f4), 0.0f, 0.0f, 0.0f, 14, null);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i2, composerMo14944y, 48);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
            function0M19969a2 = companion5.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion5.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion5.m19973e());
            function2M19970b2 = companion5.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e4, companion5.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            Modifier modifier6 = modifier3;
            TextKt.m13179c(site, PaddingKt.m5395m(companion6, 0.0f, 0.0f, C1840Dp.m23553h(4), 0.0f, 11, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, TextUnitKt.m23667f(0), null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (i6 & 14) | 12782640, 6, 129872);
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_small_next, composer2, 6), composer2, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composer2, VectorPainter.f27333n | 48, 60);
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-715582936, i6, -1, "com.kursx.smartbook.home_new.SiteItem (SiteItem.kt:28)");
            }
            Modifier modifierM5391i3 = PaddingKt.m5391i(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(16));
            Alignment.Companion companion7 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion7.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i3);
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            function0M19969a = companion8.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion8.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion8.m19973e());
            function2M19970b = companion8.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion8.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            Alignment.Vertical verticalM16917i3 = companion7.m16917i();
            Modifier.Companion companion9 = Modifier.INSTANCE;
            Modifier modifierMo5089a3 = boxScopeInstance3.mo5089a(companion9, companion7.m16914f());
            float f5 = 8;
            Modifier modifierM17131a3 = ClipKt.m17131a(modifierMo5089a3, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5)));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifierM17131a3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103594b(Modifier composed, Composer composer3, int i8) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i8, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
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
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.SiteItemKt$SiteItem$lambda$1$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103595b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103595b();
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
                    return m103594b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m3 = PaddingKt.m5395m(modifierM16932c3, C1840Dp.m23553h(f5), 0.0f, 0.0f, 0.0f, 14, null);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i3, composerMo14944y, 48);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
            function0M19969a2 = companion8.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion8.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion8.m19973e());
            function2M19970b2 = companion8.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e6, companion8.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            Modifier modifier7 = modifier3;
            TextKt.m13179c(site, PaddingKt.m5395m(companion9, 0.0f, 0.0f, C1840Dp.m23553h(4), 0.0f, 11, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, TextUnitKt.m23667f(0), null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (i6 & 14) | 12782640, 6, 129872);
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_small_next, composer2, 6), composer2, 0), null, null, null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0, 2, null), composer2, VectorPainter.f27333n | 48, 60);
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SiteItemKt.m103593c(site, onClick, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m103593c(String str, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103592b(str, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
