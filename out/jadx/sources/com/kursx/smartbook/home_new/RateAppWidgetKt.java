package com.kursx.smartbook.home_new;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ColorKt;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.ExtensionsKt;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\u000e\u0010\u000e\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Lkotlin/Function1;", "", "", "onClickRate", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "Lkotlin/Function0;", "onClick", "i", "(JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "stars", "home_new_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RateAppWidgetKt {
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:52:0x0163  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x0212  */
    /* JADX WARN: Code duplicated, block: B:60:0x021e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0222  */
    /* JADX WARN: Code duplicated, block: B:64:0x0241  */
    /* JADX WARN: Code duplicated, block: B:66:0x024f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0270  */
    /* JADX WARN: Code duplicated, block: B:72:0x0276  */
    /* JADX WARN: Code duplicated, block: B:73:0x027b  */
    /* JADX WARN: Code duplicated, block: B:76:0x029f  */
    /* JADX WARN: Code duplicated, block: B:77:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:82:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m103581d(final Function1 onClickRate, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        final Modifier modifier3;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableIntState mutableIntState;
        Colors colors;
        Object objMo14909L2;
        final CoroutineScope coroutineScope;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Composer composer2;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        final int i7;
        long jM17826l;
        boolean z2;
        boolean zMo14940u;
        Object objMo14909L3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(onClickRate, "onClickRate");
        Composer composerMo14944y = composer.mo14944y(-587186912);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(onClickRate) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i8 = 2 & i4;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i5;
            if ((i6 & 19) == 18 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-587186912, i6, -1, "com.kursx.smartbook.home_new.RateApp (RateAppWidget.kt:42)");
                }
                composerMo14944y.mo14936q(-1882014626);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g = companion2.m16915g();
                float f3 = 8;
                float f4 = 16;
                Modifier modifierM5391i = PaddingKt.m5391i(BorderKt.m3908f(BackgroundKt.m3851a(PaddingKt.m5392j(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(f4), C1840Dp.m23553h(f3)), ColorKt.m17848b(221812721), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h(1), ColorKt.m17850d(4293128959L), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h(f4));
                Arrangement arrangement = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(arrangement.m5027h(), horizontalM16915g, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                function0M19969a = companion3.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                function2M19970b = companion3.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                TextKt.m13179c(StringResKt.m109986d(StringRes.rate_app, new Object[0], composerMo14944y, 6), null, colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
                composer2 = composerMo14944y;
                SpacersKt.m111133e(12, composer2, 6);
                Arrangement.Horizontal horizontalM5035p = arrangement.m5035p(C1840Dp.m23553h(f4), companion2.m16915g());
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5035p, companion2.m16920l(), composer2, 6);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion4);
                function0M19969a2 = companion3.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                composer2.mo14936q(-1006251709);
                for (i7 = 1; i7 < 6; i7++) {
                    if (i7 <= m103582e(mutableIntState)) {
                        jM17826l = colors.getThemeColor();
                    } else {
                        jM17826l = Color.m17826l(colors.getThemeColor(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                    composer2.mo14936q(-1006245138);
                    boolean zMo14911N = composer2.mo14911N(coroutineScope);
                    if ((i6 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14940u = zMo14911N | z2 | composer2.mo14940u(i7);
                    objMo14909L3 = composer2.mo14909L();
                    if (zMo14940u || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.home_new.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RateAppWidgetKt.m103584g(coroutineScope, i7, mutableIntState, onClickRate);
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    composer2.mo14933n();
                    m103586i(jM17826l, (Function0) objMo14909L3, null, composer2, 0, 4);
                }
                composer2.mo14933n();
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RateAppWidgetKt.m103585h(onClickRate, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i5;
        if ((i6 & 19) == 18) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-587186912, i6, -1, "com.kursx.smartbook.home_new.RateApp (RateAppWidget.kt:42)");
            }
            composerMo14944y.mo14936q(-1882014626);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            composerMo14944y.mo14933n();
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(objMo14909L2);
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
            Alignment.Companion companion5 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g2 = companion5.m16915g();
            float f5 = 8;
            float f6 = 16;
            Modifier modifierM5391i2 = PaddingKt.m5391i(BorderKt.m3908f(BackgroundKt.m3851a(PaddingKt.m5392j(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(f6), C1840Dp.m23553h(f5)), ColorKt.m17848b(221812721), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5))), C1840Dp.m23553h(1), ColorKt.m17850d(4293128959L), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5))), C1840Dp.m23553h(f6));
            Arrangement arrangement2 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement2.m5027h(), horizontalM16915g2, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i2);
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            function0M19969a = companion6.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion6.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion6.m19973e());
            function2M19970b = companion6.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion6.m19972d());
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.rate_app, new Object[0], composerMo14944y, 6), null, colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
            composer2 = composerMo14944y;
            SpacersKt.m111133e(12, composer2, 6);
            Arrangement.Horizontal horizontalM5035p2 = arrangement2.m5035p(C1840Dp.m23553h(f6), companion5.m16915g());
            Modifier.Companion companion7 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(horizontalM5035p2, companion5.m16920l(), composer2, 6);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, companion7);
            function0M19969a2 = companion6.m19969a();
            if (!(composer2.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.mo14943x()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion6.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion6.m19973e());
            function2M19970b2 = companion6.m19970b();
            if (composerM15873a2.mo14943x()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e4, companion6.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            composer2.mo14936q(-1006251709);
            while (i7 < 6) {
                if (i7 <= m103582e(mutableIntState)) {
                    jM17826l = colors.getThemeColor();
                } else {
                    jM17826l = Color.m17826l(colors.getThemeColor(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                composer2.mo14936q(-1006245138);
                boolean zMo14911N2 = composer2.mo14911N(coroutineScope);
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14940u = zMo14911N2 | z2 | composer2.mo14940u(i7);
                objMo14909L3 = composer2.mo14909L();
                if (zMo14940u) {
                    objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.home_new.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RateAppWidgetKt.m103584g(coroutineScope, i7, mutableIntState, onClickRate);
                        }
                    };
                    composer2.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.home_new.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RateAppWidgetKt.m103584g(coroutineScope, i7, mutableIntState, onClickRate);
                        }
                    };
                    composer2.mo14902E(objMo14909L3);
                }
                composer2.mo14933n();
                m103586i(jM17826l, (Function0) objMo14909L3, null, composer2, 0, 4);
            }
            composer2.mo14933n();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-587186912, i6, -1, "com.kursx.smartbook.home_new.RateApp (RateAppWidget.kt:42)");
            }
            composerMo14944y.mo14936q(-1882014626);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            composerMo14944y.mo14933n();
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(objMo14909L2);
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
            Alignment.Companion companion8 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g3 = companion8.m16915g();
            float f7 = 8;
            float f8 = 16;
            Modifier modifierM5391i3 = PaddingKt.m5391i(BorderKt.m3908f(BackgroundKt.m3851a(PaddingKt.m5392j(SizeKt.m5462h(modifier3, 0.0f, 1, null), C1840Dp.m23553h(f8), C1840Dp.m23553h(f7)), ColorKt.m17848b(221812721), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7))), C1840Dp.m23553h(1), ColorKt.m17850d(4293128959L), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7))), C1840Dp.m23553h(f8));
            Arrangement arrangement3 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(arrangement3.m5027h(), horizontalM16915g3, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i3);
            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
            function0M19969a = companion9.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion9.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion9.m19973e());
            function2M19970b = companion9.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion9.m19972d());
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.rate_app, new Object[0], composerMo14944y, 6), null, colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, 199680, 6, 130002);
            composer2 = composerMo14944y;
            SpacersKt.m111133e(12, composer2, 6);
            Arrangement.Horizontal horizontalM5035p3 = arrangement3.m5035p(C1840Dp.m23553h(f8), companion8.m16915g());
            Modifier.Companion companion10 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(horizontalM5035p3, companion8.m16920l(), composer2, 6);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, companion10);
            function0M19969a2 = companion9.m19969a();
            if (!(composer2.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.mo14943x()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion9.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion9.m19973e());
            function2M19970b2 = companion9.m19970b();
            if (composerM15873a2.mo14943x()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e6, companion9.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            composer2.mo14936q(-1006251709);
            while (i7 < 6) {
                if (i7 <= m103582e(mutableIntState)) {
                    jM17826l = colors.getThemeColor();
                } else {
                    jM17826l = Color.m17826l(colors.getThemeColor(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                composer2.mo14936q(-1006245138);
                boolean zMo14911N3 = composer2.mo14911N(coroutineScope);
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14940u = zMo14911N3 | z2 | composer2.mo14940u(i7);
                objMo14909L3 = composer2.mo14909L();
                if (zMo14940u) {
                    objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.home_new.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RateAppWidgetKt.m103584g(coroutineScope, i7, mutableIntState, onClickRate);
                        }
                    };
                    composer2.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.home_new.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RateAppWidgetKt.m103584g(coroutineScope, i7, mutableIntState, onClickRate);
                        }
                    };
                    composer2.mo14902E(objMo14909L3);
                }
                composer2.mo14933n();
                m103586i(jM17826l, (Function0) objMo14909L3, null, composer2, 0, 4);
            }
            composer2.mo14933n();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RateAppWidgetKt.m103585h(onClickRate, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m103582e(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: renamed from: f */
    private static final void m103583f(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m103584g(CoroutineScope coroutineScope, int i3, MutableIntState mutableIntState, Function1 function1) {
        if (m103582e(mutableIntState) == 0) {
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new RateAppWidgetKt$RateApp$1$1$1$1$1(function1, mutableIntState, null), 3, null);
        }
        m103583f(mutableIntState, i3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m103585h(Function1 function1, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103581d(function1, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    private static final void m103586i(final long j3, final Function0 function0, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(152945437);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(152945437, i5, -1, "com.kursx.smartbook.home_new.RateStar (RateAppWidget.kt:95)");
                }
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_rate_star, composerMo14944y, 6), composerMo14944y, 0), null, ExtensionsKt.m111051a(SizeKt.m5474t(modifier3, C1840Dp.m23553h(32)), function0, composerMo14944y, i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, j3, 0, 2, null), composerMo14944y, VectorPainter.f27333n | 48, 56);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RateAppWidgetKt.m103587j(j3, function0, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i5 & 147) == 146) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(152945437, i5, -1, "com.kursx.smartbook.home_new.RateStar (RateAppWidget.kt:95)");
            }
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_rate_star, composerMo14944y, 6), composerMo14944y, 0), null, ExtensionsKt.m111051a(SizeKt.m5474t(modifier3, C1840Dp.m23553h(32)), function0, composerMo14944y, i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, j3, 0, 2, null), composerMo14944y, VectorPainter.f27333n | 48, 56);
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
                ComposerKt.m15078S(152945437, i5, -1, "com.kursx.smartbook.home_new.RateStar (RateAppWidget.kt:95)");
            }
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_rate_star, composerMo14944y, 6), composerMo14944y, 0), null, ExtensionsKt.m111051a(SizeKt.m5474t(modifier3, C1840Dp.m23553h(32)), function0, composerMo14944y, i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), null, null, 0.0f, ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, j3, 0, 2, null), composerMo14944y, VectorPainter.f27333n | 48, 56);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RateAppWidgetKt.m103587j(j3, function0, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m103587j(long j3, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103586i(j3, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
