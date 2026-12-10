package com.kursx.smartbook.p225ui;

import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"", "nightMode", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/kursx/smartbook/ui/Colors;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "f", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalColors", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SmartBookThemeKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f121381a = CompositionLocalKt.m15174g(new Function0() { // from class: com.kursx.smartbook.ui.d0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SmartBookThemeKt.m111123c();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Colors m111123c() {
        return new Colors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 2047, null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m111124d(final boolean z2, final Function2 content, Composer composer, final int i3) {
        int i4;
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-2089304583);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(content) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2089304583, i4, -1, "com.kursx.smartbook.ui.SmartBookTheme (SmartBookTheme.kt:16)");
            }
            CompositionLocalKt.m15169b(f121381a.m15383d(z2 ? new NightColors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null) : new Colors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 2047, null)), ComposableLambdaKt.m16516e(1000510137, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.SmartBookThemeKt$SmartBookTheme$1
                /* JADX INFO: renamed from: b */
                public final void m111127b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1000510137, i5, -1, "com.kursx.smartbook.ui.SmartBookTheme.<anonymous> (SmartBookTheme.kt:21)");
                    }
                    final Function2 function2 = content;
                    MaterialThemeKt.m12011b(null, null, null, ComposableLambdaKt.m16516e(214657165, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.SmartBookThemeKt$SmartBookTheme$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m111128b(Composer composer3, int i6) {
                            if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(214657165, i6, -1, "com.kursx.smartbook.ui.SmartBookTheme.<anonymous>.<anonymous> (SmartBookTheme.kt:22)");
                            }
                            function2.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111128b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 3072, 7);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111127b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartBookThemeKt.m111125e(z2, content, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m111125e(boolean z2, Function2 function2, int i3, Composer composer, int i4) {
        m111124d(z2, function2, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public static final ProvidableCompositionLocal m111126f() {
        return f121381a;
    }
}
