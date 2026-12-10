package com.kursx.smartbook.faq.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.faq.FaqComponent;
import com.kursx.smartbook.faq.FaqStore;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aq\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqComponent;", "component", "Lkotlin/Function0;", "", "closeScreen", "showAbout", "showSupport", "Lkotlin/Function1;", "", "openUrl", "openMail", "openTelegram", "l", "(Lcom/kursx/smartbook/faq/FaqComponent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/kursx/smartbook/faq/FaqStore$State;", "state", "faq_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqScreenKt {
    /* JADX INFO: renamed from: l */
    public static final void m102899l(final FaqComponent component, final Function0 closeScreen, final Function0 showAbout, final Function0 showSupport, final Function1 openUrl, final Function0 openMail, final Function0 openTelegram, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        int i5;
        int i6;
        Intrinsics.m151744j(component, "component");
        Intrinsics.m151744j(closeScreen, "closeScreen");
        Intrinsics.m151744j(showAbout, "showAbout");
        Intrinsics.m151744j(showSupport, "showSupport");
        Intrinsics.m151744j(openUrl, "openUrl");
        Intrinsics.m151744j(openMail, "openMail");
        Intrinsics.m151744j(openTelegram, "openTelegram");
        Composer composerMo14944y = composer.mo14944y(-242333083);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(component) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(closeScreen) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(showAbout) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(showSupport) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(openUrl) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(openMail) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(openTelegram) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((599187 & i4) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-242333083, i4, -1, "com.kursx.smartbook.faq.view.FaqScreen (FaqScreen.kt:25)");
            }
            Unit unit = Unit.f175455a;
            composerMo14944y.mo14936q(421687764);
            boolean zMo14911N = composerMo14944y.mo14911N(component) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((458752 & i4) == 131072) | ((i4 & 3670016) == 1048576);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                composer2 = composerMo14944y;
                i5 = 0;
                i6 = 1;
                FaqScreenKt$FaqScreen$1$1 faqScreenKt$FaqScreen$1$1 = new FaqScreenKt$FaqScreen$1$1(component, closeScreen, showAbout, showSupport, openUrl, openMail, openTelegram, null);
                composer2.mo14902E(faqScreenKt$FaqScreen$1$1);
                objMo14909L = faqScreenKt$FaqScreen$1$1;
            } else {
                composer2 = composerMo14944y;
                i5 = 0;
                i6 = 1;
            }
            composer2.mo14933n();
            EffectsKt.m15220e(unit, (Function2) objMo14909L, composer2, 6);
            FaqStore.State stateM102900m = m102900m(SnapshotStateKt.m15819b(component.getState(), null, composer2, i5, i6));
            if (!(stateM102900m instanceof FaqStore.State.About)) {
                if (stateM102900m instanceof FaqStore.State.Faq) {
                    FaqStore.State.Faq faq = (FaqStore.State.Faq) stateM102900m;
                    composer2.mo14936q(421710859);
                    boolean zMo14911N2 = composer2.mo14911N(component);
                    Object objMo14909L2 = composer2.mo14909L();
                    if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.faq.view.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102908u(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    Function0 function0 = (Function0) objMo14909L2;
                    composer2.mo14933n();
                    composer2.mo14936q(421713484);
                    boolean zMo14911N3 = composer2.mo14911N(component);
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.faq.view.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102909v(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function0 function1 = (Function0) objMo14909L3;
                    composer2.mo14933n();
                    composer2.mo14936q(421716173);
                    boolean zMo14911N4 = composer2.mo14911N(component);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14911N4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.faq.view.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102910w(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    Function0 function2 = (Function0) objMo14909L4;
                    composer2.mo14933n();
                    composer2.mo14936q(421718926);
                    boolean zMo14911N5 = composer2.mo14911N(component);
                    Object objMo14909L5 = composer2.mo14909L();
                    if (zMo14911N5 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function0() { // from class: com.kursx.smartbook.faq.view.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102911x(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Function0 function3 = (Function0) objMo14909L5;
                    composer2.mo14933n();
                    composer2.mo14936q(421721578);
                    boolean zMo14911N6 = composer2.mo14911N(component);
                    Object objMo14909L6 = composer2.mo14909L();
                    if (zMo14911N6 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function0() { // from class: com.kursx.smartbook.faq.view.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102901n(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L6);
                    }
                    Function0 function4 = (Function0) objMo14909L6;
                    composer2.mo14933n();
                    composer2.mo14936q(421724172);
                    boolean zMo14911N7 = composer2.mo14911N(component);
                    Object objMo14909L7 = composer2.mo14909L();
                    if (zMo14911N7 || objMo14909L7 == Composer.INSTANCE.m14946a()) {
                        objMo14909L7 = new Function0() { // from class: com.kursx.smartbook.faq.view.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102902o(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L7);
                    }
                    Function0 function5 = (Function0) objMo14909L7;
                    composer2.mo14933n();
                    composer2.mo14936q(421726960);
                    boolean zMo14911N8 = composer2.mo14911N(component);
                    Object objMo14909L8 = composer2.mo14909L();
                    if (zMo14911N8 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                        objMo14909L8 = new Function0() { // from class: com.kursx.smartbook.faq.view.l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102903p(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L8);
                    }
                    Function0 function6 = (Function0) objMo14909L8;
                    composer2.mo14933n();
                    composer2.mo14936q(421729806);
                    boolean zMo14911N9 = composer2.mo14911N(component);
                    Object objMo14909L9 = composer2.mo14909L();
                    if (zMo14911N9 || objMo14909L9 == Composer.INSTANCE.m14946a()) {
                        objMo14909L9 = new Function0() { // from class: com.kursx.smartbook.faq.view.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102904q(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L9);
                    }
                    Function0 function7 = (Function0) objMo14909L9;
                    composer2.mo14933n();
                    composer2.mo14936q(421732359);
                    boolean zMo14911N10 = composer2.mo14911N(component);
                    Object objMo14909L10 = composer2.mo14909L();
                    if (zMo14911N10 || objMo14909L10 == Composer.INSTANCE.m14946a()) {
                        objMo14909L10 = new Function0() { // from class: com.kursx.smartbook.faq.view.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenKt.m102905r(component);
                            }
                        };
                        composer2.mo14902E(objMo14909L10);
                    }
                    Function0 function8 = (Function0) objMo14909L10;
                    composer2.mo14933n();
                    composer2.mo14936q(421734765);
                    boolean zMo14911N11 = composer2.mo14911N(component);
                    Object objMo14909L11 = composer2.mo14909L();
                    if (zMo14911N11 || objMo14909L11 == Composer.INSTANCE.m14946a()) {
                        objMo14909L11 = new Function1() { // from class: com.kursx.smartbook.faq.view.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FaqScreenKt.m102906s(component, (String) obj);
                            }
                        };
                        composer2.mo14902E(objMo14909L11);
                    }
                    composer2.mo14933n();
                    float f3 = 16;
                    FaqScreenContentKt.m102867d(faq, function0, function1, function2, function3, function4, function5, function6, function7, function8, (Function1) objMo14909L11, BackgroundKt.m3851a(Modifier.INSTANCE, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, 0.0f, 12, null)), composer2, 0, 0, 0);
                } else if (!(stateM102900m instanceof FaqStore.State.Support)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.faq.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FaqScreenKt.m102907t(component, closeScreen, showAbout, showSupport, openUrl, openMail, openTelegram, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    private static final FaqStore.State m102900m(State state) {
        return (FaqStore.State) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m102901n(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.OpenMail.f109444a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m102902o(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.OpenReddit.f109445a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m102903p(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.OpenGooglePlay.f109443a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m102904q(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.OpenTelegram.f109446a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m102905r(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.OpenX.f109448a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m102906s(FaqComponent faqComponent, String it) {
        Intrinsics.m151744j(it, "it");
        faqComponent.m102824h(new FaqStore.Intent.OpenUrl(it));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m102907t(FaqComponent faqComponent, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function0 function4, Function0 function5, int i3, Composer composer, int i4) {
        m102899l(faqComponent, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m102908u(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.ShowAbout.f109449a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m102909v(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.ShowPolicy.f109451a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Unit m102910w(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.ShowSupport.f109452a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m102911x(FaqComponent faqComponent) {
        faqComponent.m102824h(FaqStore.Intent.ShowFeedback.f109450a);
        return Unit.f175455a;
    }
}
