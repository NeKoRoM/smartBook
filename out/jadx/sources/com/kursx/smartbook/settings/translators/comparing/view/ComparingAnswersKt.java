package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.kursx.smartbook.p225ui.FlowRowKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.p225ui.TextsKt;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.settings.translators.comparing.ComparingState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "state", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;Landroidx/compose/runtime/Composer;II)V", "settings_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComparingAnswersKt {
    /* JADX INFO: renamed from: b */
    public static final void m107872b(Modifier modifier, final ComparingState state, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        final Modifier modifier3;
        Composer composer2;
        Intrinsics.m151744j(state, "state");
        Composer composerMo14944y = composer.mo14944y(823423178);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((2 & i4) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(state) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            composer2 = composerMo14944y;
        } else {
            modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(823423178, i5, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTestingAnswers (ComparingAnswers.kt:26)");
            }
            if (state.getAnswers().isEmpty()) {
                composer2 = composerMo14944y;
            } else {
                Modifier modifierM5391i = PaddingKt.m5391i(BackgroundKt.m3852b(SizeKt.m5462h(modifier3, 0.0f, 1, null), ColorResources_androidKt.m21586a(R.color.f114207s, composerMo14944y, 0), null, 2, null), C1840Dp.m23553h(16));
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
                int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(1257457542);
                if (state.getAnswers().size() < 5) {
                    composer2 = composerMo14944y;
                    TextsKt.m111137c(StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117762h1, composerMo14944y, 0), null, 0L, null, 0L, composerMo14944y, 0, 30);
                    SpacersKt.m111133e(8, composer2, 6);
                } else {
                    composer2 = composerMo14944y;
                }
                composer2.mo14933n();
                float f3 = 4;
                FlowRowKt.m111063d(null, null, null, C1840Dp.m23553h(f3), null, C1840Dp.m23553h(f3), null, ComposableLambdaKt.m16516e(-1660626091, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingAnswersKt$TranslatorsTestingAnswers$1$1
                    /* JADX INFO: renamed from: b */
                    public final void m107874b(Composer composer3, int i7) {
                        if ((i7 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1660626091, i7, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTestingAnswers.<anonymous>.<anonymous> (ComparingAnswers.kt:44)");
                        }
                        for (ComparingState.Result result : state.getAnswers()) {
                            ComparingTipKt.m107906b(result.getTranslator(), result.getCount(), composer3, 0);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m107874b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, 12782592, 87);
                composer2.mo14926g();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComparingAnswersKt.m107873c(modifier3, state, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m107873c(Modifier modifier, ComparingState comparingState, int i3, int i4, Composer composer, int i5) {
        m107872b(modifier, comparingState, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
