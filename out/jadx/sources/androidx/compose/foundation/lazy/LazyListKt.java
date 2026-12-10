package androidx.compose.foundation.lazy;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009c\u0001\u0010)\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0%¢\u0006\u0002\b\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0006H\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "", "beyondBoundsItemCount", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontalAlignment", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "itemProviderLambda", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "stickyHeadersEnabled", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;ZLandroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListKt {
    /* JADX WARN: Code duplicated, block: B:101:0x011f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x0128  */
    /* JADX WARN: Code duplicated, block: B:108:0x0130  */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:111:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0154  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0160  */
    /* JADX WARN: Code duplicated, block: B:126:0x0163  */
    /* JADX WARN: Code duplicated, block: B:130:0x016c  */
    /* JADX WARN: Code duplicated, block: B:131:0x016f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0173  */
    /* JADX WARN: Code duplicated, block: B:136:0x017a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0187  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:158:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x027f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0283  */
    /* JADX WARN: Code duplicated, block: B:175:0x0327  */
    /* JADX WARN: Code duplicated, block: B:179:0x0339  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    /* JADX INFO: renamed from: a */
    public static final void m5770a(final Modifier modifier, final LazyListState lazyListState, final PaddingValues paddingValues, final boolean z2, final boolean z3, final FlingBehavior flingBehavior, final boolean z4, int i3, Alignment.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, Arrangement.Horizontal horizontal2, final Function1 function1, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Alignment.Horizontal horizontal3;
        Arrangement.Vertical vertical3;
        Alignment.Vertical vertical4;
        Arrangement.Horizontal horizontal4;
        Object objMo14909L;
        Orientation orientation;
        Composer composer2;
        final int i25;
        final Alignment.Horizontal horizontal5;
        final Arrangement.Vertical vertical5;
        final Alignment.Vertical vertical6;
        final Arrangement.Horizontal horizontal6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(620764179);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i6 & 2) != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            i7 |= composerMo14944y.mo14935p(lazyListState) ? 32 : 16;
        }
        if ((i6 & 4) == 0) {
            if ((i4 & 384) == 0) {
                i7 |= composerMo14944y.mo14935p(paddingValues) ? 256 : 128;
            }
            if ((i6 & 8) != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i7 |= i8;
                }
                if ((i6 & 16) != 0) {
                    i7 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i7 |= i9;
                }
                if ((i6 & 32) != 0) {
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(flingBehavior)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i7 |= i10;
                    }
                    if ((i6 & 64) != 0) {
                        i7 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i7 |= i11;
                    }
                    i12 = i6 & 128;
                    if (i12 != 0) {
                        i7 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14940u(i3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i7 |= i13;
                    }
                    i14 = i6 & 256;
                    if (i14 != 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i7 |= i15;
                    }
                    i16 = i6 & 512;
                    if (i16 != 0) {
                        i7 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(vertical)) {
                            i17 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i17 = DriveFile.MODE_READ_ONLY;
                        }
                        i7 |= i17;
                    }
                    i18 = i6 & 1024;
                    if (i18 != 0) {
                        i19 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerMo14944y.mo14935p(vertical2)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i5 | i20;
                    } else {
                        i19 = i5;
                    }
                    i21 = i6 & C13781a.f101803n;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i5 & 48) == 0) {
                        if (composerMo14944y.mo14935p(horizontal2)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i19 |= i22;
                    }
                    i23 = i19;
                    if ((i6 & 4096) != 0) {
                        i23 |= 384;
                    } else if ((i5 & 384) == 0) {
                        i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
                    }
                    if ((306783379 & i7) != 306783378 && (i23 & 147) == 146 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        i25 = i3;
                        horizontal5 = horizontal;
                        vertical6 = vertical2;
                        horizontal6 = horizontal2;
                        composer2 = composerMo14944y;
                        vertical5 = vertical;
                    } else {
                        if (i12 != 0) {
                            i24 = 0;
                        } else {
                            i24 = i3;
                        }
                        if (i14 != 0) {
                            horizontal3 = null;
                        } else {
                            horizontal3 = horizontal;
                        }
                        if (i16 != 0) {
                            vertical3 = null;
                        } else {
                            vertical3 = vertical;
                        }
                        if (i18 != 0) {
                            vertical4 = null;
                        } else {
                            vertical4 = vertical2;
                        }
                        if (i21 != 0) {
                            horizontal4 = null;
                        } else {
                            horizontal4 = horizontal2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                        }
                        int i26 = (i7 >> 3) & 14;
                        Function0 function0M5767a = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i26 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        int i27 = i7 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM5845a = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i26 | (i27 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                            objMo14909L = compositionScopedCoroutineScopeCanceller;
                        }
                        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        boolean z5 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                        int i28 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i29 = i7 & 7168;
                        int i30 = i7 >> 6;
                        int i31 = i23 << 21;
                        int i32 = i7;
                        int i33 = i24;
                        Function2 function2M5771b = m5771b(function0M5767a, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope, graphicsContext, z5, composerMo14944y, (65520 & i7) | (i30 & 458752) | (i30 & 3670016) | (29360128 & i31) | (i31 & 234881024) | (1879048192 & i7), 0);
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation2 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5767a, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a, lazyLayoutSemanticStateM5845a, orientation2, z4, z2, composerMo14944y, (i30 & 57344) | ((i32 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i33, composer2, i26 | ((i32 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation2, z4, composer2, (MutableVector.f25241f << 6) | i29 | (i32 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation2, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i28 | (i27 & 7168) | (57344 & (i32 << 3)) | (i32 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        i25 = i33;
                        horizontal5 = horizontal3;
                        vertical5 = vertical3;
                        vertical6 = vertical4;
                        horizontal6 = horizontal4;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5772b(Composer composer3, int i34) {
                                LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5772b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 196608;
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 128;
                if (i12 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 256;
                if (i14 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 512;
                if (i16 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 1024;
                if (i18 != 0) {
                    i19 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i5 | i20;
                } else {
                    i19 = i5;
                }
                i21 = i6 & C13781a.f101803n;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                if ((i6 & 4096) != 0) {
                    i23 |= 384;
                } else if ((i5 & 384) == 0) {
                    i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
                }
                if ((306783379 & i7) != 306783378) {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i210 = (i7 >> 3) & 14;
                    Function0 function0M5767a2 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i210 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i211 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a2 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i210 | (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                        objMo14909L = compositionScopedCoroutineScopeCanceller2;
                    }
                    CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext2 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z6 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i212 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i213 = i7 & 7168;
                    int i34 = i7 >> 6;
                    int i35 = i23 << 21;
                    int i36 = i7;
                    int i37 = i24;
                    Function2 function2M5771b2 = m5771b(function0M5767a2, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope2, graphicsContext2, z6, composerMo14944y, (65520 & i7) | (i34 & 458752) | (i34 & 3670016) | (29360128 & i35) | (i35 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation3 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a2, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a2, lazyLayoutSemanticStateM5845a2, orientation3, z4, z2, composerMo14944y, (i34 & 57344) | ((i36 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i37, composer2, i210 | ((i36 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation3, z4, composer2, (MutableVector.f25241f << 6) | i213 | (i36 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation3, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i212 | (i211 & 7168) | (57344 & (i36 << 3)) | (i36 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b2, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i37;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                } else {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i214 = (i7 >> 3) & 14;
                    Function0 function0M5767a3 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i214 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i215 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a3 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i214 | (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                        objMo14909L = compositionScopedCoroutineScopeCanceller3;
                    }
                    CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext3 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z7 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i216 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i217 = i7 & 7168;
                    int i38 = i7 >> 6;
                    int i39 = i23 << 21;
                    int i310 = i7;
                    int i311 = i24;
                    Function2 function2M5771b3 = m5771b(function0M5767a3, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope3, graphicsContext3, z7, composerMo14944y, (65520 & i7) | (i38 & 458752) | (i38 & 3670016) | (29360128 & i39) | (i39 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation4 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a3, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a3, lazyLayoutSemanticStateM5845a3, orientation4, z4, z2, composerMo14944y, (i38 & 57344) | ((i310 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i311, composer2, i214 | ((i310 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation4, z4, composer2, (MutableVector.f25241f << 6) | i217 | (i310 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation4, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i216 | (i215 & 7168) | (57344 & (i310 << 3)) | (i310 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b3, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i311;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5772b(Composer composer3, int i312) {
                            LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            if ((i6 & 16) != 0) {
                i7 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i7 |= i9;
            }
            if ((i6 & 32) != 0) {
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flingBehavior)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i7 |= i10;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 128;
                if (i12 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 256;
                if (i14 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 512;
                if (i16 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 1024;
                if (i18 != 0) {
                    i19 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i5 | i20;
                } else {
                    i19 = i5;
                }
                i21 = i6 & C13781a.f101803n;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                if ((i6 & 4096) != 0) {
                    i23 |= 384;
                } else if ((i5 & 384) == 0) {
                    i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
                }
                if ((306783379 & i7) != 306783378) {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i218 = (i7 >> 3) & 14;
                    Function0 function0M5767a4 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i218 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i219 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a4 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i218 | (i219 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                        objMo14909L = compositionScopedCoroutineScopeCanceller4;
                    }
                    CoroutineScope coroutineScope4 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext4 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z8 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i2110 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2111 = i7 & 7168;
                    int i312 = i7 >> 6;
                    int i313 = i23 << 21;
                    int i314 = i7;
                    int i315 = i24;
                    Function2 function2M5771b4 = m5771b(function0M5767a4, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope4, graphicsContext4, z8, composerMo14944y, (65520 & i7) | (i312 & 458752) | (i312 & 3670016) | (29360128 & i313) | (i313 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation5 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a4, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a4, lazyLayoutSemanticStateM5845a4, orientation5, z4, z2, composerMo14944y, (i312 & 57344) | ((i314 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i315, composer2, i218 | ((i314 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation5, z4, composer2, (MutableVector.f25241f << 6) | i2111 | (i314 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation5, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i2110 | (i219 & 7168) | (57344 & (i314 << 3)) | (i314 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b4, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i315;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                } else {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i2112 = (i7 >> 3) & 14;
                    Function0 function0M5767a5 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i2112 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i2113 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a5 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i2112 | (i2113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                        objMo14909L = compositionScopedCoroutineScopeCanceller5;
                    }
                    CoroutineScope coroutineScope5 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext5 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z9 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i2114 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2115 = i7 & 7168;
                    int i316 = i7 >> 6;
                    int i317 = i23 << 21;
                    int i318 = i7;
                    int i319 = i24;
                    Function2 function2M5771b5 = m5771b(function0M5767a5, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope5, graphicsContext5, z9, composerMo14944y, (65520 & i7) | (i316 & 458752) | (i316 & 3670016) | (29360128 & i317) | (i317 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation6 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a5, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a5, lazyLayoutSemanticStateM5845a5, orientation6, z4, z2, composerMo14944y, (i316 & 57344) | ((i318 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i319, composer2, i2112 | ((i318 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation6, z4, composer2, (MutableVector.f25241f << 6) | i2115 | (i318 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation6, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i2114 | (i2113 & 7168) | (57344 & (i318 << 3)) | (i318 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b5, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i319;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5772b(Composer composer3, int i3110) {
                            LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 196608;
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i7 |= i11;
            }
            i12 = i6 & 128;
            if (i12 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            i14 = i6 & 256;
            if (i14 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i7 |= i15;
            }
            i16 = i6 & 512;
            if (i16 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(vertical)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i17;
            }
            i18 = i6 & 1024;
            if (i18 != 0) {
                i19 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerMo14944y.mo14935p(vertical2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i5 | i20;
            } else {
                i19 = i5;
            }
            i21 = i6 & C13781a.f101803n;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            if ((i6 & 4096) != 0) {
                i23 |= 384;
            } else if ((i5 & 384) == 0) {
                i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
            }
            if ((306783379 & i7) != 306783378) {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i2116 = (i7 >> 3) & 14;
                Function0 function0M5767a6 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i2116 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i2117 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a6 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i2116 | (i2117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                    objMo14909L = compositionScopedCoroutineScopeCanceller6;
                }
                CoroutineScope coroutineScope6 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext6 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z10 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i2118 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2119 = i7 & 7168;
                int i3110 = i7 >> 6;
                int i3111 = i23 << 21;
                int i3112 = i7;
                int i3113 = i24;
                Function2 function2M5771b6 = m5771b(function0M5767a6, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope6, graphicsContext6, z10, composerMo14944y, (65520 & i7) | (i3110 & 458752) | (i3110 & 3670016) | (29360128 & i3111) | (i3111 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation7 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a6, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a6, lazyLayoutSemanticStateM5845a6, orientation7, z4, z2, composerMo14944y, (i3110 & 57344) | ((i3112 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i3113, composer2, i2116 | ((i3112 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation7, z4, composer2, (MutableVector.f25241f << 6) | i2119 | (i3112 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation7, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i2118 | (i2117 & 7168) | (57344 & (i3112 << 3)) | (i3112 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b6, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i3113;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            } else {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i21110 = (i7 >> 3) & 14;
                Function0 function0M5767a7 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i21110 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i21111 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a7 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i21110 | (i21111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                    objMo14909L = compositionScopedCoroutineScopeCanceller7;
                }
                CoroutineScope coroutineScope7 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext7 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z11 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i21112 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i21113 = i7 & 7168;
                int i3114 = i7 >> 6;
                int i3115 = i23 << 21;
                int i3116 = i7;
                int i3117 = i24;
                Function2 function2M5771b7 = m5771b(function0M5767a7, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope7, graphicsContext7, z11, composerMo14944y, (65520 & i7) | (i3114 & 458752) | (i3114 & 3670016) | (29360128 & i3115) | (i3115 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation8 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a7, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a7, lazyLayoutSemanticStateM5845a7, orientation8, z4, z2, composerMo14944y, (i3114 & 57344) | ((i3116 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i3117, composer2, i21110 | ((i3116 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation8, z4, composer2, (MutableVector.f25241f << 6) | i21113 | (i3116 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation8, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i21112 | (i21111 & 7168) | (57344 & (i3116 << 3)) | (i3116 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b7, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i3117;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5772b(Composer composer3, int i3118) {
                        LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        if ((i6 & 8) != 0) {
            if ((i4 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i7 |= i8;
            }
            if ((i6 & 16) != 0) {
                i7 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i7 |= i9;
            }
            if ((i6 & 32) != 0) {
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(flingBehavior)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i7 |= i10;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 128;
                if (i12 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14940u(i3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 256;
                if (i14 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 512;
                if (i16 != 0) {
                    i7 |= DriveFile.MODE_READ_WRITE;
                } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i7 |= i17;
                }
                i18 = i6 & 1024;
                if (i18 != 0) {
                    i19 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerMo14944y.mo14935p(vertical2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i5 | i20;
                } else {
                    i19 = i5;
                }
                i21 = i6 & C13781a.f101803n;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (composerMo14944y.mo14935p(horizontal2)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                if ((i6 & 4096) != 0) {
                    i23 |= 384;
                } else if ((i5 & 384) == 0) {
                    i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
                }
                if ((306783379 & i7) != 306783378) {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i21114 = (i7 >> 3) & 14;
                    Function0 function0M5767a8 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i21114 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i21115 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a8 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i21114 | (i21115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                        objMo14909L = compositionScopedCoroutineScopeCanceller8;
                    }
                    CoroutineScope coroutineScope8 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext8 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z12 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i21116 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21117 = i7 & 7168;
                    int i3118 = i7 >> 6;
                    int i3119 = i23 << 21;
                    int i31110 = i7;
                    int i31111 = i24;
                    Function2 function2M5771b8 = m5771b(function0M5767a8, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope8, graphicsContext8, z12, composerMo14944y, (65520 & i7) | (i3118 & 458752) | (i3118 & 3670016) | (29360128 & i3119) | (i3119 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation9 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a8, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a8, lazyLayoutSemanticStateM5845a8, orientation9, z4, z2, composerMo14944y, (i3118 & 57344) | ((i31110 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i31111, composer2, i21114 | ((i31110 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation9, z4, composer2, (MutableVector.f25241f << 6) | i21117 | (i31110 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation9, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i21116 | (i21115 & 7168) | (57344 & (i31110 << 3)) | (i31110 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b8, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i31111;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                } else {
                    if (i12 != 0) {
                        i24 = 0;
                    } else {
                        i24 = i3;
                    }
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i16 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i18 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i21 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                    }
                    int i21118 = (i7 >> 3) & 14;
                    Function0 function0M5767a9 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i21118 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    int i21119 = i7 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM5845a9 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i21118 | (i21119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                        objMo14909L = compositionScopedCoroutineScopeCanceller9;
                    }
                    CoroutineScope coroutineScope9 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext9 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    boolean z13 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                    int i211110 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111 = i7 & 7168;
                    int i31112 = i7 >> 6;
                    int i31113 = i23 << 21;
                    int i31114 = i7;
                    int i31115 = i24;
                    Function2 function2M5771b9 = m5771b(function0M5767a9, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope9, graphicsContext9, z13, composerMo14944y, (65520 & i7) | (i31112 & 458752) | (i31112 & 3670016) | (29360128 & i31113) | (i31113 & 234881024) | (1879048192 & i7), 0);
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation10 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5767a9, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a9, lazyLayoutSemanticStateM5845a9, orientation10, z4, z2, composerMo14944y, (i31112 & 57344) | ((i31114 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i31115, composer2, i21118 | ((i31114 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation10, z4, composer2, (MutableVector.f25241f << 6) | i211111 | (i31114 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation10, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i211110 | (i21119 & 7168) | (57344 & (i31114 << 3)) | (i31114 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b9, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    i25 = i31115;
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    vertical6 = vertical4;
                    horizontal6 = horizontal4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5772b(Composer composer3, int i31116) {
                            LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 196608;
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i7 |= i11;
            }
            i12 = i6 & 128;
            if (i12 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            i14 = i6 & 256;
            if (i14 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i7 |= i15;
            }
            i16 = i6 & 512;
            if (i16 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(vertical)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i17;
            }
            i18 = i6 & 1024;
            if (i18 != 0) {
                i19 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerMo14944y.mo14935p(vertical2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i5 | i20;
            } else {
                i19 = i5;
            }
            i21 = i6 & C13781a.f101803n;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            if ((i6 & 4096) != 0) {
                i23 |= 384;
            } else if ((i5 & 384) == 0) {
                i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
            }
            if ((306783379 & i7) != 306783378) {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i211112 = (i7 >> 3) & 14;
                Function0 function0M5767a10 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i211112 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i211113 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a10 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i211112 | (i211113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                    objMo14909L = compositionScopedCoroutineScopeCanceller10;
                }
                CoroutineScope coroutineScope10 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext10 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z14 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i211114 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i211115 = i7 & 7168;
                int i31116 = i7 >> 6;
                int i31117 = i23 << 21;
                int i31118 = i7;
                int i31119 = i24;
                Function2 function2M5771b10 = m5771b(function0M5767a10, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope10, graphicsContext10, z14, composerMo14944y, (65520 & i7) | (i31116 & 458752) | (i31116 & 3670016) | (29360128 & i31117) | (i31117 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation11 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a10, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a10, lazyLayoutSemanticStateM5845a10, orientation11, z4, z2, composerMo14944y, (i31116 & 57344) | ((i31118 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i31119, composer2, i211112 | ((i31118 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation11, z4, composer2, (MutableVector.f25241f << 6) | i211115 | (i31118 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation11, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i211114 | (i211113 & 7168) | (57344 & (i31118 << 3)) | (i31118 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b10, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i31119;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            } else {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i211116 = (i7 >> 3) & 14;
                Function0 function0M5767a11 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i211116 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i211117 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a11 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i211116 | (i211117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                    objMo14909L = compositionScopedCoroutineScopeCanceller11;
                }
                CoroutineScope coroutineScope11 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext11 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z15 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i211118 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i211119 = i7 & 7168;
                int i311110 = i7 >> 6;
                int i311111 = i23 << 21;
                int i311112 = i7;
                int i311113 = i24;
                Function2 function2M5771b11 = m5771b(function0M5767a11, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope11, graphicsContext11, z15, composerMo14944y, (65520 & i7) | (i311110 & 458752) | (i311110 & 3670016) | (29360128 & i311111) | (i311111 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation12 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a11, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a11, lazyLayoutSemanticStateM5845a11, orientation12, z4, z2, composerMo14944y, (i311110 & 57344) | ((i311112 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i311113, composer2, i211116 | ((i311112 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation12, z4, composer2, (MutableVector.f25241f << 6) | i211119 | (i311112 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation12, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i211118 | (i211117 & 7168) | (57344 & (i311112 << 3)) | (i311112 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b11, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i311113;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5772b(Composer composer3, int i311114) {
                        LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        if ((i6 & 16) != 0) {
            i7 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i9 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i9 = Segment.SIZE;
            }
            i7 |= i9;
        }
        if ((i6 & 32) != 0) {
            if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(flingBehavior)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i7 |= i10;
            }
            if ((i6 & 64) != 0) {
                i7 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i7 |= i11;
            }
            i12 = i6 & 128;
            if (i12 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            i14 = i6 & 256;
            if (i14 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i7 |= i15;
            }
            i16 = i6 & 512;
            if (i16 != 0) {
                i7 |= DriveFile.MODE_READ_WRITE;
            } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(vertical)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i7 |= i17;
            }
            i18 = i6 & 1024;
            if (i18 != 0) {
                i19 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerMo14944y.mo14935p(vertical2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i5 | i20;
            } else {
                i19 = i5;
            }
            i21 = i6 & C13781a.f101803n;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i5 & 48) == 0) {
                if (composerMo14944y.mo14935p(horizontal2)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            if ((i6 & 4096) != 0) {
                i23 |= 384;
            } else if ((i5 & 384) == 0) {
                i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
            }
            if ((306783379 & i7) != 306783378) {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i2111110 = (i7 >> 3) & 14;
                Function0 function0M5767a12 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i2111110 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i2111111 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a12 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i2111110 | (i2111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                    objMo14909L = compositionScopedCoroutineScopeCanceller12;
                }
                CoroutineScope coroutineScope12 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext12 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z16 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i2111112 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111113 = i7 & 7168;
                int i311114 = i7 >> 6;
                int i311115 = i23 << 21;
                int i311116 = i7;
                int i311117 = i24;
                Function2 function2M5771b12 = m5771b(function0M5767a12, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope12, graphicsContext12, z16, composerMo14944y, (65520 & i7) | (i311114 & 458752) | (i311114 & 3670016) | (29360128 & i311115) | (i311115 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation13 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a12, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a12, lazyLayoutSemanticStateM5845a12, orientation13, z4, z2, composerMo14944y, (i311114 & 57344) | ((i311116 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i311117, composer2, i2111110 | ((i311116 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation13, z4, composer2, (MutableVector.f25241f << 6) | i2111113 | (i311116 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation13, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i2111112 | (i2111111 & 7168) | (57344 & (i311116 << 3)) | (i311116 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b12, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i311117;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            } else {
                if (i12 != 0) {
                    i24 = 0;
                } else {
                    i24 = i3;
                }
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i16 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i18 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i21 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
                }
                int i2111114 = (i7 >> 3) & 14;
                Function0 function0M5767a13 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i2111114 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i2111115 = i7 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM5845a13 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i2111114 | (i2111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                    objMo14909L = compositionScopedCoroutineScopeCanceller13;
                }
                CoroutineScope coroutineScope13 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext13 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                boolean z17 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
                int i2111116 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111117 = i7 & 7168;
                int i311118 = i7 >> 6;
                int i311119 = i23 << 21;
                int i3111110 = i7;
                int i3111111 = i24;
                Function2 function2M5771b13 = m5771b(function0M5767a13, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope13, graphicsContext13, z17, composerMo14944y, (65520 & i7) | (i311118 & 458752) | (i311118 & 3670016) | (29360128 & i311119) | (i311119 & 234881024) | (1879048192 & i7), 0);
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation14 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5767a13, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a13, lazyLayoutSemanticStateM5845a13, orientation14, z4, z2, composerMo14944y, (i311118 & 57344) | ((i3111110 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i3111111, composer2, i2111114 | ((i3111110 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation14, z4, composer2, (MutableVector.f25241f << 6) | i2111117 | (i3111110 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation14, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i2111116 | (i2111115 & 7168) | (57344 & (i3111110 << 3)) | (i3111110 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b13, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                i25 = i3111111;
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                vertical6 = vertical4;
                horizontal6 = horizontal4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5772b(Composer composer3, int i3111112) {
                        LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 196608;
        if ((i6 & 64) != 0) {
            i7 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i11 = 524288;
            }
            i7 |= i11;
        }
        i12 = i6 & 128;
        if (i12 != 0) {
            i7 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14940u(i3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i7 |= i13;
        }
        i14 = i6 & 256;
        if (i14 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(horizontal)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i7 |= i15;
        }
        i16 = i6 & 512;
        if (i16 != 0) {
            i7 |= DriveFile.MODE_READ_WRITE;
        } else if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(vertical)) {
                i17 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i17 = DriveFile.MODE_READ_ONLY;
            }
            i7 |= i17;
        }
        i18 = i6 & 1024;
        if (i18 != 0) {
            i19 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (composerMo14944y.mo14935p(vertical2)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i19 = i5 | i20;
        } else {
            i19 = i5;
        }
        i21 = i6 & C13781a.f101803n;
        if (i21 != 0) {
            i19 |= 48;
        } else if ((i5 & 48) == 0) {
            if (composerMo14944y.mo14935p(horizontal2)) {
                i22 = 32;
            } else {
                i22 = 16;
            }
            i19 |= i22;
        }
        i23 = i19;
        if ((i6 & 4096) != 0) {
            i23 |= 384;
        } else if ((i5 & 384) == 0) {
            i23 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((306783379 & i7) != 306783378) {
            if (i12 != 0) {
                i24 = 0;
            } else {
                i24 = i3;
            }
            if (i14 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i16 != 0) {
                vertical3 = null;
            } else {
                vertical3 = vertical;
            }
            if (i18 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i21 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
            }
            int i2111118 = (i7 >> 3) & 14;
            Function0 function0M5767a14 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i2111118 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            int i2111119 = i7 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateM5845a14 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i2111118 | (i2111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                objMo14909L = compositionScopedCoroutineScopeCanceller14;
            }
            CoroutineScope coroutineScope14 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            GraphicsContext graphicsContext14 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
            boolean z18 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
            int i21111110 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            int i21111111 = i7 & 7168;
            int i3111112 = i7 >> 6;
            int i3111113 = i23 << 21;
            int i3111114 = i7;
            int i3111115 = i24;
            Function2 function2M5771b14 = m5771b(function0M5767a14, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope14, graphicsContext14, z18, composerMo14944y, (65520 & i7) | (i3111112 & 458752) | (i3111112 & 3670016) | (29360128 & i3111113) | (i3111113 & 234881024) | (1879048192 & i7), 0);
            if (z3) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            Orientation orientation15 = orientation;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M5767a14, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a14, lazyLayoutSemanticStateM5845a14, orientation15, z4, z2, composerMo14944y, (i3111112 & 57344) | ((i3111114 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i3111115, composer2, i2111118 | ((i3111114 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation15, z4, composer2, (MutableVector.f25241f << 6) | i21111111 | (i3111114 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation15, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i21111110 | (i2111119 & 7168) | (57344 & (i3111114 << 3)) | (i3111114 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b14, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i25 = i3111115;
            horizontal5 = horizontal3;
            vertical5 = vertical3;
            vertical6 = vertical4;
            horizontal6 = horizontal4;
        } else {
            if (i12 != 0) {
                i24 = 0;
            } else {
                i24 = i3;
            }
            if (i14 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i16 != 0) {
                vertical3 = null;
            } else {
                vertical3 = vertical;
            }
            if (i18 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i21 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(620764179, i7, i23, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)");
            }
            int i21111112 = (i7 >> 3) & 14;
            Function0 function0M5767a15 = LazyListItemProviderKt.m5767a(lazyListState, function1, composerMo14944y, i21111112 | ((i23 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            int i21111113 = i7 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateM5845a15 = LazyListSemanticsKt.m5845a(lazyListState, z3, composerMo14944y, i21111112 | (i21111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                objMo14909L = compositionScopedCoroutineScopeCanceller15;
            }
            CoroutineScope coroutineScope15 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            GraphicsContext graphicsContext15 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
            boolean z19 = !((Boolean) composerMo14944y.mo14900C(CompositionLocalsKt.m21168n())).booleanValue();
            int i21111114 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            int i21111115 = i7 & 7168;
            int i3111116 = i7 >> 6;
            int i3111117 = i23 << 21;
            int i3111118 = i7;
            int i3111119 = i24;
            Function2 function2M5771b15 = m5771b(function0M5767a15, lazyListState, paddingValues, z2, z3, i24, horizontal3, vertical4, horizontal4, vertical3, coroutineScope15, graphicsContext15, z19, composerMo14944y, (65520 & i7) | (i3111116 & 458752) | (i3111116 & 3670016) | (29360128 & i3111117) | (i3111117 & 234881024) | (1879048192 & i7), 0);
            if (z3) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            Orientation orientation16 = orientation;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M5767a15, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier.mo2732j0(lazyListState.getRemeasurementModifier()).mo2732j0(lazyListState.getAwaitLayoutModifier()), function0M5767a15, lazyLayoutSemanticStateM5845a15, orientation16, z4, z2, composerMo14944y, (i3111116 & 57344) | ((i3111118 << 6) & 458752)), LazyListBeyondBoundsModifierKt.m5742a(lazyListState, i3111119, composer2, i21111112 | ((i3111118 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)), lazyListState.getBeyondBoundsInfo(), z2, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k()), orientation16, z4, composer2, (MutableVector.f25241f << 6) | i21111115 | (i3111118 & 3670016)).mo2732j0(lazyListState.getItemAnimator().getModifier()), lazyListState, orientation16, z4, z2, flingBehavior, lazyListState.getInternalInteractionSource(), null, composer2, i21111114 | (i21111113 & 7168) | (57344 & (i3111118 << 3)) | (i3111118 & 458752), 64), lazyListState.getPrefetchState(), function2M5771b15, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            i25 = i3111119;
            horizontal5 = horizontal3;
            vertical5 = vertical3;
            vertical6 = vertical4;
            horizontal6 = horizontal4;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5772b(Composer composer3, int i31111110) {
                    LazyListKt.m5770a(modifier, lazyListState, paddingValues, z2, z3, flingBehavior, z4, i25, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5772b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX INFO: renamed from: b */
    private static final Function2 m5771b(final Function0 function0, final LazyListState lazyListState, final PaddingValues paddingValues, final boolean z2, final boolean z3, final int i3, final Alignment.Horizontal horizontal, final Alignment.Vertical vertical, final Arrangement.Horizontal horizontal2, final Arrangement.Vertical vertical2, final CoroutineScope coroutineScope, final GraphicsContext graphicsContext, final boolean z4, Composer composer, int i4, int i5) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1972347046, i4, i5, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:170)");
        }
        if (((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(lazyListState)) {
            z5 = true;
        } else if ((i4 & 48) == 32) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z9 = z5 | ((((i4 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ 3072) > 2048 && composer.mo14938s(z2)) || (i4 & 3072) == 2048) | ((((57344 & i4) ^ 24576) > 16384 && composer.mo14938s(z3)) || (i4 & 24576) == 16384) | ((((3670016 & i4) ^ 1572864) > 1048576 && composer.mo14935p(horizontal)) || (i4 & 1572864) == 1048576) | ((((29360128 & i4) ^ 12582912) > 8388608 && composer.mo14935p(vertical)) || (i4 & 12582912) == 8388608);
        if (((234881024 & i4) ^ 100663296) > 67108864 && composer.mo14935p(horizontal2)) {
            z6 = true;
        } else if ((100663296 & i4) == 67108864) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z10 = z9 | z6;
        if (((1879048192 & i4) ^ DriveFile.MODE_READ_WRITE) > 536870912 && composer.mo14935p(vertical2)) {
            z7 = true;
        } else if ((i4 & DriveFile.MODE_READ_WRITE) == 536870912) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean zMo14935p = z7 | z10 | composer.mo14935p(graphicsContext);
        if (((i5 & 896) ^ 384) > 256 && composer.mo14938s(z4)) {
            z8 = true;
        } else if ((i5 & 384) == 256) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z11 = zMo14935p | z8;
        Object objMo14909L = composer.mo14909L();
        if (z11 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final LazyListMeasureResult m5773b(final LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j3) {
                    int i6;
                    float spacing;
                    long jM23610a;
                    ObservableScopeInvalidator.m6359a(lazyListState.getMeasurementScopeInvalidator());
                    boolean z12 = lazyListState.getHasLookaheadPassOccurred() || lazyLayoutMeasureScope.mo6277V0();
                    CheckScrollableContainerConstraintsKt.m3942a(j3, z3 ? Orientation.Vertical : Orientation.Horizontal);
                    int iMo4391b1 = z3 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5308b(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5389g(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b2 = z3 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5309c(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5388f(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b3 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getTop());
                    int iMo4391b4 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getBottom());
                    final int i7 = iMo4391b3 + iMo4391b4;
                    final int i8 = iMo4391b1 + iMo4391b2;
                    boolean z13 = z3;
                    int i9 = z13 ? i7 : i8;
                    if (z13 && !z2) {
                        i6 = iMo4391b3;
                    } else if (z13 && z2) {
                        i6 = iMo4391b4;
                    } else {
                        i6 = (z13 || z2) ? iMo4391b2 : iMo4391b1;
                    }
                    final int i10 = i9 - i6;
                    final long jM23544o = ConstraintsKt.m23544o(j3, -i8, -i7);
                    final LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) function0.invoke();
                    lazyListItemProvider.getItemScope().m5728b(Constraints.m23518l(jM23544o), Constraints.m23517k(jM23544o));
                    if (z3) {
                        Arrangement.Vertical vertical3 = vertical2;
                        if (vertical3 == null) {
                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                        }
                        spacing = vertical3.getSpacing();
                    } else {
                        Arrangement.Horizontal horizontal3 = horizontal2;
                        if (horizontal3 == null) {
                            throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                        }
                        spacing = horizontal3.getSpacing();
                    }
                    final int iMo4391b5 = lazyLayoutMeasureScope.mo4391b1(spacing);
                    final int itemCount = lazyListItemProvider.getItemCount();
                    int iM23517k = z3 ? Constraints.m23517k(j3) - i7 : Constraints.m23518l(j3) - i8;
                    if (!z2 || iM23517k > 0) {
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    } else {
                        boolean z14 = z3;
                        if (!z14) {
                            iMo4391b1 += iM23517k;
                        }
                        if (z14) {
                            iMo4391b3 += iM23517k;
                        }
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    }
                    final long j4 = jM23610a;
                    final boolean z15 = z3;
                    final Alignment.Horizontal horizontal4 = horizontal;
                    final Alignment.Vertical vertical4 = vertical;
                    final boolean z16 = z2;
                    final LazyListState lazyListState2 = lazyListState;
                    final int i11 = i6;
                    LazyListMeasuredItemProvider lazyListMeasuredItemProvider = new LazyListMeasuredItemProvider(jM23544o, z15, lazyListItemProvider, lazyLayoutMeasureScope, itemCount, iMo4391b5, horizontal4, vertical4, z16, i11, i10, j4, lazyListState2) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1

                        /* JADX INFO: renamed from: d */
                        final /* synthetic */ boolean f8084d;

                        /* JADX INFO: renamed from: e */
                        final /* synthetic */ LazyLayoutMeasureScope f8085e;

                        /* JADX INFO: renamed from: f */
                        final /* synthetic */ int f8086f;

                        /* JADX INFO: renamed from: g */
                        final /* synthetic */ int f8087g;

                        /* JADX INFO: renamed from: h */
                        final /* synthetic */ Alignment.Horizontal f8088h;

                        /* JADX INFO: renamed from: i */
                        final /* synthetic */ Alignment.Vertical f8089i;

                        /* JADX INFO: renamed from: j */
                        final /* synthetic */ boolean f8090j;

                        /* JADX INFO: renamed from: k */
                        final /* synthetic */ int f8091k;

                        /* JADX INFO: renamed from: l */
                        final /* synthetic */ int f8092l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ long f8093m;

                        /* JADX INFO: renamed from: n */
                        final /* synthetic */ LazyListState f8094n;

                        {
                            this.f8084d = z15;
                            this.f8085e = lazyLayoutMeasureScope;
                            this.f8086f = itemCount;
                            this.f8087g = iMo4391b5;
                            this.f8088h = horizontal4;
                            this.f8089i = vertical4;
                            this.f8090j = z16;
                            this.f8091k = i11;
                            this.f8092l = i10;
                            this.f8093m = j4;
                            this.f8094n = lazyListState2;
                        }

                        @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                        /* JADX INFO: renamed from: b */
                        public LazyListMeasuredItem mo5775b(int index, Object key, Object contentType, List placeables, long constraints) {
                            return new LazyListMeasuredItem(index, placeables, this.f8084d, this.f8088h, this.f8089i, this.f8085e.getLayoutDirection(), this.f8090j, this.f8091k, this.f8092l, index == this.f8086f + (-1) ? 0 : this.f8087g, this.f8093m, key, contentType, this.f8094n.getItemAnimator(), constraints, null);
                        }
                    };
                    Snapshot.Companion companion = Snapshot.INSTANCE;
                    LazyListState lazyListState3 = lazyListState;
                    Snapshot snapshotM16668d = companion.m16668d();
                    Function1 readObserver = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
                    Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
                    try {
                        int iM5868P = lazyListState3.m5868P(lazyListItemProvider, lazyListState3.m5874r());
                        int iM5875s = lazyListState3.m5875s();
                        Unit unit = Unit.f175455a;
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        List listM6161a = LazyLayoutBeyondBoundsStateKt.m6161a(lazyListItemProvider, lazyListState.getPinnedItems(), lazyListState.getBeyondBoundsInfo());
                        LazyListMeasureResult lazyListMeasureResultM5788e = LazyListMeasureKt.m5788e(itemCount, lazyListMeasuredItemProvider, iM23517k, i6, i10, iMo4391b5, iM5868P, iM5875s, (lazyLayoutMeasureScope.mo6277V0() || !z12) ? lazyListState.getScrollToBeConsumed() : lazyListState.m5863F(), jM23544o, z3, z4 ? lazyListItemProvider.mo5760f() : CollectionsKt.m151042n(), vertical2, horizontal2, z2, lazyLayoutMeasureScope, lazyListState.getItemAnimator(), i3, listM6161a, z12, lazyLayoutMeasureScope.mo6277V0(), lazyListState.getPostLookaheadLayoutInfo(), coroutineScope, lazyListState.getPlacementScopeInvalidator(), graphicsContext, new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measureResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m5774b(int i12, int i13, Function1 function1) {
                                return lazyLayoutMeasureScope.mo6278o1(ConstraintsKt.m23538i(j3, i12 + i8), ConstraintsKt.m23537h(j3, i13 + i7), MapsKt.m151206k(), function1);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m5774b(((Number) obj).intValue(), ((Number) obj2).intValue(), (Function1) obj3);
                            }
                        });
                        LazyListState.m5857n(lazyListState, lazyListMeasureResultM5788e, lazyLayoutMeasureScope.mo6277V0(), false, 4, null);
                        return lazyListMeasureResultM5788e;
                    } catch (Throwable th) {
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        throw th;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m5773b((LazyLayoutMeasureScope) obj, ((Constraints) obj2).getValue());
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function2 function2 = (Function2) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return function2;
    }
}
