package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.AlphaKt;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.draw.ScaleKt;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$indicatorFactory$1 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class C16096xc85a562f implements Function3<Integer, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ float f121289b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ float f121290c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ PagesState f121291d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Shape f121292f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ long f121293g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ long f121294h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ float f121295i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function1 f121296j;

    C16096xc85a562f(float f3, float f4, PagesState pagesState, Shape shape, long j3, long j4, float f5, Function1 function1) {
        this.f121289b = f3;
        this.f121290c = f4;
        this.f121291d = pagesState;
        this.f121292f = shape;
        this.f121293g = j3;
        this.f121294h = j4;
        this.f121295i = f5;
        this.f121296j = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111083f(Function1 function1, int i3) {
        function1.invoke(Integer.valueOf(i3));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m111084c(final int i3, Composer composer, int i4) {
        int i5;
        if ((i4 & 6) == 0) {
            i5 = i4 | (composer.mo14940u(i3) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i5 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-918215407, i5, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:61)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5393k(companion, this.f121289b, 0.0f, 2, null), this.f121290c);
        PagesState pagesState = this.f121291d;
        Shape shape = this.f121292f;
        long j3 = this.f121293g;
        long j4 = this.f121294h;
        float f3 = this.f121295i;
        final Function1 function1 = this.f121296j;
        Alignment.Companion companion2 = Alignment.INSTANCE;
        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifierM5474t);
        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion3.m19969a();
        int i6 = i5;
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.getInserting()) {
            composer.mo14915R(function0M19969a);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
        Function2 function2M19970b = companion3.m19970b();
        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
        Modifier modifierM3852b = BackgroundKt.m3852b(AlphaKt.m17106a(ClipKt.m17131a(ScaleKt.m17166a(BoxScopeInstance.f7298a.mo5089a(SizeKt.m5460f(companion, 0.0f, 1, null), companion2.m16913e()), pagesState.m111119f(i3)), shape), pagesState.m111114a(i3)), ColorKt.m17854h(j3, j4, pagesState.m111115b(i3, f3)), null, 2, null);
        composer.mo14936q(-821066181);
        boolean zMo14935p = composer.mo14935p(function1) | ((i6 & 14) == 4);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C16096xc85a562f.m111083f(function1, i3);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        BoxKt.m5073a(ClickableKt.m3948d(modifierM3852b, false, null, null, (Function0) objMo14909L, 7, null), composer, 0);
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m111084c(((Number) obj).intValue(), (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
