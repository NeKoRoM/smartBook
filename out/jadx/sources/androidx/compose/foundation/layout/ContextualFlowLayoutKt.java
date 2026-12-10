package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.SubcomposeLayoutKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0086\u0001\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n21\u0010\u0014\u001a-\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0086\u0001\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u001821\u0010\u0014\u001a-\u0012\u0004\u0012\u00020\u0019\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a§\u0001\u0010(\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010!\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00110 ¢\u0006\u0002\b\u00120\u001f2;\u0010$\u001a7\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0004\b(\u0010)\u001a§\u0001\u0010*\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010!\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00110 ¢\u0006\u0002\b\u00120\u001f2;\u0010$\u001a7\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0004\b*\u0010+¨\u0006,"}, m150671d2 = {"", "itemCount", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/ContextualFlowRowOverflow;", "overflow", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "Lkotlin/ParameterName;", "name", "index", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/ContextualFlowRowOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Landroidx/compose/foundation/layout/ContextualFlowColumnScope;", "a", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/ContextualFlowColumnOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowState", "", "Lkotlin/Function0;", "overflowComposables", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "getComposable", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "c", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContextualFlowLayoutKt {
    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156  */
    /* JADX WARN: Code duplicated, block: B:119:0x015d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0165  */
    /* JADX WARN: Code duplicated, block: B:124:0x0172  */
    /* JADX WARN: Code duplicated, block: B:125:0x0174  */
    /* JADX WARN: Code duplicated, block: B:128:0x017b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    /* JADX INFO: renamed from: a */
    public static final void m5123a(final int i3, Modifier modifier, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i4, int i5, ContextualFlowColumnOverflow contextualFlowColumnOverflow, final Function4 function4, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        Arrangement.Vertical verticalM5027h;
        int i10;
        int i11;
        Arrangement.Horizontal horizontal2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Arrangement.Horizontal horizontalM5026g;
        int i21;
        ContextualFlowColumnOverflow contextualFlowColumnOverflowM5112a;
        int i22;
        boolean z2;
        Object objMo14909L;
        FlowLayoutOverflowState flowLayoutOverflowState;
        boolean z3;
        Object objMo14909L2;
        Object obj;
        final Arrangement.Vertical vertical2;
        final ContextualFlowColumnOverflow contextualFlowColumnOverflow2;
        final int i23;
        final Modifier modifier3;
        final int i24;
        final Arrangement.Horizontal horizontal3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-588476895);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i25 = i7 & 2;
        if (i25 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    verticalM5027h = vertical;
                    if (composerMo14944y.mo14935p(verticalM5027h)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        horizontal2 = horizontal;
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i12 = C13781a.f101803n;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            i14 = i4;
                            if (composerMo14944y.mo14940u(i14)) {
                                i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i15 = Segment.SIZE;
                            }
                            i8 |= i15;
                        }
                        i16 = i7 & 32;
                        if (i16 != 0) {
                            i8 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i5)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i8 |= i17;
                        }
                        i18 = i7 & 64;
                        if (i18 != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i19 = 524288;
                            }
                            i8 |= i19;
                        }
                        if ((i7 & 128) != 0) {
                            i8 |= 12582912;
                        } else if ((i6 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i8 |= i20;
                        }
                        if ((4793491 & i8) == 4793490 || !composerMo14944y.mo14921b()) {
                            if (i25 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            }
                            if (i11 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            } else {
                                horizontalM5026g = horizontal2;
                            }
                            if (i13 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i14;
                            }
                            int i26 = i16 == 0 ? i5 : Integer.MAX_VALUE;
                            if (i18 != 0) {
                                contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                            } else {
                                contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                            }
                            i22 = 3670016 & i8;
                            if (i22 == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                            if (i22 == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z3) {
                                ArrayList arrayList = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList);
                                composerMo14944y.mo14902E(arrayList);
                                obj = arrayList;
                            } else {
                                obj = objMo14909L2;
                                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList2);
                                    composerMo14944y.mo14902E(arrayList2);
                                    obj = arrayList2;
                                }
                            }
                            int i27 = i8 >> 6;
                            Arrangement.Horizontal horizontal4 = horizontalM5026g;
                            SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                                {
                                    super(4);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5128b(int i28, FlowLineInfo flowLineInfo, Composer composer2, int i29) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(302435318, i29, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                    }
                                    function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i28), composer2, Integer.valueOf((i29 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function4
                                /* JADX INFO: renamed from: z */
                                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i27 & 7168) | (i27 & 14) | 12582912 | (i27 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i27 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            vertical2 = verticalM5027h;
                            contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                            i23 = i26;
                            modifier3 = modifier2;
                            i24 = i21;
                            horizontal3 = horizontal4;
                        } else {
                            composerMo14944y.mo14930k();
                            i23 = i5;
                            modifier3 = modifier2;
                            vertical2 = verticalM5027h;
                            horizontal3 = horizontal2;
                            i24 = i14;
                            contextualFlowColumnOverflow2 = contextualFlowColumnOverflow;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5127b(Composer composer2, int i28) {
                                    ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5127b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    i14 = i4;
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList3 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList3);
                                composerMo14944y.mo14902E(arrayList3);
                                obj = arrayList3;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList4);
                            composerMo14944y.mo14902E(arrayList4);
                            obj = arrayList4;
                        }
                        int i28 = i8 >> 6;
                        Arrangement.Horizontal horizontal5 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i29, FlowLineInfo flowLineInfo, Composer composer2, int i210) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i210, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i29), composer2, Integer.valueOf((i210 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i28 & 7168) | (i28 & 14) | 12582912 | (i28 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i28 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal5;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList5 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList5);
                                composerMo14944y.mo14902E(arrayList5);
                                obj = arrayList5;
                            }
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList6);
                            composerMo14944y.mo14902E(arrayList6);
                            obj = arrayList6;
                        }
                        int i29 = i8 >> 6;
                        Arrangement.Horizontal horizontal6 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i210, FlowLineInfo flowLineInfo, Composer composer2, int i211) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i211, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i210), composer2, Integer.valueOf((i211 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i29 & 7168) | (i29 & 14) | 12582912 | (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i29 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5127b(Composer composer2, int i210) {
                                ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5127b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 3072;
                horizontal2 = horizontal;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList7 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList7);
                                composerMo14944y.mo14902E(arrayList7);
                                obj = arrayList7;
                            }
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList8);
                            composerMo14944y.mo14902E(arrayList8);
                            obj = arrayList8;
                        }
                        int i210 = i8 >> 6;
                        Arrangement.Horizontal horizontal7 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i211, FlowLineInfo flowLineInfo, Composer composer2, int i212) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i212, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i211), composer2, Integer.valueOf((i212 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i210 & 7168) | (i210 & 14) | 12582912 | (i210 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i210 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal7;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList9 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList9);
                                composerMo14944y.mo14902E(arrayList9);
                                obj = arrayList9;
                            }
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList10);
                            composerMo14944y.mo14902E(arrayList10);
                            obj = arrayList10;
                        }
                        int i211 = i8 >> 6;
                        Arrangement.Horizontal horizontal8 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i212, FlowLineInfo flowLineInfo, Composer composer2, int i213) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i213, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i212), composer2, Integer.valueOf((i213 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i211 & 7168) | (i211 & 14) | 12582912 | (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i211 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal8;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5127b(Composer composer2, int i212) {
                                ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5127b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11);
                            composerMo14944y.mo14902E(arrayList11);
                            obj = arrayList11;
                        }
                    } else {
                        ArrayList arrayList12 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList12);
                        composerMo14944y.mo14902E(arrayList12);
                        obj = arrayList12;
                    }
                    int i212 = i8 >> 6;
                    Arrangement.Horizontal horizontal9 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i213, FlowLineInfo flowLineInfo, Composer composer2, int i214) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i214, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i213), composer2, Integer.valueOf((i214 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i212 & 7168) | (i212 & 14) | 12582912 | (i212 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i212 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal9;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList13 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList13);
                            composerMo14944y.mo14902E(arrayList13);
                            obj = arrayList13;
                        }
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList14);
                        composerMo14944y.mo14902E(arrayList14);
                        obj = arrayList14;
                    }
                    int i213 = i8 >> 6;
                    Arrangement.Horizontal horizontal10 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i214, FlowLineInfo flowLineInfo, Composer composer2, int i215) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i215, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i214), composer2, Integer.valueOf((i215 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i213 & 7168) | (i213 & 14) | 12582912 | (i213 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i213 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i214) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 384;
            verticalM5027h = vertical;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList15 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList15);
                                composerMo14944y.mo14902E(arrayList15);
                                obj = arrayList15;
                            }
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList16);
                            composerMo14944y.mo14902E(arrayList16);
                            obj = arrayList16;
                        }
                        int i214 = i8 >> 6;
                        Arrangement.Horizontal horizontal11 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i215, FlowLineInfo flowLineInfo, Composer composer2, int i216) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i216, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i215), composer2, Integer.valueOf((i216 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i214 & 7168) | (i214 & 14) | 12582912 | (i214 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i214 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal11;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList17 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList17);
                                composerMo14944y.mo14902E(arrayList17);
                                obj = arrayList17;
                            }
                        } else {
                            ArrayList arrayList18 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList18);
                            composerMo14944y.mo14902E(arrayList18);
                            obj = arrayList18;
                        }
                        int i215 = i8 >> 6;
                        Arrangement.Horizontal horizontal12 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i216, FlowLineInfo flowLineInfo, Composer composer2, int i217) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i217, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i216), composer2, Integer.valueOf((i217 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i215 & 7168) | (i215 & 14) | 12582912 | (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i215 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal12;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5127b(Composer composer2, int i216) {
                                ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5127b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList19 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList19);
                            composerMo14944y.mo14902E(arrayList19);
                            obj = arrayList19;
                        }
                    } else {
                        ArrayList arrayList110 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList110);
                        composerMo14944y.mo14902E(arrayList110);
                        obj = arrayList110;
                    }
                    int i216 = i8 >> 6;
                    Arrangement.Horizontal horizontal13 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i217, FlowLineInfo flowLineInfo, Composer composer2, int i218) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i218, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i217), composer2, Integer.valueOf((i218 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i216 & 7168) | (i216 & 14) | 12582912 | (i216 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i216 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal13;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList111 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111);
                            composerMo14944y.mo14902E(arrayList111);
                            obj = arrayList111;
                        }
                    } else {
                        ArrayList arrayList112 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList112);
                        composerMo14944y.mo14902E(arrayList112);
                        obj = arrayList112;
                    }
                    int i217 = i8 >> 6;
                    Arrangement.Horizontal horizontal14 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i218, FlowLineInfo flowLineInfo, Composer composer2, int i219) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i219, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i218), composer2, Integer.valueOf((i219 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i217 & 7168) | (i217 & 14) | 12582912 | (i217 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i217 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal14;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i218) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 3072;
            horizontal2 = horizontal;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList113 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList113);
                            composerMo14944y.mo14902E(arrayList113);
                            obj = arrayList113;
                        }
                    } else {
                        ArrayList arrayList114 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList114);
                        composerMo14944y.mo14902E(arrayList114);
                        obj = arrayList114;
                    }
                    int i218 = i8 >> 6;
                    Arrangement.Horizontal horizontal15 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i219, FlowLineInfo flowLineInfo, Composer composer2, int i2110) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2110, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i219), composer2, Integer.valueOf((i2110 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i218 & 7168) | (i218 & 14) | 12582912 | (i218 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i218 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal15;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList115 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList115);
                            composerMo14944y.mo14902E(arrayList115);
                            obj = arrayList115;
                        }
                    } else {
                        ArrayList arrayList116 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList116);
                        composerMo14944y.mo14902E(arrayList116);
                        obj = arrayList116;
                    }
                    int i219 = i8 >> 6;
                    Arrangement.Horizontal horizontal16 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i2110, FlowLineInfo flowLineInfo, Composer composer2, int i2111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2111, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2110), composer2, Integer.valueOf((i2111 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i219 & 7168) | (i219 & 14) | 12582912 | (i219 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i219 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal16;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i2110) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList117 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList117);
                        composerMo14944y.mo14902E(arrayList117);
                        obj = arrayList117;
                    }
                } else {
                    ArrayList arrayList118 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList118);
                    composerMo14944y.mo14902E(arrayList118);
                    obj = arrayList118;
                }
                int i2110 = i8 >> 6;
                Arrangement.Horizontal horizontal17 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i2111, FlowLineInfo flowLineInfo, Composer composer2, int i2112) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i2112, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2111), composer2, Integer.valueOf((i2112 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2110 & 7168) | (i2110 & 14) | 12582912 | (i2110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2110 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal17;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList119 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList119);
                        composerMo14944y.mo14902E(arrayList119);
                        obj = arrayList119;
                    }
                } else {
                    ArrayList arrayList1110 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1110);
                    composerMo14944y.mo14902E(arrayList1110);
                    obj = arrayList1110;
                }
                int i2111 = i8 >> 6;
                Arrangement.Horizontal horizontal18 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i2112, FlowLineInfo flowLineInfo, Composer composer2, int i2113) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i2113, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2112), composer2, Integer.valueOf((i2113 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111 & 7168) | (i2111 & 14) | 12582912 | (i2111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2111 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal18;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5127b(Composer composer2, int i2112) {
                        ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5127b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                verticalM5027h = vertical;
                if (composerMo14944y.mo14935p(verticalM5027h)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    horizontal2 = horizontal;
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1111 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1111);
                                composerMo14944y.mo14902E(arrayList1111);
                                obj = arrayList1111;
                            }
                        } else {
                            ArrayList arrayList1112 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1112);
                            composerMo14944y.mo14902E(arrayList1112);
                            obj = arrayList1112;
                        }
                        int i2112 = i8 >> 6;
                        Arrangement.Horizontal horizontal19 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i2113, FlowLineInfo flowLineInfo, Composer composer2, int i2114) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i2114, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2113), composer2, Integer.valueOf((i2114 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2112 & 7168) | (i2112 & 14) | 12582912 | (i2112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2112 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal19;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        }
                        if (i11 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        } else {
                            horizontalM5026g = horizontal2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                        } else {
                            contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1113 = new ArrayList();
                                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1113);
                                composerMo14944y.mo14902E(arrayList1113);
                                obj = arrayList1113;
                            }
                        } else {
                            ArrayList arrayList1114 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1114);
                            composerMo14944y.mo14902E(arrayList1114);
                            obj = arrayList1114;
                        }
                        int i2113 = i8 >> 6;
                        Arrangement.Horizontal horizontal110 = horizontalM5026g;
                        SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5128b(int i2114, FlowLineInfo flowLineInfo, Composer composer2, int i2115) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(302435318, i2115, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                                }
                                function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2114), composer2, Integer.valueOf((i2115 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2113 & 7168) | (i2113 & 14) | 12582912 | (i2113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2113 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        vertical2 = verticalM5027h;
                        contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        horizontal3 = horizontal110;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5127b(Composer composer2, int i2114) {
                                ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5127b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1115 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1115);
                            composerMo14944y.mo14902E(arrayList1115);
                            obj = arrayList1115;
                        }
                    } else {
                        ArrayList arrayList1116 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1116);
                        composerMo14944y.mo14902E(arrayList1116);
                        obj = arrayList1116;
                    }
                    int i2114 = i8 >> 6;
                    Arrangement.Horizontal horizontal111 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i2115, FlowLineInfo flowLineInfo, Composer composer2, int i2116) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2116, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2115), composer2, Integer.valueOf((i2116 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2114 & 7168) | (i2114 & 14) | 12582912 | (i2114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2114 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal111;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1117 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1117);
                            composerMo14944y.mo14902E(arrayList1117);
                            obj = arrayList1117;
                        }
                    } else {
                        ArrayList arrayList1118 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1118);
                        composerMo14944y.mo14902E(arrayList1118);
                        obj = arrayList1118;
                    }
                    int i2115 = i8 >> 6;
                    Arrangement.Horizontal horizontal112 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i2116, FlowLineInfo flowLineInfo, Composer composer2, int i2117) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2117, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2116), composer2, Integer.valueOf((i2117 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2115 & 7168) | (i2115 & 14) | 12582912 | (i2115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2115 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal112;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i2116) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 3072;
            horizontal2 = horizontal;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1119 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1119);
                            composerMo14944y.mo14902E(arrayList1119);
                            obj = arrayList1119;
                        }
                    } else {
                        ArrayList arrayList11110 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11110);
                        composerMo14944y.mo14902E(arrayList11110);
                        obj = arrayList11110;
                    }
                    int i2116 = i8 >> 6;
                    Arrangement.Horizontal horizontal113 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i2117, FlowLineInfo flowLineInfo, Composer composer2, int i2118) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2118, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2117), composer2, Integer.valueOf((i2118 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2116 & 7168) | (i2116 & 14) | 12582912 | (i2116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2116 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal113;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11111 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11111);
                            composerMo14944y.mo14902E(arrayList11111);
                            obj = arrayList11111;
                        }
                    } else {
                        ArrayList arrayList11112 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11112);
                        composerMo14944y.mo14902E(arrayList11112);
                        obj = arrayList11112;
                    }
                    int i2117 = i8 >> 6;
                    Arrangement.Horizontal horizontal114 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i2118, FlowLineInfo flowLineInfo, Composer composer2, int i2119) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i2119, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2118), composer2, Integer.valueOf((i2119 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2117 & 7168) | (i2117 & 14) | 12582912 | (i2117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2117 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal114;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i2118) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11113 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11113);
                        composerMo14944y.mo14902E(arrayList11113);
                        obj = arrayList11113;
                    }
                } else {
                    ArrayList arrayList11114 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11114);
                    composerMo14944y.mo14902E(arrayList11114);
                    obj = arrayList11114;
                }
                int i2118 = i8 >> 6;
                Arrangement.Horizontal horizontal115 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i2119, FlowLineInfo flowLineInfo, Composer composer2, int i21110) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21110, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i2119), composer2, Integer.valueOf((i21110 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2118 & 7168) | (i2118 & 14) | 12582912 | (i2118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2118 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal115;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11115 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11115);
                        composerMo14944y.mo14902E(arrayList11115);
                        obj = arrayList11115;
                    }
                } else {
                    ArrayList arrayList11116 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11116);
                    composerMo14944y.mo14902E(arrayList11116);
                    obj = arrayList11116;
                }
                int i2119 = i8 >> 6;
                Arrangement.Horizontal horizontal116 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i21110, FlowLineInfo flowLineInfo, Composer composer2, int i21111) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21111, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21110), composer2, Integer.valueOf((i21111 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2119 & 7168) | (i2119 & 14) | 12582912 | (i2119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2119 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal116;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5127b(Composer composer2, int i21110) {
                        ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5127b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 384;
        verticalM5027h = vertical;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                horizontal2 = horizontal;
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i12 = C13781a.f101803n;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11117 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11117);
                            composerMo14944y.mo14902E(arrayList11117);
                            obj = arrayList11117;
                        }
                    } else {
                        ArrayList arrayList11118 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11118);
                        composerMo14944y.mo14902E(arrayList11118);
                        obj = arrayList11118;
                    }
                    int i21110 = i8 >> 6;
                    Arrangement.Horizontal horizontal117 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i21111, FlowLineInfo flowLineInfo, Composer composer2, int i21112) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i21112, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21111), composer2, Integer.valueOf((i21112 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21110 & 7168) | (i21110 & 14) | 12582912 | (i21110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21110 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal117;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    }
                    if (i11 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    } else {
                        horizontalM5026g = horizontal2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                    } else {
                        contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11119 = new ArrayList();
                            contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList11119);
                            composerMo14944y.mo14902E(arrayList11119);
                            obj = arrayList11119;
                        }
                    } else {
                        ArrayList arrayList111110 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111110);
                        composerMo14944y.mo14902E(arrayList111110);
                        obj = arrayList111110;
                    }
                    int i21111 = i8 >> 6;
                    Arrangement.Horizontal horizontal118 = horizontalM5026g;
                    SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5128b(int i21112, FlowLineInfo flowLineInfo, Composer composer2, int i21113) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(302435318, i21113, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                            }
                            function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21112), composer2, Integer.valueOf((i21113 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21111 & 7168) | (i21111 & 14) | 12582912 | (i21111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21111 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    vertical2 = verticalM5027h;
                    contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    horizontal3 = horizontal118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5127b(Composer composer2, int i21112) {
                            ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5127b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111111 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111111);
                        composerMo14944y.mo14902E(arrayList111111);
                        obj = arrayList111111;
                    }
                } else {
                    ArrayList arrayList111112 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111112);
                    composerMo14944y.mo14902E(arrayList111112);
                    obj = arrayList111112;
                }
                int i21112 = i8 >> 6;
                Arrangement.Horizontal horizontal119 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i21113, FlowLineInfo flowLineInfo, Composer composer2, int i21114) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21114, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21113), composer2, Integer.valueOf((i21114 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21112 & 7168) | (i21112 & 14) | 12582912 | (i21112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21112 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal119;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111113 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111113);
                        composerMo14944y.mo14902E(arrayList111113);
                        obj = arrayList111113;
                    }
                } else {
                    ArrayList arrayList111114 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111114);
                    composerMo14944y.mo14902E(arrayList111114);
                    obj = arrayList111114;
                }
                int i21113 = i8 >> 6;
                Arrangement.Horizontal horizontal1110 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i21114, FlowLineInfo flowLineInfo, Composer composer2, int i21115) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21115, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21114), composer2, Integer.valueOf((i21115 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21113 & 7168) | (i21113 & 14) | 12582912 | (i21113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21113 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal1110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5127b(Composer composer2, int i21114) {
                        ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5127b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 3072;
        horizontal2 = horizontal;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                i14 = i4;
                if (composerMo14944y.mo14940u(i14)) {
                    i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i15 = Segment.SIZE;
                }
                i8 |= i15;
            }
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111115 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111115);
                        composerMo14944y.mo14902E(arrayList111115);
                        obj = arrayList111115;
                    }
                } else {
                    ArrayList arrayList111116 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111116);
                    composerMo14944y.mo14902E(arrayList111116);
                    obj = arrayList111116;
                }
                int i21114 = i8 >> 6;
                Arrangement.Horizontal horizontal1111 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i21115, FlowLineInfo flowLineInfo, Composer composer2, int i21116) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21116, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21115), composer2, Integer.valueOf((i21116 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21114 & 7168) | (i21114 & 14) | 12582912 | (i21114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21114 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal1111;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                }
                if (i11 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                } else {
                    horizontalM5026g = horizontal2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
                } else {
                    contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111117 = new ArrayList();
                        contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111117);
                        composerMo14944y.mo14902E(arrayList111117);
                        obj = arrayList111117;
                    }
                } else {
                    ArrayList arrayList111118 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111118);
                    composerMo14944y.mo14902E(arrayList111118);
                    obj = arrayList111118;
                }
                int i21115 = i8 >> 6;
                Arrangement.Horizontal horizontal1112 = horizontalM5026g;
                SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5128b(int i21116, FlowLineInfo flowLineInfo, Composer composer2, int i21117) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(302435318, i21117, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                        }
                        function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21116), composer2, Integer.valueOf((i21117 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21115 & 7168) | (i21115 & 14) | 12582912 | (i21115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21115 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                vertical2 = verticalM5027h;
                contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                horizontal3 = horizontal1112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5127b(Composer composer2, int i21116) {
                        ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5127b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 24576;
        i14 = i4;
        i16 = i7 & 32;
        if (i16 != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerMo14944y.mo14940u(i5)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i8 |= i17;
        }
        i18 = i7 & 64;
        if (i18 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(contextualFlowColumnOverflow)) {
                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i19 = 524288;
            }
            i8 |= i19;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        if ((4793491 & i8) == 4793490) {
            if (i25 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            }
            if (i11 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            } else {
                horizontalM5026g = horizontal2;
            }
            if (i13 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i14;
            }
            if (i16 == 0) {
            }
            if (i18 != 0) {
                contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
            } else {
                contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
            }
            i22 = 3670016 & i8;
            if (i22 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            if (i22 == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z3) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList111119 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList111119);
                    composerMo14944y.mo14902E(arrayList111119);
                    obj = arrayList111119;
                }
            } else {
                ArrayList arrayList1111110 = new ArrayList();
                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1111110);
                composerMo14944y.mo14902E(arrayList1111110);
                obj = arrayList1111110;
            }
            int i21116 = i8 >> 6;
            Arrangement.Horizontal horizontal1113 = horizontalM5026g;
            SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m5128b(int i21117, FlowLineInfo flowLineInfo, Composer composer2, int i21118) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(302435318, i21118, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                    }
                    function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21117), composer2, Integer.valueOf((i21118 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                    m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i21116 & 7168) | (i21116 & 14) | 12582912 | (i21116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21116 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            vertical2 = verticalM5027h;
            contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
            i23 = i26;
            modifier3 = modifier2;
            i24 = i21;
            horizontal3 = horizontal1113;
        } else {
            if (i25 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            }
            if (i11 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            } else {
                horizontalM5026g = horizontal2;
            }
            if (i13 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i14;
            }
            if (i16 == 0) {
            }
            if (i18 != 0) {
                contextualFlowColumnOverflowM5112a = ContextualFlowColumnOverflow.INSTANCE.m5112a();
            } else {
                contextualFlowColumnOverflowM5112a = contextualFlowColumnOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-588476895, i8, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)");
            }
            i22 = 3670016 & i8;
            if (i22 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = contextualFlowColumnOverflowM5112a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            if (i22 == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z3) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList1111111 = new ArrayList();
                    contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1111111);
                    composerMo14944y.mo14902E(arrayList1111111);
                    obj = arrayList1111111;
                }
            } else {
                ArrayList arrayList1111112 = new ArrayList();
                contextualFlowColumnOverflowM5112a.m5216a(flowLayoutOverflowState, arrayList1111112);
                composerMo14944y.mo14902E(arrayList1111112);
                obj = arrayList1111112;
            }
            int i21117 = i8 >> 6;
            Arrangement.Horizontal horizontal1114 = horizontalM5026g;
            SubcomposeLayoutKt.m19838a(modifier2, m5125c(verticalM5027h, horizontalM5026g, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(302435318, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m5128b(int i21118, FlowLineInfo flowLineInfo, Composer composer2, int i21119) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(302435318, i21119, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:166)");
                    }
                    function4.mo2346z(new ContextualFlowColumnScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxCrossAxisSize(), flowLineInfo.getMaxMainAxisSize(), null), Integer.valueOf(i21118), composer2, Integer.valueOf((i21119 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                    m5128b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i21117 & 7168) | (i21117 & 14) | 12582912 | (i21117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21117 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            vertical2 = verticalM5027h;
            contextualFlowColumnOverflow2 = contextualFlowColumnOverflowM5112a;
            i23 = i26;
            modifier3 = modifier2;
            i24 = i21;
            horizontal3 = horizontal1114;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5127b(Composer composer2, int i21118) {
                    ContextualFlowLayoutKt.m5123a(i3, modifier3, vertical2, horizontal3, i24, i23, contextualFlowColumnOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m5127b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156  */
    /* JADX WARN: Code duplicated, block: B:119:0x015d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0165  */
    /* JADX WARN: Code duplicated, block: B:124:0x0172  */
    /* JADX WARN: Code duplicated, block: B:125:0x0174  */
    /* JADX WARN: Code duplicated, block: B:128:0x017b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    /* JADX INFO: renamed from: b */
    public static final void m5124b(final int i3, Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i4, int i5, ContextualFlowRowOverflow contextualFlowRowOverflow, final Function4 function4, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        Arrangement.Horizontal horizontalM5026g;
        int i10;
        int i11;
        Arrangement.Vertical vertical2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Arrangement.Vertical verticalM5027h;
        int i21;
        ContextualFlowRowOverflow contextualFlowRowOverflowM5132a;
        int i22;
        boolean z2;
        Object objMo14909L;
        FlowLayoutOverflowState flowLayoutOverflowState;
        boolean z3;
        Object objMo14909L2;
        Object obj;
        final Arrangement.Horizontal horizontal2;
        final ContextualFlowRowOverflow contextualFlowRowOverflow2;
        final int i23;
        final Modifier modifier3;
        final int i24;
        final Arrangement.Vertical vertical3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-341770689);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i25 = i7 & 2;
        if (i25 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    horizontalM5026g = horizontal;
                    if (composerMo14944y.mo14935p(horizontalM5026g)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        vertical2 = vertical;
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i12 = C13781a.f101803n;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            i14 = i4;
                            if (composerMo14944y.mo14940u(i14)) {
                                i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i15 = Segment.SIZE;
                            }
                            i8 |= i15;
                        }
                        i16 = i7 & 32;
                        if (i16 != 0) {
                            i8 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (composerMo14944y.mo14940u(i5)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i8 |= i17;
                        }
                        i18 = i7 & 64;
                        if (i18 != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i19 = 524288;
                            }
                            i8 |= i19;
                        }
                        if ((i7 & 128) != 0) {
                            i8 |= 12582912;
                        } else if ((i6 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i8 |= i20;
                        }
                        if ((4793491 & i8) == 4793490 || !composerMo14944y.mo14921b()) {
                            if (i25 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                horizontalM5026g = Arrangement.f7231a.m5026g();
                            }
                            if (i11 != 0) {
                                verticalM5027h = Arrangement.f7231a.m5027h();
                            } else {
                                verticalM5027h = vertical2;
                            }
                            if (i13 != 0) {
                                i21 = Integer.MAX_VALUE;
                            } else {
                                i21 = i14;
                            }
                            int i26 = i16 == 0 ? i5 : Integer.MAX_VALUE;
                            if (i18 != 0) {
                                contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                            } else {
                                contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                            }
                            i22 = 3670016 & i8;
                            if (i22 == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                            if (i22 == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z3) {
                                ArrayList arrayList = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList);
                                composerMo14944y.mo14902E(arrayList);
                                obj = arrayList;
                            } else {
                                obj = objMo14909L2;
                                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    ArrayList arrayList2 = new ArrayList();
                                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList2);
                                    composerMo14944y.mo14902E(arrayList2);
                                    obj = arrayList2;
                                }
                            }
                            int i27 = i8 >> 6;
                            Arrangement.Vertical vertical4 = verticalM5027h;
                            SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                                {
                                    super(4);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5130b(int i28, FlowLineInfo flowLineInfo, Composer composer2, int i29) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-8464804, i29, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                    }
                                    function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i28), composer2, Integer.valueOf((i29 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function4
                                /* JADX INFO: renamed from: z */
                                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i27 & 7168) | (i27 & 14) | 12582912 | (i27 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i27 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            horizontal2 = horizontalM5026g;
                            contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                            i23 = i26;
                            modifier3 = modifier2;
                            i24 = i21;
                            vertical3 = vertical4;
                        } else {
                            composerMo14944y.mo14930k();
                            i23 = i5;
                            modifier3 = modifier2;
                            horizontal2 = horizontalM5026g;
                            vertical3 = vertical2;
                            i24 = i14;
                            contextualFlowRowOverflow2 = contextualFlowRowOverflow;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5129b(Composer composer2, int i28) {
                                    ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m5129b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    i14 = i4;
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList3 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList3);
                                composerMo14944y.mo14902E(arrayList3);
                                obj = arrayList3;
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList4);
                            composerMo14944y.mo14902E(arrayList4);
                            obj = arrayList4;
                        }
                        int i28 = i8 >> 6;
                        Arrangement.Vertical vertical5 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i29, FlowLineInfo flowLineInfo, Composer composer2, int i210) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i210, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i29), composer2, Integer.valueOf((i210 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i28 & 7168) | (i28 & 14) | 12582912 | (i28 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i28 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical5;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList5 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList5);
                                composerMo14944y.mo14902E(arrayList5);
                                obj = arrayList5;
                            }
                        } else {
                            ArrayList arrayList6 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList6);
                            composerMo14944y.mo14902E(arrayList6);
                            obj = arrayList6;
                        }
                        int i29 = i8 >> 6;
                        Arrangement.Vertical vertical6 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i210, FlowLineInfo flowLineInfo, Composer composer2, int i211) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i211, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i210), composer2, Integer.valueOf((i211 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i29 & 7168) | (i29 & 14) | 12582912 | (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i29 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5129b(Composer composer2, int i210) {
                                ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5129b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 3072;
                vertical2 = vertical;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList7 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList7);
                                composerMo14944y.mo14902E(arrayList7);
                                obj = arrayList7;
                            }
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList8);
                            composerMo14944y.mo14902E(arrayList8);
                            obj = arrayList8;
                        }
                        int i210 = i8 >> 6;
                        Arrangement.Vertical vertical7 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i211, FlowLineInfo flowLineInfo, Composer composer2, int i212) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i212, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i211), composer2, Integer.valueOf((i212 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i210 & 7168) | (i210 & 14) | 12582912 | (i210 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i210 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical7;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList9 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList9);
                                composerMo14944y.mo14902E(arrayList9);
                                obj = arrayList9;
                            }
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList10);
                            composerMo14944y.mo14902E(arrayList10);
                            obj = arrayList10;
                        }
                        int i211 = i8 >> 6;
                        Arrangement.Vertical vertical8 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i212, FlowLineInfo flowLineInfo, Composer composer2, int i213) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i213, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i212), composer2, Integer.valueOf((i213 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i211 & 7168) | (i211 & 14) | 12582912 | (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i211 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical8;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5129b(Composer composer2, int i212) {
                                ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5129b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11);
                            composerMo14944y.mo14902E(arrayList11);
                            obj = arrayList11;
                        }
                    } else {
                        ArrayList arrayList12 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList12);
                        composerMo14944y.mo14902E(arrayList12);
                        obj = arrayList12;
                    }
                    int i212 = i8 >> 6;
                    Arrangement.Vertical vertical9 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i213, FlowLineInfo flowLineInfo, Composer composer2, int i214) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i214, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i213), composer2, Integer.valueOf((i214 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i212 & 7168) | (i212 & 14) | 12582912 | (i212 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i212 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical9;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList13 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList13);
                            composerMo14944y.mo14902E(arrayList13);
                            obj = arrayList13;
                        }
                    } else {
                        ArrayList arrayList14 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList14);
                        composerMo14944y.mo14902E(arrayList14);
                        obj = arrayList14;
                    }
                    int i213 = i8 >> 6;
                    Arrangement.Vertical vertical10 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i214, FlowLineInfo flowLineInfo, Composer composer2, int i215) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i215, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i214), composer2, Integer.valueOf((i215 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i213 & 7168) | (i213 & 14) | 12582912 | (i213 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i213 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i214) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 384;
            horizontalM5026g = horizontal;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList15 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList15);
                                composerMo14944y.mo14902E(arrayList15);
                                obj = arrayList15;
                            }
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList16);
                            composerMo14944y.mo14902E(arrayList16);
                            obj = arrayList16;
                        }
                        int i214 = i8 >> 6;
                        Arrangement.Vertical vertical11 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i215, FlowLineInfo flowLineInfo, Composer composer2, int i216) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i216, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i215), composer2, Integer.valueOf((i216 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i214 & 7168) | (i214 & 14) | 12582912 | (i214 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i214 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical11;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList17 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList17);
                                composerMo14944y.mo14902E(arrayList17);
                                obj = arrayList17;
                            }
                        } else {
                            ArrayList arrayList18 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList18);
                            composerMo14944y.mo14902E(arrayList18);
                            obj = arrayList18;
                        }
                        int i215 = i8 >> 6;
                        Arrangement.Vertical vertical12 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i216, FlowLineInfo flowLineInfo, Composer composer2, int i217) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i217, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i216), composer2, Integer.valueOf((i217 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i215 & 7168) | (i215 & 14) | 12582912 | (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i215 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical12;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5129b(Composer composer2, int i216) {
                                ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5129b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList19 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList19);
                            composerMo14944y.mo14902E(arrayList19);
                            obj = arrayList19;
                        }
                    } else {
                        ArrayList arrayList110 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList110);
                        composerMo14944y.mo14902E(arrayList110);
                        obj = arrayList110;
                    }
                    int i216 = i8 >> 6;
                    Arrangement.Vertical vertical13 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i217, FlowLineInfo flowLineInfo, Composer composer2, int i218) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i218, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i217), composer2, Integer.valueOf((i218 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i216 & 7168) | (i216 & 14) | 12582912 | (i216 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i216 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical13;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList111 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111);
                            composerMo14944y.mo14902E(arrayList111);
                            obj = arrayList111;
                        }
                    } else {
                        ArrayList arrayList112 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList112);
                        composerMo14944y.mo14902E(arrayList112);
                        obj = arrayList112;
                    }
                    int i217 = i8 >> 6;
                    Arrangement.Vertical vertical14 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i218, FlowLineInfo flowLineInfo, Composer composer2, int i219) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i219, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i218), composer2, Integer.valueOf((i219 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i217 & 7168) | (i217 & 14) | 12582912 | (i217 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i217 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical14;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i218) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 3072;
            vertical2 = vertical;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList113 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList113);
                            composerMo14944y.mo14902E(arrayList113);
                            obj = arrayList113;
                        }
                    } else {
                        ArrayList arrayList114 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList114);
                        composerMo14944y.mo14902E(arrayList114);
                        obj = arrayList114;
                    }
                    int i218 = i8 >> 6;
                    Arrangement.Vertical vertical15 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i219, FlowLineInfo flowLineInfo, Composer composer2, int i2110) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2110, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i219), composer2, Integer.valueOf((i2110 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i218 & 7168) | (i218 & 14) | 12582912 | (i218 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i218 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical15;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList115 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList115);
                            composerMo14944y.mo14902E(arrayList115);
                            obj = arrayList115;
                        }
                    } else {
                        ArrayList arrayList116 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList116);
                        composerMo14944y.mo14902E(arrayList116);
                        obj = arrayList116;
                    }
                    int i219 = i8 >> 6;
                    Arrangement.Vertical vertical16 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i2110, FlowLineInfo flowLineInfo, Composer composer2, int i2111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2111, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2110), composer2, Integer.valueOf((i2111 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i219 & 7168) | (i219 & 14) | 12582912 | (i219 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i219 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical16;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i2110) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList117 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList117);
                        composerMo14944y.mo14902E(arrayList117);
                        obj = arrayList117;
                    }
                } else {
                    ArrayList arrayList118 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList118);
                    composerMo14944y.mo14902E(arrayList118);
                    obj = arrayList118;
                }
                int i2110 = i8 >> 6;
                Arrangement.Vertical vertical17 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i2111, FlowLineInfo flowLineInfo, Composer composer2, int i2112) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i2112, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2111), composer2, Integer.valueOf((i2112 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2110 & 7168) | (i2110 & 14) | 12582912 | (i2110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2110 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical17;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList119 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList119);
                        composerMo14944y.mo14902E(arrayList119);
                        obj = arrayList119;
                    }
                } else {
                    ArrayList arrayList1110 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1110);
                    composerMo14944y.mo14902E(arrayList1110);
                    obj = arrayList1110;
                }
                int i2111 = i8 >> 6;
                Arrangement.Vertical vertical18 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i2112, FlowLineInfo flowLineInfo, Composer composer2, int i2113) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i2113, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2112), composer2, Integer.valueOf((i2113 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2111 & 7168) | (i2111 & 14) | 12582912 | (i2111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2111 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical18;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5129b(Composer composer2, int i2112) {
                        ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5129b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                horizontalM5026g = horizontal;
                if (composerMo14944y.mo14935p(horizontalM5026g)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    vertical2 = vertical;
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i12 = C13781a.f101803n;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        i14 = i4;
                        if (composerMo14944y.mo14940u(i14)) {
                            i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i15 = Segment.SIZE;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 32;
                    if (i16 != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i5)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i8 |= i17;
                    }
                    i18 = i7 & 64;
                    if (i18 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                            i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i19 = 524288;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 128) != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((4793491 & i8) == 4793490) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1111 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1111);
                                composerMo14944y.mo14902E(arrayList1111);
                                obj = arrayList1111;
                            }
                        } else {
                            ArrayList arrayList1112 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1112);
                            composerMo14944y.mo14902E(arrayList1112);
                            obj = arrayList1112;
                        }
                        int i2112 = i8 >> 6;
                        Arrangement.Vertical vertical19 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i2113, FlowLineInfo flowLineInfo, Composer composer2, int i2114) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i2114, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2113), composer2, Integer.valueOf((i2114 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2112 & 7168) | (i2112 & 14) | 12582912 | (i2112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2112 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical19;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            horizontalM5026g = Arrangement.f7231a.m5026g();
                        }
                        if (i11 != 0) {
                            verticalM5027h = Arrangement.f7231a.m5027h();
                        } else {
                            verticalM5027h = vertical2;
                        }
                        if (i13 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i14;
                        }
                        if (i16 == 0) {
                        }
                        if (i18 != 0) {
                            contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                        } else {
                            contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                        }
                        i22 = 3670016 & i8;
                        if (i22 == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                        if (i22 == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z3) {
                            obj = objMo14909L2;
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                ArrayList arrayList1113 = new ArrayList();
                                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1113);
                                composerMo14944y.mo14902E(arrayList1113);
                                obj = arrayList1113;
                            }
                        } else {
                            ArrayList arrayList1114 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1114);
                            composerMo14944y.mo14902E(arrayList1114);
                            obj = arrayList1114;
                        }
                        int i2113 = i8 >> 6;
                        Arrangement.Vertical vertical110 = verticalM5027h;
                        SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5130b(int i2114, FlowLineInfo flowLineInfo, Composer composer2, int i2115) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-8464804, i2115, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                                }
                                function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2114), composer2, Integer.valueOf((i2115 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                                m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i2113 & 7168) | (i2113 & 14) | 12582912 | (i2113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2113 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        horizontal2 = horizontalM5026g;
                        contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                        i23 = i26;
                        modifier3 = modifier2;
                        i24 = i21;
                        vertical3 = vertical110;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5129b(Composer composer2, int i2114) {
                                ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m5129b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 24576;
                i14 = i4;
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1115 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1115);
                            composerMo14944y.mo14902E(arrayList1115);
                            obj = arrayList1115;
                        }
                    } else {
                        ArrayList arrayList1116 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1116);
                        composerMo14944y.mo14902E(arrayList1116);
                        obj = arrayList1116;
                    }
                    int i2114 = i8 >> 6;
                    Arrangement.Vertical vertical111 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i2115, FlowLineInfo flowLineInfo, Composer composer2, int i2116) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2116, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2115), composer2, Integer.valueOf((i2116 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2114 & 7168) | (i2114 & 14) | 12582912 | (i2114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2114 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical111;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1117 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1117);
                            composerMo14944y.mo14902E(arrayList1117);
                            obj = arrayList1117;
                        }
                    } else {
                        ArrayList arrayList1118 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1118);
                        composerMo14944y.mo14902E(arrayList1118);
                        obj = arrayList1118;
                    }
                    int i2115 = i8 >> 6;
                    Arrangement.Vertical vertical112 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i2116, FlowLineInfo flowLineInfo, Composer composer2, int i2117) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2117, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2116), composer2, Integer.valueOf((i2117 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2115 & 7168) | (i2115 & 14) | 12582912 | (i2115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2115 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical112;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i2116) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 3072;
            vertical2 = vertical;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList1119 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1119);
                            composerMo14944y.mo14902E(arrayList1119);
                            obj = arrayList1119;
                        }
                    } else {
                        ArrayList arrayList11110 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11110);
                        composerMo14944y.mo14902E(arrayList11110);
                        obj = arrayList11110;
                    }
                    int i2116 = i8 >> 6;
                    Arrangement.Vertical vertical113 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i2117, FlowLineInfo flowLineInfo, Composer composer2, int i2118) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2118, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2117), composer2, Integer.valueOf((i2118 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2116 & 7168) | (i2116 & 14) | 12582912 | (i2116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2116 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical113;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11111 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11111);
                            composerMo14944y.mo14902E(arrayList11111);
                            obj = arrayList11111;
                        }
                    } else {
                        ArrayList arrayList11112 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11112);
                        composerMo14944y.mo14902E(arrayList11112);
                        obj = arrayList11112;
                    }
                    int i2117 = i8 >> 6;
                    Arrangement.Vertical vertical114 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i2118, FlowLineInfo flowLineInfo, Composer composer2, int i2119) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i2119, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2118), composer2, Integer.valueOf((i2119 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i2117 & 7168) | (i2117 & 14) | 12582912 | (i2117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2117 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical114;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i2118) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11113 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11113);
                        composerMo14944y.mo14902E(arrayList11113);
                        obj = arrayList11113;
                    }
                } else {
                    ArrayList arrayList11114 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11114);
                    composerMo14944y.mo14902E(arrayList11114);
                    obj = arrayList11114;
                }
                int i2118 = i8 >> 6;
                Arrangement.Vertical vertical115 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i2119, FlowLineInfo flowLineInfo, Composer composer2, int i21110) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21110, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i2119), composer2, Integer.valueOf((i21110 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2118 & 7168) | (i2118 & 14) | 12582912 | (i2118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2118 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical115;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList11115 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11115);
                        composerMo14944y.mo14902E(arrayList11115);
                        obj = arrayList11115;
                    }
                } else {
                    ArrayList arrayList11116 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11116);
                    composerMo14944y.mo14902E(arrayList11116);
                    obj = arrayList11116;
                }
                int i2119 = i8 >> 6;
                Arrangement.Vertical vertical116 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i21110, FlowLineInfo flowLineInfo, Composer composer2, int i21111) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21111, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21110), composer2, Integer.valueOf((i21111 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i2119 & 7168) | (i2119 & 14) | 12582912 | (i2119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i2119 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical116;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5129b(Composer composer2, int i21110) {
                        ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5129b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 384;
        horizontalM5026g = horizontal;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                vertical2 = vertical;
                if (composerMo14944y.mo14935p(vertical2)) {
                    i12 = C13781a.f101803n;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    i14 = i4;
                    if (composerMo14944y.mo14940u(i14)) {
                        i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i15 = Segment.SIZE;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 32;
                if (i16 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i5)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i8 |= i17;
                }
                i18 = i7 & 64;
                if (i18 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                        i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i19 = 524288;
                    }
                    i8 |= i19;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((4793491 & i8) == 4793490) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11117 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11117);
                            composerMo14944y.mo14902E(arrayList11117);
                            obj = arrayList11117;
                        }
                    } else {
                        ArrayList arrayList11118 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11118);
                        composerMo14944y.mo14902E(arrayList11118);
                        obj = arrayList11118;
                    }
                    int i21110 = i8 >> 6;
                    Arrangement.Vertical vertical117 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i21111, FlowLineInfo flowLineInfo, Composer composer2, int i21112) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i21112, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21111), composer2, Integer.valueOf((i21112 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21110 & 7168) | (i21110 & 14) | 12582912 | (i21110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21110 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical117;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        horizontalM5026g = Arrangement.f7231a.m5026g();
                    }
                    if (i11 != 0) {
                        verticalM5027h = Arrangement.f7231a.m5027h();
                    } else {
                        verticalM5027h = vertical2;
                    }
                    if (i13 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i14;
                    }
                    if (i16 == 0) {
                    }
                    if (i18 != 0) {
                        contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                    } else {
                        contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                    }
                    i22 = 3670016 & i8;
                    if (i22 == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                    if (i22 == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z3) {
                        obj = objMo14909L2;
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            ArrayList arrayList11119 = new ArrayList();
                            contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList11119);
                            composerMo14944y.mo14902E(arrayList11119);
                            obj = arrayList11119;
                        }
                    } else {
                        ArrayList arrayList111110 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111110);
                        composerMo14944y.mo14902E(arrayList111110);
                        obj = arrayList111110;
                    }
                    int i21111 = i8 >> 6;
                    Arrangement.Vertical vertical118 = verticalM5027h;
                    SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5130b(int i21112, FlowLineInfo flowLineInfo, Composer composer2, int i21113) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-8464804, i21113, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                            }
                            function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21112), composer2, Integer.valueOf((i21113 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                            m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i21111 & 7168) | (i21111 & 14) | 12582912 | (i21111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21111 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    horizontal2 = horizontalM5026g;
                    contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                    i23 = i26;
                    modifier3 = modifier2;
                    i24 = i21;
                    vertical3 = vertical118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5129b(Composer composer2, int i21112) {
                            ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m5129b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i14 = i4;
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111111 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111111);
                        composerMo14944y.mo14902E(arrayList111111);
                        obj = arrayList111111;
                    }
                } else {
                    ArrayList arrayList111112 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111112);
                    composerMo14944y.mo14902E(arrayList111112);
                    obj = arrayList111112;
                }
                int i21112 = i8 >> 6;
                Arrangement.Vertical vertical119 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i21113, FlowLineInfo flowLineInfo, Composer composer2, int i21114) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21114, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21113), composer2, Integer.valueOf((i21114 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21112 & 7168) | (i21112 & 14) | 12582912 | (i21112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21112 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical119;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111113 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111113);
                        composerMo14944y.mo14902E(arrayList111113);
                        obj = arrayList111113;
                    }
                } else {
                    ArrayList arrayList111114 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111114);
                    composerMo14944y.mo14902E(arrayList111114);
                    obj = arrayList111114;
                }
                int i21113 = i8 >> 6;
                Arrangement.Vertical vertical1110 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i21114, FlowLineInfo flowLineInfo, Composer composer2, int i21115) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21115, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21114), composer2, Integer.valueOf((i21115 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21113 & 7168) | (i21113 & 14) | 12582912 | (i21113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21113 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical1110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5129b(Composer composer2, int i21114) {
                        ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5129b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 3072;
        vertical2 = vertical;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                i14 = i4;
                if (composerMo14944y.mo14940u(i14)) {
                    i15 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i15 = Segment.SIZE;
                }
                i8 |= i15;
            }
            i16 = i7 & 32;
            if (i16 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i5)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i8 |= i17;
            }
            i18 = i7 & 64;
            if (i18 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                    i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i19 = 524288;
                }
                i8 |= i19;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((4793491 & i8) == 4793490) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111115 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111115);
                        composerMo14944y.mo14902E(arrayList111115);
                        obj = arrayList111115;
                    }
                } else {
                    ArrayList arrayList111116 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111116);
                    composerMo14944y.mo14902E(arrayList111116);
                    obj = arrayList111116;
                }
                int i21114 = i8 >> 6;
                Arrangement.Vertical vertical1111 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i21115, FlowLineInfo flowLineInfo, Composer composer2, int i21116) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21116, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21115), composer2, Integer.valueOf((i21116 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21114 & 7168) | (i21114 & 14) | 12582912 | (i21114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21114 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical1111;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    horizontalM5026g = Arrangement.f7231a.m5026g();
                }
                if (i11 != 0) {
                    verticalM5027h = Arrangement.f7231a.m5027h();
                } else {
                    verticalM5027h = vertical2;
                }
                if (i13 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i14;
                }
                if (i16 == 0) {
                }
                if (i18 != 0) {
                    contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
                } else {
                    contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
                }
                i22 = 3670016 & i8;
                if (i22 == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
                if (i22 == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z3) {
                    obj = objMo14909L2;
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        ArrayList arrayList111117 = new ArrayList();
                        contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111117);
                        composerMo14944y.mo14902E(arrayList111117);
                        obj = arrayList111117;
                    }
                } else {
                    ArrayList arrayList111118 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111118);
                    composerMo14944y.mo14902E(arrayList111118);
                    obj = arrayList111118;
                }
                int i21115 = i8 >> 6;
                Arrangement.Vertical vertical1112 = verticalM5027h;
                SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5130b(int i21116, FlowLineInfo flowLineInfo, Composer composer2, int i21117) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-8464804, i21117, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                        }
                        function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21116), composer2, Integer.valueOf((i21117 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                        m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i21115 & 7168) | (i21115 & 14) | 12582912 | (i21115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21115 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                horizontal2 = horizontalM5026g;
                contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
                i23 = i26;
                modifier3 = modifier2;
                i24 = i21;
                vertical3 = vertical1112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5129b(Composer composer2, int i21116) {
                        ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m5129b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 24576;
        i14 = i4;
        i16 = i7 & 32;
        if (i16 != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerMo14944y.mo14940u(i5)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i8 |= i17;
        }
        i18 = i7 & 64;
        if (i18 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(contextualFlowRowOverflow)) {
                i19 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i19 = 524288;
            }
            i8 |= i19;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        if ((4793491 & i8) == 4793490) {
            if (i25 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            }
            if (i11 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            } else {
                verticalM5027h = vertical2;
            }
            if (i13 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i14;
            }
            if (i16 == 0) {
            }
            if (i18 != 0) {
                contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
            } else {
                contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
            }
            i22 = 3670016 & i8;
            if (i22 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            if (i22 == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z3) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList111119 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList111119);
                    composerMo14944y.mo14902E(arrayList111119);
                    obj = arrayList111119;
                }
            } else {
                ArrayList arrayList1111110 = new ArrayList();
                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1111110);
                composerMo14944y.mo14902E(arrayList1111110);
                obj = arrayList1111110;
            }
            int i21116 = i8 >> 6;
            Arrangement.Vertical vertical1113 = verticalM5027h;
            SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m5130b(int i21117, FlowLineInfo flowLineInfo, Composer composer2, int i21118) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8464804, i21118, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                    }
                    function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21117), composer2, Integer.valueOf((i21118 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                    m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i21116 & 7168) | (i21116 & 14) | 12582912 | (i21116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21116 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            horizontal2 = horizontalM5026g;
            contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
            i23 = i26;
            modifier3 = modifier2;
            i24 = i21;
            vertical3 = vertical1113;
        } else {
            if (i25 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                horizontalM5026g = Arrangement.f7231a.m5026g();
            }
            if (i11 != 0) {
                verticalM5027h = Arrangement.f7231a.m5027h();
            } else {
                verticalM5027h = vertical2;
            }
            if (i13 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i14;
            }
            if (i16 == 0) {
            }
            if (i18 != 0) {
                contextualFlowRowOverflowM5132a = ContextualFlowRowOverflow.INSTANCE.m5132a();
            } else {
                contextualFlowRowOverflowM5132a = contextualFlowRowOverflow;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-341770689, i8, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)");
            }
            i22 = 3670016 & i8;
            if (i22 == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = contextualFlowRowOverflowM5132a.m5217b();
                composerMo14944y.mo14902E(objMo14909L);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objMo14909L;
            if (i22 == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z3) {
                obj = objMo14909L2;
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    ArrayList arrayList1111111 = new ArrayList();
                    contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1111111);
                    composerMo14944y.mo14902E(arrayList1111111);
                    obj = arrayList1111111;
                }
            } else {
                ArrayList arrayList1111112 = new ArrayList();
                contextualFlowRowOverflowM5132a.m5216a(flowLayoutOverflowState, arrayList1111112);
                composerMo14944y.mo14902E(arrayList1111112);
                obj = arrayList1111112;
            }
            int i21117 = i8 >> 6;
            Arrangement.Vertical vertical1114 = verticalM5027h;
            SubcomposeLayoutKt.m19838a(modifier2, m5126d(horizontalM5026g, verticalM5027h, i21, i26, flowLayoutOverflowState, i3, (List) obj, ComposableLambdaKt.m16516e(-8464804, true, new Function4<Integer, FlowLineInfo, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m5130b(int i21118, FlowLineInfo flowLineInfo, Composer composer2, int i21119) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-8464804, i21119, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:91)");
                    }
                    function4.mo2346z(new ContextualFlowRowScopeImpl(flowLineInfo.getLineIndex(), flowLineInfo.getPositionInLine(), flowLineInfo.getMaxMainAxisSize(), flowLineInfo.getMaxCrossAxisSize(), null), Integer.valueOf(i21118), composer2, Integer.valueOf((i21119 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj2, Object obj3, Object obj4, Object obj5) {
                    m5130b(((Number) obj2).intValue(), (FlowLineInfo) obj3, (Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i21117 & 7168) | (i21117 & 14) | 12582912 | (i21117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i21117 & 896) | ((i8 << 15) & 458752)), composerMo14944y, (i8 >> 3) & 14, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            horizontal2 = horizontalM5026g;
            contextualFlowRowOverflow2 = contextualFlowRowOverflowM5132a;
            i23 = i26;
            modifier3 = modifier2;
            i24 = i21;
            vertical3 = vertical1114;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5129b(Composer composer2, int i21118) {
                    ContextualFlowLayoutKt.m5124b(i3, modifier3, horizontal2, vertical3, i24, i23, contextualFlowRowOverflow2, function4, composer2, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m5129b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: c */
    public static final Function2 m5125c(Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState, int i5, List list, Function4 function4, Composer composer, int i6) {
        boolean z2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1009762916, i6, -1, "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:382)");
        }
        if (((i6 & 14) ^ 6) > 4 && composer.mo14935p(vertical)) {
            z2 = true;
        } else if ((i6 & 6) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zMo14935p = z2 | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(horizontal)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.mo14940u(i3)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && composer.mo14940u(i4)) || (i6 & 3072) == 2048) | composer.mo14935p(flowLayoutOverflowState) | ((((458752 & i6) ^ 196608) > 131072 && composer.mo14940u(i5)) || (i6 & 196608) == 131072) | ((((29360128 & i6) ^ 12582912) > 8388608 && composer.mo14935p(function4)) || (i6 & 12582912) == 8388608);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new FlowMeasureLazyPolicy(false, horizontal, vertical, vertical.getSpacing(), FlowLayoutKt.m5196i(), horizontal.getSpacing(), i5, i4, i3, flowLayoutOverflowState, list, function4, null).m5257g();
            composer.mo14902E(objMo14909L);
        }
        Function2 function2 = (Function2) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return function2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: d */
    public static final Function2 m5126d(Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState, int i5, List list, Function4 function4, Composer composer, int i6) {
        boolean z2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-43351224, i6, -1, "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:342)");
        }
        if (((i6 & 14) ^ 6) > 4 && composer.mo14935p(horizontal)) {
            z2 = true;
        } else if ((i6 & 6) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zMo14935p = z2 | ((((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(vertical)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.mo14940u(i3)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && composer.mo14940u(i4)) || (i6 & 3072) == 2048) | composer.mo14935p(flowLayoutOverflowState) | ((((458752 & i6) ^ 196608) > 131072 && composer.mo14940u(i5)) || (i6 & 196608) == 131072) | ((((29360128 & i6) ^ 12582912) > 8388608 && composer.mo14935p(function4)) || (i6 & 12582912) == 8388608);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new FlowMeasureLazyPolicy(true, horizontal, vertical, horizontal.getSpacing(), FlowLayoutKt.m5197j(), vertical.getSpacing(), i5, i4, i3, flowLayoutOverflowState, list, function4, null).m5257g();
            composer.mo14902E(objMo14909L);
        }
        Function2 function2 = (Function2) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return function2;
    }
}
