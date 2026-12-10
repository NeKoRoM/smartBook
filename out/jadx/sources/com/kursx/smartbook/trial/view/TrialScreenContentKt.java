package com.kursx.smartbook.trial.view;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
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
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.DragHandleKt;
import com.kursx.smartbook.p225ui.Extensions_androidKt;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.trial.TrialStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u001aK\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStore$State;", "state", "Lkotlin/Function0;", "", "onClickActivate", "onClickStore", "onClickClose", "Landroidx/compose/ui/Modifier;", "modifier", "c", "(Lcom/kursx/smartbook/trial/TrialStore$State;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "", "lastClickTimeMillis", "trial_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrialScreenContentKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0387  */
    /* JADX WARN: Code duplicated, block: B:103:0x038d  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:108:0x0408  */
    /* JADX WARN: Code duplicated, block: B:109:0x0436  */
    /* JADX WARN: Code duplicated, block: B:110:0x044a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0477  */
    /* JADX WARN: Code duplicated, block: B:112:0x048a  */
    /* JADX WARN: Code duplicated, block: B:113:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x0518  */
    /* JADX WARN: Code duplicated, block: B:118:0x0521  */
    /* JADX WARN: Code duplicated, block: B:119:0x053c  */
    /* JADX WARN: Code duplicated, block: B:122:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x010e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0290  */
    /* JADX WARN: Code duplicated, block: B:94:0x033b  */
    /* JADX WARN: Code duplicated, block: B:97:0x037c  */
    /* JADX WARN: Code duplicated, block: B:98:0x037f  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x03c6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0408, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x044a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x048a, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static final void m110970c(final TrialStore.State state, final Function0 onClickActivate, final Function0 onClickStore, final Function0 onClickClose, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int i6;
        Modifier.Companion companion;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        float f3;
        Composer composer2;
        Modifier modifier4;
        int i7;
        final Modifier modifier5;
        Object objMo14909L;
        Composer.Companion companion2;
        final MutableLongState mutableLongState;
        boolean z2;
        Object objMo14909L2;
        String strM109986d;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(onClickActivate, "onClickActivate");
        Intrinsics.m151744j(onClickStore, "onClickStore");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        Composer composerMo14944y = composer.mo14944y(-1102179069);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(state) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickActivate) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickStore) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickClose) ? C13781a.f101803n : 1024;
        }
        int i8 = i4 & 16;
        if (i8 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1102179069, i5, -1, "com.kursx.smartbook.trial.view.TrialScreenContent (TrialScreenContent.kt:42)");
                }
                Alignment.Companion companion3 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g = companion3.m16915g();
                Arrangement.Vertical verticalM5020a = Arrangement.f7231a.m5020a();
                Modifier modifierM5462h = SizeKt.m5462h(modifier3, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5020a, horizontalM16915g, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h);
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion4.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                function2M19970b = companion4.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                i6 = i5;
                DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
                companion = Modifier.INSTANCE;
                Modifier modifierM5462h2 = SizeKt.m5462h(companion, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h2);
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                function2M19970b2 = companion4.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                VectorPainter vectorPainterM19039h = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close, composerMo14944y, 6), composerMo14944y, 0);
                String strM109986d2 = StringResKt.m109986d(StringRes.close, new Object[0], composerMo14944y, 6);
                f3 = 16;
                Modifier modifierM5474t = SizeKt.m5474t(ClickableKt.m3948d(PaddingKt.m5395m(boxScopeInstance.mo5089a(companion, companion3.m16922n()), 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), false, null, null, onClickClose, 7, null), C1840Dp.m23553h(24));
                int i9 = VectorPainter.f27333n;
                ImageKt.m4091a(vectorPainterM19039h, strM109986d2, modifierM5474t, null, null, 0.0f, null, composerMo14944y, i9, 120);
                int i10 = i9 | 48;
                composer2 = composerMo14944y;
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_subscription, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(PaddingKt.m5391i(boxScopeInstance.mo5089a(companion, companion3.m16913e()), C1840Dp.m23553h(f3)), C1840Dp.m23553h(48)), null, null, 0.0f, null, composer2, i10, 120);
                composer2.mo14926g();
                if (state instanceof TrialStore.State.Initial) {
                    composer2.mo14936q(-521816951);
                    String strM109986d3 = StringResKt.m109986d(StringRes.next_translator_warning, new Object[0], composer2, 6);
                    Modifier modifierM5393k = PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null);
                    long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                    FontWeight.Companion companion5 = FontWeight.INSTANCE;
                    TextKt.m13179c(strM109986d3, modifierM5393k, strongGrayTextColor, TextUnitKt.m23667f(18), null, companion5.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(21), 0, false, 0, 0, null, null, composer2, 199728, 6, 130000);
                    SpacersKt.m111133e(16, composer2, 6);
                    modifier4 = modifier3;
                    ButtonsKt.m110998j(StringResKt.m109986d(StringRes.store, new Object[0], composer2, 6), PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null), onClickStore, composer2, (i6 & 896) | 48, 0);
                    SpacersKt.m111133e(16, composer2, 6);
                    composer2.mo14936q(2061400584);
                    objMo14909L = composer2.mo14909L();
                    companion2 = Composer.INSTANCE;
                    if (objMo14909L == companion2.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composer2.mo14902E(objMo14909L);
                    }
                    mutableLongState = (MutableLongState) objMo14909L;
                    composer2.mo14933n();
                    String strM109986d4 = StringResKt.m109986d(StringRes.activate_day_subscription, new Object[0], composer2, 6);
                    long themeColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    Modifier modifierM5393k2 = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                    composer2.mo14936q(2061412677);
                    if ((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L2 = composer2.mo14909L();
                    if (z2 || objMo14909L2 == companion2.m14946a()) {
                        objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TrialScreenContentKt.m110973f(onClickActivate, mutableLongState);
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    composer2.mo14933n();
                    ButtonsKt.m110996h(strM109986d4, modifierM5393k2, false, themeColor, 0L, null, null, (Function0) objMo14909L2, composer2, 48, 116);
                    switch (((TrialStore.State.Initial) state).getDescriptionType()) {
                        case 1:
                            composer2.mo14936q(2061424014);
                            strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 2:
                            composer2.mo14936q(2061426590);
                            strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 3:
                            composer2.mo14936q(2061430608);
                            strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 4:
                            composer2.mo14936q(2061433246);
                            strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 5:
                            composer2.mo14936q(2061437264);
                            strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 6:
                            composer2.mo14936q(2061439902);
                            strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        case 7:
                            composer2.mo14936q(2061443920);
                            strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                        default:
                            composer2.mo14936q(2061446652);
                            strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                            composer2.mo14933n();
                            break;
                    }
                    i7 = 6;
                    TextKt.m13179c(strM109986d, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), TextUnitKt.m23667f(12), null, companion5.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                    composer2.mo14933n();
                } else {
                    modifier4 = modifier3;
                    i7 = 6;
                    if (state instanceof TrialStore.State.Loading) {
                        composer2.mo14936q(-519253654);
                        ProgressIndicatorKt.m12410d(null, 0L, 0.0f, 0L, 0, composer2, 0, 31);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-519163692);
                        TextKt.m13179c(StringResKt.m109986d(StringRes.subscription_acivated, new Object[0], composer2, 6), PaddingKt.m5391i(companion, C1840Dp.m23553h(f3)), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(20), null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                        composer2.mo14933n();
                    }
                }
                SpacersKt.m111133e(8, composer2, i7);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
            } else {
                composerMo14944y.mo14930k();
                modifier5 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.trial.view.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TrialScreenContentKt.m110974g(state, onClickActivate, onClickStore, onClickClose, modifier5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) == 9362) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1102179069, i5, -1, "com.kursx.smartbook.trial.view.TrialScreenContent (TrialScreenContent.kt:42)");
            }
            Alignment.Companion companion6 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g2 = companion6.m16915g();
            Arrangement.Vertical verticalM5020a2 = Arrangement.f7231a.m5020a();
            Modifier modifierM5462h3 = SizeKt.m5462h(modifier3, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(verticalM5020a2, horizontalM16915g2, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h3);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            function0M19969a = companion7.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion7.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion7.m19973e());
            function2M19970b = companion7.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion7.m19972d());
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            i6 = i5;
            DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
            companion = Modifier.INSTANCE;
            Modifier modifierM5462h4 = SizeKt.m5462h(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion6.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h4);
            function0M19969a2 = companion7.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion7.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion7.m19973e());
            function2M19970b2 = companion7.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e4, companion7.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            VectorPainter vectorPainterM19039h2 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close, composerMo14944y, 6), composerMo14944y, 0);
            String strM109986d5 = StringResKt.m109986d(StringRes.close, new Object[0], composerMo14944y, 6);
            f3 = 16;
            Modifier modifierM5474t2 = SizeKt.m5474t(ClickableKt.m3948d(PaddingKt.m5395m(boxScopeInstance2.mo5089a(companion, companion6.m16922n()), 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), false, null, null, onClickClose, 7, null), C1840Dp.m23553h(24));
            int i11 = VectorPainter.f27333n;
            ImageKt.m4091a(vectorPainterM19039h2, strM109986d5, modifierM5474t2, null, null, 0.0f, null, composerMo14944y, i11, 120);
            int i12 = i11 | 48;
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_subscription, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(PaddingKt.m5391i(boxScopeInstance2.mo5089a(companion, companion6.m16913e()), C1840Dp.m23553h(f3)), C1840Dp.m23553h(48)), null, null, 0.0f, null, composer2, i12, 120);
            composer2.mo14926g();
            if (state instanceof TrialStore.State.Initial) {
                composer2.mo14936q(-521816951);
                String strM109986d6 = StringResKt.m109986d(StringRes.next_translator_warning, new Object[0], composer2, 6);
                Modifier modifierM5393k3 = PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null);
                long strongGrayTextColor2 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion8 = FontWeight.INSTANCE;
                TextKt.m13179c(strM109986d6, modifierM5393k3, strongGrayTextColor2, TextUnitKt.m23667f(18), null, companion8.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(21), 0, false, 0, 0, null, null, composer2, 199728, 6, 130000);
                SpacersKt.m111133e(16, composer2, 6);
                modifier4 = modifier3;
                ButtonsKt.m110998j(StringResKt.m109986d(StringRes.store, new Object[0], composer2, 6), PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null), onClickStore, composer2, (i6 & 896) | 48, 0);
                SpacersKt.m111133e(16, composer2, 6);
                composer2.mo14936q(2061400584);
                objMo14909L = composer2.mo14909L();
                companion2 = Composer.INSTANCE;
                if (objMo14909L == companion2.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composer2.mo14902E(objMo14909L);
                }
                mutableLongState = (MutableLongState) objMo14909L;
                composer2.mo14933n();
                String strM109986d7 = StringResKt.m109986d(StringRes.activate_day_subscription, new Object[0], composer2, 6);
                long themeColor2 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                Modifier modifierM5393k4 = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                composer2.mo14936q(2061412677);
                if ((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composer2.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TrialScreenContentKt.m110973f(onClickActivate, mutableLongState);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TrialScreenContentKt.m110973f(onClickActivate, mutableLongState);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                }
                composer2.mo14933n();
                ButtonsKt.m110996h(strM109986d7, modifierM5393k4, false, themeColor2, 0L, null, null, (Function0) objMo14909L2, composer2, 48, 116);
                switch (((TrialStore.State.Initial) state).getDescriptionType()) {
                    case 1:
                        composer2.mo14936q(2061424014);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 2:
                        composer2.mo14936q(2061426590);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 3:
                        composer2.mo14936q(2061430608);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 4:
                        composer2.mo14936q(2061433246);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 5:
                        composer2.mo14936q(2061437264);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 6:
                        composer2.mo14936q(2061439902);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 7:
                        composer2.mo14936q(2061443920);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    default:
                        composer2.mo14936q(2061446652);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                }
                i7 = 6;
                TextKt.m13179c(strM109986d, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), TextUnitKt.m23667f(12), null, companion8.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                composer2.mo14933n();
            } else {
                modifier4 = modifier3;
                i7 = 6;
                if (state instanceof TrialStore.State.Loading) {
                    composer2.mo14936q(-519253654);
                    ProgressIndicatorKt.m12410d(null, 0L, 0.0f, 0L, 0, composer2, 0, 31);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-519163692);
                    TextKt.m13179c(StringResKt.m109986d(StringRes.subscription_acivated, new Object[0], composer2, 6), PaddingKt.m5391i(companion, C1840Dp.m23553h(f3)), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(20), null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                    composer2.mo14933n();
                }
            }
            SpacersKt.m111133e(8, composer2, i7);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1102179069, i5, -1, "com.kursx.smartbook.trial.view.TrialScreenContent (TrialScreenContent.kt:42)");
            }
            Alignment.Companion companion9 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g3 = companion9.m16915g();
            Arrangement.Vertical verticalM5020a3 = Arrangement.f7231a.m5020a();
            Modifier modifierM5462h5 = SizeKt.m5462h(modifier3, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(verticalM5020a3, horizontalM16915g3, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h5);
            ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
            function0M19969a = companion10.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion10.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion10.m19973e());
            function2M19970b = companion10.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion10.m19972d());
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            i6 = i5;
            DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
            companion = Modifier.INSTANCE;
            Modifier modifierM5462h6 = SizeKt.m5462h(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion9.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h6);
            function0M19969a2 = companion10.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion10.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion10.m19973e());
            function2M19970b2 = companion10.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e6, companion10.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            VectorPainter vectorPainterM19039h3 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close, composerMo14944y, 6), composerMo14944y, 0);
            String strM109986d8 = StringResKt.m109986d(StringRes.close, new Object[0], composerMo14944y, 6);
            f3 = 16;
            Modifier modifierM5474t3 = SizeKt.m5474t(ClickableKt.m3948d(PaddingKt.m5395m(boxScopeInstance3.mo5089a(companion, companion9.m16922n()), 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), false, null, null, onClickClose, 7, null), C1840Dp.m23553h(24));
            int i13 = VectorPainter.f27333n;
            ImageKt.m4091a(vectorPainterM19039h3, strM109986d8, modifierM5474t3, null, null, 0.0f, null, composerMo14944y, i13, 120);
            int i14 = i13 | 48;
            composer2 = composerMo14944y;
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_subscription, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(PaddingKt.m5391i(boxScopeInstance3.mo5089a(companion, companion9.m16913e()), C1840Dp.m23553h(f3)), C1840Dp.m23553h(48)), null, null, 0.0f, null, composer2, i14, 120);
            composer2.mo14926g();
            if (state instanceof TrialStore.State.Initial) {
                composer2.mo14936q(-521816951);
                String strM109986d9 = StringResKt.m109986d(StringRes.next_translator_warning, new Object[0], composer2, 6);
                Modifier modifierM5393k5 = PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null);
                long strongGrayTextColor3 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion11 = FontWeight.INSTANCE;
                TextKt.m13179c(strM109986d9, modifierM5393k5, strongGrayTextColor3, TextUnitKt.m23667f(18), null, companion11.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(21), 0, false, 0, 0, null, null, composer2, 199728, 6, 130000);
                SpacersKt.m111133e(16, composer2, 6);
                modifier4 = modifier3;
                ButtonsKt.m110998j(StringResKt.m109986d(StringRes.store, new Object[0], composer2, 6), PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null), onClickStore, composer2, (i6 & 896) | 48, 0);
                SpacersKt.m111133e(16, composer2, 6);
                composer2.mo14936q(2061400584);
                objMo14909L = composer2.mo14909L();
                companion2 = Composer.INSTANCE;
                if (objMo14909L == companion2.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composer2.mo14902E(objMo14909L);
                }
                mutableLongState = (MutableLongState) objMo14909L;
                composer2.mo14933n();
                String strM109986d10 = StringResKt.m109986d(StringRes.activate_day_subscription, new Object[0], composer2, 6);
                long themeColor3 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                Modifier modifierM5393k6 = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                composer2.mo14936q(2061412677);
                if ((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L2 = composer2.mo14909L();
                if (z2) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TrialScreenContentKt.m110973f(onClickActivate, mutableLongState);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TrialScreenContentKt.m110973f(onClickActivate, mutableLongState);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                }
                composer2.mo14933n();
                ButtonsKt.m110996h(strM109986d10, modifierM5393k6, false, themeColor3, 0L, null, null, (Function0) objMo14909L2, composer2, 48, 116);
                switch (((TrialStore.State.Initial) state).getDescriptionType()) {
                    case 1:
                        composer2.mo14936q(2061424014);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 2:
                        composer2.mo14936q(2061426590);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 3:
                        composer2.mo14936q(2061430608);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_1, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 4:
                        composer2.mo14936q(2061433246);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 5:
                        composer2.mo14936q(2061437264);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_2, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 6:
                        composer2.mo14936q(2061439902);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    case 7:
                        composer2.mo14936q(2061443920);
                        strM109986d = StringResKt.m109986d(StringRes.dayly_trial_description_3, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                    default:
                        composer2.mo14936q(2061446652);
                        strM109986d = StringResKt.m109986d(StringRes.for_free, new Object[0], composer2, 6) + "!!! " + StringResKt.m109986d(StringRes.dayly_trial_description, new Object[0], composer2, 6);
                        composer2.mo14933n();
                        break;
                }
                i7 = 6;
                TextKt.m13179c(strM109986d, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), TextUnitKt.m23667f(12), null, companion11.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                composer2.mo14933n();
            } else {
                modifier4 = modifier3;
                i7 = 6;
                if (state instanceof TrialStore.State.Loading) {
                    composer2.mo14936q(-519253654);
                    ProgressIndicatorKt.m12410d(null, 0L, 0.0f, 0L, 0, composer2, 0, 31);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-519163692);
                    TextKt.m13179c(StringResKt.m109986d(StringRes.subscription_acivated, new Object[0], composer2, 6), PaddingKt.m5391i(companion, C1840Dp.m23553h(f3)), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(20), null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 199728, 0, 131024);
                    composer2.mo14933n();
                }
            }
            SpacersKt.m111133e(8, composer2, i7);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.trial.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TrialScreenContentKt.m110974g(state, onClickActivate, onClickStore, onClickClose, modifier5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    private static final long m110971d(MutableLongState mutableLongState) {
        return mutableLongState.mo15284e();
    }

    /* JADX INFO: renamed from: e */
    private static final void m110972e(MutableLongState mutableLongState, long j3) {
        mutableLongState.mo15329r(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m110973f(Function0 function0, MutableLongState mutableLongState) {
        if (Extensions_androidKt.m111058a() - m110971d(mutableLongState) > 500) {
            m110972e(mutableLongState, Extensions_androidKt.m111058a());
            function0.invoke();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m110974g(TrialStore.State state, Function0 function0, Function0 function1, Function0 function2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m110970c(state, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
