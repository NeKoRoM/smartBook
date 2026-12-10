package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001ae\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aM\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"", "text", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/ui/graphics/Color;", "color", "textColor", "Landroidx/compose/ui/graphics/painter/Painter;", "rightDrawable", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function0;", "", "onClick", "h", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZJJLandroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", C13832nb.f102296q, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "l", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZJLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "f", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "j", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ButtonsKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final void m110994f(final String text, Modifier modifier, final Function0 onClick, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(1550110185);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1550110185, i5, -1, "com.kursx.smartbook.ui.BlueButton (Buttons.kt:142)");
                }
                m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, null, null, onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 116);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m110995g(text, modifier4, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(onClick)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i5 & 147) == 146) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1550110185, i5, -1, "com.kursx.smartbook.ui.BlueButton (Buttons.kt:142)");
            }
            m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, null, null, onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 116);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1550110185, i5, -1, "com.kursx.smartbook.ui.BlueButton (Buttons.kt:142)");
            }
            m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, null, null, onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 116);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ButtonsKt.m110995g(text, modifier4, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m110995g(String str, Modifier modifier, Function0 function0, int i3, int i4, Composer composer, int i5) {
        m110994f(str, modifier, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0135  */
    /* JADX WARN: Code duplicated, block: B:104:0x0139  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x0148  */
    /* JADX WARN: Code duplicated, block: B:111:0x014b  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0156  */
    /* JADX WARN: Code duplicated, block: B:118:0x0204  */
    /* JADX WARN: Code duplicated, block: B:122:0x0218  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x011e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0121  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    /* JADX INFO: renamed from: h */
    public static final void m110996h(final String text, Modifier modifier, boolean z2, long j3, long j4, Painter painter, BorderStroke borderStroke, final Function0 onClick, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Painter painter2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier modifier3;
        boolean z4;
        long jM17842f;
        long jM17843g;
        Painter painter3;
        BorderStroke borderStroke2;
        Composer composer2;
        final Modifier modifier4;
        final long j6;
        final Painter painter4;
        final boolean z5;
        final long j7;
        final BorderStroke borderStroke3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-198158910);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i19 = i4 & 2;
        if (i19 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        i11 = i5 | 24576;
                    } else {
                        i11 = i5;
                        if ((i3 & 24576) == 0) {
                            if (composerMo14944y.mo14941v(j4)) {
                                i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i12 = Segment.SIZE;
                            }
                            i11 |= i12;
                        }
                    }
                    i13 = i4 & 32;
                    if (i13 != 0) {
                        i11 |= 196608;
                        painter2 = painter;
                    } else {
                        painter2 = painter;
                        if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(painter2)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i11 |= i14;
                        }
                    }
                    i15 = i4 & 64;
                    if (i15 != 0) {
                        i11 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i4 & 128) != 0) {
                        i11 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(onClick)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i11;
                    if ((i18 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                        if (i19 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            jM17842f = Color.INSTANCE.m17842f();
                        } else {
                            jM17842f = j5;
                        }
                        if (i10 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j4;
                        }
                        if (i13 != 0) {
                            painter3 = null;
                        } else {
                            painter3 = painter2;
                        }
                        if (i15 != 0) {
                            borderStroke2 = null;
                        } else {
                            borderStroke2 = borderStroke;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                        }
                        ButtonDefaults buttonDefaults = ButtonDefaults.f16358a;
                        int i20 = ButtonDefaults.f16372o;
                        final Painter painter5 = painter3;
                        final long j8 = jM17843g;
                        composer2 = composerMo14944y;
                        ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i20 << 12), 14), buttonDefaults.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i20 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                            /* JADX INFO: renamed from: b */
                            public final void m111004b(RowScope Button, Composer composer3, int i21) {
                                int i22;
                                Intrinsics.m151744j(Button, "$this$Button");
                                if ((i21 & 6) == 0) {
                                    i22 = i21 | (composer3.mo14935p(Button) ? 4 : 2);
                                } else {
                                    i22 = i21;
                                }
                                if ((i22 & 19) == 18 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1029416370, i22, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                                }
                                TextKt.m13179c(text, null, j8, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                                Painter painter6 = painter5;
                                if (painter6 != null) {
                                    ImageKt.m4091a(painter6, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        j6 = j8;
                        painter4 = painter5;
                        z5 = z4;
                        j7 = jM17842f;
                        borderStroke3 = borderStroke2;
                    } else {
                        composerMo14944y.mo14930k();
                        borderStroke3 = borderStroke;
                        modifier4 = modifier2;
                        z5 = z3;
                        composer2 = composerMo14944y;
                        j6 = j4;
                        painter4 = painter2;
                        j7 = j5;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 3072;
                j5 = j3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    i11 = i5 | 24576;
                } else {
                    i11 = i5;
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j4)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i11 |= i12;
                    }
                }
                i13 = i4 & 32;
                if (i13 != 0) {
                    i11 |= 196608;
                    painter2 = painter;
                } else {
                    painter2 = painter;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(painter2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i11 |= i14;
                    }
                }
                i15 = i4 & 64;
                if (i15 != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i4 & 128) != 0) {
                    i11 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(onClick)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i11;
                if ((i18 & 4793491) == 4793490) {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults2 = ButtonDefaults.f16358a;
                    int i21 = ButtonDefaults.f16372o;
                    final Painter painter6 = painter3;
                    final long j9 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults2.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i21 << 12), 14), buttonDefaults2.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i21 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i22) {
                            int i23;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i22 & 6) == 0) {
                                i23 = i22 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i23 = i22;
                            }
                            if ((i23 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i23, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j9, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter7 = painter6;
                            if (painter7 != null) {
                                ImageKt.m4091a(painter7, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j9;
                    painter4 = painter6;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                } else {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults3 = ButtonDefaults.f16358a;
                    int i22 = ButtonDefaults.f16372o;
                    final Painter painter7 = painter3;
                    final long j10 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults3.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i22 << 12), 14), buttonDefaults3.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i22 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i23) {
                            int i24;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i24, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j10, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter8 = painter7;
                            if (painter8 != null) {
                                ImageKt.m4091a(painter8, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j10;
                    painter4 = painter7;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i11 = i5 | 24576;
                } else {
                    i11 = i5;
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j4)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i11 |= i12;
                    }
                }
                i13 = i4 & 32;
                if (i13 != 0) {
                    i11 |= 196608;
                    painter2 = painter;
                } else {
                    painter2 = painter;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(painter2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i11 |= i14;
                    }
                }
                i15 = i4 & 64;
                if (i15 != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i4 & 128) != 0) {
                    i11 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(onClick)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i11;
                if ((i18 & 4793491) == 4793490) {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults4 = ButtonDefaults.f16358a;
                    int i23 = ButtonDefaults.f16372o;
                    final Painter painter8 = painter3;
                    final long j11 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults4.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i23 << 12), 14), buttonDefaults4.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i23 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i24) {
                            int i25;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i24 & 6) == 0) {
                                i25 = i24 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i25 = i24;
                            }
                            if ((i25 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i25, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j11, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter9 = painter8;
                            if (painter9 != null) {
                                ImageKt.m4091a(painter9, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j11;
                    painter4 = painter8;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                } else {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults5 = ButtonDefaults.f16358a;
                    int i24 = ButtonDefaults.f16372o;
                    final Painter painter9 = painter3;
                    final long j12 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults5.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i24 << 12), 14), buttonDefaults5.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i24 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i25) {
                            int i26;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i25 & 6) == 0) {
                                i26 = i25 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i26 = i25;
                            }
                            if ((i26 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i26, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j12, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter10 = painter9;
                            if (painter10 != null) {
                                ImageKt.m4091a(painter10, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j12;
                    painter4 = painter9;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            j5 = j3;
            i10 = i4 & 16;
            if (i10 != 0) {
                i11 = i5 | 24576;
            } else {
                i11 = i5;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i11 |= i12;
                }
            }
            i13 = i4 & 32;
            if (i13 != 0) {
                i11 |= 196608;
                painter2 = painter;
            } else {
                painter2 = painter;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(painter2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i11 |= i14;
                }
            }
            i15 = i4 & 64;
            if (i15 != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((i4 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i11 |= i17;
            }
            i18 = i11;
            if ((i18 & 4793491) == 4793490) {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults6 = ButtonDefaults.f16358a;
                int i25 = ButtonDefaults.f16372o;
                final Painter painter10 = painter3;
                final long j13 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults6.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i25 << 12), 14), buttonDefaults6.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i25 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i26) {
                        int i27;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i26 & 6) == 0) {
                            i27 = i26 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i27 = i26;
                        }
                        if ((i27 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i27, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j13, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter11 = painter10;
                        if (painter11 != null) {
                            ImageKt.m4091a(painter11, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j13;
                painter4 = painter10;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            } else {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults7 = ButtonDefaults.f16358a;
                int i26 = ButtonDefaults.f16372o;
                final Painter painter11 = painter3;
                final long j14 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults7.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i26 << 12), 14), buttonDefaults7.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i26 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i27) {
                        int i28;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i27 & 6) == 0) {
                            i28 = i27 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i28 = i27;
                        }
                        if ((i28 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i28, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j14, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter12 = painter11;
                        if (painter12 != null) {
                            ImageKt.m4091a(painter12, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j14;
                painter4 = painter11;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    i11 = i5 | 24576;
                } else {
                    i11 = i5;
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j4)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i11 |= i12;
                    }
                }
                i13 = i4 & 32;
                if (i13 != 0) {
                    i11 |= 196608;
                    painter2 = painter;
                } else {
                    painter2 = painter;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(painter2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i11 |= i14;
                    }
                }
                i15 = i4 & 64;
                if (i15 != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i4 & 128) != 0) {
                    i11 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(onClick)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i11;
                if ((i18 & 4793491) == 4793490) {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults8 = ButtonDefaults.f16358a;
                    int i27 = ButtonDefaults.f16372o;
                    final Painter painter12 = painter3;
                    final long j15 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults8.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i27 << 12), 14), buttonDefaults8.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i27 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i28) {
                            int i29;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i28 & 6) == 0) {
                                i29 = i28 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i29 = i28;
                            }
                            if ((i29 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i29, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j15, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter13 = painter12;
                            if (painter13 != null) {
                                ImageKt.m4091a(painter13, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j15;
                    painter4 = painter12;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                } else {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        jM17842f = Color.INSTANCE.m17842f();
                    } else {
                        jM17842f = j5;
                    }
                    if (i10 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j4;
                    }
                    if (i13 != 0) {
                        painter3 = null;
                    } else {
                        painter3 = painter2;
                    }
                    if (i15 != 0) {
                        borderStroke2 = null;
                    } else {
                        borderStroke2 = borderStroke;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                    }
                    ButtonDefaults buttonDefaults9 = ButtonDefaults.f16358a;
                    int i28 = ButtonDefaults.f16372o;
                    final Painter painter13 = painter3;
                    final long j16 = jM17843g;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults9.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i28 << 12), 14), buttonDefaults9.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i28 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                        /* JADX INFO: renamed from: b */
                        public final void m111004b(RowScope Button, Composer composer3, int i29) {
                            int i210;
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i29 & 6) == 0) {
                                i210 = i29 | (composer3.mo14935p(Button) ? 4 : 2);
                            } else {
                                i210 = i29;
                            }
                            if ((i210 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1029416370, i210, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                            }
                            TextKt.m13179c(text, null, j16, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                            Painter painter14 = painter13;
                            if (painter14 != null) {
                                ImageKt.m4091a(painter14, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    j6 = j16;
                    painter4 = painter13;
                    z5 = z4;
                    j7 = jM17842f;
                    borderStroke3 = borderStroke2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            j5 = j3;
            i10 = i4 & 16;
            if (i10 != 0) {
                i11 = i5 | 24576;
            } else {
                i11 = i5;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i11 |= i12;
                }
            }
            i13 = i4 & 32;
            if (i13 != 0) {
                i11 |= 196608;
                painter2 = painter;
            } else {
                painter2 = painter;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(painter2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i11 |= i14;
                }
            }
            i15 = i4 & 64;
            if (i15 != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((i4 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i11 |= i17;
            }
            i18 = i11;
            if ((i18 & 4793491) == 4793490) {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults10 = ButtonDefaults.f16358a;
                int i29 = ButtonDefaults.f16372o;
                final Painter painter14 = painter3;
                final long j17 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults10.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i29 << 12), 14), buttonDefaults10.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i29 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i210) {
                        int i211;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i210 & 6) == 0) {
                            i211 = i210 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i211 = i210;
                        }
                        if ((i211 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i211, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j17, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter15 = painter14;
                        if (painter15 != null) {
                            ImageKt.m4091a(painter15, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j17;
                painter4 = painter14;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            } else {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults11 = ButtonDefaults.f16358a;
                int i210 = ButtonDefaults.f16372o;
                final Painter painter15 = painter3;
                final long j18 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults11.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i210 << 12), 14), buttonDefaults11.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i210 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i211) {
                        int i212;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i211 & 6) == 0) {
                            i212 = i211 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i212 = i211;
                        }
                        if ((i212 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i212, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j18, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter16 = painter15;
                        if (painter16 != null) {
                            ImageKt.m4091a(painter16, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j18;
                painter4 = painter15;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                j5 = j3;
                if (composerMo14944y.mo14941v(j5)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                i11 = i5 | 24576;
            } else {
                i11 = i5;
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i11 |= i12;
                }
            }
            i13 = i4 & 32;
            if (i13 != 0) {
                i11 |= 196608;
                painter2 = painter;
            } else {
                painter2 = painter;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(painter2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i11 |= i14;
                }
            }
            i15 = i4 & 64;
            if (i15 != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(borderStroke)) {
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((i4 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i11 |= i17;
            }
            i18 = i11;
            if ((i18 & 4793491) == 4793490) {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults12 = ButtonDefaults.f16358a;
                int i211 = ButtonDefaults.f16372o;
                final Painter painter16 = painter3;
                final long j19 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults12.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i211 << 12), 14), buttonDefaults12.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i211 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i212) {
                        int i213;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i212 & 6) == 0) {
                            i213 = i212 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i213 = i212;
                        }
                        if ((i213 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i213, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j19, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter17 = painter16;
                        if (painter17 != null) {
                            ImageKt.m4091a(painter17, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j19;
                painter4 = painter16;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            } else {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    jM17842f = Color.INSTANCE.m17842f();
                } else {
                    jM17842f = j5;
                }
                if (i10 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j4;
                }
                if (i13 != 0) {
                    painter3 = null;
                } else {
                    painter3 = painter2;
                }
                if (i15 != 0) {
                    borderStroke2 = null;
                } else {
                    borderStroke2 = borderStroke;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
                }
                ButtonDefaults buttonDefaults13 = ButtonDefaults.f16358a;
                int i212 = ButtonDefaults.f16372o;
                final Painter painter17 = painter3;
                final long j110 = jM17843g;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults13.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i212 << 12), 14), buttonDefaults13.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i212 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                    /* JADX INFO: renamed from: b */
                    public final void m111004b(RowScope Button, Composer composer3, int i213) {
                        int i214;
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i213 & 6) == 0) {
                            i214 = i213 | (composer3.mo14935p(Button) ? 4 : 2);
                        } else {
                            i214 = i213;
                        }
                        if ((i214 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1029416370, i214, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                        }
                        TextKt.m13179c(text, null, j110, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                        Painter painter18 = painter17;
                        if (painter18 != null) {
                            ImageKt.m4091a(painter18, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                j6 = j110;
                painter4 = painter17;
                z5 = z4;
                j7 = jM17842f;
                borderStroke3 = borderStroke2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        j5 = j3;
        i10 = i4 & 16;
        if (i10 != 0) {
            i11 = i5 | 24576;
        } else {
            i11 = i5;
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i12 = Segment.SIZE;
                }
                i11 |= i12;
            }
        }
        i13 = i4 & 32;
        if (i13 != 0) {
            i11 |= 196608;
            painter2 = painter;
        } else {
            painter2 = painter;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(painter2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i11 |= i14;
            }
        }
        i15 = i4 & 64;
        if (i15 != 0) {
            i11 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(borderStroke)) {
                i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i16 = 524288;
            }
            i11 |= i16;
        }
        if ((i4 & 128) != 0) {
            i11 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(onClick)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i11 |= i17;
        }
        i18 = i11;
        if ((i18 & 4793491) == 4793490) {
            if (i19 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                jM17842f = Color.INSTANCE.m17842f();
            } else {
                jM17842f = j5;
            }
            if (i10 != 0) {
                jM17843g = Color.INSTANCE.m17843g();
            } else {
                jM17843g = j4;
            }
            if (i13 != 0) {
                painter3 = null;
            } else {
                painter3 = painter2;
            }
            if (i15 != 0) {
                borderStroke2 = null;
            } else {
                borderStroke2 = borderStroke;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
            }
            ButtonDefaults buttonDefaults14 = ButtonDefaults.f16358a;
            int i213 = ButtonDefaults.f16372o;
            final Painter painter18 = painter3;
            final long j111 = jM17843g;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults14.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i213 << 12), 14), buttonDefaults14.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i213 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                /* JADX INFO: renamed from: b */
                public final void m111004b(RowScope Button, Composer composer3, int i214) {
                    int i215;
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i214 & 6) == 0) {
                        i215 = i214 | (composer3.mo14935p(Button) ? 4 : 2);
                    } else {
                        i215 = i214;
                    }
                    if ((i215 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1029416370, i215, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                    }
                    TextKt.m13179c(text, null, j111, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                    Painter painter19 = painter18;
                    if (painter19 != null) {
                        ImageKt.m4091a(painter19, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j6 = j111;
            painter4 = painter18;
            z5 = z4;
            j7 = jM17842f;
            borderStroke3 = borderStroke2;
        } else {
            if (i19 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                jM17842f = Color.INSTANCE.m17842f();
            } else {
                jM17842f = j5;
            }
            if (i10 != 0) {
                jM17843g = Color.INSTANCE.m17843g();
            } else {
                jM17843g = j4;
            }
            if (i13 != 0) {
                painter3 = null;
            } else {
                painter3 = painter2;
            }
            if (i15 != 0) {
                borderStroke2 = null;
            } else {
                borderStroke2 = borderStroke;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-198158910, i18, -1, "com.kursx.smartbook.ui.Button (Buttons.kt:32)");
            }
            ButtonDefaults buttonDefaults15 = ButtonDefaults.f16358a;
            int i214 = ButtonDefaults.f16372o;
            final Painter painter19 = painter3;
            final long j112 = jM17843g;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, SizeKt.m5463i(modifier3, C1840Dp.m23553h(48)), z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonDefaults15.m10943b(jM17842f, 0L, 0L, 0L, composerMo14944y, ((i18 >> 9) & 14) | (i214 << 12), 14), buttonDefaults15.m10944c(C1840Dp.m23553h(2), C1840Dp.m23553h(1), 0.0f, 0.0f, 0.0f, composerMo14944y, (i214 << 15) | 54, 28), borderStroke2, null, null, ComposableLambdaKt.m16516e(1029416370, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$Button$1
                /* JADX INFO: renamed from: b */
                public final void m111004b(RowScope Button, Composer composer3, int i215) {
                    int i216;
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i215 & 6) == 0) {
                        i216 = i215 | (composer3.mo14935p(Button) ? 4 : 2);
                    } else {
                        i216 = i215;
                    }
                    if ((i216 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1029416370, i216, -1, "com.kursx.smartbook.ui.Button.<anonymous> (Buttons.kt:48)");
                    }
                    TextKt.m13179c(text, null, j112, TextUnitKt.m23667f(19), null, FontWeight.INSTANCE.m22886e(), null, TextUnitKt.m23667f(0), null, null, 0L, 0, false, 0, 0, null, null, composer3, 12782592, 0, 130898);
                    Painter painter110 = painter19;
                    if (painter110 != null) {
                        ImageKt.m4091a(painter110, null, Button.mo5140b(PaddingKt.m5395m(SizeKt.m5474t(Modifier.INSTANCE, C1840Dp.m23553h(32)), C1840Dp.m23553h(8), C1840Dp.m23553h(2), 0.0f, 0.0f, 12, null), Alignment.INSTANCE.m16917i()), null, null, 0.0f, null, composer3, 48, 120);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111004b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i18 >> 21) & 14) | DriveFile.MODE_READ_WRITE | (i18 & 896) | (i18 & 3670016), 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            j6 = j112;
            painter4 = painter19;
            z5 = z4;
            j7 = jM17842f;
            borderStroke3 = borderStroke2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ButtonsKt.m110997i(text, modifier4, z5, j7, j6, painter4, borderStroke3, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110997i(String str, Modifier modifier, boolean z2, long j3, long j4, Painter painter, BorderStroke borderStroke, Function0 function0, int i3, int i4, Composer composer, int i5) {
        m110996h(str, modifier, z2, j3, j4, painter, borderStroke, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public static final void m110998j(final String text, Modifier modifier, final Function0 onClick, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-1812458688);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(onClick)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1812458688, i5, -1, "com.kursx.smartbook.ui.EmptyButton (Buttons.kt:156)");
                }
                m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getEmptyButtonBackground(), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getButtonText(), null, BorderStrokeKt.m3936a(C1840Dp.m23553h(1), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 36);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m110999k(text, modifier4, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(onClick)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i5 & 147) == 146) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1812458688, i5, -1, "com.kursx.smartbook.ui.EmptyButton (Buttons.kt:156)");
            }
            m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getEmptyButtonBackground(), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getButtonText(), null, BorderStrokeKt.m3936a(C1840Dp.m23553h(1), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 36);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1812458688, i5, -1, "com.kursx.smartbook.ui.EmptyButton (Buttons.kt:156)");
            }
            m110996h(text, modifier3, false, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getEmptyButtonBackground(), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getButtonText(), null, BorderStrokeKt.m3936a(C1840Dp.m23553h(1), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), onClick, composerMo14944y, (i5 & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 15) & 29360128), 36);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ButtonsKt.m110999k(text, modifier4, onClick, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m110999k(String str, Modifier modifier, Function0 function0, int i3, int i4, Composer composer, int i5) {
        m110998j(str, modifier, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x01de  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x011b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX INFO: renamed from: l */
    public static final void m111000l(final String text, final Function0 onClick, Modifier modifier, boolean z2, long j3, PaddingValues paddingValues, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        long j4;
        int i9;
        PaddingValues paddingValues2;
        Modifier modifier3;
        long jM17843g;
        Modifier modifier4;
        long j5;
        int i10;
        boolean z4;
        PaddingValues paddingValuesM10949h;
        Composer composer2;
        final Modifier modifier5;
        final boolean z5;
        final PaddingValues paddingValues3;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-237469916);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClick) ? 32 : 16;
        }
        int i11 = i4 & 4;
        if (i11 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            paddingValues2 = paddingValues;
                            int i12 = composerMo14944y.mo14935p(paddingValues2) ? 131072 : 65536;
                            i5 |= i12;
                        } else {
                            paddingValues2 = paddingValues;
                        }
                        i5 |= i12;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if (i8 != 0) {
                                jM17843g = Color.INSTANCE.m17843g();
                            } else {
                                jM17843g = j3;
                            }
                            if ((i4 & 32) != 0) {
                                i10 = i5 & (-458753);
                                modifier4 = modifier3;
                                j5 = jM17843g;
                                z4 = z3;
                                paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                            } else {
                                modifier4 = modifier3;
                                j5 = jM17843g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                            }
                            ButtonDefaults buttonDefaults = ButtonDefaults.f16358a;
                            long themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                            int i13 = ButtonDefaults.f16372o;
                            int i14 = i10;
                            final long j7 = j5;
                            ButtonColors buttonColorsM10943b = buttonDefaults.m10943b(themeColor, 0L, 0L, 0L, composerMo14944y, i13 << 12, 14);
                            float f3 = 0;
                            int i15 = i14 >> 3;
                            composer2 = composerMo14944y;
                            ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b, buttonDefaults.m10944c(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, 0.0f, 0.0f, composerMo14944y, (i13 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                                /* JADX INFO: renamed from: b */
                                public final void m111005b(RowScope Button, Composer composer3, int i16) {
                                    Intrinsics.m151744j(Button, "$this$Button");
                                    if ((i16 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-705234636, i16, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                                    }
                                    TextKt.m13179c(text, null, j7, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composer2, (i15 & 896) | (i15 & 14) | DriveFile.MODE_READ_WRITE | (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i14 << 6)), 320);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier5 = modifier4;
                            z5 = z4;
                            paddingValues3 = paddingValuesM10949h;
                            j6 = j7;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            j5 = j3;
                            modifier4 = modifier2;
                        }
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                        }
                        ButtonDefaults buttonDefaults2 = ButtonDefaults.f16358a;
                        long themeColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                        int i16 = ButtonDefaults.f16372o;
                        int i17 = i10;
                        final long j8 = j5;
                        ButtonColors buttonColorsM10943b2 = buttonDefaults2.m10943b(themeColor2, 0L, 0L, 0L, composerMo14944y, i16 << 12, 14);
                        float f4 = 0;
                        int i18 = i17 >> 3;
                        composer2 = composerMo14944y;
                        ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b2, buttonDefaults2.m10944c(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), 0.0f, 0.0f, 0.0f, composerMo14944y, (i16 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                            /* JADX INFO: renamed from: b */
                            public final void m111005b(RowScope Button, Composer composer3, int i19) {
                                Intrinsics.m151744j(Button, "$this$Button");
                                if ((i19 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-705234636, i19, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                                }
                                TextKt.m13179c(text, null, j8, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composer2, (i18 & 896) | (i18 & 14) | DriveFile.MODE_READ_WRITE | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i17 << 6)), 320);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier5 = modifier4;
                        z5 = z4;
                        paddingValues3 = paddingValuesM10949h;
                        j6 = j8;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier5 = modifier2;
                        z5 = z3;
                        j6 = j4;
                        paddingValues3 = paddingValues2;
                        composer2 = composerMo14944y;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                j4 = j3;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                        }
                        i5 |= i12;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults3 = ButtonDefaults.f16358a;
                    long themeColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i19 = ButtonDefaults.f16372o;
                    int i110 = i10;
                    final long j9 = j5;
                    ButtonColors buttonColorsM10943b3 = buttonDefaults3.m10943b(themeColor3, 0L, 0L, 0L, composerMo14944y, i19 << 12, 14);
                    float f5 = 0;
                    int i111 = i110 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b3, buttonDefaults3.m10944c(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), 0.0f, 0.0f, 0.0f, composerMo14944y, (i19 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i112) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i112 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i112, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j9, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i111 & 896) | (i111 & 14) | DriveFile.MODE_READ_WRITE | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i110 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j9;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults4 = ButtonDefaults.f16358a;
                    long themeColor4 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i112 = ButtonDefaults.f16372o;
                    int i113 = i10;
                    final long j10 = j5;
                    ButtonColors buttonColorsM10943b4 = buttonDefaults4.m10943b(themeColor4, 0L, 0L, 0L, composerMo14944y, i112 << 12, 14);
                    float f6 = 0;
                    int i114 = i113 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b4, buttonDefaults4.m10944c(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), 0.0f, 0.0f, 0.0f, composerMo14944y, (i112 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i115) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i115 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i115, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j10, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i114 & 896) | (i114 & 14) | DriveFile.MODE_READ_WRITE | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i113 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j10;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                        }
                        i5 |= i12;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults5 = ButtonDefaults.f16358a;
                    long themeColor5 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i115 = ButtonDefaults.f16372o;
                    int i116 = i10;
                    final long j11 = j5;
                    ButtonColors buttonColorsM10943b5 = buttonDefaults5.m10943b(themeColor5, 0L, 0L, 0L, composerMo14944y, i115 << 12, 14);
                    float f7 = 0;
                    int i117 = i116 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b5, buttonDefaults5.m10944c(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7), 0.0f, 0.0f, 0.0f, composerMo14944y, (i115 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i118) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i118 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i118, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j11, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i117 & 896) | (i117 & 14) | DriveFile.MODE_READ_WRITE | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i116 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults6 = ButtonDefaults.f16358a;
                    long themeColor6 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i118 = ButtonDefaults.f16372o;
                    int i119 = i10;
                    final long j12 = j5;
                    ButtonColors buttonColorsM10943b6 = buttonDefaults6.m10943b(themeColor6, 0L, 0L, 0L, composerMo14944y, i118 << 12, 14);
                    float f8 = 0;
                    int i1110 = i119 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b6, buttonDefaults6.m10944c(C1840Dp.m23553h(f8), C1840Dp.m23553h(f8), 0.0f, 0.0f, 0.0f, composerMo14944y, (i118 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i1111) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i1111 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i1111, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j12, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i1110 & 896) | (i1110 & 14) | DriveFile.MODE_READ_WRITE | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i119 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j12;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            j4 = j3;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                i5 |= i12;
            } else {
                paddingValues2 = paddingValues;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults7 = ButtonDefaults.f16358a;
                long themeColor7 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i1111 = ButtonDefaults.f16372o;
                int i1112 = i10;
                final long j13 = j5;
                ButtonColors buttonColorsM10943b7 = buttonDefaults7.m10943b(themeColor7, 0L, 0L, 0L, composerMo14944y, i1111 << 12, 14);
                float f9 = 0;
                int i1113 = i1112 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b7, buttonDefaults7.m10944c(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9), 0.0f, 0.0f, 0.0f, composerMo14944y, (i1111 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i1114) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i1114 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i1114, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j13, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i1113 & 896) | (i1113 & 14) | DriveFile.MODE_READ_WRITE | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i1112 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j13;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults8 = ButtonDefaults.f16358a;
                long themeColor8 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i1114 = ButtonDefaults.f16372o;
                int i1115 = i10;
                final long j14 = j5;
                ButtonColors buttonColorsM10943b8 = buttonDefaults8.m10943b(themeColor8, 0L, 0L, 0L, composerMo14944y, i1114 << 12, 14);
                float f10 = 0;
                int i1116 = i1115 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b8, buttonDefaults8.m10944c(C1840Dp.m23553h(f10), C1840Dp.m23553h(f10), 0.0f, 0.0f, 0.0f, composerMo14944y, (i1114 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i1117) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i1117 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i1117, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j14, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i1116 & 896) | (i1116 & 14) | DriveFile.MODE_READ_WRITE | (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i1115 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j14;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                        }
                        i5 |= i12;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults9 = ButtonDefaults.f16358a;
                    long themeColor9 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i1117 = ButtonDefaults.f16372o;
                    int i1118 = i10;
                    final long j15 = j5;
                    ButtonColors buttonColorsM10943b9 = buttonDefaults9.m10943b(themeColor9, 0L, 0L, 0L, composerMo14944y, i1117 << 12, 14);
                    float f11 = 0;
                    int i1119 = i1118 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b9, buttonDefaults9.m10944c(C1840Dp.m23553h(f11), C1840Dp.m23553h(f11), 0.0f, 0.0f, 0.0f, composerMo14944y, (i1117 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i11110) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i11110 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i11110, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j15, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i1119 & 896) | (i1119 & 14) | DriveFile.MODE_READ_WRITE | (i1119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i1118 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j15;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if (i8 != 0) {
                            jM17843g = Color.INSTANCE.m17843g();
                        } else {
                            jM17843g = j3;
                        }
                        if ((i4 & 32) != 0) {
                            i10 = i5 & (-458753);
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        } else {
                            modifier4 = modifier3;
                            j5 = jM17843g;
                            z4 = z3;
                            paddingValuesM10949h = paddingValues2;
                            i10 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                    }
                    ButtonDefaults buttonDefaults10 = ButtonDefaults.f16358a;
                    long themeColor10 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    int i11110 = ButtonDefaults.f16372o;
                    int i11111 = i10;
                    final long j16 = j5;
                    ButtonColors buttonColorsM10943b10 = buttonDefaults10.m10943b(themeColor10, 0L, 0L, 0L, composerMo14944y, i11110 << 12, 14);
                    float f12 = 0;
                    int i11112 = i11111 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b10, buttonDefaults10.m10944c(C1840Dp.m23553h(f12), C1840Dp.m23553h(f12), 0.0f, 0.0f, 0.0f, composerMo14944y, (i11110 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111005b(RowScope Button, Composer composer3, int i11113) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i11113 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-705234636, i11113, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                            }
                            TextKt.m13179c(text, null, j16, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i11112 & 896) | (i11112 & 14) | DriveFile.MODE_READ_WRITE | (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i11111 << 6)), 320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                    j6 = j16;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            j4 = j3;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                i5 |= i12;
            } else {
                paddingValues2 = paddingValues;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults11 = ButtonDefaults.f16358a;
                long themeColor11 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i11113 = ButtonDefaults.f16372o;
                int i11114 = i10;
                final long j17 = j5;
                ButtonColors buttonColorsM10943b11 = buttonDefaults11.m10943b(themeColor11, 0L, 0L, 0L, composerMo14944y, i11113 << 12, 14);
                float f13 = 0;
                int i11115 = i11114 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b11, buttonDefaults11.m10944c(C1840Dp.m23553h(f13), C1840Dp.m23553h(f13), 0.0f, 0.0f, 0.0f, composerMo14944y, (i11113 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i11116) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i11116 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i11116, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j17, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i11115 & 896) | (i11115 & 14) | DriveFile.MODE_READ_WRITE | (i11115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i11114 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j17;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults12 = ButtonDefaults.f16358a;
                long themeColor12 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i11116 = ButtonDefaults.f16372o;
                int i11117 = i10;
                final long j18 = j5;
                ButtonColors buttonColorsM10943b12 = buttonDefaults12.m10943b(themeColor12, 0L, 0L, 0L, composerMo14944y, i11116 << 12, 14);
                float f14 = 0;
                int i11118 = i11117 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b12, buttonDefaults12.m10944c(C1840Dp.m23553h(f14), C1840Dp.m23553h(f14), 0.0f, 0.0f, 0.0f, composerMo14944y, (i11116 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i11119) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i11119 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i11119, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j18, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i11118 & 896) | (i11118 & 14) | DriveFile.MODE_READ_WRITE | (i11118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i11117 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j18;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                    }
                    i5 |= i12;
                } else {
                    paddingValues2 = paddingValues;
                }
                i5 |= i12;
            } else {
                paddingValues2 = paddingValues;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults13 = ButtonDefaults.f16358a;
                long themeColor13 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i11119 = ButtonDefaults.f16372o;
                int i111110 = i10;
                final long j19 = j5;
                ButtonColors buttonColorsM10943b13 = buttonDefaults13.m10943b(themeColor13, 0L, 0L, 0L, composerMo14944y, i11119 << 12, 14);
                float f15 = 0;
                int i111111 = i111110 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b13, buttonDefaults13.m10944c(C1840Dp.m23553h(f15), C1840Dp.m23553h(f15), 0.0f, 0.0f, 0.0f, composerMo14944y, (i11119 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i111112) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i111112 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i111112, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j19, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i111111 & 896) | (i111111 & 14) | DriveFile.MODE_READ_WRITE | (i111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i111110 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j19;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if (i8 != 0) {
                        jM17843g = Color.INSTANCE.m17843g();
                    } else {
                        jM17843g = j3;
                    }
                    if ((i4 & 32) != 0) {
                        i10 = i5 & (-458753);
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    } else {
                        modifier4 = modifier3;
                        j5 = jM17843g;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                        i10 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
                }
                ButtonDefaults buttonDefaults14 = ButtonDefaults.f16358a;
                long themeColor14 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                int i111112 = ButtonDefaults.f16372o;
                int i111113 = i10;
                final long j110 = j5;
                ButtonColors buttonColorsM10943b14 = buttonDefaults14.m10943b(themeColor14, 0L, 0L, 0L, composerMo14944y, i111112 << 12, 14);
                float f16 = 0;
                int i111114 = i111113 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b14, buttonDefaults14.m10944c(C1840Dp.m23553h(f16), C1840Dp.m23553h(f16), 0.0f, 0.0f, 0.0f, composerMo14944y, (i111112 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111005b(RowScope Button, Composer composer3, int i111115) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i111115 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-705234636, i111115, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                        }
                        TextKt.m13179c(text, null, j110, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i111114 & 896) | (i111114 & 14) | DriveFile.MODE_READ_WRITE | (i111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i111113 << 6)), 320);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
                j6 = j110;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        j4 = j3;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                }
                i5 |= i12;
            } else {
                paddingValues2 = paddingValues;
            }
            i5 |= i12;
        } else {
            paddingValues2 = paddingValues;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j3;
                }
                if ((i4 & 32) != 0) {
                    i10 = i5 & (-458753);
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                } else {
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                    i10 = i5;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j3;
                }
                if ((i4 & 32) != 0) {
                    i10 = i5 & (-458753);
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                } else {
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                    i10 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
            }
            ButtonDefaults buttonDefaults15 = ButtonDefaults.f16358a;
            long themeColor15 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
            int i111115 = ButtonDefaults.f16372o;
            int i111116 = i10;
            final long j111 = j5;
            ButtonColors buttonColorsM10943b15 = buttonDefaults15.m10943b(themeColor15, 0L, 0L, 0L, composerMo14944y, i111115 << 12, 14);
            float f17 = 0;
            int i111117 = i111116 >> 3;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b15, buttonDefaults15.m10944c(C1840Dp.m23553h(f17), C1840Dp.m23553h(f17), 0.0f, 0.0f, 0.0f, composerMo14944y, (i111115 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                /* JADX INFO: renamed from: b */
                public final void m111005b(RowScope Button, Composer composer3, int i111118) {
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i111118 & 17) == 16 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-705234636, i111118, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                    }
                    TextKt.m13179c(text, null, j111, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, (i111117 & 896) | (i111117 & 14) | DriveFile.MODE_READ_WRITE | (i111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i111116 << 6)), 320);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            z5 = z4;
            paddingValues3 = paddingValuesM10949h;
            j6 = j111;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j3;
                }
                if ((i4 & 32) != 0) {
                    i10 = i5 & (-458753);
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                } else {
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                    i10 = i5;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if (i8 != 0) {
                    jM17843g = Color.INSTANCE.m17843g();
                } else {
                    jM17843g = j3;
                }
                if ((i4 & 32) != 0) {
                    i10 = i5 & (-458753);
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                } else {
                    modifier4 = modifier3;
                    j5 = jM17843g;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                    i10 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-237469916, i10, -1, "com.kursx.smartbook.ui.FlatBlueButton (Buttons.kt:111)");
            }
            ButtonDefaults buttonDefaults16 = ButtonDefaults.f16358a;
            long themeColor16 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
            int i111118 = ButtonDefaults.f16372o;
            int i111119 = i10;
            final long j112 = j5;
            ButtonColors buttonColorsM10943b16 = buttonDefaults16.m10943b(themeColor16, 0L, 0L, 0L, composerMo14944y, i111118 << 12, 14);
            float f18 = 0;
            int i1111110 = i111119 >> 3;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b16, buttonDefaults16.m10944c(C1840Dp.m23553h(f18), C1840Dp.m23553h(f18), 0.0f, 0.0f, 0.0f, composerMo14944y, (i111118 << 15) | 54, 28), null, paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-705234636, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$FlatBlueButton$1
                /* JADX INFO: renamed from: b */
                public final void m111005b(RowScope Button, Composer composer3, int i1111111) {
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i1111111 & 17) == 16 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-705234636, i1111111, -1, "com.kursx.smartbook.ui.FlatBlueButton.<anonymous> (Buttons.kt:126)");
                    }
                    TextKt.m13179c(text, null, j112, TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111005b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, (i1111110 & 896) | (i1111110 & 14) | DriveFile.MODE_READ_WRITE | (i1111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (29360128 & (i111119 << 6)), 320);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            z5 = z4;
            paddingValues3 = paddingValuesM10949h;
            j6 = j112;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ButtonsKt.m111001m(text, onClick, modifier5, z5, j6, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m111001m(String str, Function0 function0, Modifier modifier, boolean z2, long j3, PaddingValues paddingValues, int i3, int i4, Composer composer, int i5) {
        m111000l(str, function0, modifier, z2, j3, paddingValues, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public static final void m111002n(final String text, final Function0 onClick, Modifier modifier, boolean z2, PaddingValues paddingValues, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        PaddingValues paddingValues2;
        Modifier modifier3;
        int i8;
        Modifier modifier4;
        PaddingValues paddingValuesM10949h;
        boolean z4;
        Composer composer2;
        final Modifier modifier5;
        final boolean z5;
        final PaddingValues paddingValues3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(onClick, "onClick");
        Composer composerMo14944y = composer.mo14944y(-1734240708);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(text) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClick) ? 32 : 16;
        }
        int i10 = i4 & 4;
        if (i10 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i9;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    i9 = Segment.SIZE;
                    i5 |= i9;
                } else {
                    paddingValues2 = paddingValues;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i8 = i5 & (-57345);
                            modifier4 = modifier3;
                            paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                            z4 = z3;
                        } else {
                            i8 = i5;
                            modifier4 = modifier3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                        }
                        ButtonDefaults buttonDefaults = ButtonDefaults.f16358a;
                        long jM17841e = Color.INSTANCE.m17841e();
                        int i11 = ButtonDefaults.f16372o;
                        int i12 = i8;
                        ButtonColors buttonColorsM10943b = buttonDefaults.m10943b(jM17841e, 0L, 0L, 0L, composerMo14944y, (i11 << 12) | 6, 14);
                        float f3 = 0;
                        int i13 = i12 >> 3;
                        composer2 = composerMo14944y;
                        ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b, buttonDefaults.m10944c(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, 0.0f, 0.0f, composerMo14944y, (i11 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                            /* JADX INFO: renamed from: b */
                            public final void m111006b(RowScope Button, Composer composer3, int i14) {
                                Intrinsics.m151744j(Button, "$this$Button");
                                if ((i14 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1419191220, i14, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                                }
                                TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composer2, (i13 & 896) | (i13 & 14) | DriveFile.MODE_READ_WRITE | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i12 << 9) & 29360128), 256);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier5 = modifier4;
                        z5 = z4;
                        paddingValues3 = paddingValuesM10949h;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        i8 = i5;
                        modifier4 = modifier2;
                    }
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                    }
                    ButtonDefaults buttonDefaults2 = ButtonDefaults.f16358a;
                    long jM17841e2 = Color.INSTANCE.m17841e();
                    int i14 = ButtonDefaults.f16372o;
                    int i15 = i8;
                    ButtonColors buttonColorsM10943b2 = buttonDefaults2.m10943b(jM17841e2, 0L, 0L, 0L, composerMo14944y, (i14 << 12) | 6, 14);
                    float f4 = 0;
                    int i16 = i15 >> 3;
                    composer2 = composerMo14944y;
                    ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b2, buttonDefaults2.m10944c(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), 0.0f, 0.0f, 0.0f, composerMo14944y, (i14 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                        /* JADX INFO: renamed from: b */
                        public final void m111006b(RowScope Button, Composer composer3, int i17) {
                            Intrinsics.m151744j(Button, "$this$Button");
                            if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419191220, i17, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                            }
                            TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, (i16 & 896) | (i16 & 14) | DriveFile.MODE_READ_WRITE | (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i15 << 9) & 29360128), 256);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    z5 = z4;
                    paddingValues3 = paddingValuesM10949h;
                } else {
                    composerMo14944y.mo14930k();
                    modifier5 = modifier2;
                    z5 = z3;
                    paddingValues3 = paddingValues2;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ButtonsKt.m111003o(text, onClick, modifier5, z5, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    paddingValues2 = paddingValues;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                paddingValues2 = paddingValues;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                }
                ButtonDefaults buttonDefaults3 = ButtonDefaults.f16358a;
                long jM17841e3 = Color.INSTANCE.m17841e();
                int i17 = ButtonDefaults.f16372o;
                int i18 = i8;
                ButtonColors buttonColorsM10943b3 = buttonDefaults3.m10943b(jM17841e3, 0L, 0L, 0L, composerMo14944y, (i17 << 12) | 6, 14);
                float f5 = 0;
                int i19 = i18 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b3, buttonDefaults3.m10944c(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), 0.0f, 0.0f, 0.0f, composerMo14944y, (i17 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111006b(RowScope Button, Composer composer3, int i110) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i110 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419191220, i110, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                        }
                        TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i19 & 896) | (i19 & 14) | DriveFile.MODE_READ_WRITE | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i18 << 9) & 29360128), 256);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                }
                ButtonDefaults buttonDefaults4 = ButtonDefaults.f16358a;
                long jM17841e4 = Color.INSTANCE.m17841e();
                int i110 = ButtonDefaults.f16372o;
                int i111 = i8;
                ButtonColors buttonColorsM10943b4 = buttonDefaults4.m10943b(jM17841e4, 0L, 0L, 0L, composerMo14944y, (i110 << 12) | 6, 14);
                float f6 = 0;
                int i112 = i111 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b4, buttonDefaults4.m10944c(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), 0.0f, 0.0f, 0.0f, composerMo14944y, (i110 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111006b(RowScope Button, Composer composer3, int i113) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i113 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419191220, i113, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                        }
                        TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i112 & 896) | (i112 & 14) | DriveFile.MODE_READ_WRITE | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i111 << 9) & 29360128), 256);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m111003o(text, onClick, modifier5, z5, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    paddingValues2 = paddingValues;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                paddingValues2 = paddingValues;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                }
                ButtonDefaults buttonDefaults5 = ButtonDefaults.f16358a;
                long jM17841e5 = Color.INSTANCE.m17841e();
                int i113 = ButtonDefaults.f16372o;
                int i114 = i8;
                ButtonColors buttonColorsM10943b5 = buttonDefaults5.m10943b(jM17841e5, 0L, 0L, 0L, composerMo14944y, (i113 << 12) | 6, 14);
                float f7 = 0;
                int i115 = i114 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b5, buttonDefaults5.m10944c(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7), 0.0f, 0.0f, 0.0f, composerMo14944y, (i113 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111006b(RowScope Button, Composer composer3, int i116) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i116 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419191220, i116, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                        }
                        TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i115 & 896) | (i115 & 14) | DriveFile.MODE_READ_WRITE | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i114 << 9) & 29360128), 256);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i8 = i5 & (-57345);
                        modifier4 = modifier3;
                        paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                        z4 = z3;
                    } else {
                        i8 = i5;
                        modifier4 = modifier3;
                        z4 = z3;
                        paddingValuesM10949h = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
                }
                ButtonDefaults buttonDefaults6 = ButtonDefaults.f16358a;
                long jM17841e6 = Color.INSTANCE.m17841e();
                int i116 = ButtonDefaults.f16372o;
                int i117 = i8;
                ButtonColors buttonColorsM10943b6 = buttonDefaults6.m10943b(jM17841e6, 0L, 0L, 0L, composerMo14944y, (i116 << 12) | 6, 14);
                float f8 = 0;
                int i118 = i117 >> 3;
                composer2 = composerMo14944y;
                ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b6, buttonDefaults6.m10944c(C1840Dp.m23553h(f8), C1840Dp.m23553h(f8), 0.0f, 0.0f, 0.0f, composerMo14944y, (i116 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m111006b(RowScope Button, Composer composer3, int i119) {
                        Intrinsics.m151744j(Button, "$this$Button");
                        if ((i119 & 17) == 16 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419191220, i119, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                        }
                        TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, (i118 & 896) | (i118 & 14) | DriveFile.MODE_READ_WRITE | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i117 << 9) & 29360128), 256);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                z5 = z4;
                paddingValues3 = paddingValuesM10949h;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ButtonsKt.m111003o(text, onClick, modifier5, z5, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i9;
            } else {
                paddingValues2 = paddingValues;
            }
            i9 = Segment.SIZE;
            i5 |= i9;
        } else {
            paddingValues2 = paddingValues;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i8 = i5 & (-57345);
                    modifier4 = modifier3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    z4 = z3;
                } else {
                    i8 = i5;
                    modifier4 = modifier3;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i8 = i5 & (-57345);
                    modifier4 = modifier3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    z4 = z3;
                } else {
                    i8 = i5;
                    modifier4 = modifier3;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
            }
            ButtonDefaults buttonDefaults7 = ButtonDefaults.f16358a;
            long jM17841e7 = Color.INSTANCE.m17841e();
            int i119 = ButtonDefaults.f16372o;
            int i1110 = i8;
            ButtonColors buttonColorsM10943b7 = buttonDefaults7.m10943b(jM17841e7, 0L, 0L, 0L, composerMo14944y, (i119 << 12) | 6, 14);
            float f9 = 0;
            int i1111 = i1110 >> 3;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b7, buttonDefaults7.m10944c(C1840Dp.m23553h(f9), C1840Dp.m23553h(f9), 0.0f, 0.0f, 0.0f, composerMo14944y, (i119 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                /* JADX INFO: renamed from: b */
                public final void m111006b(RowScope Button, Composer composer3, int i1112) {
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i1112 & 17) == 16 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1419191220, i1112, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                    }
                    TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, (i1111 & 896) | (i1111 & 14) | DriveFile.MODE_READ_WRITE | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i1110 << 9) & 29360128), 256);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            z5 = z4;
            paddingValues3 = paddingValuesM10949h;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i8 = i5 & (-57345);
                    modifier4 = modifier3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    z4 = z3;
                } else {
                    i8 = i5;
                    modifier4 = modifier3;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i8 = i5 & (-57345);
                    modifier4 = modifier3;
                    paddingValuesM10949h = ButtonDefaults.f16358a.m10949h();
                    z4 = z3;
                } else {
                    i8 = i5;
                    modifier4 = modifier3;
                    z4 = z3;
                    paddingValuesM10949h = paddingValues2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1734240708, i8, -1, "com.kursx.smartbook.ui.OutlinedButton (Buttons.kt:76)");
            }
            ButtonDefaults buttonDefaults8 = ButtonDefaults.f16358a;
            long jM17841e8 = Color.INSTANCE.m17841e();
            int i1112 = ButtonDefaults.f16372o;
            int i1113 = i8;
            ButtonColors buttonColorsM10943b8 = buttonDefaults8.m10943b(jM17841e8, 0L, 0L, 0L, composerMo14944y, (i1112 << 12) | 6, 14);
            float f10 = 0;
            int i1114 = i1113 >> 3;
            composer2 = composerMo14944y;
            ButtonKt.m10974a(onClick, modifier4, z4, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(6)), buttonColorsM10943b8, buttonDefaults8.m10944c(C1840Dp.m23553h(f10), C1840Dp.m23553h(f10), 0.0f, 0.0f, 0.0f, composerMo14944y, (i1112 << 15) | 54, 28), BorderStrokeKt.m3936a(C1840Dp.m23553h(2), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor()), paddingValuesM10949h, null, ComposableLambdaKt.m16516e(-1419191220, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ButtonsKt$OutlinedButton$1
                /* JADX INFO: renamed from: b */
                public final void m111006b(RowScope Button, Composer composer3, int i1115) {
                    Intrinsics.m151744j(Button, "$this$Button");
                    if ((i1115 & 17) == 16 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1419191220, i1115, -1, "com.kursx.smartbook.ui.OutlinedButton.<anonymous> (Buttons.kt:92)");
                    }
                    TextKt.m13179c(text, null, ((Colors) composer3.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), TextUnitKt.m23667f(13), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m23502b(), false, 1, 0, null, null, composer3, 199680, 3120, 120786);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m111006b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, (i1114 & 896) | (i1114 & 14) | DriveFile.MODE_READ_WRITE | (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i1113 << 9) & 29360128), 256);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            z5 = z4;
            paddingValues3 = paddingValuesM10949h;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ButtonsKt.m111003o(text, onClick, modifier5, z5, paddingValues3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m111003o(String str, Function0 function0, Modifier modifier, boolean z2, PaddingValues paddingValues, int i3, int i4, Composer composer, int i5) {
        m111002n(str, function0, modifier, z2, paddingValues, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
