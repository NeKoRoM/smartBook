package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"", "text", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/TextUnit;", TtmlNode.ATTR_TTS_FONT_SIZE, "Lkotlin/Function0;", "", "onClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BlueClickableTextKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m110987b(final String text, Modifier modifier, long j3, final Function0 onClick, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        long j4;
        int i7;
        int i8;
        int i9;
        Modifier modifier3;
        long jM23667f;
        Composer composer2;
        final long j5;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-1678249283);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i4 & 8) != 0) {
                    i5 |= 3072;
                } else if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(onClick)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i5 |= i8;
                }
                i9 = i5;
                if ((i9 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        jM23667f = TextUnitKt.m23667f(14);
                    } else {
                        jM23667f = j4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
                    }
                    Modifier modifier5 = modifier3;
                    composer2 = composerMo14944y;
                    TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j5 = jM23667f;
                    modifier4 = modifier5;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                    j5 = j4;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BlueClickableTextKt.m110988c(text, modifier4, j5, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            j4 = j3;
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((i9 & 1171) == 1170) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                } else {
                    jM23667f = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
                }
                Modifier modifier6 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = jM23667f;
                modifier4 = modifier6;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                } else {
                    jM23667f = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
                }
                Modifier modifier7 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = jM23667f;
                modifier4 = modifier7;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BlueClickableTextKt.m110988c(text, modifier4, j5, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((i9 & 1171) == 1170) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                } else {
                    jM23667f = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
                }
                Modifier modifier8 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = jM23667f;
                modifier4 = modifier8;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                } else {
                    jM23667f = j4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
                }
                Modifier modifier9 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j5 = jM23667f;
                modifier4 = modifier9;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BlueClickableTextKt.m110988c(text, modifier4, j5, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        j4 = j3;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(onClick)) {
                i8 = C13781a.f101803n;
            } else {
                i8 = 1024;
            }
            i5 |= i8;
        }
        i9 = i5;
        if ((i9 & 1171) == 1170) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            } else {
                jM23667f = j4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
            }
            Modifier modifier10 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = jM23667f;
            modifier4 = modifier10;
        } else {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            } else {
                jM23667f = j4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1678249283, i9, -1, "com.kursx.smartbook.ui.BlueClickableText (BlueClickableText.kt:18)");
            }
            Modifier modifier11 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(text, ClickableKt.m3948d(SizeKt.m5452E(modifier3, Alignment.INSTANCE.m16913e(), false, 2, null), false, null, null, onClick, 7, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), jM23667f, null, FontWeight.INSTANCE.m22886e(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i9 & 14) | 196608 | ((i9 << 3) & 7168), 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j5 = jM23667f;
            modifier4 = modifier11;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BlueClickableTextKt.m110988c(text, modifier4, j5, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m110988c(String str, Modifier modifier, long j3, Function0 function0, int i3, int i4, Composer composer, int i5) {
        m110987b(str, modifier, j3, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
