package com.kursx.smartbook.known.words.view;

import androidx.compose.material3.ScaffoldKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.known.words.component.KnownWordsComponent;
import com.kursx.smartbook.p225ui.TitleBarKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a_\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;", "component", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function2;", "", "export", "showColorPicker", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/known/words/component/KnownWordsComponent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "state", "known_words_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class KnownWordsScreenKt {
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m103912b(final KnownWordsComponent component, final Function0 onBackPressed, final Function2 export, final Function0 showColorPicker, Modifier modifier, final long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(component, "component");
        Intrinsics.m151744j(onBackPressed, "onBackPressed");
        Intrinsics.m151744j(export, "export");
        Intrinsics.m151744j(showColorPicker, "showColorPicker");
        Composer composerMo14944y = composer.mo14944y(103824508);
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
            i5 |= composerMo14944y.mo14911N(onBackPressed) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(export) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(showColorPicker) ? C13781a.f101803n : 1024;
        }
        int i7 = i4 & 16;
        if (i7 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i5 |= i6;
            }
            if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(103824508, i5, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen (KnownWordsScreen.kt:25)");
                }
                Modifier modifier5 = modifier3;
                composer2 = composerMo14944y;
                ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-751104712, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.known.words.view.KnownWordsScreenKt$KnownWordsScreen$1
                    /* JADX INFO: renamed from: b */
                    public final void m103914b(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-751104712, i8, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen.<anonymous> (KnownWordsScreen.kt:30)");
                        }
                        TitleBarKt.m111143c(onBackPressed, null, StringResKt.m109986d(StringRes.learnt_words, new Object[0], composer3, 6), null, j3, composer3, 0, 10);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m103914b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(-2104080499, true, new KnownWordsScreenKt$KnownWordsScreen$2(component, modifier3, export, showColorPicker), composerMo14944y, 54), composer2, ((i5 >> 12) & 14) | 805306416 | ((i5 << 3) & 3670016), 444);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.known.words.view.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return KnownWordsScreenKt.m103913c(component, onBackPressed, export, showColorPicker, modifier4, j3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i5 |= i6;
        }
        if ((74899 & i5) == 74898) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(103824508, i5, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen (KnownWordsScreen.kt:25)");
            }
            Modifier modifier6 = modifier3;
            composer2 = composerMo14944y;
            ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-751104712, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.known.words.view.KnownWordsScreenKt$KnownWordsScreen$1
                /* JADX INFO: renamed from: b */
                public final void m103914b(Composer composer3, int i8) {
                    if ((i8 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-751104712, i8, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen.<anonymous> (KnownWordsScreen.kt:30)");
                    }
                    TitleBarKt.m111143c(onBackPressed, null, StringResKt.m109986d(StringRes.learnt_words, new Object[0], composer3, 6), null, j3, composer3, 0, 10);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103914b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(-2104080499, true, new KnownWordsScreenKt$KnownWordsScreen$2(component, modifier3, export, showColorPicker), composerMo14944y, 54), composer2, ((i5 >> 12) & 14) | 805306416 | ((i5 << 3) & 3670016), 444);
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
                ComposerKt.m15078S(103824508, i5, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen (KnownWordsScreen.kt:25)");
            }
            Modifier modifier7 = modifier3;
            composer2 = composerMo14944y;
            ScaffoldKt.m12534a(modifier3, ComposableLambdaKt.m16516e(-751104712, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.known.words.view.KnownWordsScreenKt$KnownWordsScreen$1
                /* JADX INFO: renamed from: b */
                public final void m103914b(Composer composer3, int i8) {
                    if ((i8 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-751104712, i8, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen.<anonymous> (KnownWordsScreen.kt:30)");
                    }
                    TitleBarKt.m111143c(onBackPressed, null, StringResKt.m109986d(StringRes.learnt_words, new Object[0], composer3, 6), null, j3, composer3, 0, 10);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103914b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), null, null, null, 0, j3, 0L, null, ComposableLambdaKt.m16516e(-2104080499, true, new KnownWordsScreenKt$KnownWordsScreen$2(component, modifier3, export, showColorPicker), composerMo14944y, 54), composer2, ((i5 >> 12) & 14) | 805306416 | ((i5 << 3) & 3670016), 444);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.known.words.view.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KnownWordsScreenKt.m103913c(component, onBackPressed, export, showColorPicker, modifier4, j3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m103913c(KnownWordsComponent knownWordsComponent, Function0 function0, Function2 function2, Function0 function1, Modifier modifier, long j3, int i3, int i4, Composer composer, int i5) {
        m103912b(knownWordsComponent, function0, function2, function1, modifier, j3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
