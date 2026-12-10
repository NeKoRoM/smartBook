package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "width", "height", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Shape;JLandroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DragHandleKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0175  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x0168  */
    /* JADX INFO: renamed from: b */
    public static final void m111034b(Modifier modifier, float f3, float f4, Shape shape, long j3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        float f5;
        int i6;
        float fM23553h;
        int i7;
        Shape extraLarge;
        long j4;
        Modifier modifier3;
        final float fM23553h2;
        int i8;
        final float f6;
        Shape shape2;
        long line;
        final Shape shape3;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i9;
        Composer composerMo14944y = composer.mo14944y(130797143);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                f5 = f3;
                i5 |= composerMo14944y.mo14939t(f5) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    fM23553h = f4;
                    if (composerMo14944y.mo14939t(fM23553h)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        extraLarge = shape;
                        int i12 = composerMo14944y.mo14935p(extraLarge) ? C13781a.f101803n : 1024;
                        i5 |= i12;
                    } else {
                        extraLarge = shape;
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i9;
                    } else {
                        j4 = j3;
                    }
                    i9 = Segment.SIZE;
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i11 != 0) {
                            fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                        } else {
                            fM23553h2 = f5;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h((float) 4.0d);
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                            shape2 = extraLarge;
                        } else {
                            i8 = i5;
                            f6 = fM23553h;
                            shape2 = extraLarge;
                            line = j4;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                        }
                        int i13 = i8 >> 6;
                        SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                            /* JADX INFO: renamed from: b */
                            public final void m111036b(Composer composer2, int i14) {
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1019194204, i14, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                                }
                                BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111036b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i13 & 896), 120);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        fM23553h = f6;
                        shape3 = shape2;
                        j5 = line;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        modifier3 = modifier2;
                        fM23553h2 = f5;
                        shape2 = extraLarge;
                        line = j4;
                    }
                    i8 = i5;
                    f6 = fM23553h;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                    }
                    int i14 = i8 >> 6;
                    SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                        /* JADX INFO: renamed from: b */
                        public final void m111036b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1019194204, i15, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                            }
                            BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i14 & 896), 120);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM23553h = f6;
                    shape3 = shape2;
                    j5 = line;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    fM23553h2 = f5;
                    shape3 = extraLarge;
                    j5 = j4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final float f7 = fM23553h2;
                    final float f8 = fM23553h;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DragHandleKt.m111035c(modifier4, f7, f8, shape3, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            fM23553h = f4;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    extraLarge = shape;
                    if (composerMo14944y.mo14935p(extraLarge)) {
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                }
                int i15 = i8 >> 6;
                SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                    /* JADX INFO: renamed from: b */
                    public final void m111036b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1019194204, i16, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i15 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM23553h = f6;
                shape3 = shape2;
                j5 = line;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                }
                int i16 = i8 >> 6;
                SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                    /* JADX INFO: renamed from: b */
                    public final void m111036b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1019194204, i17, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i16 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM23553h = f6;
                shape3 = shape2;
                j5 = line;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final float f9 = fM23553h2;
                final float f10 = fM23553h;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DragHandleKt.m111035c(modifier5, f9, f10, shape3, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        f5 = f3;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                fM23553h = f4;
                if (composerMo14944y.mo14939t(fM23553h)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    extraLarge = shape;
                    if (composerMo14944y.mo14935p(extraLarge)) {
                    }
                    i5 |= i12;
                } else {
                    extraLarge = shape;
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i9;
                } else {
                    j4 = j3;
                }
                i9 = Segment.SIZE;
                i5 |= i9;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                }
                int i17 = i8 >> 6;
                SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                    /* JADX INFO: renamed from: b */
                    public final void m111036b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1019194204, i18, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i17 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM23553h = f6;
                shape3 = shape2;
                j5 = line;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                    } else {
                        fM23553h2 = f5;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h((float) 4.0d);
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                        shape2 = extraLarge;
                        i8 = i5;
                        f6 = fM23553h;
                    } else {
                        i8 = i5;
                        f6 = fM23553h;
                        shape2 = extraLarge;
                        line = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
                }
                int i18 = i8 >> 6;
                SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                    /* JADX INFO: renamed from: b */
                    public final void m111036b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1019194204, i19, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                        }
                        BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i18 & 896), 120);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM23553h = f6;
                shape3 = shape2;
                j5 = line;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final float f11 = fM23553h2;
                final float f12 = fM23553h;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DragHandleKt.m111035c(modifier6, f11, f12, shape3, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        fM23553h = f4;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                extraLarge = shape;
                if (composerMo14944y.mo14935p(extraLarge)) {
                }
                i5 |= i12;
            } else {
                extraLarge = shape;
            }
            i5 |= i12;
        } else {
            extraLarge = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i9;
            } else {
                j4 = j3;
            }
            i9 = Segment.SIZE;
            i5 |= i9;
        } else {
            j4 = j3;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                } else {
                    fM23553h2 = f5;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h((float) 4.0d);
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                    shape2 = extraLarge;
                    i8 = i5;
                    f6 = fM23553h;
                } else {
                    i8 = i5;
                    f6 = fM23553h;
                    shape2 = extraLarge;
                    line = j4;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                } else {
                    fM23553h2 = f5;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h((float) 4.0d);
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                    shape2 = extraLarge;
                    i8 = i5;
                    f6 = fM23553h;
                } else {
                    i8 = i5;
                    f6 = fM23553h;
                    shape2 = extraLarge;
                    line = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
            }
            int i19 = i8 >> 6;
            SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                /* JADX INFO: renamed from: b */
                public final void m111036b(Composer composer2, int i110) {
                    if ((i110 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1019194204, i110, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                    }
                    BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111036b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i19 & 896), 120);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM23553h = f6;
            shape3 = shape2;
            j5 = line;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                } else {
                    fM23553h2 = f5;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h((float) 4.0d);
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                    shape2 = extraLarge;
                    i8 = i5;
                    f6 = fM23553h;
                } else {
                    i8 = i5;
                    f6 = fM23553h;
                    shape2 = extraLarge;
                    line = j4;
                }
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h((float) 32.0d);
                } else {
                    fM23553h2 = f5;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h((float) 4.0d);
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    extraLarge = MaterialTheme.f18408a.m12008b(composerMo14944y, MaterialTheme.f18409b).getExtraLarge();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    line = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getLine();
                    shape2 = extraLarge;
                    i8 = i5;
                    f6 = fM23553h;
                } else {
                    i8 = i5;
                    f6 = fM23553h;
                    shape2 = extraLarge;
                    line = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(130797143, i8, -1, "com.kursx.smartbook.ui.DragHandle (DragHandle.kt:21)");
            }
            int i110 = i8 >> 6;
            SurfaceKt.m12940a(PaddingKt.m5393k(modifier3, 0.0f, C1840Dp.m23553h(8), 1, null), shape2, line, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(1019194204, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DragHandleKt$DragHandle$1
                /* JADX INFO: renamed from: b */
                public final void m111036b(Composer composer2, int i111) {
                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1019194204, i111, -1, "com.kursx.smartbook.ui.DragHandle.<anonymous> (DragHandle.kt:28)");
                    }
                    BoxKt.m5073a(SizeKt.m5476v(Modifier.INSTANCE, fM23553h2, f6), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111036b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (i110 & 896), 120);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM23553h = f6;
            shape3 = shape2;
            j5 = line;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final float f13 = fM23553h2;
            final float f14 = fM23553h;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DragHandleKt.m111035c(modifier7, f13, f14, shape3, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m111035c(Modifier modifier, float f3, float f4, Shape shape, long j3, int i3, int i4, Composer composer, int i5) {
        m111034b(modifier, f3, f4, shape, j3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
