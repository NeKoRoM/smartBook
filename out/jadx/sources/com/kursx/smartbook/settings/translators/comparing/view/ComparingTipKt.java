package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.p225ui.TextsKt;
import com.kursx.smartbook.res.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Translator;", "translator", "", "count", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/Translator;ILandroidx/compose/runtime/Composer;I)V", "settings_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComparingTipKt {
    /* JADX INFO: renamed from: b */
    public static final void m107906b(final Translator translator, final int i3, Composer composer, final int i4) {
        int i5;
        Intrinsics.m151744j(translator, "translator");
        Composer composerMo14944y = composer.mo14944y(1798522474);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(translator) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1798522474, i5, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorTip (ComparingTip.kt:22)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5392j = PaddingKt.m5392j(BackgroundKt.m3851a(companion, ColorResources_androidKt.m21586a(R.color.f114181F, composerMo14944y, 0), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(43))), C1840Dp.m23553h(12), C1840Dp.m23553h(4));
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5392j);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            ImageKt.m4091a(ComparingItemKt.m107885k(translator, composerMo14944y, i5 & 14), translator.getId(), SizeKt.m5474t(companion, C1840Dp.m23553h(24)), null, null, 0.0f, null, composerMo14944y, 384, 120);
            SpacersKt.m111131c(4, composerMo14944y, 6);
            TextsKt.m111139e(String.valueOf(i3), PaddingKt.m5395m(companion, 0.0f, C1840Dp.m23553h(1), 0.0f, 0.0f, 13, null), 0L, null, 0L, composerMo14944y, 48, 28);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComparingTipKt.m107907c(translator, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m107907c(Translator translator, int i3, int i4, Composer composer, int i5) {
        m107906b(translator, i3, composer, RecomposeScopeImplKt.m15433a(i4 | 1));
        return Unit.f175455a;
    }
}
