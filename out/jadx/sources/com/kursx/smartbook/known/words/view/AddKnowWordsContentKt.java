package com.kursx.smartbook.known.words.view;

import androidx.compose.foundation.layout.AbstractC0722c;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", "text", "", MRAIDCommunicatorUtil.STATES_LOADING, "Lkotlin/Function1;", "", "onClickSave", "Lkotlin/coroutines/Continuation;", "", "onClickImport", "parseBigText", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "value", "known_words_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AddKnowWordsContentKt {
    /* JADX INFO: renamed from: e */
    public static final void m103870e(final String text, final boolean z2, final Function1 onClickSave, final Function1 onClickImport, final Function1 parseBigText, final Modifier modifier, Composer composer, final int i3) {
        int i4;
        long strongGrayTextColor;
        long themeColor;
        Composer composer2;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClickSave, "onClickSave");
        Intrinsics.m151744j(onClickImport, "onClickImport");
        Intrinsics.m151744j(parseBigText, "parseBigText");
        Intrinsics.m151744j(modifier, "modifier");
        Composer composerMo14944y = composer.mo14944y(1052839215);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(onClickSave) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(onClickImport) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(parseBigText) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1052839215, i4, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsContent (AddKnowWordsContent.kt:35)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L = compositionScopedCoroutineScopeCanceller;
            }
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            composerMo14944y.mo14936q(-1269957368);
            boolean z3 = (i4 & 14) == 4;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(text, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final MutableState mutableState = (MutableState) objMo14909L2;
            composerMo14944y.mo14933n();
            float f3 = 16;
            Modifier modifierM5395m = PaddingKt.m5395m(PaddingKt.m5393k(SizeKt.m5460f(modifier, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null), 0.0f, C1840Dp.m23553h(12), 0.0f, C1840Dp.m23553h(f3), 5, null);
            Arrangement arrangement = Arrangement.f7231a;
            Arrangement.Vertical verticalM5027h = arrangement.m5027h();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            String strM103871f = m103871f(mutableState);
            boolean z4 = !z2;
            RoundedCornerShape roundedCornerShapeM6878c = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6));
            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
            if (z2) {
                composerMo14944y.mo14936q(754898105);
                strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(754976659);
                strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                composerMo14944y.mo14933n();
            }
            long j3 = strongGrayTextColor;
            if (z2) {
                composerMo14944y.mo14936q(755106425);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(755184700);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                composerMo14944y.mo14933n();
            }
            int i5 = i4;
            TextFieldColors textFieldColorsM12340e = outlinedTextFieldDefaults.m12340e(j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), 0L, new SelectionColors(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getTransparentThemeColor(), null), themeColor, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine(), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147468030, 4095);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM5681a = AbstractC0722c.m5681a(columnScopeInstance, SizeKt.m5462h(companion4, 0.0f, 1, null), 1.0f, false, 2, null);
            composerMo14944y.mo14936q(1409805913);
            boolean zMo14935p = ((57344 & i5) == 16384) | composerMo14944y.mo14935p(mutableState) | composerMo14944y.mo14911N(coroutineScope);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.known.words.view.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddKnowWordsContentKt.m103872g(coroutineScope, mutableState, parseBigText, (String) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            composerMo14944y.mo14933n();
            OutlinedTextFieldKt.m12353b(strM103871f, (Function1) objMo14909L3, modifierM5681a, z4, false, null, ComposableSingletons$AddKnowWordsContentKt.f110903a.m103891a(), null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, roundedCornerShapeM6878c, textFieldColorsM12340e, composerMo14944y, 1572864, 0, 0, 2097072);
            SpacersKt.m111133e(16, composerMo14944y, 6);
            Modifier modifierM5462h = SizeKt.m5462h(companion4, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion2.m16920l(), composerMo14944y, 0);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h);
            Function0 function0M19969a2 = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion3.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
            Function2 function2M19970b2 = companion3.m19970b();
            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            if (m103871f(mutableState).length() == 0) {
                composerMo14944y.mo14936q(-192874631);
                boolean z5 = !z2;
                String strM109986d = StringResKt.m109986d(StringRes.import_txt, new Object[0], composerMo14944y, 6);
                long themeColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                Modifier modifierM5683a = AbstractC0724e.m5683a(rowScopeInstance, companion4, 1.0f, false, 2, null);
                composerMo14944y.mo14936q(-698951656);
                boolean zMo14911N = composerMo14944y.mo14911N(coroutineScope) | composerMo14944y.mo14911N(onClickImport);
                Object objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.known.words.view.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddKnowWordsContentKt.m103873h(coroutineScope, onClickImport);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                composerMo14944y.mo14933n();
                ButtonsKt.m110996h(strM109986d, modifierM5683a, z5, themeColor2, 0L, null, null, (Function0) objMo14909L4, composerMo14944y, 0, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                composerMo14944y.mo14933n();
                composer2 = composerMo14944y;
            } else {
                composerMo14944y.mo14936q(-192480063);
                String strM109986d2 = StringResKt.m109986d(StringRes.save, new Object[0], composerMo14944y, 6);
                boolean z6 = !z2;
                long themeColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                Modifier modifierM5683a2 = AbstractC0724e.m5683a(rowScopeInstance, companion4, 1.0f, false, 2, null);
                composerMo14944y.mo14936q(-698939115);
                boolean zMo14935p2 = composerMo14944y.mo14935p(mutableState) | ((i5 & 896) == 256);
                Object objMo14909L5 = composerMo14944y.mo14909L();
                if (zMo14935p2 || objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function0() { // from class: com.kursx.smartbook.known.words.view.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AddKnowWordsContentKt.m103874i(onClickSave, mutableState);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                composerMo14944y.mo14933n();
                composer2 = composerMo14944y;
                ButtonsKt.m110996h(strM109986d2, modifierM5683a2, z6, themeColor3, 0L, null, null, (Function0) objMo14909L5, composer2, 0, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                composer2.mo14933n();
            }
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.known.words.view.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddKnowWordsContentKt.m103875j(text, z2, onClickSave, onClickImport, parseBigText, modifier, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private static final String m103871f(MutableState mutableState) {
        return (String) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m103872g(CoroutineScope coroutineScope, MutableState mutableState, Function1 function1, String newValue) {
        Intrinsics.m151744j(newValue, "newValue");
        if (newValue.length() - 1 > m103871f(mutableState).length()) {
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AddKnowWordsContentKt$AddKnownWordsContent$1$1$1$1(function1, newValue, null), 3, null);
        }
        m103876k(mutableState, newValue);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m103873h(CoroutineScope coroutineScope, Function1 function1) {
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1(function1, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m103874i(Function1 function1, MutableState mutableState) {
        function1.invoke(m103871f(mutableState));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m103875j(String str, boolean z2, Function1 function1, Function1 function2, Function1 function3, Modifier modifier, int i3, Composer composer, int i4) {
        m103870e(str, z2, function1, function2, function3, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    private static final void m103876k(MutableState mutableState, String str) {
        mutableState.setValue(str);
    }
}
