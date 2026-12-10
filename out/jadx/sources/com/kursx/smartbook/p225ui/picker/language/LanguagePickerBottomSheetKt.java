package com.kursx.smartbook.p225ui.picker.language;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p225ui.ModalBottomSheetContainerKt;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;", "state", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "onItemSelected", "onItemLongClick", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/strings/LanguageString;Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguagePickerBottomSheetKt {
    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m111158b(final LanguageString languageString, final LanguagePickerState state, final Function0 onDismiss, final Function1 onItemSelected, final Function1 onItemLongClick, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(languageString, "languageString");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(onDismiss, "onDismiss");
        Intrinsics.m151744j(onItemSelected, "onItemSelected");
        Intrinsics.m151744j(onItemLongClick, "onItemLongClick");
        Composer composerMo14944y = composer.mo14944y(-1126594397);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(languageString) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(state) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onDismiss) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onItemSelected) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(onItemLongClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i7 = i4 & 32;
        if (i7 == 0) {
            if ((196608 & i3) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 131072 : 65536;
            }
            i6 = i5;
            if ((74899 & i6) == 74898 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1126594397, i6, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet (LanguagePickerBottomSheet.kt:17)");
                }
                final Modifier modifier4 = modifier3;
                composer2 = composerMo14944y;
                ModalBottomSheetContainerKt.m111099b(onDismiss, null, null, null, ComposableLambdaKt.m16516e(-107857200, true, new Function3<Function0<? extends Unit>, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheetKt$LanguagePickerBottomSheet$1
                    /* JADX INFO: renamed from: b */
                    public final void m111160b(Function0 hideBottomSheet, Composer composer3, int i8) {
                        Intrinsics.m151744j(hideBottomSheet, "hideBottomSheet");
                        if ((i8 & 6) == 0) {
                            i8 |= composer3.mo14911N(hideBottomSheet) ? 4 : 2;
                        }
                        if ((i8 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-107857200, i8, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet.<anonymous> (LanguagePickerBottomSheet.kt:21)");
                        }
                        LanguagePickerContentKt.m111171k(languageString, state, hideBottomSheet, onItemSelected, onItemLongClick, modifier4, composer3, (i8 << 6) & 896, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111160b((Function0) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i6 >> 6) & 14) | 24576, 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LanguagePickerBottomSheetKt.m111159c(languageString, state, onDismiss, onItemSelected, onItemLongClick, modifier5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        modifier2 = modifier;
        i6 = i5;
        if ((74899 & i6) == 74898) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1126594397, i6, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet (LanguagePickerBottomSheet.kt:17)");
            }
            final Modifier modifier6 = modifier3;
            composer2 = composerMo14944y;
            ModalBottomSheetContainerKt.m111099b(onDismiss, null, null, null, ComposableLambdaKt.m16516e(-107857200, true, new Function3<Function0<? extends Unit>, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheetKt$LanguagePickerBottomSheet$1
                /* JADX INFO: renamed from: b */
                public final void m111160b(Function0 hideBottomSheet, Composer composer3, int i8) {
                    Intrinsics.m151744j(hideBottomSheet, "hideBottomSheet");
                    if ((i8 & 6) == 0) {
                        i8 |= composer3.mo14911N(hideBottomSheet) ? 4 : 2;
                    }
                    if ((i8 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-107857200, i8, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet.<anonymous> (LanguagePickerBottomSheet.kt:21)");
                    }
                    LanguagePickerContentKt.m111171k(languageString, state, hideBottomSheet, onItemSelected, onItemLongClick, modifier6, composer3, (i8 << 6) & 896, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111160b((Function0) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i6 >> 6) & 14) | 24576, 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1126594397, i6, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet (LanguagePickerBottomSheet.kt:17)");
            }
            final Modifier modifier7 = modifier3;
            composer2 = composerMo14944y;
            ModalBottomSheetContainerKt.m111099b(onDismiss, null, null, null, ComposableLambdaKt.m16516e(-107857200, true, new Function3<Function0<? extends Unit>, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheetKt$LanguagePickerBottomSheet$1
                /* JADX INFO: renamed from: b */
                public final void m111160b(Function0 hideBottomSheet, Composer composer3, int i8) {
                    Intrinsics.m151744j(hideBottomSheet, "hideBottomSheet");
                    if ((i8 & 6) == 0) {
                        i8 |= composer3.mo14911N(hideBottomSheet) ? 4 : 2;
                    }
                    if ((i8 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-107857200, i8, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerBottomSheet.<anonymous> (LanguagePickerBottomSheet.kt:21)");
                    }
                    LanguagePickerContentKt.m111171k(languageString, state, hideBottomSheet, onItemSelected, onItemLongClick, modifier7, composer3, (i8 << 6) & 896, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111160b((Function0) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i6 >> 6) & 14) | 24576, 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier8 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LanguagePickerBottomSheetKt.m111159c(languageString, state, onDismiss, onItemSelected, onItemLongClick, modifier8, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m111159c(LanguageString languageString, LanguagePickerState languagePickerState, Function0 function0, Function1 function1, Function1 function2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m111158b(languageString, languagePickerState, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
