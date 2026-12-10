package com.kursx.smartbook.p225ui;

import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.Placeable;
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
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ap\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\f\b\u0002\u0010\f\u001a\u00060\u0004j\u0002`\u00052\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aj\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\n\u0010\f\u001a\u00060\u0004j\u0002`\u00052\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016*\n\u0010\u0017\"\u00020\u00042\u00020\u0004¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/kursx/smartbook/ui/SizeMode;", "mainAxisSize", "Lcom/kursx/smartbook/ui/MainAxisAlignment;", "Lcom/kursx/smartbook/ui/FlowMainAxisAlignment;", "mainAxisAlignment", "Landroidx/compose/ui/unit/Dp;", "mainAxisSpacing", "Lcom/kursx/smartbook/ui/FlowCrossAxisAlignment;", "crossAxisAlignment", "crossAxisSpacing", "lastLineMainAxisAlignment", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Lcom/kursx/smartbook/ui/SizeMode;Lcom/kursx/smartbook/ui/MainAxisAlignment;FLcom/kursx/smartbook/ui/FlowCrossAxisAlignment;FLcom/kursx/smartbook/ui/MainAxisAlignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lcom/kursx/smartbook/ui/LayoutOrientation;", "orientation", "c", "(Landroidx/compose/ui/Modifier;Lcom/kursx/smartbook/ui/LayoutOrientation;Lcom/kursx/smartbook/ui/SizeMode;Lcom/kursx/smartbook/ui/MainAxisAlignment;FLcom/kursx/smartbook/ui/FlowCrossAxisAlignment;FLcom/kursx/smartbook/ui/MainAxisAlignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FlowMainAxisAlignment", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowRowKt {
    /* JADX INFO: renamed from: c */
    private static final void m111062c(final Modifier modifier, final LayoutOrientation layoutOrientation, final SizeMode sizeMode, final MainAxisAlignment mainAxisAlignment, final float f3, final FlowCrossAxisAlignment flowCrossAxisAlignment, final float f4, final MainAxisAlignment mainAxisAlignment2, final Function2 function2, Composer composer, final int i3) {
        int i4;
        int i5;
        Composer composerMo14944y = composer.mo14944y(-2058818898);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(layoutOrientation) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(sizeMode) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(mainAxisAlignment) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(flowCrossAxisAlignment) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= composerMo14944y.mo14935p(mainAxisAlignment2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 67108864 : 33554432;
        }
        if ((i4 & 38347923) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2058818898, i4, -1, "com.kursx.smartbook.ui.Flow (FlowRow.kt:123)");
            }
            composerMo14944y.mo14936q(326661255);
            boolean z2 = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((57344 & i4) == 16384) | ((3670016 & i4) == 1048576) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((29360128 & i4) == 8388608) | ((458752 & i4) == 131072);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                i5 = 0;
                objMo14909L = new FlowRowKt$Flow$1$1(layoutOrientation, f3, sizeMode, f4, mainAxisAlignment, mainAxisAlignment2, flowCrossAxisAlignment);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                i5 = 0;
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            composerMo14944y.mo14933n();
            int i6 = ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i4 >> 24) & 14);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, i5);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i7 = ((i6 << 6) & 896) | 6;
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i7 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlowRowKt.m111066g(modifier, layoutOrientation, sizeMode, mainAxisAlignment, f3, flowCrossAxisAlignment, f4, mainAxisAlignment2, function2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0142  */
    /* JADX WARN: Code duplicated, block: B:108:0x0147  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x0175  */
    /* JADX WARN: Code duplicated, block: B:124:0x0187  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX INFO: renamed from: d */
    public static final void m111063d(Modifier modifier, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, float f3, FlowCrossAxisAlignment flowCrossAxisAlignment, float f4, MainAxisAlignment mainAxisAlignment2, final Function2 content, Composer composer, final int i3, final int i4) {
        int i5;
        SizeMode sizeMode2;
        int i6;
        MainAxisAlignment mainAxisAlignment3;
        int i7;
        int i8;
        float fM23553h;
        int i9;
        int i10;
        FlowCrossAxisAlignment flowCrossAxisAlignment2;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        float fM23553h2;
        MainAxisAlignment mainAxisAlignment4;
        MainAxisAlignment mainAxisAlignment5;
        float f5;
        FlowCrossAxisAlignment flowCrossAxisAlignment3;
        Modifier modifier3;
        final Modifier modifier4;
        final SizeMode sizeMode3;
        final MainAxisAlignment mainAxisAlignment6;
        final float f6;
        final FlowCrossAxisAlignment flowCrossAxisAlignment4;
        final float f7;
        final MainAxisAlignment mainAxisAlignment7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15;
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(1935281330);
        int i16 = i4 & 1;
        if (i16 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                sizeMode2 = sizeMode;
                i5 |= composerMo14944y.mo14935p(sizeMode2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    mainAxisAlignment3 = mainAxisAlignment;
                    if (composerMo14944y.mo14935p(mainAxisAlignment3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        fM23553h = f3;
                        if (composerMo14944y.mo14939t(fM23553h)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                            if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 32;
                        if (i12 != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14939t(f4)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((i3 & 1572864) != 0) {
                            if ((i4 & 64) == 0 || !composerMo14944y.mo14935p(mainAxisAlignment2)) {
                                i15 = 524288;
                            } else {
                                i15 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            }
                            i5 |= i15;
                        }
                        if ((i4 & 128) != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(content)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i5 |= i14;
                        }
                        if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i17 != 0) {
                                    sizeMode2 = SizeMode.Wrap;
                                }
                                if (i6 != 0) {
                                    mainAxisAlignment3 = MainAxisAlignment.f121309d;
                                }
                                if (i8 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                }
                                if (i10 != 0) {
                                    flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                                }
                                if (i12 != 0) {
                                    fM23553h2 = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h2 = f4;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                    mainAxisAlignment5 = mainAxisAlignment3;
                                    mainAxisAlignment4 = mainAxisAlignment5;
                                } else {
                                    mainAxisAlignment4 = mainAxisAlignment2;
                                    mainAxisAlignment5 = mainAxisAlignment3;
                                }
                                f5 = fM23553h;
                                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                modifier3 = modifier2;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                fM23553h2 = f4;
                                mainAxisAlignment4 = mainAxisAlignment2;
                                sizeMode2 = sizeMode2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                f5 = fM23553h;
                                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                modifier3 = modifier;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                            }
                            int i18 = i5 << 3;
                            m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | (i18 & 234881024));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            sizeMode3 = sizeMode2;
                            mainAxisAlignment6 = mainAxisAlignment5;
                            f6 = f5;
                            flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                            f7 = fM23553h2;
                            mainAxisAlignment7 = mainAxisAlignment4;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier;
                            f7 = f4;
                            sizeMode3 = sizeMode2;
                            mainAxisAlignment6 = mainAxisAlignment3;
                            f6 = fM23553h;
                            flowCrossAxisAlignment4 = flowCrossAxisAlignment2;
                            mainAxisAlignment7 = mainAxisAlignment2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 64) == 0) {
                            i15 = 524288;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 128) != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(content)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                    if ((4793491 & i5) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i19 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (i19 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i110 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i110 & 896) | (i110 & 7168) | (57344 & i110) | (458752 & i110) | (3670016 & i110) | (29360128 & i110) | (i110 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 3072;
                fM23553h = f3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                        if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 64) == 0) {
                            i15 = 524288;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 128) != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(content)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                    if ((4793491 & i5) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i111 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (3670016 & i111) | (29360128 & i111) | (i111 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i112 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (458752 & i112) | (3670016 & i112) | (29360128 & i112) | (i112 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i113 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (3670016 & i113) | (29360128 & i113) | (i113 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i114 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i114 & 896) | (i114 & 7168) | (57344 & i114) | (458752 & i114) | (3670016 & i114) | (29360128 & i114) | (i114 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            mainAxisAlignment3 = mainAxisAlignment;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    fM23553h = f3;
                    if (composerMo14944y.mo14939t(fM23553h)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                        if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 64) == 0) {
                            i15 = 524288;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 128) != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(content)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                    if ((4793491 & i5) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i115 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (3670016 & i115) | (29360128 & i115) | (i115 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i116 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i116 & 896) | (i116 & 7168) | (57344 & i116) | (458752 & i116) | (3670016 & i116) | (29360128 & i116) | (i116 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i117 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i117 & 896) | (i117 & 7168) | (57344 & i117) | (458752 & i117) | (3670016 & i117) | (29360128 & i117) | (i117 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i118 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i118 & 896) | (i118 & 7168) | (57344 & i118) | (458752 & i118) | (3670016 & i118) | (29360128 & i118) | (i118 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            fM23553h = f3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i119 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i119 & 896) | (i119 & 7168) | (57344 & i119) | (458752 & i119) | (3670016 & i119) | (29360128 & i119) | (i119 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i1110 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1110 & 896) | (i1110 & 7168) | (57344 & i1110) | (458752 & i1110) | (3670016 & i1110) | (29360128 & i1110) | (i1110 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(content)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i1111 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1111 & 896) | (i1111 & 7168) | (57344 & i1111) | (458752 & i1111) | (3670016 & i1111) | (29360128 & i1111) | (i1111 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i1112 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1112 & 896) | (i1112 & 7168) | (57344 & i1112) | (458752 & i1112) | (3670016 & i1112) | (29360128 & i1112) | (i1112 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        sizeMode2 = sizeMode;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                mainAxisAlignment3 = mainAxisAlignment;
                if (composerMo14944y.mo14935p(mainAxisAlignment3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    fM23553h = f3;
                    if (composerMo14944y.mo14939t(fM23553h)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                        if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 64) == 0) {
                            i15 = 524288;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    if ((i4 & 128) != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(content)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                    if ((4793491 & i5) == 4793490) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i1113 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1113 & 896) | (i1113 & 7168) | (57344 & i1113) | (458752 & i1113) | (3670016 & i1113) | (29360128 & i1113) | (i1113 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i17 != 0) {
                                sizeMode2 = SizeMode.Wrap;
                            }
                            if (i6 != 0) {
                                mainAxisAlignment3 = MainAxisAlignment.f121309d;
                            }
                            if (i8 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if (i10 != 0) {
                                flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                            }
                            if (i12 != 0) {
                                fM23553h2 = C1840Dp.m23553h(0);
                            } else {
                                fM23553h2 = f4;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                mainAxisAlignment5 = mainAxisAlignment3;
                                mainAxisAlignment4 = mainAxisAlignment5;
                            } else {
                                mainAxisAlignment4 = mainAxisAlignment2;
                                mainAxisAlignment5 = mainAxisAlignment3;
                            }
                            f5 = fM23553h;
                            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                            modifier3 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                        }
                        int i1114 = i5 << 3;
                        m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1114 & 896) | (i1114 & 7168) | (57344 & i1114) | (458752 & i1114) | (3670016 & i1114) | (29360128 & i1114) | (i1114 & 234881024));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        sizeMode3 = sizeMode2;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f6 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f7 = fM23553h2;
                        mainAxisAlignment7 = mainAxisAlignment4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i1115 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1115 & 896) | (i1115 & 7168) | (57344 & i1115) | (458752 & i1115) | (3670016 & i1115) | (29360128 & i1115) | (i1115 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i1116 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1116 & 896) | (i1116 & 7168) | (57344 & i1116) | (458752 & i1116) | (3670016 & i1116) | (29360128 & i1116) | (i1116 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            fM23553h = f3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i1117 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1117 & 896) | (i1117 & 7168) | (57344 & i1117) | (458752 & i1117) | (3670016 & i1117) | (29360128 & i1117) | (i1117 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i1118 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1118 & 896) | (i1118 & 7168) | (57344 & i1118) | (458752 & i1118) | (3670016 & i1118) | (29360128 & i1118) | (i1118 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(content)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i1119 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i1119 & 896) | (i1119 & 7168) | (57344 & i1119) | (458752 & i1119) | (3670016 & i1119) | (29360128 & i1119) | (i1119 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i11110 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11110 & 896) | (i11110 & 7168) | (57344 & i11110) | (458752 & i11110) | (3670016 & i11110) | (29360128 & i11110) | (i11110 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        mainAxisAlignment3 = mainAxisAlignment;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                fM23553h = f3;
                if (composerMo14944y.mo14939t(fM23553h)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(content)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
                if ((4793491 & i5) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i11111 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11111 & 896) | (i11111 & 7168) | (57344 & i11111) | (458752 & i11111) | (3670016 & i11111) | (29360128 & i11111) | (i11111 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i17 != 0) {
                            sizeMode2 = SizeMode.Wrap;
                        }
                        if (i6 != 0) {
                            mainAxisAlignment3 = MainAxisAlignment.f121309d;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if (i10 != 0) {
                            flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                        }
                        if (i12 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        } else {
                            fM23553h2 = f4;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            mainAxisAlignment5 = mainAxisAlignment3;
                            mainAxisAlignment4 = mainAxisAlignment5;
                        } else {
                            mainAxisAlignment4 = mainAxisAlignment2;
                            mainAxisAlignment5 = mainAxisAlignment3;
                        }
                        f5 = fM23553h;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                    }
                    int i11112 = i5 << 3;
                    m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11112 & 896) | (i11112 & 7168) | (57344 & i11112) | (458752 & i11112) | (3670016 & i11112) | (29360128 & i11112) | (i11112 & 234881024));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    sizeMode3 = sizeMode2;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f6 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f7 = fM23553h2;
                    mainAxisAlignment7 = mainAxisAlignment4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(content)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i11113 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11113 & 896) | (i11113 & 7168) | (57344 & i11113) | (458752 & i11113) | (3670016 & i11113) | (29360128 & i11113) | (i11113 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i11114 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11114 & 896) | (i11114 & 7168) | (57344 & i11114) | (458752 & i11114) | (3670016 & i11114) | (29360128 & i11114) | (i11114 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        fM23553h = f3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                if (composerMo14944y.mo14935p(flowCrossAxisAlignment2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(content)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i11115 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11115 & 896) | (i11115 & 7168) | (57344 & i11115) | (458752 & i11115) | (3670016 & i11115) | (29360128 & i11115) | (i11115 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i17 != 0) {
                        sizeMode2 = SizeMode.Wrap;
                    }
                    if (i6 != 0) {
                        mainAxisAlignment3 = MainAxisAlignment.f121309d;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if (i10 != 0) {
                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                    }
                    if (i12 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    } else {
                        fM23553h2 = f4;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        mainAxisAlignment5 = mainAxisAlignment3;
                        mainAxisAlignment4 = mainAxisAlignment5;
                    } else {
                        mainAxisAlignment4 = mainAxisAlignment2;
                        mainAxisAlignment5 = mainAxisAlignment3;
                    }
                    f5 = fM23553h;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
                }
                int i11116 = i5 << 3;
                m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11116 & 896) | (i11116 & 7168) | (57344 & i11116) | (458752 & i11116) | (3670016 & i11116) | (29360128 & i11116) | (i11116 & 234881024));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                sizeMode3 = sizeMode2;
                mainAxisAlignment6 = mainAxisAlignment5;
                f6 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f7 = fM23553h2;
                mainAxisAlignment7 = mainAxisAlignment4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i5 |= i13;
        }
        if ((i3 & 1572864) != 0) {
            if ((i4 & 64) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i5 |= i15;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(content)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i5 |= i14;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i17 != 0) {
                    sizeMode2 = SizeMode.Wrap;
                }
                if (i6 != 0) {
                    mainAxisAlignment3 = MainAxisAlignment.f121309d;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if (i10 != 0) {
                    flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                }
                if (i12 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f4;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    mainAxisAlignment5 = mainAxisAlignment3;
                    mainAxisAlignment4 = mainAxisAlignment5;
                } else {
                    mainAxisAlignment4 = mainAxisAlignment2;
                    mainAxisAlignment5 = mainAxisAlignment3;
                }
                f5 = fM23553h;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier3 = modifier2;
            } else {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i17 != 0) {
                    sizeMode2 = SizeMode.Wrap;
                }
                if (i6 != 0) {
                    mainAxisAlignment3 = MainAxisAlignment.f121309d;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if (i10 != 0) {
                    flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                }
                if (i12 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f4;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    mainAxisAlignment5 = mainAxisAlignment3;
                    mainAxisAlignment4 = mainAxisAlignment5;
                } else {
                    mainAxisAlignment4 = mainAxisAlignment2;
                    mainAxisAlignment5 = mainAxisAlignment3;
                }
                f5 = fM23553h;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier3 = modifier2;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
            }
            int i11117 = i5 << 3;
            m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11117 & 896) | (i11117 & 7168) | (57344 & i11117) | (458752 & i11117) | (3670016 & i11117) | (29360128 & i11117) | (i11117 & 234881024));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            sizeMode3 = sizeMode2;
            mainAxisAlignment6 = mainAxisAlignment5;
            f6 = f5;
            flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
            f7 = fM23553h2;
            mainAxisAlignment7 = mainAxisAlignment4;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i17 != 0) {
                    sizeMode2 = SizeMode.Wrap;
                }
                if (i6 != 0) {
                    mainAxisAlignment3 = MainAxisAlignment.f121309d;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if (i10 != 0) {
                    flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                }
                if (i12 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f4;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    mainAxisAlignment5 = mainAxisAlignment3;
                    mainAxisAlignment4 = mainAxisAlignment5;
                } else {
                    mainAxisAlignment4 = mainAxisAlignment2;
                    mainAxisAlignment5 = mainAxisAlignment3;
                }
                f5 = fM23553h;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier3 = modifier2;
            } else {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i17 != 0) {
                    sizeMode2 = SizeMode.Wrap;
                }
                if (i6 != 0) {
                    mainAxisAlignment3 = MainAxisAlignment.f121309d;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if (i10 != 0) {
                    flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                }
                if (i12 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                } else {
                    fM23553h2 = f4;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    mainAxisAlignment5 = mainAxisAlignment3;
                    mainAxisAlignment4 = mainAxisAlignment5;
                } else {
                    mainAxisAlignment4 = mainAxisAlignment2;
                    mainAxisAlignment5 = mainAxisAlignment3;
                }
                f5 = fM23553h;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier3 = modifier2;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1935281330, i5, -1, "com.kursx.smartbook.ui.FlowRow (FlowRow.kt:35)");
            }
            int i11118 = i5 << 3;
            m111062c(modifier3, LayoutOrientation.Horizontal, sizeMode2, mainAxisAlignment5, f5, flowCrossAxisAlignment3, fM23553h2, mainAxisAlignment4, content, composerMo14944y, (i5 & 14) | 48 | (i11118 & 896) | (i11118 & 7168) | (57344 & i11118) | (458752 & i11118) | (3670016 & i11118) | (29360128 & i11118) | (i11118 & 234881024));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            sizeMode3 = sizeMode2;
            mainAxisAlignment6 = mainAxisAlignment5;
            f6 = f5;
            flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
            f7 = fM23553h2;
            mainAxisAlignment7 = mainAxisAlignment4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlowRowKt.m111064e(modifier4, sizeMode3, mainAxisAlignment6, f6, flowCrossAxisAlignment4, f7, mainAxisAlignment7, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m111064e(Modifier modifier, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, float f3, FlowCrossAxisAlignment flowCrossAxisAlignment, float f4, MainAxisAlignment mainAxisAlignment2, Function2 function2, int i3, int i4, Composer composer, int i5) {
        m111063d(modifier, sizeMode, mainAxisAlignment, f3, flowCrossAxisAlignment, f4, mainAxisAlignment2, function2, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final int m111065f(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getHeight() : placeable.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m111066g(Modifier modifier, LayoutOrientation layoutOrientation, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, float f3, FlowCrossAxisAlignment flowCrossAxisAlignment, float f4, MainAxisAlignment mainAxisAlignment2, Function2 function2, int i3, Composer composer, int i4) {
        m111062c(modifier, layoutOrientation, sizeMode, mainAxisAlignment, f3, flowCrossAxisAlignment, f4, mainAxisAlignment2, function2, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final int m111067h(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getWidth() : placeable.getHeight();
    }
}
