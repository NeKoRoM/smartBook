package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.SheetState;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ModalBottomSheetContainerKt$ModalBottomSheetContainer$2 implements Function3<ColumnScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function3 f121319b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CoroutineScope f121320c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ SheetState f121321d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Function0 f121322f;

    ModalBottomSheetContainerKt$ModalBottomSheetContainer$2(Function3 function3, CoroutineScope coroutineScope, SheetState sheetState, Function0 function0) {
        this.f121319b = function3;
        this.f121320c = coroutineScope;
        this.f121321d = sheetState;
        this.f121322f = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111102f(CoroutineScope coroutineScope, SheetState sheetState, Function0 function0) {
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1(sheetState, function0, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m111103c(ColumnScope ModalBottomSheet, Composer composer, int i3) {
        Intrinsics.m151744j(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((i3 & 17) == 16 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-613403575, i3, -1, "com.kursx.smartbook.ui.ModalBottomSheetContainer.<anonymous> (ModalBottomSheetContainer.kt:39)");
        }
        Function3 function3 = this.f121319b;
        final CoroutineScope coroutineScope = this.f121320c;
        final SheetState sheetState = this.f121321d;
        final Function0 function0 = this.f121322f;
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, companion);
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion2.m19969a();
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
        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
        Function2 function2M19970b = companion2.m19970b();
        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
        composer.mo14936q(1047965847);
        boolean zMo14911N = composer.mo14911N(coroutineScope) | composer.mo14935p(sheetState) | composer.mo14935p(function0);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ModalBottomSheetContainerKt$ModalBottomSheetContainer$2.m111102f(coroutineScope, sheetState, function0);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        function3.invoke((Function0) objMo14909L, composer, 0);
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m111103c((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
