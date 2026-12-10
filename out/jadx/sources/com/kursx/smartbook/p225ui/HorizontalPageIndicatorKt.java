package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a^\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\t2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0016¢\u0006\u0002\b\u00142\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0016¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/ui/PageIndicatorState;", "pageIndicatorState", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unselectedColor", "Landroidx/compose/ui/unit/Dp;", "indicatorSize", "", "maxNumberOfIndicators", "spacing", "Landroidx/compose/ui/graphics/Shape;", "indicatorShape", "Lkotlin/Function1;", "", "onClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/ui/PageIndicatorState;Landroidx/compose/ui/Modifier;JJFIFLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "pagesOnScreen", "Landroidx/compose/runtime/Composable;", "indicatorFactory", "Lkotlin/Function0;", "spacerLeft", "spacerRight", "g", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HorizontalPageIndicatorKt {
    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:122:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x016b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0172  */
    /* JADX WARN: Code duplicated, block: B:129:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0237  */
    /* JADX WARN: Code duplicated, block: B:156:0x023f  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    /* JADX INFO: renamed from: d */
    public static final void m111077d(final PageIndicatorState pageIndicatorState, Modifier modifier, long j3, long j4, float f3, int i3, float f4, Shape shape, Function1 function1, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        long onBackground;
        long jM17826l;
        int i7;
        float f5;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Shape shapeM6881f;
        int i13;
        int i14;
        final float fM23553h;
        int i15;
        float fM23553h2;
        Function1 function2;
        Object objMo14909L;
        int iMin;
        boolean zMo14940u;
        Object objMo14909L2;
        final long j5;
        final long j6;
        final int i16;
        final float f6;
        final Function1 function3;
        final Shape shape2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(pageIndicatorState, "pageIndicatorState");
        Composer composerMo14944y = composer.mo14944y(-1876761949);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = ((i4 & 8) == 0 ? composerMo14944y.mo14935p(pageIndicatorState) : composerMo14944y.mo14911N(pageIndicatorState) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i17 = i5 & 2;
        if (i17 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if ((i5 & 4) == 0) {
                    onBackground = j3;
                    int i18 = composerMo14944y.mo14941v(onBackground) ? 256 : 128;
                    i6 |= i18;
                } else {
                    onBackground = j3;
                }
                i6 |= i18;
            } else {
                onBackground = j3;
            }
            if ((i4 & 3072) == 0) {
                if ((i5 & 8) == 0) {
                    jM17826l = j4;
                    int i19 = composerMo14944y.mo14941v(jM17826l) ? C13781a.f101803n : 1024;
                    i6 |= i19;
                } else {
                    jM17826l = j4;
                }
                i6 |= i19;
            } else {
                jM17826l = j4;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    f5 = f3;
                    if (composerMo14944y.mo14939t(f5)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                if ((i4 & 12582912) == 0) {
                    if ((i5 & 128) == 0) {
                        shapeM6881f = shape;
                        int i20 = composerMo14944y.mo14935p(shapeM6881f) ? 8388608 : 4194304;
                        i6 |= i20;
                    } else {
                        shapeM6881f = shape;
                    }
                    i6 |= i20;
                } else {
                    shapeM6881f = shape;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                if ((i6 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i5 & 4) != 0) {
                            onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            fM23553h = C1840Dp.m23553h(6);
                        } else {
                            fM23553h = f5;
                        }
                        i15 = i9 == 0 ? i3 : 6;
                        if (i11 != 0) {
                            fM23553h2 = C1840Dp.m23553h(4);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i5 & 128) != 0) {
                            shapeM6881f = RoundedCornerShapeKt.m6881f();
                            i6 &= -29360129;
                        }
                        if (i13 != 0) {
                            composerMo14944y.mo14936q(1043451374);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function2 = (Function1) objMo14909L;
                            composerMo14944y.mo14933n();
                        } else {
                            function2 = function1;
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        if ((i5 & 8) != 0) {
                            i6 &= -7169;
                        }
                        if ((i5 & 128) != 0) {
                            i6 &= -29360129;
                        }
                        i15 = i3;
                        fM23553h2 = f4;
                        function2 = function1;
                        fM23553h = f5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
                    }
                    int iMo104647c = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
                    float fMo104647c = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c;
                    float fM23553h3 = C1840Dp.m23553h(fM23553h2 / 2);
                    final float fM23553h4 = C1840Dp.m23553h(fM23553h + fM23553h2);
                    iMin = Math.min(i15, pageIndicatorState.getF112130c());
                    int i21 = i15;
                    int iMo104645a = pageIndicatorState.getF112130c();
                    float f7 = fM23553h2;
                    composerMo14944y.mo14936q(1043466105);
                    zMo14940u = composerMo14944y.mo14940u(iMo104645a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14940u || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final PagesState pagesState = (PagesState) objMo14909L2;
                    composerMo14944y.mo14933n();
                    pagesState.m111118e(iMo104647c, fMo104647c);
                    Function1 function4 = function2;
                    Shape shape3 = shapeM6881f;
                    m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h3, fM23553h, pagesState, shapeM6881f, jM17826l, onBackground, fMo104647c, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                        /* JADX INFO: renamed from: b */
                        public final void m111085b(Composer composer2, int i22) {
                            if ((i22 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-624901520, i22, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                            }
                            SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState.m111116c() * fM23553h4)), fM23553h), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111085b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                        /* JADX INFO: renamed from: b */
                        public final void m111086b(Composer composer2, int i22) {
                            if ((i22 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-758025029, i22, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                            }
                            SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState.getSmoothProgress() * fM23553h4)), fM23553h), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111086b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f5 = fM23553h;
                    j5 = onBackground;
                    j6 = jM17826l;
                    i16 = i21;
                    f6 = f7;
                    function3 = function4;
                    shape2 = shape3;
                } else {
                    composerMo14944y.mo14930k();
                    j5 = onBackground;
                    i16 = i3;
                    f6 = f4;
                    long j7 = jM17826l;
                    function3 = function1;
                    shape2 = shapeM6881f;
                    j6 = j7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier3 = modifier2;
                    final float f8 = f5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HorizontalPageIndicatorKt.m111079f(pageIndicatorState, modifier3, j5, j6, f8, i16, f6, shape2, function3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i6 |= 24576;
            f5 = f3;
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    shapeM6881f = shape;
                    if (composerMo14944y.mo14935p(shapeM6881f)) {
                    }
                    i6 |= i20;
                } else {
                    shapeM6881f = shape;
                }
                i6 |= i20;
            } else {
                shapeM6881f = shape;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            if ((i6 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
                }
                int iMo104647c2 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
                float fMo104647c2 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c2;
                float fM23553h5 = C1840Dp.m23553h(fM23553h2 / 2);
                final float fM23553h6 = C1840Dp.m23553h(fM23553h + fM23553h2);
                iMin = Math.min(i15, pageIndicatorState.getF112130c());
                int i22 = i15;
                int iMo104645a2 = pageIndicatorState.getF112130c();
                float f9 = fM23553h2;
                composerMo14944y.mo14936q(1043466105);
                zMo14940u = composerMo14944y.mo14940u(iMo104645a2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14940u) {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final PagesState pagesState2 = (PagesState) objMo14909L2;
                composerMo14944y.mo14933n();
                pagesState2.m111118e(iMo104647c2, fMo104647c2);
                Function1 function5 = function2;
                Shape shape4 = shapeM6881f;
                m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h5, fM23553h, pagesState2, shapeM6881f, jM17826l, onBackground, fMo104647c2, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                    /* JADX INFO: renamed from: b */
                    public final void m111085b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-624901520, i23, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState2.m111116c() * fM23553h6)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111085b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                    /* JADX INFO: renamed from: b */
                    public final void m111086b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-758025029, i23, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState2.getSmoothProgress() * fM23553h6)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111086b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f5 = fM23553h;
                j5 = onBackground;
                j6 = jM17826l;
                i16 = i22;
                f6 = f9;
                function3 = function5;
                shape2 = shape4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
                }
                int iMo104647c3 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
                float fMo104647c3 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c3;
                float fM23553h7 = C1840Dp.m23553h(fM23553h2 / 2);
                final float fM23553h8 = C1840Dp.m23553h(fM23553h + fM23553h2);
                iMin = Math.min(i15, pageIndicatorState.getF112130c());
                int i23 = i15;
                int iMo104645a3 = pageIndicatorState.getF112130c();
                float f10 = fM23553h2;
                composerMo14944y.mo14936q(1043466105);
                zMo14940u = composerMo14944y.mo14940u(iMo104645a3);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14940u) {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final PagesState pagesState3 = (PagesState) objMo14909L2;
                composerMo14944y.mo14933n();
                pagesState3.m111118e(iMo104647c3, fMo104647c3);
                Function1 function6 = function2;
                Shape shape5 = shapeM6881f;
                m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h7, fM23553h, pagesState3, shapeM6881f, jM17826l, onBackground, fMo104647c3, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                    /* JADX INFO: renamed from: b */
                    public final void m111085b(Composer composer2, int i24) {
                        if ((i24 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-624901520, i24, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState3.m111116c() * fM23553h8)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111085b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                    /* JADX INFO: renamed from: b */
                    public final void m111086b(Composer composer2, int i24) {
                        if ((i24 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-758025029, i24, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState3.getSmoothProgress() * fM23553h8)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111086b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f5 = fM23553h;
                j5 = onBackground;
                j6 = jM17826l;
                i16 = i23;
                f6 = f10;
                function3 = function6;
                shape2 = shape5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier2;
                final float f11 = f5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.q
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HorizontalPageIndicatorKt.m111079f(pageIndicatorState, modifier4, j5, j6, f11, i16, f6, shape2, function3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            if ((i5 & 4) == 0) {
                onBackground = j3;
                if (composerMo14944y.mo14941v(onBackground)) {
                }
                i6 |= i18;
            } else {
                onBackground = j3;
            }
            i6 |= i18;
        } else {
            onBackground = j3;
        }
        if ((i4 & 3072) == 0) {
            if ((i5 & 8) == 0) {
                jM17826l = j4;
                if (composerMo14944y.mo14941v(jM17826l)) {
                }
                i6 |= i19;
            } else {
                jM17826l = j4;
            }
            i6 |= i19;
        } else {
            jM17826l = j4;
        }
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                f5 = f3;
                if (composerMo14944y.mo14939t(f5)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    shapeM6881f = shape;
                    if (composerMo14944y.mo14935p(shapeM6881f)) {
                    }
                    i6 |= i20;
                } else {
                    shapeM6881f = shape;
                }
                i6 |= i20;
            } else {
                shapeM6881f = shape;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            if ((i6 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
                }
                int iMo104647c4 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
                float fMo104647c4 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c4;
                float fM23553h9 = C1840Dp.m23553h(fM23553h2 / 2);
                final float fM23553h10 = C1840Dp.m23553h(fM23553h + fM23553h2);
                iMin = Math.min(i15, pageIndicatorState.getF112130c());
                int i24 = i15;
                int iMo104645a4 = pageIndicatorState.getF112130c();
                float f12 = fM23553h2;
                composerMo14944y.mo14936q(1043466105);
                zMo14940u = composerMo14944y.mo14940u(iMo104645a4);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14940u) {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final PagesState pagesState4 = (PagesState) objMo14909L2;
                composerMo14944y.mo14933n();
                pagesState4.m111118e(iMo104647c4, fMo104647c4);
                Function1 function7 = function2;
                Shape shape6 = shapeM6881f;
                m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h9, fM23553h, pagesState4, shapeM6881f, jM17826l, onBackground, fMo104647c4, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                    /* JADX INFO: renamed from: b */
                    public final void m111085b(Composer composer2, int i25) {
                        if ((i25 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-624901520, i25, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState4.m111116c() * fM23553h10)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111085b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                    /* JADX INFO: renamed from: b */
                    public final void m111086b(Composer composer2, int i25) {
                        if ((i25 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-758025029, i25, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState4.getSmoothProgress() * fM23553h10)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111086b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f5 = fM23553h;
                j5 = onBackground;
                j6 = jM17826l;
                i16 = i24;
                f6 = f12;
                function3 = function7;
                shape2 = shape6;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i5 & 4) != 0) {
                        onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                        i6 &= -897;
                    }
                    if ((i5 & 8) != 0) {
                        jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        i6 &= -7169;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f5;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        fM23553h2 = C1840Dp.m23553h(4);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i5 & 128) != 0) {
                        shapeM6881f = RoundedCornerShapeKt.m6881f();
                        i6 &= -29360129;
                    }
                    if (i13 != 0) {
                        composerMo14944y.mo14936q(1043451374);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function2 = (Function1) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        function2 = function1;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
                }
                int iMo104647c5 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
                float fMo104647c5 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c5;
                float fM23553h11 = C1840Dp.m23553h(fM23553h2 / 2);
                final float fM23553h12 = C1840Dp.m23553h(fM23553h + fM23553h2);
                iMin = Math.min(i15, pageIndicatorState.getF112130c());
                int i25 = i15;
                int iMo104645a5 = pageIndicatorState.getF112130c();
                float f13 = fM23553h2;
                composerMo14944y.mo14936q(1043466105);
                zMo14940u = composerMo14944y.mo14940u(iMo104645a5);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14940u) {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final PagesState pagesState5 = (PagesState) objMo14909L2;
                composerMo14944y.mo14933n();
                pagesState5.m111118e(iMo104647c5, fMo104647c5);
                Function1 function8 = function2;
                Shape shape7 = shapeM6881f;
                m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h11, fM23553h, pagesState5, shapeM6881f, jM17826l, onBackground, fMo104647c5, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                    /* JADX INFO: renamed from: b */
                    public final void m111085b(Composer composer2, int i26) {
                        if ((i26 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-624901520, i26, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState5.m111116c() * fM23553h12)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111085b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                    /* JADX INFO: renamed from: b */
                    public final void m111086b(Composer composer2, int i26) {
                        if ((i26 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-758025029, i26, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                        }
                        SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState5.getSmoothProgress() * fM23553h12)), fM23553h), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111086b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f5 = fM23553h;
                j5 = onBackground;
                j6 = jM17826l;
                i16 = i25;
                f6 = f13;
                function3 = function8;
                shape2 = shape7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                final float f14 = f5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.q
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HorizontalPageIndicatorKt.m111079f(pageIndicatorState, modifier5, j5, j6, f14, i16, f6, shape2, function3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 |= 24576;
        f5 = f3;
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14940u(i3)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i6 |= i10;
        }
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i6 |= i12;
        }
        if ((i4 & 12582912) == 0) {
            if ((i5 & 128) == 0) {
                shapeM6881f = shape;
                if (composerMo14944y.mo14935p(shapeM6881f)) {
                }
                i6 |= i20;
            } else {
                shapeM6881f = shape;
            }
            i6 |= i20;
        } else {
            shapeM6881f = shape;
        }
        i13 = i5 & 256;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i6 |= i14;
        }
        if ((i6 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f5;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h(4);
                } else {
                    fM23553h2 = f4;
                }
                if ((i5 & 128) != 0) {
                    shapeM6881f = RoundedCornerShapeKt.m6881f();
                    i6 &= -29360129;
                }
                if (i13 != 0) {
                    composerMo14944y.mo14936q(1043451374);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    function2 = function1;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f5;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h(4);
                } else {
                    fM23553h2 = f4;
                }
                if ((i5 & 128) != 0) {
                    shapeM6881f = RoundedCornerShapeKt.m6881f();
                    i6 &= -29360129;
                }
                if (i13 != 0) {
                    composerMo14944y.mo14936q(1043451374);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    function2 = function1;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
            }
            int iMo104647c6 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
            float fMo104647c6 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c6;
            float fM23553h13 = C1840Dp.m23553h(fM23553h2 / 2);
            final float fM23553h14 = C1840Dp.m23553h(fM23553h + fM23553h2);
            iMin = Math.min(i15, pageIndicatorState.getF112130c());
            int i26 = i15;
            int iMo104645a6 = pageIndicatorState.getF112130c();
            float f15 = fM23553h2;
            composerMo14944y.mo14936q(1043466105);
            zMo14940u = composerMo14944y.mo14940u(iMo104645a6);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14940u) {
                objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final PagesState pagesState6 = (PagesState) objMo14909L2;
            composerMo14944y.mo14933n();
            pagesState6.m111118e(iMo104647c6, fMo104647c6);
            Function1 function9 = function2;
            Shape shape8 = shapeM6881f;
            m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h13, fM23553h, pagesState6, shapeM6881f, jM17826l, onBackground, fMo104647c6, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                /* JADX INFO: renamed from: b */
                public final void m111085b(Composer composer2, int i27) {
                    if ((i27 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-624901520, i27, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                    }
                    SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState6.m111116c() * fM23553h14)), fM23553h), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111085b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                /* JADX INFO: renamed from: b */
                public final void m111086b(Composer composer2, int i27) {
                    if ((i27 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-758025029, i27, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                    }
                    SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState6.getSmoothProgress() * fM23553h14)), fM23553h), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111086b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f5 = fM23553h;
            j5 = onBackground;
            j6 = jM17826l;
            i16 = i26;
            f6 = f15;
            function3 = function9;
            shape2 = shape8;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f5;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h(4);
                } else {
                    fM23553h2 = f4;
                }
                if ((i5 & 128) != 0) {
                    shapeM6881f = RoundedCornerShapeKt.m6881f();
                    i6 &= -29360129;
                }
                if (i13 != 0) {
                    composerMo14944y.mo14936q(1043451374);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    function2 = function1;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    onBackground = MaterialTheme.f18408a.m12007a(composerMo14944y, MaterialTheme.f18409b).getOnBackground();
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    jM17826l = Color.m17826l(onBackground, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    i6 &= -7169;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f5;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    fM23553h2 = C1840Dp.m23553h(4);
                } else {
                    fM23553h2 = f4;
                }
                if ((i5 & 128) != 0) {
                    shapeM6881f = RoundedCornerShapeKt.m6881f();
                    i6 &= -29360129;
                }
                if (i13 != 0) {
                    composerMo14944y.mo14936q(1043451374);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HorizontalPageIndicatorKt.m111078e(((Integer) obj).intValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function2 = (Function1) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    function2 = function1;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1876761949, i6, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator (HorizontalPageIndicator.kt:42)");
            }
            int iMo104647c7 = (int) (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b());
            float fMo104647c7 = (pageIndicatorState.mo104647c() + pageIndicatorState.mo104646b()) - iMo104647c7;
            float fM23553h15 = C1840Dp.m23553h(fM23553h2 / 2);
            final float fM23553h16 = C1840Dp.m23553h(fM23553h + fM23553h2);
            iMin = Math.min(i15, pageIndicatorState.getF112130c());
            int i27 = i15;
            int iMo104645a7 = pageIndicatorState.getF112130c();
            float f16 = fM23553h2;
            composerMo14944y.mo14936q(1043466105);
            zMo14940u = composerMo14944y.mo14940u(iMo104645a7);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14940u) {
                objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new PagesState(pageIndicatorState.getF112130c(), iMin);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final PagesState pagesState7 = (PagesState) objMo14909L2;
            composerMo14944y.mo14933n();
            pagesState7.m111118e(iMo104647c7, fMo104647c7);
            Function1 function10 = function2;
            Shape shape9 = shapeM6881f;
            m111080g(modifier2, iMin, ComposableLambdaKt.m16516e(-918215407, true, new C16096xc85a562f(fM23553h15, fM23553h, pagesState7, shapeM6881f, jM17826l, onBackground, fMo104647c7, function2), composerMo14944y, 54), ComposableLambdaKt.m16516e(-624901520, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerLeft$1
                /* JADX INFO: renamed from: b */
                public final void m111085b(Composer composer2, int i28) {
                    if ((i28 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-624901520, i28, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:86)");
                    }
                    SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState7.m111116c() * fM23553h16)), fM23553h), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111085b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-758025029, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.HorizontalPageIndicatorKt$HorizontalPageIndicator$spacerRight$1
                /* JADX INFO: renamed from: b */
                public final void m111086b(Composer composer2, int i28) {
                    if ((i28 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-758025029, i28, -1, "com.kursx.smartbook.ui.HorizontalPageIndicator.<anonymous> (HorizontalPageIndicator.kt:93)");
                    }
                    SpacerKt.m5502a(SizeKt.m5463i(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(pagesState7.getSmoothProgress() * fM23553h16)), fM23553h), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111086b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 28032);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f5 = fM23553h;
            j5 = onBackground;
            j6 = jM17826l;
            i16 = i27;
            f6 = f16;
            function3 = function10;
            shape2 = shape9;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier6 = modifier2;
            final float f17 = f5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HorizontalPageIndicatorKt.m111079f(pageIndicatorState, modifier6, j5, j6, f17, i16, f6, shape2, function3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m111078e(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111079f(PageIndicatorState pageIndicatorState, Modifier modifier, long j3, long j4, float f3, int i3, float f4, Shape shape, Function1 function1, int i4, int i5, Composer composer, int i6) {
        m111077d(pageIndicatorState, modifier, j3, j4, f3, i3, f4, shape, function1, composer, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    private static final void m111080g(final Modifier modifier, final int i3, final Function3 function3, final Function2 function2, final Function2 function4, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-506886543);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-506886543, i5, -1, "com.kursx.smartbook.ui.LinearPageIndicator (HorizontalPageIndicator.kt:140)");
            }
            Modifier modifierM5462h = SizeKt.m5462h(modifier, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16909a(), composerMo14944y, 54);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            function2.invoke(composerMo14944y, Integer.valueOf((i5 >> 9) & 14));
            composerMo14944y.mo14936q(2108519991);
            if (i3 >= 0) {
                int i6 = 0;
                while (true) {
                    function3.invoke(Integer.valueOf(i6), composerMo14944y, Integer.valueOf((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    if (i6 == i3) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            composerMo14944y.mo14933n();
            function4.invoke(composerMo14944y, Integer.valueOf((i5 >> 12) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HorizontalPageIndicatorKt.m111081h(modifier, i3, function3, function2, function4, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m111081h(Modifier modifier, int i3, Function3 function3, Function2 function2, Function2 function4, int i4, Composer composer, int i5) {
        m111080g(modifier, i3, function3, function2, function4, composer, RecomposeScopeImplKt.m15433a(i4 | 1));
        return Unit.f175455a;
    }
}
