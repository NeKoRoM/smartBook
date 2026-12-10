package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.res.PainterResources_androidKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p225ui.ExtensionsKt;
import com.kursx.smartbook.p225ui.LinesKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.p225ui.TextsKt;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.settings.translators.comparing.ComparingState;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Translation;", "state", "", "divider", "", "g", "(Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Translation;ZLandroidx/compose/runtime/Composer;I)V", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Landroidx/compose/ui/graphics/painter/Painter;", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/entities/Translator;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/ui/Modifier;", "modifier", "checked", "Lkotlin/Function1;", "onCheckedChange", "e", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "settings_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComparingItemKt {
    /* JADX INFO: renamed from: e */
    public static final void m107879e(final Modifier modifier, final boolean z2, final Function1 onCheckedChange, Composer composer, final int i3) {
        int i4;
        Intrinsics.m151744j(modifier, "modifier");
        Intrinsics.m151744j(onCheckedChange, "onCheckedChange");
        Composer composerMo14944y = composer.mo14944y(1186290305);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(onCheckedChange) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1186290305, i4, -1, "com.kursx.smartbook.settings.translators.comparing.view.CircleCheckBox (ComparingItem.kt:123)");
            }
            int i5 = i4 >> 3;
            IconButtonKt.m9716b(z2, onCheckedChange, OffsetKt.m5352c(modifier, 0.0f, C1840Dp.m23553h(-8), 1, null), false, null, ComposableLambdaKt.m16516e(242343056, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingItemKt$CircleCheckBox$1
                /* JADX INFO: renamed from: b */
                public final void m107886b(Composer composer2, int i6) {
                    if ((i6 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(242343056, i6, -1, "com.kursx.smartbook.settings.translators.comparing.view.CircleCheckBox.<anonymous> (ComparingItem.kt:131)");
                    }
                    ImageKt.m4091a(PainterResources_androidKt.m21596c(z2 ? R.drawable.f114247g : R.drawable.f114246f, composer2, 0), null, null, null, null, 0.0f, null, composer2, 48, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m107886b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 196608 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 24);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComparingItemKt.m107880f(modifier, z2, onCheckedChange, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m107880f(Modifier modifier, boolean z2, Function1 function1, int i3, Composer composer, int i4) {
        m107879e(modifier, z2, function1, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public static final void m107881g(final ComparingState.Translation state, final boolean z2, Composer composer, final int i3) {
        Intrinsics.m151744j(state, "state");
        Composer composerMo14944y = composer.mo14944y(-123108661);
        int i4 = (i3 & 6) == 0 ? (composerMo14944y.mo14911N(state) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-123108661, i4, -1, "com.kursx.smartbook.settings.translators.comparing.view.TranslatorsTestingItem (ComparingItem.kt:31)");
            }
            composerMo14944y.mo14936q(-1684580766);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5462h = SizeKt.m5462h(companion, 0.0f, 1, null);
            if (state.m107834a()) {
                modifierM5462h = BackgroundKt.m3852b(modifierM5462h, ColorResources_androidKt.m21586a(R.color.f114185J, composerMo14944y, 0), null, 2, null);
            }
            composerMo14944y.mo14933n();
            float f3 = 8;
            Modifier modifierM5395m = PaddingKt.m5395m(modifierM5462h, C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), C1840Dp.m23553h(16), 0.0f, 8, null);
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
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion2.m16920l(), composerMo14944y, 0);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, companion);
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
            boolean zM107834a = state.m107834a();
            composerMo14944y.mo14936q(411694613);
            boolean zMo14911N = composerMo14944y.mo14911N(state);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.settings.translators.comparing.view.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComparingItemKt.m107882h(state, ((Boolean) obj).booleanValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            m107879e(companion, zM107834a, (Function1) objMo14909L, composerMo14944y, 6);
            composerMo14944y.mo14936q(411700885);
            boolean zMo14911N2 = composerMo14944y.mo14911N(state);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.settings.translators.comparing.view.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComparingItemKt.m107883i(state);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            Modifier modifierM111051a = ExtensionsKt.m111051a(companion, (Function0) objMo14909L2, composerMo14944y, 6);
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement.m5027h(), companion2.m16919k(), composerMo14944y, 0);
            int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM111051a);
            Function0 function0M19969a3 = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5098a2, companion3.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion3.m19973e());
            Function2 function2M19970b3 = companion3.m19970b();
            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e3, companion3.m19972d());
            TextsKt.m111139e(state.getText(), null, 0L, null, TextUnitKt.m23667f(16), composerMo14944y, 24576, 14);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            int i5 = 0;
            int i6 = 4;
            Modifier modifierM5392j = PaddingKt.m5392j(BackgroundKt.m3851a(companion, ColorResources_androidKt.m21586a(R.color.f114201m, composerMo14944y, 0), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(43))), C1840Dp.m23553h(f3), C1840Dp.m23553h(4));
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(arrangement.m5026g(), companion2.m16920l(), composerMo14944y, 0);
            int iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5392j);
            Function0 function0M19969a4 = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a4);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a4 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a4, measurePolicyM5432b2, companion3.m19971c());
            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion3.m19973e());
            Function2 function2M19970b4 = companion3.m19970b();
            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            }
            Updater.m15877e(composerM15873a4, modifierM16934e4, companion3.m19972d());
            composerMo14944y.mo14936q(1945423368);
            for (Translator translator : state.getTranslators()) {
                SpacersKt.m111131c(i6, composerMo14944y, 6);
                ImageKt.m4091a(m107885k(translator, composerMo14944y, i5), translator.getId(), SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(24)), null, null, 0.0f, null, composerMo14944y, 384, 120);
                SpacersKt.m111131c(4, composerMo14944y, 6);
                i6 = 4;
                i5 = 0;
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            SpacersKt.m111133e(12, composerMo14944y, 6);
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            composerMo14944y.mo14936q(-1192667415);
            if (z2) {
                LinesKt.m111092e(composerMo14944y, 0);
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.settings.translators.comparing.view.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComparingItemKt.m107884j(state, z2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m107882h(ComparingState.Translation translation, boolean z2) {
        translation.m107837d(!translation.m107834a());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m107883i(ComparingState.Translation translation) {
        translation.m107837d(!translation.m107834a());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m107884j(ComparingState.Translation translation, boolean z2, int i3, Composer composer, int i4) {
        m107881g(translation, z2, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public static final Painter m107885k(Translator translator, Composer composer, int i3) {
        int iM110172a;
        Intrinsics.m151744j(translator, "translator");
        composer.mo14936q(212973404);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(212973404, i3, -1, "com.kursx.smartbook.settings.translators.comparing.view.translatorPainter (ComparingItem.kt:105)");
        }
        int iM110172a2 = TranslatorExtensionsKt.m110172a(translator);
        if (iM110172a2 == R.drawable.f114233N) {
            iM110172a = R.drawable.f114253m;
        } else if (iM110172a2 == com.kursx.smartbook.translation.R.drawable.f119733e) {
            iM110172a = com.kursx.smartbook.translation.R.drawable.f119730b;
        } else if (iM110172a2 == R.drawable.f114234O) {
            iM110172a = R.drawable.f114262v;
        } else if (iM110172a2 == R.drawable.f114232M) {
            iM110172a = R.drawable.f114245e;
        } else if (iM110172a2 == R.drawable.f114237R) {
            iM110172a = R.drawable.f114225F;
        } else {
            iM110172a = iM110172a2 == com.kursx.smartbook.translation.R.drawable.f119732d ? com.kursx.smartbook.translation.R.drawable.f119729a : TranslatorExtensionsKt.m110172a(translator);
        }
        Painter painterM21596c = PainterResources_androidKt.m21596c(iM110172a, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return painterM21596c;
    }
}
