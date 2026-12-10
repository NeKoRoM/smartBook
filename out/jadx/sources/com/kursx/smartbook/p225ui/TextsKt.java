package com.kursx.smartbook.p225ui;

import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m150671d2 = {"", "text", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/TextUnit;", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "lineHeight", "", "c", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;JLandroidx/compose/runtime/Composer;II)V", "e", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextsKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m111137c(final String text, Modifier modifier, long j3, FontWeight fontWeight, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        long jM23667f;
        int i7;
        int i8;
        FontWeight fontWeight2;
        int i9;
        int i10;
        long j5;
        int i11;
        Modifier modifier2;
        FontWeight fontWeightM22886e;
        long jM23667f2;
        Composer composer2;
        final Modifier modifier3;
        final long j6;
        final FontWeight fontWeight3;
        final long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Composer composerMo14944y = composer.mo14944y(881018227);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                i5 |= 384;
                jM23667f = j3;
            } else {
                jM23667f = j3;
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14941v(jM23667f)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    fontWeight2 = fontWeight;
                    if (composerMo14944y.mo14935p(fontWeight2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                    j5 = j4;
                } else {
                    j5 = j4;
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j5)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        jM23667f = TextUnitKt.m23667f(14);
                    }
                    long j8 = jM23667f;
                    if (i8 != 0) {
                        fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                    } else {
                        fontWeightM22886e = fontWeight2;
                    }
                    if (i10 != 0) {
                        jM23667f2 = TextUnitKt.m23667f(16);
                    } else {
                        jM23667f2 = j5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
                    }
                    composer2 = composerMo14944y;
                    TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j8, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    j6 = j8;
                    fontWeight3 = fontWeightM22886e;
                    j7 = jM23667f2;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier;
                    composer2 = composerMo14944y;
                    fontWeight3 = fontWeight2;
                    j7 = j5;
                    j6 = jM23667f;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextsKt.m111138d(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            fontWeight2 = fontWeight;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
            }
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j9 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j9, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j9;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j10 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j10, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j10;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.h0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextsKt.m111138d(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
            jM23667f = j3;
        } else {
            jM23667f = j3;
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14941v(jM23667f)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                fontWeight2 = fontWeight;
                if (composerMo14944y.mo14935p(fontWeight2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
            }
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j11 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j11, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j11;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j12 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j12, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j12;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.h0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextsKt.m111138d(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        fontWeight2 = fontWeight;
        i10 = i4 & 16;
        if (i10 != 0) {
            i5 |= 24576;
            j5 = j4;
        } else {
            j5 = j4;
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
        }
        if ((i5 & 9363) == 9362) {
            if (i12 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            }
            long j13 = jM23667f;
            if (i8 != 0) {
                fontWeightM22886e = FontWeight.INSTANCE.m22886e();
            } else {
                fontWeightM22886e = fontWeight2;
            }
            if (i10 != 0) {
                jM23667f2 = TextUnitKt.m23667f(16);
            } else {
                jM23667f2 = j5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j13, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            j6 = j13;
            fontWeight3 = fontWeightM22886e;
            j7 = jM23667f2;
        } else {
            if (i12 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            }
            long j14 = jM23667f;
            if (i8 != 0) {
                fontWeightM22886e = FontWeight.INSTANCE.m22886e();
            } else {
                fontWeightM22886e = fontWeight2;
            }
            if (i10 != 0) {
                jM23667f2 = TextUnitKt.m23667f(16);
            } else {
                jM23667f2 = j5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(881018227, i5, -1, "com.kursx.smartbook.ui.GrayText (Texts.kt:16)");
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), j14, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            j6 = j14;
            fontWeight3 = fontWeightM22886e;
            j7 = jM23667f2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextsKt.m111138d(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m111138d(String str, Modifier modifier, long j3, FontWeight fontWeight, long j4, int i3, int i4, Composer composer, int i5) {
        m111137c(str, modifier, j3, fontWeight, j4, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final void m111139e(final String text, Modifier modifier, long j3, FontWeight fontWeight, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        long jM23667f;
        int i7;
        int i8;
        FontWeight fontWeight2;
        int i9;
        int i10;
        long j5;
        int i11;
        Modifier modifier2;
        FontWeight fontWeightM22886e;
        long jM23667f2;
        Composer composer2;
        final Modifier modifier3;
        final long j6;
        final FontWeight fontWeight3;
        final long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Composer composerMo14944y = composer.mo14944y(-65349156);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                i5 |= 384;
                jM23667f = j3;
            } else {
                jM23667f = j3;
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14941v(jM23667f)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    fontWeight2 = fontWeight;
                    if (composerMo14944y.mo14935p(fontWeight2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i5 |= 24576;
                    j5 = j4;
                } else {
                    j5 = j4;
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j5)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        jM23667f = TextUnitKt.m23667f(14);
                    }
                    long j8 = jM23667f;
                    if (i8 != 0) {
                        fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                    } else {
                        fontWeightM22886e = fontWeight2;
                    }
                    if (i10 != 0) {
                        jM23667f2 = TextUnitKt.m23667f(16);
                    } else {
                        jM23667f2 = j5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
                    }
                    composer2 = composerMo14944y;
                    TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j8, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    j6 = j8;
                    fontWeight3 = fontWeightM22886e;
                    j7 = jM23667f2;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier;
                    composer2 = composerMo14944y;
                    fontWeight3 = fontWeight2;
                    j7 = j5;
                    j6 = jM23667f;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextsKt.m111140f(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            fontWeight2 = fontWeight;
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
            }
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j9 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j9, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j9;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j10 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j10, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j10;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextsKt.m111140f(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
            jM23667f = j3;
        } else {
            jM23667f = j3;
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14941v(jM23667f)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                fontWeight2 = fontWeight;
                if (composerMo14944y.mo14935p(fontWeight2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i5 |= 24576;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
            }
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j11 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j11, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j11;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    jM23667f = TextUnitKt.m23667f(14);
                }
                long j12 = jM23667f;
                if (i8 != 0) {
                    fontWeightM22886e = FontWeight.INSTANCE.m22886e();
                } else {
                    fontWeightM22886e = fontWeight2;
                }
                if (i10 != 0) {
                    jM23667f2 = TextUnitKt.m23667f(16);
                } else {
                    jM23667f2 = j5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j12, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                j6 = j12;
                fontWeight3 = fontWeightM22886e;
                j7 = jM23667f2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextsKt.m111140f(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        fontWeight2 = fontWeight;
        i10 = i4 & 16;
        if (i10 != 0) {
            i5 |= 24576;
            j5 = j4;
        } else {
            j5 = j4;
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
        }
        if ((i5 & 9363) == 9362) {
            if (i12 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            }
            long j13 = jM23667f;
            if (i8 != 0) {
                fontWeightM22886e = FontWeight.INSTANCE.m22886e();
            } else {
                fontWeightM22886e = fontWeight2;
            }
            if (i10 != 0) {
                jM23667f2 = TextUnitKt.m23667f(16);
            } else {
                jM23667f2 = j5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j13, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            j6 = j13;
            fontWeight3 = fontWeightM22886e;
            j7 = jM23667f2;
        } else {
            if (i12 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i6 != 0) {
                jM23667f = TextUnitKt.m23667f(14);
            }
            long j14 = jM23667f;
            if (i8 != 0) {
                fontWeightM22886e = FontWeight.INSTANCE.m22886e();
            } else {
                fontWeightM22886e = fontWeight2;
            }
            if (i10 != 0) {
                jM23667f2 = TextUnitKt.m23667f(16);
            } else {
                jM23667f2 = j5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-65349156, i5, -1, "com.kursx.smartbook.ui.StrongGrayText (Texts.kt:34)");
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(text, modifier2, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), j14, null, fontWeightM22886e, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer2, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 3) & 7168) | (458752 & (i5 << 6)), (i5 >> 12) & 14, 130000);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            j6 = j14;
            fontWeight3 = fontWeightM22886e;
            j7 = jM23667f2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextsKt.m111140f(text, modifier3, j6, fontWeight3, j7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111140f(String str, Modifier modifier, long j3, FontWeight fontWeight, long j4, int i3, int i4, Composer composer, int i5) {
        m111139e(str, modifier, j3, fontWeight, j4, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
