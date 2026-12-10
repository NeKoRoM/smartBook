package com.kursx.smartbook.trial;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.kursx.smartbook.trial.view.TrialScreenContentKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.kursx.smartbook.trial.ComposableSingletons$TrialScreenPreviewKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ComposableSingletons$TrialScreenPreviewKt$lambda1$1 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    public static final ComposableSingletons$TrialScreenPreviewKt$lambda1$1 f121066b = new ComposableSingletons$TrialScreenPreviewKt$lambda1$1();

    ComposableSingletons$TrialScreenPreviewKt$lambda1$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m110875h() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110876i() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m110877k() {
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public final void m110878g(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(777673439, i3, -1, "com.kursx.smartbook.trial.ComposableSingletons$TrialScreenPreviewKt.lambda-1.<anonymous> (TrialScreenPreview.kt:13)");
        }
        TrialStore.State.Initial initial = new TrialStore.State.Initial(0);
        composer.mo14936q(-1943466946);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.trial.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$TrialScreenPreviewKt$lambda1$1.m110875h();
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function0 function0 = (Function0) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(-1943465954);
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$TrialScreenPreviewKt$lambda1$1.m110876i();
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function0 function1 = (Function0) objMo14909L2;
        composer.mo14933n();
        composer.mo14936q(-1943464962);
        Object objMo14909L3 = composer.mo14909L();
        if (objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.trial.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$TrialScreenPreviewKt$lambda1$1.m110877k();
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        composer.mo14933n();
        TrialScreenContentKt.m110970c(initial, function0, function1, (Function0) objMo14909L3, null, composer, 3504, 16);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m110878g((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
