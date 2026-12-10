package com.kursx.smartbook.known.words.view;

import androidx.compose.material3.ScaffoldKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.known.words.component.AddKnownWordsComponent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "component", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "import", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "state", "known_words_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AddKnownWordsScreenKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:67:0x012f  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m103878b(final AddKnownWordsComponent component, final Function2 function2, Modifier modifier, final long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        boolean zMo14911N;
        Object objMo14909L;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(component, "component");
        Intrinsics.m151744j(function2, "import");
        Composer composerMo14944y = composer.mo14944y(-2030147918);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(component) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2030147918, i5, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsScreen (AddKnownWordsScreen.kt:28)");
                }
                Unit unit = Unit.f175455a;
                composerMo14944y.mo14936q(1084618757);
                zMo14911N = composerMo14944y.mo14911N(component);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(component, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                EffectsKt.m15220e(unit, (Function2) objMo14909L, composerMo14944y, 6);
                Modifier modifier5 = modifier3;
                composer2 = composerMo14944y;
                ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-1935215250, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$2(component, j3), composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(1006543427, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$3(component, function2, modifier3), composerMo14944y, 54), composer2, ((i5 >> 6) & 14) | 805306416 | ((i5 << 9) & 3670016), 444);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.known.words.view.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AddKnownWordsScreenKt.m103879c(component, function2, modifier4, j3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i5 & 1171) == 1170) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2030147918, i5, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsScreen (AddKnownWordsScreen.kt:28)");
            }
            Unit unit2 = Unit.f175455a;
            composerMo14944y.mo14936q(1084618757);
            zMo14911N = composerMo14944y.mo14911N(component);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L = new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(component, null);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(component, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit2, (Function2) objMo14909L, composerMo14944y, 6);
            Modifier modifier6 = modifier3;
            composer2 = composerMo14944y;
            ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-1935215250, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$2(component, j3), composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(1006543427, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$3(component, function2, modifier3), composerMo14944y, 54), composer2, ((i5 >> 6) & 14) | 805306416 | ((i5 << 9) & 3670016), 444);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2030147918, i5, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsScreen (AddKnownWordsScreen.kt:28)");
            }
            Unit unit3 = Unit.f175455a;
            composerMo14944y.mo14936q(1084618757);
            zMo14911N = composerMo14944y.mo14911N(component);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L = new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(component, null);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(component, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit3, (Function2) objMo14909L, composerMo14944y, 6);
            Modifier modifier7 = modifier3;
            composer2 = composerMo14944y;
            ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-1935215250, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$2(component, j3), composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(1006543427, true, new AddKnownWordsScreenKt$AddKnownWordsScreen$3(component, function2, modifier3), composerMo14944y, 54), composer2, ((i5 >> 6) & 14) | 805306416 | ((i5 << 9) & 3670016), 444);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.known.words.view.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddKnownWordsScreenKt.m103879c(component, function2, modifier4, j3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m103879c(AddKnownWordsComponent addKnownWordsComponent, Function2 function2, Modifier modifier, long j3, int i3, int i4, Composer composer, int i5) {
        m103878b(addKnownWordsComponent, function2, modifier, j3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
