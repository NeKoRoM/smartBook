package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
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
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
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
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0080\u0001\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0080\u0001\u0010$\u001a\u0019\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0 ¢\u0006\u0002\b\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "slots", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "itemProviderLambda", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridKt {
    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0122  */
    /* JADX WARN: Code duplicated, block: B:108:0x012a  */
    /* JADX WARN: Code duplicated, block: B:109:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x013c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0142  */
    /* JADX WARN: Code duplicated, block: B:119:0x0144  */
    /* JADX WARN: Code duplicated, block: B:121:0x0148  */
    /* JADX WARN: Code duplicated, block: B:124:0x0154  */
    /* JADX WARN: Code duplicated, block: B:130:0x016d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:139:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:161:0x025a  */
    /* JADX WARN: Code duplicated, block: B:163:0x025e  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:170:0x030e  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x010f  */
    /* JADX INFO: renamed from: a */
    public static final void m5975a(Modifier modifier, final LazyGridState lazyGridState, final LazyGridSlotsProvider lazyGridSlotsProvider, PaddingValues paddingValues, boolean z2, final boolean z3, FlingBehavior flingBehavior, final boolean z4, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, final Function1 function1, Composer composer, final int i3, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier3;
        PaddingValues paddingValuesM5383a;
        boolean z5;
        FlingBehavior flingBehaviorM4722a;
        int i15;
        Object objMo14909L;
        Orientation orientation;
        Composer composer2;
        final Modifier modifier4;
        final PaddingValues paddingValues3;
        final FlingBehavior flingBehavior2;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        Composer composerMo14944y = composer.mo14944y(-649686062);
        int i17 = i5 & 1;
        if (i17 != 0) {
            i6 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(lazyGridState) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? composerMo14944y.mo14935p(lazyGridSlotsProvider) : composerMo14944y.mo14911N(lazyGridSlotsProvider) ? 256 : 128;
        }
        int i18 = i5 & 8;
        if (i18 == 0) {
            if ((i3 & 3072) == 0) {
                paddingValues2 = paddingValues;
                i6 |= composerMo14944y.mo14935p(paddingValues2) ? C13781a.f101803n : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14935p(flingBehavior)) {
                        i16 = 524288;
                    } else {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i16;
                }
                if ((i5 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i6 |= i10;
                    }
                    if ((i5 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14935p(vertical)) {
                                i11 = 67108864;
                            } else {
                                i11 = 33554432;
                            }
                            i6 |= i11;
                        }
                        if ((i5 & 512) != 0) {
                            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                                if (composerMo14944y.mo14935p(horizontal)) {
                                    i12 = DriveFile.MODE_WRITE_ONLY;
                                } else {
                                    i12 = DriveFile.MODE_READ_ONLY;
                                }
                                i6 |= i12;
                            }
                            if ((i5 & 1024) != 0) {
                                i13 = i4 | 6;
                            } else if ((i4 & 6) == 0) {
                                if (composerMo14944y.mo14911N(function1)) {
                                    i14 = 4;
                                } else {
                                    i14 = 2;
                                }
                                i13 = i4 | i14;
                            } else {
                                i13 = i4;
                            }
                            if ((i6 & 306783379) != 306783378 && (i13 & 3) == 2 && composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14930k();
                                z6 = z2;
                                modifier4 = modifier2;
                                paddingValues3 = paddingValues2;
                                composer2 = composerMo14944y;
                                flingBehavior2 = flingBehavior;
                            } else {
                                composerMo14944y.mo14912O();
                                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i17 != 0) {
                                        modifier3 = Modifier.INSTANCE;
                                    } else {
                                        modifier3 = modifier2;
                                    }
                                    if (i18 != 0) {
                                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                    } else {
                                        paddingValuesM5383a = paddingValues2;
                                    }
                                    if (i7 != 0) {
                                        z5 = false;
                                    } else {
                                        z5 = z2;
                                    }
                                    if ((i5 & 64) != 0) {
                                        i6 &= -3670017;
                                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                    } else {
                                        flingBehaviorM4722a = flingBehavior;
                                    }
                                    i15 = i6;
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i5 & 64) != 0) {
                                        i6 &= -3670017;
                                    }
                                    flingBehaviorM4722a = flingBehavior;
                                    modifier3 = modifier2;
                                    i15 = i6;
                                    paddingValuesM5383a = paddingValues2;
                                    z5 = z2;
                                }
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                                }
                                int i19 = i15 >> 3;
                                int i20 = i19 & 14;
                                Function0 function0M5972a = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i20);
                                int i21 = i15 >> 9;
                                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i20);
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                                    objMo14909L = compositionScopedCoroutineScopeCanceller;
                                }
                                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                                GraphicsContext graphicsContext = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                                int i22 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                                int i23 = i15 & 57344;
                                int i24 = i15;
                                boolean z7 = z5;
                                Modifier modifier5 = modifier3;
                                Function2 function2M5976b = m5976b(function0M5972a, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope, graphicsContext, composerMo14944y, (524272 & i15) | (i21 & 3670016) | (29360128 & i19));
                                if (z3) {
                                    orientation = Orientation.Vertical;
                                } else {
                                    orientation = Orientation.Horizontal;
                                }
                                Orientation orientation2 = orientation;
                                composer2 = composerMo14944y;
                                LazyLayoutKt.m6267b(function0M5972a, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier5.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a, lazyLayoutSemanticStateM6104a, orientation2, z4, z7, composerMo14944y, (i21 & 57344) | ((i24 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i20), lazyGridState.getBeyondBoundsInfo(), z7, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation2, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i19 & 7168) | (3670016 & i19)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation2, z4, z7, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i22 | ((i24 >> 12) & 7168) | i23 | (458752 & i19), 64), lazyGridState.getPrefetchState(), function2M5976b, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                modifier4 = modifier5;
                                paddingValues3 = paddingValuesM5383a;
                                flingBehavior2 = flingBehaviorM4722a;
                                z6 = z7;
                            }
                            scopeUpdateScopeMo14898A = composer2.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m5977b(Composer composer3, int i25) {
                                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m5977b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i6 |= DriveFile.MODE_READ_WRITE;
                        if ((i5 & 1024) != 0) {
                            i13 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = 4;
                            } else {
                                i14 = 2;
                            }
                            i13 = i4 | i14;
                        } else {
                            i13 = i4;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i110 = i15 >> 3;
                            int i25 = i110 & 14;
                            Function0 function0M5972a2 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i25);
                            int i26 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a2 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i26 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i25);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                                objMo14909L = compositionScopedCoroutineScopeCanceller2;
                            }
                            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext2 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i27 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i28 = i15 & 57344;
                            int i29 = i15;
                            boolean z8 = z5;
                            Modifier modifier6 = modifier3;
                            Function2 function2M5976b2 = m5976b(function0M5972a2, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope2, graphicsContext2, composerMo14944y, (524272 & i15) | (i26 & 3670016) | (29360128 & i110));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation3 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a2, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier6.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a2, lazyLayoutSemanticStateM6104a2, orientation3, z4, z8, composerMo14944y, (i26 & 57344) | ((i29 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i25), lazyGridState.getBeyondBoundsInfo(), z8, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation3, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i110 & 7168) | (3670016 & i110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation3, z4, z8, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i27 | ((i29 >> 12) & 7168) | i28 | (458752 & i110), 64), lazyGridState.getPrefetchState(), function2M5976b2, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier6;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z8;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i111 = i15 >> 3;
                            int i210 = i111 & 14;
                            Function0 function0M5972a3 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i210);
                            int i211 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a3 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i210);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                                objMo14909L = compositionScopedCoroutineScopeCanceller3;
                            }
                            CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext3 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i212 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i213 = i15 & 57344;
                            int i214 = i15;
                            boolean z9 = z5;
                            Modifier modifier7 = modifier3;
                            Function2 function2M5976b3 = m5976b(function0M5972a3, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope3, graphicsContext3, composerMo14944y, (524272 & i15) | (i211 & 3670016) | (29360128 & i111));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation4 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a3, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier7.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a3, lazyLayoutSemanticStateM6104a3, orientation4, z4, z9, composerMo14944y, (i211 & 57344) | ((i214 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i210), lazyGridState.getBeyondBoundsInfo(), z9, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation4, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111 & 7168) | (3670016 & i111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation4, z4, z9, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i212 | ((i214 >> 12) & 7168) | i213 | (458752 & i111), 64), lazyGridState.getPrefetchState(), function2M5976b3, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier7;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z9;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5977b(Composer composer3, int i215) {
                                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5977b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= 100663296;
                    if ((i5 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(horizontal)) {
                                i12 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i12 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i12;
                        }
                        if ((i5 & 1024) != 0) {
                            i13 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = 4;
                            } else {
                                i14 = 2;
                            }
                            i13 = i4 | i14;
                        } else {
                            i13 = i4;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i112 = i15 >> 3;
                            int i215 = i112 & 14;
                            Function0 function0M5972a4 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i215);
                            int i216 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a4 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i216 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i215);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                                objMo14909L = compositionScopedCoroutineScopeCanceller4;
                            }
                            CoroutineScope coroutineScope4 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext4 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i217 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i218 = i15 & 57344;
                            int i219 = i15;
                            boolean z10 = z5;
                            Modifier modifier8 = modifier3;
                            Function2 function2M5976b4 = m5976b(function0M5972a4, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope4, graphicsContext4, composerMo14944y, (524272 & i15) | (i216 & 3670016) | (29360128 & i112));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation5 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a4, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier8.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a4, lazyLayoutSemanticStateM6104a4, orientation5, z4, z10, composerMo14944y, (i216 & 57344) | ((i219 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i215), lazyGridState.getBeyondBoundsInfo(), z10, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation5, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i112 & 7168) | (3670016 & i112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation5, z4, z10, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i217 | ((i219 >> 12) & 7168) | i218 | (458752 & i112), 64), lazyGridState.getPrefetchState(), function2M5976b4, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier8;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z10;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i113 = i15 >> 3;
                            int i2110 = i113 & 14;
                            Function0 function0M5972a5 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2110);
                            int i2111 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a5 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2110);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                                objMo14909L = compositionScopedCoroutineScopeCanceller5;
                            }
                            CoroutineScope coroutineScope5 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext5 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i2112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i2113 = i15 & 57344;
                            int i2114 = i15;
                            boolean z11 = z5;
                            Modifier modifier9 = modifier3;
                            Function2 function2M5976b5 = m5976b(function0M5972a5, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope5, graphicsContext5, composerMo14944y, (524272 & i15) | (i2111 & 3670016) | (29360128 & i113));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation6 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a5, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier9.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a5, lazyLayoutSemanticStateM6104a5, orientation6, z4, z11, composerMo14944y, (i2111 & 57344) | ((i2114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2110), lazyGridState.getBeyondBoundsInfo(), z11, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation6, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i113 & 7168) | (3670016 & i113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation6, z4, z11, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2112 | ((i2114 >> 12) & 7168) | i2113 | (458752 & i113), 64), lazyGridState.getPrefetchState(), function2M5976b5, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier9;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z11;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5977b(Composer composer3, int i2115) {
                                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5977b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i114 = i15 >> 3;
                        int i2115 = i114 & 14;
                        Function0 function0M5972a6 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2115);
                        int i2116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a6 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                            objMo14909L = compositionScopedCoroutineScopeCanceller6;
                        }
                        CoroutineScope coroutineScope6 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext6 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2118 = i15 & 57344;
                        int i2119 = i15;
                        boolean z12 = z5;
                        Modifier modifier10 = modifier3;
                        Function2 function2M5976b6 = m5976b(function0M5972a6, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope6, graphicsContext6, composerMo14944y, (524272 & i15) | (i2116 & 3670016) | (29360128 & i114));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation7 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a6, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier10.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a6, lazyLayoutSemanticStateM6104a6, orientation7, z4, z12, composerMo14944y, (i2116 & 57344) | ((i2119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2115), lazyGridState.getBeyondBoundsInfo(), z12, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation7, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i114 & 7168) | (3670016 & i114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation7, z4, z12, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2117 | ((i2119 >> 12) & 7168) | i2118 | (458752 & i114), 64), lazyGridState.getPrefetchState(), function2M5976b6, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier10;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z12;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i115 = i15 >> 3;
                        int i21110 = i115 & 14;
                        Function0 function0M5972a7 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21110);
                        int i21111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a7 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                            objMo14909L = compositionScopedCoroutineScopeCanceller7;
                        }
                        CoroutineScope coroutineScope7 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext7 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21113 = i15 & 57344;
                        int i21114 = i15;
                        boolean z13 = z5;
                        Modifier modifier11 = modifier3;
                        Function2 function2M5976b7 = m5976b(function0M5972a7, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope7, graphicsContext7, composerMo14944y, (524272 & i15) | (i21111 & 3670016) | (29360128 & i115));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation8 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a7, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a7, lazyLayoutSemanticStateM6104a7, orientation8, z4, z13, composerMo14944y, (i21111 & 57344) | ((i21114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21110), lazyGridState.getBeyondBoundsInfo(), z13, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation8, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i115 & 7168) | (3670016 & i115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation8, z4, z13, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21112 | ((i21114 >> 12) & 7168) | i21113 | (458752 & i115), 64), lazyGridState.getPrefetchState(), function2M5976b7, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier11;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z13;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 12582912;
                if ((i5 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(vertical)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(horizontal)) {
                                i12 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i12 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i12;
                        }
                        if ((i5 & 1024) != 0) {
                            i13 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = 4;
                            } else {
                                i14 = 2;
                            }
                            i13 = i4 | i14;
                        } else {
                            i13 = i4;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i116 = i15 >> 3;
                            int i21115 = i116 & 14;
                            Function0 function0M5972a8 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21115);
                            int i21116 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a8 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21115);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                                objMo14909L = compositionScopedCoroutineScopeCanceller8;
                            }
                            CoroutineScope coroutineScope8 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext8 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i21117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i21118 = i15 & 57344;
                            int i21119 = i15;
                            boolean z14 = z5;
                            Modifier modifier12 = modifier3;
                            Function2 function2M5976b8 = m5976b(function0M5972a8, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope8, graphicsContext8, composerMo14944y, (524272 & i15) | (i21116 & 3670016) | (29360128 & i116));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation9 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a8, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier12.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a8, lazyLayoutSemanticStateM6104a8, orientation9, z4, z14, composerMo14944y, (i21116 & 57344) | ((i21119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21115), lazyGridState.getBeyondBoundsInfo(), z14, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation9, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i116 & 7168) | (3670016 & i116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation9, z4, z14, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21117 | ((i21119 >> 12) & 7168) | i21118 | (458752 & i116), 64), lazyGridState.getPrefetchState(), function2M5976b8, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier12;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z14;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i117 = i15 >> 3;
                            int i211110 = i117 & 14;
                            Function0 function0M5972a9 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211110);
                            int i211111 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a9 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211110);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                                objMo14909L = compositionScopedCoroutineScopeCanceller9;
                            }
                            CoroutineScope coroutineScope9 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext9 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i211112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i211113 = i15 & 57344;
                            int i211114 = i15;
                            boolean z15 = z5;
                            Modifier modifier13 = modifier3;
                            Function2 function2M5976b9 = m5976b(function0M5972a9, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope9, graphicsContext9, composerMo14944y, (524272 & i15) | (i211111 & 3670016) | (29360128 & i117));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation10 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a9, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier13.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a9, lazyLayoutSemanticStateM6104a9, orientation10, z4, z15, composerMo14944y, (i211111 & 57344) | ((i211114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211110), lazyGridState.getBeyondBoundsInfo(), z15, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation10, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i117 & 7168) | (3670016 & i117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation10, z4, z15, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211112 | ((i211114 >> 12) & 7168) | i211113 | (458752 & i117), 64), lazyGridState.getPrefetchState(), function2M5976b9, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier13;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z15;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5977b(Composer composer3, int i211115) {
                                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5977b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i118 = i15 >> 3;
                        int i211115 = i118 & 14;
                        Function0 function0M5972a10 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211115);
                        int i211116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a10 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                            objMo14909L = compositionScopedCoroutineScopeCanceller10;
                        }
                        CoroutineScope coroutineScope10 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext10 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i211117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i211118 = i15 & 57344;
                        int i211119 = i15;
                        boolean z16 = z5;
                        Modifier modifier14 = modifier3;
                        Function2 function2M5976b10 = m5976b(function0M5972a10, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope10, graphicsContext10, composerMo14944y, (524272 & i15) | (i211116 & 3670016) | (29360128 & i118));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation11 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a10, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier14.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a10, lazyLayoutSemanticStateM6104a10, orientation11, z4, z16, composerMo14944y, (i211116 & 57344) | ((i211119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211115), lazyGridState.getBeyondBoundsInfo(), z16, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i118 & 7168) | (3670016 & i118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11, z4, z16, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211117 | ((i211119 >> 12) & 7168) | i211118 | (458752 & i118), 64), lazyGridState.getPrefetchState(), function2M5976b10, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier14;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z16;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i119 = i15 >> 3;
                        int i2111110 = i119 & 14;
                        Function0 function0M5972a11 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111110);
                        int i2111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                            objMo14909L = compositionScopedCoroutineScopeCanceller11;
                        }
                        CoroutineScope coroutineScope11 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext11 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111113 = i15 & 57344;
                        int i2111114 = i15;
                        boolean z17 = z5;
                        Modifier modifier15 = modifier3;
                        Function2 function2M5976b11 = m5976b(function0M5972a11, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11, graphicsContext11, composerMo14944y, (524272 & i15) | (i2111111 & 3670016) | (29360128 & i119));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation12 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a11, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier15.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11, lazyLayoutSemanticStateM6104a11, orientation12, z4, z17, composerMo14944y, (i2111111 & 57344) | ((i2111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111110), lazyGridState.getBeyondBoundsInfo(), z17, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation12, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i119 & 7168) | (3670016 & i119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation12, z4, z17, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111112 | ((i2111114 >> 12) & 7168) | i2111113 | (458752 & i119), 64), lazyGridState.getPrefetchState(), function2M5976b11, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier15;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z17;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i2111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 100663296;
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1110 = i15 >> 3;
                        int i2111115 = i1110 & 14;
                        Function0 function0M5972a12 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111115);
                        int i2111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a12 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                            objMo14909L = compositionScopedCoroutineScopeCanceller12;
                        }
                        CoroutineScope coroutineScope12 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext12 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111118 = i15 & 57344;
                        int i2111119 = i15;
                        boolean z18 = z5;
                        Modifier modifier16 = modifier3;
                        Function2 function2M5976b12 = m5976b(function0M5972a12, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope12, graphicsContext12, composerMo14944y, (524272 & i15) | (i2111116 & 3670016) | (29360128 & i1110));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation13 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a12, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier16.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a12, lazyLayoutSemanticStateM6104a12, orientation13, z4, z18, composerMo14944y, (i2111116 & 57344) | ((i2111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111115), lazyGridState.getBeyondBoundsInfo(), z18, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation13, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1110 & 7168) | (3670016 & i1110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation13, z4, z18, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111117 | ((i2111119 >> 12) & 7168) | i2111118 | (458752 & i1110), 64), lazyGridState.getPrefetchState(), function2M5976b12, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier16;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z18;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111 = i15 >> 3;
                        int i21111110 = i1111 & 14;
                        Function0 function0M5972a13 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111110);
                        int i21111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a13 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                            objMo14909L = compositionScopedCoroutineScopeCanceller13;
                        }
                        CoroutineScope coroutineScope13 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext13 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111113 = i15 & 57344;
                        int i21111114 = i15;
                        boolean z19 = z5;
                        Modifier modifier17 = modifier3;
                        Function2 function2M5976b13 = m5976b(function0M5972a13, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope13, graphicsContext13, composerMo14944y, (524272 & i15) | (i21111111 & 3670016) | (29360128 & i1111));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation14 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a13, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier17.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a13, lazyLayoutSemanticStateM6104a13, orientation14, z4, z19, composerMo14944y, (i21111111 & 57344) | ((i21111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111110), lazyGridState.getBeyondBoundsInfo(), z19, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation14, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111 & 7168) | (3670016 & i1111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation14, z4, z19, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111112 | ((i21111114 >> 12) & 7168) | i21111113 | (458752 & i1111), 64), lazyGridState.getPrefetchState(), function2M5976b13, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier17;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z19;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1112 = i15 >> 3;
                    int i21111115 = i1112 & 14;
                    Function0 function0M5972a14 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111115);
                    int i21111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a14 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                        objMo14909L = compositionScopedCoroutineScopeCanceller14;
                    }
                    CoroutineScope coroutineScope14 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext14 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111118 = i15 & 57344;
                    int i21111119 = i15;
                    boolean z110 = z5;
                    Modifier modifier18 = modifier3;
                    Function2 function2M5976b14 = m5976b(function0M5972a14, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope14, graphicsContext14, composerMo14944y, (524272 & i15) | (i21111116 & 3670016) | (29360128 & i1112));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation15 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a14, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier18.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a14, lazyLayoutSemanticStateM6104a14, orientation15, z4, z110, composerMo14944y, (i21111116 & 57344) | ((i21111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111115), lazyGridState.getBeyondBoundsInfo(), z110, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation15, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1112 & 7168) | (3670016 & i1112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation15, z4, z110, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111117 | ((i21111119 >> 12) & 7168) | i21111118 | (458752 & i1112), 64), lazyGridState.getPrefetchState(), function2M5976b14, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier18;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z110;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1113 = i15 >> 3;
                    int i211111110 = i1113 & 14;
                    Function0 function0M5972a15 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111110);
                    int i211111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a15 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                        objMo14909L = compositionScopedCoroutineScopeCanceller15;
                    }
                    CoroutineScope coroutineScope15 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext15 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111113 = i15 & 57344;
                    int i211111114 = i15;
                    boolean z111 = z5;
                    Modifier modifier19 = modifier3;
                    Function2 function2M5976b15 = m5976b(function0M5972a15, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope15, graphicsContext15, composerMo14944y, (524272 & i15) | (i211111111 & 3670016) | (29360128 & i1113));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation16 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a15, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier19.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a15, lazyLayoutSemanticStateM6104a15, orientation16, z4, z111, composerMo14944y, (i211111111 & 57344) | ((i211111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111110), lazyGridState.getBeyondBoundsInfo(), z111, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation16, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1113 & 7168) | (3670016 & i1113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation16, z4, z111, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111112 | ((i211111114 >> 12) & 7168) | i211111113 | (458752 & i1113), 64), lazyGridState.getPrefetchState(), function2M5976b15, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier19;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i6 |= i16;
            }
            if ((i5 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i6 |= i10;
                }
                if ((i5 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(vertical)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(horizontal)) {
                                i12 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i12 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i12;
                        }
                        if ((i5 & 1024) != 0) {
                            i13 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = 4;
                            } else {
                                i14 = 2;
                            }
                            i13 = i4 | i14;
                        } else {
                            i13 = i4;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i1114 = i15 >> 3;
                            int i211111115 = i1114 & 14;
                            Function0 function0M5972a16 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111115);
                            int i211111116 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a16 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111115);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller16 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller16);
                                objMo14909L = compositionScopedCoroutineScopeCanceller16;
                            }
                            CoroutineScope coroutineScope16 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext16 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i211111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i211111118 = i15 & 57344;
                            int i211111119 = i15;
                            boolean z112 = z5;
                            Modifier modifier110 = modifier3;
                            Function2 function2M5976b16 = m5976b(function0M5972a16, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope16, graphicsContext16, composerMo14944y, (524272 & i15) | (i211111116 & 3670016) | (29360128 & i1114));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation17 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a16, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier110.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a16, lazyLayoutSemanticStateM6104a16, orientation17, z4, z112, composerMo14944y, (i211111116 & 57344) | ((i211111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111115), lazyGridState.getBeyondBoundsInfo(), z112, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation17, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1114 & 7168) | (3670016 & i1114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation17, z4, z112, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111117 | ((i211111119 >> 12) & 7168) | i211111118 | (458752 & i1114), 64), lazyGridState.getPrefetchState(), function2M5976b16, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier110;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z112;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i1115 = i15 >> 3;
                            int i2111111110 = i1115 & 14;
                            Function0 function0M5972a17 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111110);
                            int i2111111111 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a17 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111110);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller17 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller17);
                                objMo14909L = compositionScopedCoroutineScopeCanceller17;
                            }
                            CoroutineScope coroutineScope17 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext17 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i2111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i2111111113 = i15 & 57344;
                            int i2111111114 = i15;
                            boolean z113 = z5;
                            Modifier modifier111 = modifier3;
                            Function2 function2M5976b17 = m5976b(function0M5972a17, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope17, graphicsContext17, composerMo14944y, (524272 & i15) | (i2111111111 & 3670016) | (29360128 & i1115));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation18 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a17, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a17, lazyLayoutSemanticStateM6104a17, orientation18, z4, z113, composerMo14944y, (i2111111111 & 57344) | ((i2111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111110), lazyGridState.getBeyondBoundsInfo(), z113, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation18, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1115 & 7168) | (3670016 & i1115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation18, z4, z113, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111112 | ((i2111111114 >> 12) & 7168) | i2111111113 | (458752 & i1115), 64), lazyGridState.getPrefetchState(), function2M5976b17, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier111;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z113;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5977b(Composer composer3, int i2111111115) {
                                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5977b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1116 = i15 >> 3;
                        int i2111111115 = i1116 & 14;
                        Function0 function0M5972a18 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111115);
                        int i2111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a18 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller18 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller18);
                            objMo14909L = compositionScopedCoroutineScopeCanceller18;
                        }
                        CoroutineScope coroutineScope18 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext18 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111118 = i15 & 57344;
                        int i2111111119 = i15;
                        boolean z114 = z5;
                        Modifier modifier112 = modifier3;
                        Function2 function2M5976b18 = m5976b(function0M5972a18, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope18, graphicsContext18, composerMo14944y, (524272 & i15) | (i2111111116 & 3670016) | (29360128 & i1116));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation19 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a18, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier112.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a18, lazyLayoutSemanticStateM6104a18, orientation19, z4, z114, composerMo14944y, (i2111111116 & 57344) | ((i2111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111115), lazyGridState.getBeyondBoundsInfo(), z114, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation19, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1116 & 7168) | (3670016 & i1116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation19, z4, z114, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111117 | ((i2111111119 >> 12) & 7168) | i2111111118 | (458752 & i1116), 64), lazyGridState.getPrefetchState(), function2M5976b18, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier112;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z114;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1117 = i15 >> 3;
                        int i21111111110 = i1117 & 14;
                        Function0 function0M5972a19 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111110);
                        int i21111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a19 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller19 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller19);
                            objMo14909L = compositionScopedCoroutineScopeCanceller19;
                        }
                        CoroutineScope coroutineScope19 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext19 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111111113 = i15 & 57344;
                        int i21111111114 = i15;
                        boolean z115 = z5;
                        Modifier modifier113 = modifier3;
                        Function2 function2M5976b19 = m5976b(function0M5972a19, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope19, graphicsContext19, composerMo14944y, (524272 & i15) | (i21111111111 & 3670016) | (29360128 & i1117));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation110 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a19, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier113.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a19, lazyLayoutSemanticStateM6104a19, orientation110, z4, z115, composerMo14944y, (i21111111111 & 57344) | ((i21111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111110), lazyGridState.getBeyondBoundsInfo(), z115, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation110, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1117 & 7168) | (3670016 & i1117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation110, z4, z115, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111112 | ((i21111111114 >> 12) & 7168) | i21111111113 | (458752 & i1117), 64), lazyGridState.getPrefetchState(), function2M5976b19, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier113;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z115;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 100663296;
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1118 = i15 >> 3;
                        int i21111111115 = i1118 & 14;
                        Function0 function0M5972a110 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111115);
                        int i21111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a110 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller110);
                            objMo14909L = compositionScopedCoroutineScopeCanceller110;
                        }
                        CoroutineScope coroutineScope110 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext110 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111111118 = i15 & 57344;
                        int i21111111119 = i15;
                        boolean z116 = z5;
                        Modifier modifier114 = modifier3;
                        Function2 function2M5976b110 = m5976b(function0M5972a110, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope110, graphicsContext110, composerMo14944y, (524272 & i15) | (i21111111116 & 3670016) | (29360128 & i1118));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation111 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a110, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier114.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a110, lazyLayoutSemanticStateM6104a110, orientation111, z4, z116, composerMo14944y, (i21111111116 & 57344) | ((i21111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111115), lazyGridState.getBeyondBoundsInfo(), z116, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1118 & 7168) | (3670016 & i1118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111, z4, z116, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111117 | ((i21111111119 >> 12) & 7168) | i21111111118 | (458752 & i1118), 64), lazyGridState.getPrefetchState(), function2M5976b110, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier114;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z116;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1119 = i15 >> 3;
                        int i211111111110 = i1119 & 14;
                        Function0 function0M5972a111 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111110);
                        int i211111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111);
                            objMo14909L = compositionScopedCoroutineScopeCanceller111;
                        }
                        CoroutineScope coroutineScope111 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext111 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i211111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i211111111113 = i15 & 57344;
                        int i211111111114 = i15;
                        boolean z117 = z5;
                        Modifier modifier115 = modifier3;
                        Function2 function2M5976b111 = m5976b(function0M5972a111, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111, graphicsContext111, composerMo14944y, (524272 & i15) | (i211111111111 & 3670016) | (29360128 & i1119));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation112 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a111, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier115.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111, lazyLayoutSemanticStateM6104a111, orientation112, z4, z117, composerMo14944y, (i211111111111 & 57344) | ((i211111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111110), lazyGridState.getBeyondBoundsInfo(), z117, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation112, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1119 & 7168) | (3670016 & i1119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation112, z4, z117, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111112 | ((i211111111114 >> 12) & 7168) | i211111111113 | (458752 & i1119), 64), lazyGridState.getPrefetchState(), function2M5976b111, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier115;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z117;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i211111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11110 = i15 >> 3;
                    int i211111111115 = i11110 & 14;
                    Function0 function0M5972a112 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111115);
                    int i211111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a112 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller112);
                        objMo14909L = compositionScopedCoroutineScopeCanceller112;
                    }
                    CoroutineScope coroutineScope112 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext112 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111118 = i15 & 57344;
                    int i211111111119 = i15;
                    boolean z118 = z5;
                    Modifier modifier116 = modifier3;
                    Function2 function2M5976b112 = m5976b(function0M5972a112, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope112, graphicsContext112, composerMo14944y, (524272 & i15) | (i211111111116 & 3670016) | (29360128 & i11110));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation113 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a112, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier116.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a112, lazyLayoutSemanticStateM6104a112, orientation113, z4, z118, composerMo14944y, (i211111111116 & 57344) | ((i211111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111115), lazyGridState.getBeyondBoundsInfo(), z118, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation113, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11110 & 7168) | (3670016 & i11110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation113, z4, z118, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111117 | ((i211111111119 >> 12) & 7168) | i211111111118 | (458752 & i11110), 64), lazyGridState.getPrefetchState(), function2M5976b112, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier116;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z118;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111 = i15 >> 3;
                    int i2111111111110 = i11111 & 14;
                    Function0 function0M5972a113 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111110);
                    int i2111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a113 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller113);
                        objMo14909L = compositionScopedCoroutineScopeCanceller113;
                    }
                    CoroutineScope coroutineScope113 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext113 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i2111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2111111111113 = i15 & 57344;
                    int i2111111111114 = i15;
                    boolean z119 = z5;
                    Modifier modifier117 = modifier3;
                    Function2 function2M5976b113 = m5976b(function0M5972a113, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope113, graphicsContext113, composerMo14944y, (524272 & i15) | (i2111111111111 & 3670016) | (29360128 & i11111));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation114 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a113, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier117.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a113, lazyLayoutSemanticStateM6104a113, orientation114, z4, z119, composerMo14944y, (i2111111111111 & 57344) | ((i2111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111110), lazyGridState.getBeyondBoundsInfo(), z119, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation114, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111 & 7168) | (3670016 & i11111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation114, z4, z119, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111112 | ((i2111111111114 >> 12) & 7168) | i2111111111113 | (458752 & i11111), 64), lazyGridState.getPrefetchState(), function2M5976b113, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier117;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z119;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i2111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 12582912;
            if ((i5 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i6 |= i11;
                }
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11112 = i15 >> 3;
                        int i2111111111115 = i11112 & 14;
                        Function0 function0M5972a114 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111115);
                        int i2111111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a114 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller114 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller114);
                            objMo14909L = compositionScopedCoroutineScopeCanceller114;
                        }
                        CoroutineScope coroutineScope114 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext114 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111111118 = i15 & 57344;
                        int i2111111111119 = i15;
                        boolean z1110 = z5;
                        Modifier modifier118 = modifier3;
                        Function2 function2M5976b114 = m5976b(function0M5972a114, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope114, graphicsContext114, composerMo14944y, (524272 & i15) | (i2111111111116 & 3670016) | (29360128 & i11112));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation115 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a114, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier118.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a114, lazyLayoutSemanticStateM6104a114, orientation115, z4, z1110, composerMo14944y, (i2111111111116 & 57344) | ((i2111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111115), lazyGridState.getBeyondBoundsInfo(), z1110, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation115, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11112 & 7168) | (3670016 & i11112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation115, z4, z1110, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111117 | ((i2111111111119 >> 12) & 7168) | i2111111111118 | (458752 & i11112), 64), lazyGridState.getPrefetchState(), function2M5976b114, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier118;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z1110;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i11113 = i15 >> 3;
                        int i21111111111110 = i11113 & 14;
                        Function0 function0M5972a115 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111110);
                        int i21111111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a115 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller115 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller115);
                            objMo14909L = compositionScopedCoroutineScopeCanceller115;
                        }
                        CoroutineScope coroutineScope115 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext115 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111111111113 = i15 & 57344;
                        int i21111111111114 = i15;
                        boolean z1111 = z5;
                        Modifier modifier119 = modifier3;
                        Function2 function2M5976b115 = m5976b(function0M5972a115, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope115, graphicsContext115, composerMo14944y, (524272 & i15) | (i21111111111111 & 3670016) | (29360128 & i11113));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation116 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a115, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier119.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a115, lazyLayoutSemanticStateM6104a115, orientation116, z4, z1111, composerMo14944y, (i21111111111111 & 57344) | ((i21111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111110), lazyGridState.getBeyondBoundsInfo(), z1111, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation116, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11113 & 7168) | (3670016 & i11113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation116, z4, z1111, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111112 | ((i21111111111114 >> 12) & 7168) | i21111111111113 | (458752 & i11113), 64), lazyGridState.getPrefetchState(), function2M5976b115, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier119;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z1111;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21111111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11114 = i15 >> 3;
                    int i21111111111115 = i11114 & 14;
                    Function0 function0M5972a116 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111115);
                    int i21111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a116 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller116 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller116);
                        objMo14909L = compositionScopedCoroutineScopeCanceller116;
                    }
                    CoroutineScope coroutineScope116 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext116 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111118 = i15 & 57344;
                    int i21111111111119 = i15;
                    boolean z1112 = z5;
                    Modifier modifier1110 = modifier3;
                    Function2 function2M5976b116 = m5976b(function0M5972a116, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope116, graphicsContext116, composerMo14944y, (524272 & i15) | (i21111111111116 & 3670016) | (29360128 & i11114));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation117 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a116, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1110.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a116, lazyLayoutSemanticStateM6104a116, orientation117, z4, z1112, composerMo14944y, (i21111111111116 & 57344) | ((i21111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111115), lazyGridState.getBeyondBoundsInfo(), z1112, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation117, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11114 & 7168) | (3670016 & i11114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation117, z4, z1112, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111117 | ((i21111111111119 >> 12) & 7168) | i21111111111118 | (458752 & i11114), 64), lazyGridState.getPrefetchState(), function2M5976b116, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1110;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1112;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11115 = i15 >> 3;
                    int i211111111111110 = i11115 & 14;
                    Function0 function0M5972a117 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111110);
                    int i211111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a117 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller117 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller117);
                        objMo14909L = compositionScopedCoroutineScopeCanceller117;
                    }
                    CoroutineScope coroutineScope117 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext117 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111113 = i15 & 57344;
                    int i211111111111114 = i15;
                    boolean z1113 = z5;
                    Modifier modifier1111 = modifier3;
                    Function2 function2M5976b117 = m5976b(function0M5972a117, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope117, graphicsContext117, composerMo14944y, (524272 & i15) | (i211111111111111 & 3670016) | (29360128 & i11115));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation118 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a117, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a117, lazyLayoutSemanticStateM6104a117, orientation118, z4, z1113, composerMo14944y, (i211111111111111 & 57344) | ((i211111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111110), lazyGridState.getBeyondBoundsInfo(), z1113, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation118, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11115 & 7168) | (3670016 & i11115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation118, z4, z1113, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111112 | ((i211111111111114 >> 12) & 7168) | i211111111111113 | (458752 & i11115), 64), lazyGridState.getPrefetchState(), function2M5976b117, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1111;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1113;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 100663296;
            if ((i5 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11116 = i15 >> 3;
                    int i211111111111115 = i11116 & 14;
                    Function0 function0M5972a118 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111115);
                    int i211111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a118 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller118 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller118);
                        objMo14909L = compositionScopedCoroutineScopeCanceller118;
                    }
                    CoroutineScope coroutineScope118 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext118 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111118 = i15 & 57344;
                    int i211111111111119 = i15;
                    boolean z1114 = z5;
                    Modifier modifier1112 = modifier3;
                    Function2 function2M5976b118 = m5976b(function0M5972a118, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope118, graphicsContext118, composerMo14944y, (524272 & i15) | (i211111111111116 & 3670016) | (29360128 & i11116));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation119 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a118, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1112.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a118, lazyLayoutSemanticStateM6104a118, orientation119, z4, z1114, composerMo14944y, (i211111111111116 & 57344) | ((i211111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111115), lazyGridState.getBeyondBoundsInfo(), z1114, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation119, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11116 & 7168) | (3670016 & i11116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation119, z4, z1114, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111117 | ((i211111111111119 >> 12) & 7168) | i211111111111118 | (458752 & i11116), 64), lazyGridState.getPrefetchState(), function2M5976b118, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1112;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1114;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11117 = i15 >> 3;
                    int i2111111111111110 = i11117 & 14;
                    Function0 function0M5972a119 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111110);
                    int i2111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a119 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller119 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller119);
                        objMo14909L = compositionScopedCoroutineScopeCanceller119;
                    }
                    CoroutineScope coroutineScope119 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext119 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i2111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2111111111111113 = i15 & 57344;
                    int i2111111111111114 = i15;
                    boolean z1115 = z5;
                    Modifier modifier1113 = modifier3;
                    Function2 function2M5976b119 = m5976b(function0M5972a119, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope119, graphicsContext119, composerMo14944y, (524272 & i15) | (i2111111111111111 & 3670016) | (29360128 & i11117));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation1110 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a119, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1113.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a119, lazyLayoutSemanticStateM6104a119, orientation1110, z4, z1115, composerMo14944y, (i2111111111111111 & 57344) | ((i2111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111110), lazyGridState.getBeyondBoundsInfo(), z1115, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1110, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11117 & 7168) | (3670016 & i11117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1110, z4, z1115, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111112 | ((i2111111111111114 >> 12) & 7168) | i2111111111111113 | (458752 & i11117), 64), lazyGridState.getPrefetchState(), function2M5976b119, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1113;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1115;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i2111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 1024) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11118 = i15 >> 3;
                int i2111111111111115 = i11118 & 14;
                Function0 function0M5972a1110 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111115);
                int i2111111111111116 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1110 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111115);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1110);
                    objMo14909L = compositionScopedCoroutineScopeCanceller1110;
                }
                CoroutineScope coroutineScope1110 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext1110 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i2111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111111111111118 = i15 & 57344;
                int i2111111111111119 = i15;
                boolean z1116 = z5;
                Modifier modifier1114 = modifier3;
                Function2 function2M5976b1110 = m5976b(function0M5972a1110, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1110, graphicsContext1110, composerMo14944y, (524272 & i15) | (i2111111111111116 & 3670016) | (29360128 & i11118));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation1111 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a1110, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1114.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1110, lazyLayoutSemanticStateM6104a1110, orientation1111, z4, z1116, composerMo14944y, (i2111111111111116 & 57344) | ((i2111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111115), lazyGridState.getBeyondBoundsInfo(), z1116, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11118 & 7168) | (3670016 & i11118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111, z4, z1116, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111117 | ((i2111111111111119 >> 12) & 7168) | i2111111111111118 | (458752 & i11118), 64), lazyGridState.getPrefetchState(), function2M5976b1110, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1114;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1116;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11119 = i15 >> 3;
                int i21111111111111110 = i11119 & 14;
                Function0 function0M5972a1111 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111110);
                int i21111111111111111 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1111 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111110);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111);
                    objMo14909L = compositionScopedCoroutineScopeCanceller1111;
                }
                CoroutineScope coroutineScope1111 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext1111 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i21111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i21111111111111113 = i15 & 57344;
                int i21111111111111114 = i15;
                boolean z1117 = z5;
                Modifier modifier1115 = modifier3;
                Function2 function2M5976b1111 = m5976b(function0M5972a1111, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1111, graphicsContext1111, composerMo14944y, (524272 & i15) | (i21111111111111111 & 3670016) | (29360128 & i11119));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation1112 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a1111, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1115.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1111, lazyLayoutSemanticStateM6104a1111, orientation1112, z4, z1117, composerMo14944y, (i21111111111111111 & 57344) | ((i21111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111110), lazyGridState.getBeyondBoundsInfo(), z1117, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1112, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11119 & 7168) | (3670016 & i11119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1112, z4, z1117, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111112 | ((i21111111111111114 >> 12) & 7168) | i21111111111111113 | (458752 & i11119), 64), lazyGridState.getPrefetchState(), function2M5976b1111, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1115;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1117;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5977b(Composer composer3, int i21111111111111115) {
                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5977b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        paddingValues2 = paddingValues;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i6 |= i8;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i6 |= i16;
            }
            if ((i5 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i6 |= i10;
                }
                if ((i5 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(vertical)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14935p(horizontal)) {
                                i12 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i12 = DriveFile.MODE_READ_ONLY;
                            }
                            i6 |= i12;
                        }
                        if ((i5 & 1024) != 0) {
                            i13 = i4 | 6;
                        } else if ((i4 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i14 = 4;
                            } else {
                                i14 = 2;
                            }
                            i13 = i4 | i14;
                        } else {
                            i13 = i4;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i111110 = i15 >> 3;
                            int i21111111111111115 = i111110 & 14;
                            Function0 function0M5972a1112 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111115);
                            int i21111111111111116 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1112 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111115);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1112);
                                objMo14909L = compositionScopedCoroutineScopeCanceller1112;
                            }
                            CoroutineScope coroutineScope1112 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext1112 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i21111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i21111111111111118 = i15 & 57344;
                            int i21111111111111119 = i15;
                            boolean z1118 = z5;
                            Modifier modifier1116 = modifier3;
                            Function2 function2M5976b1112 = m5976b(function0M5972a1112, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1112, graphicsContext1112, composerMo14944y, (524272 & i15) | (i21111111111111116 & 3670016) | (29360128 & i111110));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation1113 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a1112, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1116.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1112, lazyLayoutSemanticStateM6104a1112, orientation1113, z4, z1118, composerMo14944y, (i21111111111111116 & 57344) | ((i21111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111115), lazyGridState.getBeyondBoundsInfo(), z1118, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1113, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111110 & 7168) | (3670016 & i111110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1113, z4, z1118, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111117 | ((i21111111111111119 >> 12) & 7168) | i21111111111111118 | (458752 & i111110), 64), lazyGridState.getPrefetchState(), function2M5976b1112, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier1116;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z1118;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            } else {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i18 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                if (i7 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z2;
                                }
                                if ((i5 & 64) != 0) {
                                    i6 &= -3670017;
                                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                                } else {
                                    flingBehaviorM4722a = flingBehavior;
                                }
                                i15 = i6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            int i111111 = i15 >> 3;
                            int i211111111111111110 = i111111 & 14;
                            Function0 function0M5972a1113 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111110);
                            int i211111111111111111 = i15 >> 9;
                            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1113 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111110);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1113);
                                objMo14909L = compositionScopedCoroutineScopeCanceller1113;
                            }
                            CoroutineScope coroutineScope1113 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            GraphicsContext graphicsContext1113 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                            int i211111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                            int i211111111111111113 = i15 & 57344;
                            int i211111111111111114 = i15;
                            boolean z1119 = z5;
                            Modifier modifier1117 = modifier3;
                            Function2 function2M5976b1113 = m5976b(function0M5972a1113, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1113, graphicsContext1113, composerMo14944y, (524272 & i15) | (i211111111111111111 & 3670016) | (29360128 & i111111));
                            if (z3) {
                                orientation = Orientation.Vertical;
                            } else {
                                orientation = Orientation.Horizontal;
                            }
                            Orientation orientation1114 = orientation;
                            composer2 = composerMo14944y;
                            LazyLayoutKt.m6267b(function0M5972a1113, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1117.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1113, lazyLayoutSemanticStateM6104a1113, orientation1114, z4, z1119, composerMo14944y, (i211111111111111111 & 57344) | ((i211111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111110), lazyGridState.getBeyondBoundsInfo(), z1119, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1114, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111111 & 7168) | (3670016 & i111111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1114, z4, z1119, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111112 | ((i211111111111111114 >> 12) & 7168) | i211111111111111113 | (458752 & i111111), 64), lazyGridState.getPrefetchState(), function2M5976b1113, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier1117;
                            paddingValues3 = paddingValuesM5383a;
                            flingBehavior2 = flingBehaviorM4722a;
                            z6 = z1119;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m5977b(Composer composer3, int i211111111111111115) {
                                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m5977b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i6 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111112 = i15 >> 3;
                        int i211111111111111115 = i111112 & 14;
                        Function0 function0M5972a1114 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111115);
                        int i211111111111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1114 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1114 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1114);
                            objMo14909L = compositionScopedCoroutineScopeCanceller1114;
                        }
                        CoroutineScope coroutineScope1114 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext1114 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i211111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i211111111111111118 = i15 & 57344;
                        int i211111111111111119 = i15;
                        boolean z11110 = z5;
                        Modifier modifier1118 = modifier3;
                        Function2 function2M5976b1114 = m5976b(function0M5972a1114, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1114, graphicsContext1114, composerMo14944y, (524272 & i15) | (i211111111111111116 & 3670016) | (29360128 & i111112));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation1115 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a1114, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1118.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1114, lazyLayoutSemanticStateM6104a1114, orientation1115, z4, z11110, composerMo14944y, (i211111111111111116 & 57344) | ((i211111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111115), lazyGridState.getBeyondBoundsInfo(), z11110, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1115, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111112 & 7168) | (3670016 & i111112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1115, z4, z11110, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111117 | ((i211111111111111119 >> 12) & 7168) | i211111111111111118 | (458752 & i111112), 64), lazyGridState.getPrefetchState(), function2M5976b1114, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier1118;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11110;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111113 = i15 >> 3;
                        int i2111111111111111110 = i111113 & 14;
                        Function0 function0M5972a1115 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111110);
                        int i2111111111111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1115 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1115 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1115);
                            objMo14909L = compositionScopedCoroutineScopeCanceller1115;
                        }
                        CoroutineScope coroutineScope1115 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext1115 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111111111111113 = i15 & 57344;
                        int i2111111111111111114 = i15;
                        boolean z11111 = z5;
                        Modifier modifier1119 = modifier3;
                        Function2 function2M5976b1115 = m5976b(function0M5972a1115, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1115, graphicsContext1115, composerMo14944y, (524272 & i15) | (i2111111111111111111 & 3670016) | (29360128 & i111113));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation1116 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a1115, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1119.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1115, lazyLayoutSemanticStateM6104a1115, orientation1116, z4, z11111, composerMo14944y, (i2111111111111111111 & 57344) | ((i2111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111110), lazyGridState.getBeyondBoundsInfo(), z11111, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1116, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111113 & 7168) | (3670016 & i111113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1116, z4, z11111, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111112 | ((i2111111111111111114 >> 12) & 7168) | i2111111111111111113 | (458752 & i111113), 64), lazyGridState.getPrefetchState(), function2M5976b1115, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier1119;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11111;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i2111111111111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 100663296;
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111114 = i15 >> 3;
                        int i2111111111111111115 = i111114 & 14;
                        Function0 function0M5972a1116 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111115);
                        int i2111111111111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1116 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1116 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1116);
                            objMo14909L = compositionScopedCoroutineScopeCanceller1116;
                        }
                        CoroutineScope coroutineScope1116 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext1116 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111111111111118 = i15 & 57344;
                        int i2111111111111111119 = i15;
                        boolean z11112 = z5;
                        Modifier modifier11110 = modifier3;
                        Function2 function2M5976b1116 = m5976b(function0M5972a1116, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1116, graphicsContext1116, composerMo14944y, (524272 & i15) | (i2111111111111111116 & 3670016) | (29360128 & i111114));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation1117 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a1116, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11110.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1116, lazyLayoutSemanticStateM6104a1116, orientation1117, z4, z11112, composerMo14944y, (i2111111111111111116 & 57344) | ((i2111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111115), lazyGridState.getBeyondBoundsInfo(), z11112, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1117, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111114 & 7168) | (3670016 & i111114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1117, z4, z11112, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111117 | ((i2111111111111111119 >> 12) & 7168) | i2111111111111111118 | (458752 & i111114), 64), lazyGridState.getPrefetchState(), function2M5976b1116, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier11110;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11112;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111115 = i15 >> 3;
                        int i21111111111111111110 = i111115 & 14;
                        Function0 function0M5972a1117 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111110);
                        int i21111111111111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1117 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1117 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1117);
                            objMo14909L = compositionScopedCoroutineScopeCanceller1117;
                        }
                        CoroutineScope coroutineScope1117 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext1117 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111111111111111113 = i15 & 57344;
                        int i21111111111111111114 = i15;
                        boolean z11113 = z5;
                        Modifier modifier11111 = modifier3;
                        Function2 function2M5976b1117 = m5976b(function0M5972a1117, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1117, graphicsContext1117, composerMo14944y, (524272 & i15) | (i21111111111111111111 & 3670016) | (29360128 & i111115));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation1118 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a1117, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11111.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1117, lazyLayoutSemanticStateM6104a1117, orientation1118, z4, z11113, composerMo14944y, (i21111111111111111111 & 57344) | ((i21111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111110), lazyGridState.getBeyondBoundsInfo(), z11113, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1118, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111115 & 7168) | (3670016 & i111115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1118, z4, z11113, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111112 | ((i21111111111111111114 >> 12) & 7168) | i21111111111111111113 | (458752 & i111115), 64), lazyGridState.getPrefetchState(), function2M5976b1117, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier11111;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11113;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21111111111111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111116 = i15 >> 3;
                    int i21111111111111111115 = i111116 & 14;
                    Function0 function0M5972a1118 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111115);
                    int i21111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1118 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1118 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1118);
                        objMo14909L = compositionScopedCoroutineScopeCanceller1118;
                    }
                    CoroutineScope coroutineScope1118 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext1118 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111111111118 = i15 & 57344;
                    int i21111111111111111119 = i15;
                    boolean z11114 = z5;
                    Modifier modifier11112 = modifier3;
                    Function2 function2M5976b1118 = m5976b(function0M5972a1118, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1118, graphicsContext1118, composerMo14944y, (524272 & i15) | (i21111111111111111116 & 3670016) | (29360128 & i111116));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation1119 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a1118, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11112.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1118, lazyLayoutSemanticStateM6104a1118, orientation1119, z4, z11114, composerMo14944y, (i21111111111111111116 & 57344) | ((i21111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111115), lazyGridState.getBeyondBoundsInfo(), z11114, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1119, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111116 & 7168) | (3670016 & i111116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1119, z4, z11114, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111117 | ((i21111111111111111119 >> 12) & 7168) | i21111111111111111118 | (458752 & i111116), 64), lazyGridState.getPrefetchState(), function2M5976b1118, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11112;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z11114;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i111117 = i15 >> 3;
                    int i211111111111111111110 = i111117 & 14;
                    Function0 function0M5972a1119 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111110);
                    int i211111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1119 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1119 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1119);
                        objMo14909L = compositionScopedCoroutineScopeCanceller1119;
                    }
                    CoroutineScope coroutineScope1119 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext1119 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111111111113 = i15 & 57344;
                    int i211111111111111111114 = i15;
                    boolean z11115 = z5;
                    Modifier modifier11113 = modifier3;
                    Function2 function2M5976b1119 = m5976b(function0M5972a1119, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1119, graphicsContext1119, composerMo14944y, (524272 & i15) | (i211111111111111111111 & 3670016) | (29360128 & i111117));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation11110 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a1119, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11113.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1119, lazyLayoutSemanticStateM6104a1119, orientation11110, z4, z11115, composerMo14944y, (i211111111111111111111 & 57344) | ((i211111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111110), lazyGridState.getBeyondBoundsInfo(), z11115, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11110, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111117 & 7168) | (3670016 & i111117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11110, z4, z11115, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111112 | ((i211111111111111111114 >> 12) & 7168) | i211111111111111111113 | (458752 & i111117), 64), lazyGridState.getPrefetchState(), function2M5976b1119, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11113;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z11115;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 12582912;
            if ((i5 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i6 |= i11;
                }
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111118 = i15 >> 3;
                        int i211111111111111111115 = i111118 & 14;
                        Function0 function0M5972a11110 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111115);
                        int i211111111111111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11110 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11110);
                            objMo14909L = compositionScopedCoroutineScopeCanceller11110;
                        }
                        CoroutineScope coroutineScope11110 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext11110 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i211111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i211111111111111111118 = i15 & 57344;
                        int i211111111111111111119 = i15;
                        boolean z11116 = z5;
                        Modifier modifier11114 = modifier3;
                        Function2 function2M5976b11110 = m5976b(function0M5972a11110, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11110, graphicsContext11110, composerMo14944y, (524272 & i15) | (i211111111111111111116 & 3670016) | (29360128 & i111118));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation11111 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a11110, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11114.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11110, lazyLayoutSemanticStateM6104a11110, orientation11111, z4, z11116, composerMo14944y, (i211111111111111111116 & 57344) | ((i211111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111115), lazyGridState.getBeyondBoundsInfo(), z11116, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11111, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111118 & 7168) | (3670016 & i111118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11111, z4, z11116, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111117 | ((i211111111111111111119 >> 12) & 7168) | i211111111111111111118 | (458752 & i111118), 64), lazyGridState.getPrefetchState(), function2M5976b11110, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier11114;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11116;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i111119 = i15 >> 3;
                        int i2111111111111111111110 = i111119 & 14;
                        Function0 function0M5972a11111 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111110);
                        int i2111111111111111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11111 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11111);
                            objMo14909L = compositionScopedCoroutineScopeCanceller11111;
                        }
                        CoroutineScope coroutineScope11111 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext11111 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111111111111111113 = i15 & 57344;
                        int i2111111111111111111114 = i15;
                        boolean z11117 = z5;
                        Modifier modifier11115 = modifier3;
                        Function2 function2M5976b11111 = m5976b(function0M5972a11111, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11111, graphicsContext11111, composerMo14944y, (524272 & i15) | (i2111111111111111111111 & 3670016) | (29360128 & i111119));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation11112 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a11111, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11115.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11111, lazyLayoutSemanticStateM6104a11111, orientation11112, z4, z11117, composerMo14944y, (i2111111111111111111111 & 57344) | ((i2111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z11117, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11112, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111119 & 7168) | (3670016 & i111119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11112, z4, z11117, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111112 | ((i2111111111111111111114 >> 12) & 7168) | i2111111111111111111113 | (458752 & i111119), 64), lazyGridState.getPrefetchState(), function2M5976b11111, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier11115;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z11117;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i2111111111111111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111110 = i15 >> 3;
                    int i2111111111111111111115 = i1111110 & 14;
                    Function0 function0M5972a11112 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111115);
                    int i2111111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11112 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11112);
                        objMo14909L = compositionScopedCoroutineScopeCanceller11112;
                    }
                    CoroutineScope coroutineScope11112 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext11112 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i2111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2111111111111111111118 = i15 & 57344;
                    int i2111111111111111111119 = i15;
                    boolean z11118 = z5;
                    Modifier modifier11116 = modifier3;
                    Function2 function2M5976b11112 = m5976b(function0M5972a11112, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11112, graphicsContext11112, composerMo14944y, (524272 & i15) | (i2111111111111111111116 & 3670016) | (29360128 & i1111110));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation11113 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a11112, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11116.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11112, lazyLayoutSemanticStateM6104a11112, orientation11113, z4, z11118, composerMo14944y, (i2111111111111111111116 & 57344) | ((i2111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z11118, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11113, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111110 & 7168) | (3670016 & i1111110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11113, z4, z11118, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111117 | ((i2111111111111111111119 >> 12) & 7168) | i2111111111111111111118 | (458752 & i1111110), 64), lazyGridState.getPrefetchState(), function2M5976b11112, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11116;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z11118;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111111 = i15 >> 3;
                    int i21111111111111111111110 = i1111111 & 14;
                    Function0 function0M5972a11113 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111110);
                    int i21111111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11113 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11113);
                        objMo14909L = compositionScopedCoroutineScopeCanceller11113;
                    }
                    CoroutineScope coroutineScope11113 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext11113 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111111111111113 = i15 & 57344;
                    int i21111111111111111111114 = i15;
                    boolean z11119 = z5;
                    Modifier modifier11117 = modifier3;
                    Function2 function2M5976b11113 = m5976b(function0M5972a11113, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11113, graphicsContext11113, composerMo14944y, (524272 & i15) | (i21111111111111111111111 & 3670016) | (29360128 & i1111111));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation11114 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a11113, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11117.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11113, lazyLayoutSemanticStateM6104a11113, orientation11114, z4, z11119, composerMo14944y, (i21111111111111111111111 & 57344) | ((i21111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z11119, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11114, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111111 & 7168) | (3670016 & i1111111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11114, z4, z11119, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111112 | ((i21111111111111111111114 >> 12) & 7168) | i21111111111111111111113 | (458752 & i1111111), 64), lazyGridState.getPrefetchState(), function2M5976b11113, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11117;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z11119;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i21111111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 100663296;
            if ((i5 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111112 = i15 >> 3;
                    int i21111111111111111111115 = i1111112 & 14;
                    Function0 function0M5972a11114 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111115);
                    int i21111111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11114 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11114 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11114);
                        objMo14909L = compositionScopedCoroutineScopeCanceller11114;
                    }
                    CoroutineScope coroutineScope11114 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext11114 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111111111111118 = i15 & 57344;
                    int i21111111111111111111119 = i15;
                    boolean z111110 = z5;
                    Modifier modifier11118 = modifier3;
                    Function2 function2M5976b11114 = m5976b(function0M5972a11114, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11114, graphicsContext11114, composerMo14944y, (524272 & i15) | (i21111111111111111111116 & 3670016) | (29360128 & i1111112));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation11115 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a11114, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11118.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11114, lazyLayoutSemanticStateM6104a11114, orientation11115, z4, z111110, composerMo14944y, (i21111111111111111111116 & 57344) | ((i21111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z111110, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11115, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111112 & 7168) | (3670016 & i1111112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11115, z4, z111110, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111117 | ((i21111111111111111111119 >> 12) & 7168) | i21111111111111111111118 | (458752 & i1111112), 64), lazyGridState.getPrefetchState(), function2M5976b11114, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11118;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111110;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111113 = i15 >> 3;
                    int i211111111111111111111110 = i1111113 & 14;
                    Function0 function0M5972a11115 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111110);
                    int i211111111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11115 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11115 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11115);
                        objMo14909L = compositionScopedCoroutineScopeCanceller11115;
                    }
                    CoroutineScope coroutineScope11115 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext11115 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111111111111113 = i15 & 57344;
                    int i211111111111111111111114 = i15;
                    boolean z111111 = z5;
                    Modifier modifier11119 = modifier3;
                    Function2 function2M5976b11115 = m5976b(function0M5972a11115, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11115, graphicsContext11115, composerMo14944y, (524272 & i15) | (i211111111111111111111111 & 3670016) | (29360128 & i1111113));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation11116 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a11115, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11119.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11115, lazyLayoutSemanticStateM6104a11115, orientation11116, z4, z111111, composerMo14944y, (i211111111111111111111111 & 57344) | ((i211111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z111111, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11116, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111113 & 7168) | (3670016 & i1111113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11116, z4, z111111, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111112 | ((i211111111111111111111114 >> 12) & 7168) | i211111111111111111111113 | (458752 & i1111113), 64), lazyGridState.getPrefetchState(), function2M5976b11115, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier11119;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111111;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 1024) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i1111114 = i15 >> 3;
                int i211111111111111111111115 = i1111114 & 14;
                Function0 function0M5972a11116 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111115);
                int i211111111111111111111116 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11116 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111115);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11116 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11116);
                    objMo14909L = compositionScopedCoroutineScopeCanceller11116;
                }
                CoroutineScope coroutineScope11116 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext11116 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i211111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i211111111111111111111118 = i15 & 57344;
                int i211111111111111111111119 = i15;
                boolean z111112 = z5;
                Modifier modifier111110 = modifier3;
                Function2 function2M5976b11116 = m5976b(function0M5972a11116, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11116, graphicsContext11116, composerMo14944y, (524272 & i15) | (i211111111111111111111116 & 3670016) | (29360128 & i1111114));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation11117 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a11116, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111110.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11116, lazyLayoutSemanticStateM6104a11116, orientation11117, z4, z111112, composerMo14944y, (i211111111111111111111116 & 57344) | ((i211111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z111112, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11117, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111114 & 7168) | (3670016 & i1111114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11117, z4, z111112, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111117 | ((i211111111111111111111119 >> 12) & 7168) | i211111111111111111111118 | (458752 & i1111114), 64), lazyGridState.getPrefetchState(), function2M5976b11116, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111110;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z111112;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i1111115 = i15 >> 3;
                int i2111111111111111111111110 = i1111115 & 14;
                Function0 function0M5972a11117 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111110);
                int i2111111111111111111111111 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11117 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111110);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11117 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11117);
                    objMo14909L = compositionScopedCoroutineScopeCanceller11117;
                }
                CoroutineScope coroutineScope11117 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext11117 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i2111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111111111111111111111113 = i15 & 57344;
                int i2111111111111111111111114 = i15;
                boolean z111113 = z5;
                Modifier modifier111111 = modifier3;
                Function2 function2M5976b11117 = m5976b(function0M5972a11117, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11117, graphicsContext11117, composerMo14944y, (524272 & i15) | (i2111111111111111111111111 & 3670016) | (29360128 & i1111115));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation11118 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a11117, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111111.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11117, lazyLayoutSemanticStateM6104a11117, orientation11118, z4, z111113, composerMo14944y, (i2111111111111111111111111 & 57344) | ((i2111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z111113, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11118, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111115 & 7168) | (3670016 & i1111115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11118, z4, z111113, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111112 | ((i2111111111111111111111114 >> 12) & 7168) | i2111111111111111111111113 | (458752 & i1111115), 64), lazyGridState.getPrefetchState(), function2M5976b11117, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111111;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z111113;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5977b(Composer composer3, int i2111111111111111111111115) {
                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5977b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i6 |= i9;
        }
        if ((i3 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i6 |= i16;
        }
        if ((i5 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i6 |= i10;
            }
            if ((i5 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(vertical)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i6 |= i11;
                }
                if ((i5 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(horizontal)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 1024) != 0) {
                        i13 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i14 = 4;
                        } else {
                            i14 = 2;
                        }
                        i13 = i4 | i14;
                    } else {
                        i13 = i4;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111116 = i15 >> 3;
                        int i2111111111111111111111115 = i1111116 & 14;
                        Function0 function0M5972a11118 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111115);
                        int i2111111111111111111111116 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11118 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111115);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11118 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11118);
                            objMo14909L = compositionScopedCoroutineScopeCanceller11118;
                        }
                        CoroutineScope coroutineScope11118 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext11118 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i2111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i2111111111111111111111118 = i15 & 57344;
                        int i2111111111111111111111119 = i15;
                        boolean z111114 = z5;
                        Modifier modifier111112 = modifier3;
                        Function2 function2M5976b11118 = m5976b(function0M5972a11118, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11118, graphicsContext11118, composerMo14944y, (524272 & i15) | (i2111111111111111111111116 & 3670016) | (29360128 & i1111116));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation11119 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a11118, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111112.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11118, lazyLayoutSemanticStateM6104a11118, orientation11119, z4, z111114, composerMo14944y, (i2111111111111111111111116 & 57344) | ((i2111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z111114, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation11119, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111116 & 7168) | (3670016 & i1111116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation11119, z4, z111114, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111117 | ((i2111111111111111111111119 >> 12) & 7168) | i2111111111111111111111118 | (458752 & i1111116), 64), lazyGridState.getPrefetchState(), function2M5976b11118, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier111112;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z111114;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i18 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                                flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            } else {
                                flingBehaviorM4722a = flingBehavior;
                            }
                            i15 = i6;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        int i1111117 = i15 >> 3;
                        int i21111111111111111111111110 = i1111117 & 14;
                        Function0 function0M5972a11119 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111110);
                        int i21111111111111111111111111 = i15 >> 9;
                        LazyLayoutSemanticState lazyLayoutSemanticStateM6104a11119 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111110);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11119 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11119);
                            objMo14909L = compositionScopedCoroutineScopeCanceller11119;
                        }
                        CoroutineScope coroutineScope11119 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        GraphicsContext graphicsContext11119 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                        int i21111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                        int i21111111111111111111111113 = i15 & 57344;
                        int i21111111111111111111111114 = i15;
                        boolean z111115 = z5;
                        Modifier modifier111113 = modifier3;
                        Function2 function2M5976b11119 = m5976b(function0M5972a11119, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope11119, graphicsContext11119, composerMo14944y, (524272 & i15) | (i21111111111111111111111111 & 3670016) | (29360128 & i1111117));
                        if (z3) {
                            orientation = Orientation.Vertical;
                        } else {
                            orientation = Orientation.Horizontal;
                        }
                        Orientation orientation111110 = orientation;
                        composer2 = composerMo14944y;
                        LazyLayoutKt.m6267b(function0M5972a11119, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111113.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a11119, lazyLayoutSemanticStateM6104a11119, orientation111110, z4, z111115, composerMo14944y, (i21111111111111111111111111 & 57344) | ((i21111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z111115, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111110, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111117 & 7168) | (3670016 & i1111117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111110, z4, z111115, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111112 | ((i21111111111111111111111114 >> 12) & 7168) | i21111111111111111111111113 | (458752 & i1111117), 64), lazyGridState.getPrefetchState(), function2M5976b11119, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier111113;
                        paddingValues3 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        z6 = z111115;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m5977b(Composer composer3, int i21111111111111111111111115) {
                                LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m5977b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111118 = i15 >> 3;
                    int i21111111111111111111111115 = i1111118 & 14;
                    Function0 function0M5972a111110 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111115);
                    int i21111111111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111110 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111110);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111110;
                    }
                    CoroutineScope coroutineScope111110 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111110 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111111111111111118 = i15 & 57344;
                    int i21111111111111111111111119 = i15;
                    boolean z111116 = z5;
                    Modifier modifier111114 = modifier3;
                    Function2 function2M5976b111110 = m5976b(function0M5972a111110, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111110, graphicsContext111110, composerMo14944y, (524272 & i15) | (i21111111111111111111111116 & 3670016) | (29360128 & i1111118));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111111 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111110, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111114.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111110, lazyLayoutSemanticStateM6104a111110, orientation111111, z4, z111116, composerMo14944y, (i21111111111111111111111116 & 57344) | ((i21111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z111116, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111111, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111118 & 7168) | (3670016 & i1111118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111111, z4, z111116, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111117 | ((i21111111111111111111111119 >> 12) & 7168) | i21111111111111111111111118 | (458752 & i1111118), 64), lazyGridState.getPrefetchState(), function2M5976b111110, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111114;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111116;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i1111119 = i15 >> 3;
                    int i211111111111111111111111110 = i1111119 & 14;
                    Function0 function0M5972a111111 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111110);
                    int i211111111111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111111 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111111);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111111;
                    }
                    CoroutineScope coroutineScope111111 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111111 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111111111111111113 = i15 & 57344;
                    int i211111111111111111111111114 = i15;
                    boolean z111117 = z5;
                    Modifier modifier111115 = modifier3;
                    Function2 function2M5976b111111 = m5976b(function0M5972a111111, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111111, graphicsContext111111, composerMo14944y, (524272 & i15) | (i211111111111111111111111111 & 3670016) | (29360128 & i1111119));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111112 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111111, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111115.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111111, lazyLayoutSemanticStateM6104a111111, orientation111112, z4, z111117, composerMo14944y, (i211111111111111111111111111 & 57344) | ((i211111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z111117, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111112, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i1111119 & 7168) | (3670016 & i1111119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111112, z4, z111117, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111111112 | ((i211111111111111111111111114 >> 12) & 7168) | i211111111111111111111111113 | (458752 & i1111119), 64), lazyGridState.getPrefetchState(), function2M5976b111111, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111115;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111117;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111111111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 100663296;
            if ((i5 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111110 = i15 >> 3;
                    int i211111111111111111111111115 = i11111110 & 14;
                    Function0 function0M5972a111112 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111115);
                    int i211111111111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111112 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111112);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111112;
                    }
                    CoroutineScope coroutineScope111112 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111112 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111111111111111118 = i15 & 57344;
                    int i211111111111111111111111119 = i15;
                    boolean z111118 = z5;
                    Modifier modifier111116 = modifier3;
                    Function2 function2M5976b111112 = m5976b(function0M5972a111112, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111112, graphicsContext111112, composerMo14944y, (524272 & i15) | (i211111111111111111111111116 & 3670016) | (29360128 & i11111110));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111113 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111112, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111116.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111112, lazyLayoutSemanticStateM6104a111112, orientation111113, z4, z111118, composerMo14944y, (i211111111111111111111111116 & 57344) | ((i211111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z111118, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111113, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111110 & 7168) | (3670016 & i11111110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111113, z4, z111118, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111111117 | ((i211111111111111111111111119 >> 12) & 7168) | i211111111111111111111111118 | (458752 & i11111110), 64), lazyGridState.getPrefetchState(), function2M5976b111112, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111116;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111118;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111111 = i15 >> 3;
                    int i2111111111111111111111111110 = i11111111 & 14;
                    Function0 function0M5972a111113 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111110);
                    int i2111111111111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111113 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111113);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111113;
                    }
                    CoroutineScope coroutineScope111113 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111113 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i2111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i2111111111111111111111111113 = i15 & 57344;
                    int i2111111111111111111111111114 = i15;
                    boolean z111119 = z5;
                    Modifier modifier111117 = modifier3;
                    Function2 function2M5976b111113 = m5976b(function0M5972a111113, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111113, graphicsContext111113, composerMo14944y, (524272 & i15) | (i2111111111111111111111111111 & 3670016) | (29360128 & i11111111));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111114 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111113, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111117.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111113, lazyLayoutSemanticStateM6104a111113, orientation111114, z4, z111119, composerMo14944y, (i2111111111111111111111111111 & 57344) | ((i2111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z111119, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111114, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111111 & 7168) | (3670016 & i11111111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111114, z4, z111119, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111111112 | ((i2111111111111111111111111114 >> 12) & 7168) | i2111111111111111111111111113 | (458752 & i11111111), 64), lazyGridState.getPrefetchState(), function2M5976b111113, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier111117;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z111119;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i2111111111111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 1024) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111112 = i15 >> 3;
                int i2111111111111111111111111115 = i11111112 & 14;
                Function0 function0M5972a111114 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111115);
                int i2111111111111111111111111116 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111114 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111115);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111114 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111114);
                    objMo14909L = compositionScopedCoroutineScopeCanceller111114;
                }
                CoroutineScope coroutineScope111114 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext111114 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i2111111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111111111111111111111111118 = i15 & 57344;
                int i2111111111111111111111111119 = i15;
                boolean z1111110 = z5;
                Modifier modifier111118 = modifier3;
                Function2 function2M5976b111114 = m5976b(function0M5972a111114, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111114, graphicsContext111114, composerMo14944y, (524272 & i15) | (i2111111111111111111111111116 & 3670016) | (29360128 & i11111112));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation111115 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a111114, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111118.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111114, lazyLayoutSemanticStateM6104a111114, orientation111115, z4, z1111110, composerMo14944y, (i2111111111111111111111111116 & 57344) | ((i2111111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z1111110, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111115, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111112 & 7168) | (3670016 & i11111112)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111115, z4, z1111110, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111111117 | ((i2111111111111111111111111119 >> 12) & 7168) | i2111111111111111111111111118 | (458752 & i11111112), 64), lazyGridState.getPrefetchState(), function2M5976b111114, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111118;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111110;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111113 = i15 >> 3;
                int i21111111111111111111111111110 = i11111113 & 14;
                Function0 function0M5972a111115 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111110);
                int i21111111111111111111111111111 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111115 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111110);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111115 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111115);
                    objMo14909L = compositionScopedCoroutineScopeCanceller111115;
                }
                CoroutineScope coroutineScope111115 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext111115 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i21111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i21111111111111111111111111113 = i15 & 57344;
                int i21111111111111111111111111114 = i15;
                boolean z1111111 = z5;
                Modifier modifier111119 = modifier3;
                Function2 function2M5976b111115 = m5976b(function0M5972a111115, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111115, graphicsContext111115, composerMo14944y, (524272 & i15) | (i21111111111111111111111111111 & 3670016) | (29360128 & i11111113));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation111116 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a111115, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier111119.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111115, lazyLayoutSemanticStateM6104a111115, orientation111116, z4, z1111111, composerMo14944y, (i21111111111111111111111111111 & 57344) | ((i21111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z1111111, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111116, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111113 & 7168) | (3670016 & i11111113)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111116, z4, z1111111, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111111112 | ((i21111111111111111111111111114 >> 12) & 7168) | i21111111111111111111111111113 | (458752 & i11111113), 64), lazyGridState.getPrefetchState(), function2M5976b111115, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier111119;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111111;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5977b(Composer composer3, int i21111111111111111111111111115) {
                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5977b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 12582912;
        if ((i5 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(vertical)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i6 |= i11;
            }
            if ((i5 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(horizontal)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 1024) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111114 = i15 >> 3;
                    int i21111111111111111111111111115 = i11111114 & 14;
                    Function0 function0M5972a111116 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111115);
                    int i21111111111111111111111111116 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111116 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111115);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111116 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111116);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111116;
                    }
                    CoroutineScope coroutineScope111116 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111116 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i21111111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i21111111111111111111111111118 = i15 & 57344;
                    int i21111111111111111111111111119 = i15;
                    boolean z1111112 = z5;
                    Modifier modifier1111110 = modifier3;
                    Function2 function2M5976b111116 = m5976b(function0M5972a111116, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111116, graphicsContext111116, composerMo14944y, (524272 & i15) | (i21111111111111111111111111116 & 3670016) | (29360128 & i11111114));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111117 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111116, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111110.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111116, lazyLayoutSemanticStateM6104a111116, orientation111117, z4, z1111112, composerMo14944y, (i21111111111111111111111111116 & 57344) | ((i21111111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z1111112, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111117, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111114 & 7168) | (3670016 & i11111114)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111117, z4, z1111112, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111111117 | ((i21111111111111111111111111119 >> 12) & 7168) | i21111111111111111111111111118 | (458752 & i11111114), 64), lazyGridState.getPrefetchState(), function2M5976b111116, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1111110;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1111112;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i18 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        i15 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    int i11111115 = i15 >> 3;
                    int i211111111111111111111111111110 = i11111115 & 14;
                    Function0 function0M5972a111117 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111110);
                    int i211111111111111111111111111111 = i15 >> 9;
                    LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111117 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111110);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111117 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111117);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111117;
                    }
                    CoroutineScope coroutineScope111117 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    GraphicsContext graphicsContext111117 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                    int i211111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    int i211111111111111111111111111113 = i15 & 57344;
                    int i211111111111111111111111111114 = i15;
                    boolean z1111113 = z5;
                    Modifier modifier1111111 = modifier3;
                    Function2 function2M5976b111117 = m5976b(function0M5972a111117, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111117, graphicsContext111117, composerMo14944y, (524272 & i15) | (i211111111111111111111111111111 & 3670016) | (29360128 & i11111115));
                    if (z3) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    Orientation orientation111118 = orientation;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M5972a111117, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111111.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111117, lazyLayoutSemanticStateM6104a111117, orientation111118, z4, z1111113, composerMo14944y, (i211111111111111111111111111111 & 57344) | ((i211111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z1111113, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111118, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111115 & 7168) | (3670016 & i11111115)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111118, z4, z1111113, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111111111112 | ((i211111111111111111111111111114 >> 12) & 7168) | i211111111111111111111111111113 | (458752 & i11111115), 64), lazyGridState.getPrefetchState(), function2M5976b111117, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier1111111;
                    paddingValues3 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    z6 = z1111113;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m5977b(Composer composer3, int i211111111111111111111111111115) {
                            LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m5977b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 1024) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111116 = i15 >> 3;
                int i211111111111111111111111111115 = i11111116 & 14;
                Function0 function0M5972a111118 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111115);
                int i211111111111111111111111111116 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111118 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111115);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111118 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111118);
                    objMo14909L = compositionScopedCoroutineScopeCanceller111118;
                }
                CoroutineScope coroutineScope111118 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext111118 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i211111111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i211111111111111111111111111118 = i15 & 57344;
                int i211111111111111111111111111119 = i15;
                boolean z1111114 = z5;
                Modifier modifier1111112 = modifier3;
                Function2 function2M5976b111118 = m5976b(function0M5972a111118, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111118, graphicsContext111118, composerMo14944y, (524272 & i15) | (i211111111111111111111111111116 & 3670016) | (29360128 & i11111116));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation111119 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a111118, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111112.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111118, lazyLayoutSemanticStateM6104a111118, orientation111119, z4, z1111114, composerMo14944y, (i211111111111111111111111111116 & 57344) | ((i211111111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z1111114, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation111119, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111116 & 7168) | (3670016 & i11111116)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation111119, z4, z1111114, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111111111117 | ((i211111111111111111111111111119 >> 12) & 7168) | i211111111111111111111111111118 | (458752 & i11111116), 64), lazyGridState.getPrefetchState(), function2M5976b111118, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111112;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111114;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111117 = i15 >> 3;
                int i2111111111111111111111111111110 = i11111117 & 14;
                Function0 function0M5972a111119 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111111110);
                int i2111111111111111111111111111111 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a111119 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111111110);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111119 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111119);
                    objMo14909L = compositionScopedCoroutineScopeCanceller111119;
                }
                CoroutineScope coroutineScope111119 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext111119 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i2111111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111111111111111111111111111113 = i15 & 57344;
                int i2111111111111111111111111111114 = i15;
                boolean z1111115 = z5;
                Modifier modifier1111113 = modifier3;
                Function2 function2M5976b111119 = m5976b(function0M5972a111119, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope111119, graphicsContext111119, composerMo14944y, (524272 & i15) | (i2111111111111111111111111111111 & 3670016) | (29360128 & i11111117));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation1111110 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a111119, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111113.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a111119, lazyLayoutSemanticStateM6104a111119, orientation1111110, z4, z1111115, composerMo14944y, (i2111111111111111111111111111111 & 57344) | ((i2111111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z1111115, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111110, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111117 & 7168) | (3670016 & i11111117)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111110, z4, z1111115, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111111111112 | ((i2111111111111111111111111111114 >> 12) & 7168) | i2111111111111111111111111111113 | (458752 & i11111117), 64), lazyGridState.getPrefetchState(), function2M5976b111119, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111113;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111115;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5977b(Composer composer3, int i2111111111111111111111111111115) {
                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5977b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 100663296;
        if ((i5 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(horizontal)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i5 & 1024) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111118 = i15 >> 3;
                int i2111111111111111111111111111115 = i11111118 & 14;
                Function0 function0M5972a1111110 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111111115);
                int i2111111111111111111111111111116 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1111110 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i2111111111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2111111111111111111111111111115);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111110);
                    objMo14909L = compositionScopedCoroutineScopeCanceller1111110;
                }
                CoroutineScope coroutineScope1111110 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext1111110 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i2111111111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i2111111111111111111111111111118 = i15 & 57344;
                int i2111111111111111111111111111119 = i15;
                boolean z1111116 = z5;
                Modifier modifier1111114 = modifier3;
                Function2 function2M5976b1111110 = m5976b(function0M5972a1111110, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1111110, graphicsContext1111110, composerMo14944y, (524272 & i15) | (i2111111111111111111111111111116 & 3670016) | (29360128 & i11111118));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation1111111 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a1111110, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111114.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1111110, lazyLayoutSemanticStateM6104a1111110, orientation1111111, z4, z1111116, composerMo14944y, (i2111111111111111111111111111116 & 57344) | ((i2111111111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i2111111111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z1111116, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111111, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111118 & 7168) | (3670016 & i11111118)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111111, z4, z1111116, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i2111111111111111111111111111117 | ((i2111111111111111111111111111119 >> 12) & 7168) | i2111111111111111111111111111118 | (458752 & i11111118), 64), lazyGridState.getPrefetchState(), function2M5976b1111110, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111114;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111116;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i18 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        i6 &= -3670017;
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                int i11111119 = i15 >> 3;
                int i21111111111111111111111111111110 = i11111119 & 14;
                Function0 function0M5972a1111111 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111111110);
                int i21111111111111111111111111111111 = i15 >> 9;
                LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1111111 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111111110);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111111);
                    objMo14909L = compositionScopedCoroutineScopeCanceller1111111;
                }
                CoroutineScope coroutineScope1111111 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                GraphicsContext graphicsContext1111111 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
                int i21111111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                int i21111111111111111111111111111113 = i15 & 57344;
                int i21111111111111111111111111111114 = i15;
                boolean z1111117 = z5;
                Modifier modifier1111115 = modifier3;
                Function2 function2M5976b1111111 = m5976b(function0M5972a1111111, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1111111, graphicsContext1111111, composerMo14944y, (524272 & i15) | (i21111111111111111111111111111111 & 3670016) | (29360128 & i11111119));
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                Orientation orientation1111112 = orientation;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M5972a1111111, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111115.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1111111, lazyLayoutSemanticStateM6104a1111111, orientation1111112, z4, z1111117, composerMo14944y, (i21111111111111111111111111111111 & 57344) | ((i21111111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z1111117, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111112, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i11111119 & 7168) | (3670016 & i11111119)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111112, z4, z1111117, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111111111112 | ((i21111111111111111111111111111114 >> 12) & 7168) | i21111111111111111111111111111113 | (458752 & i11111119), 64), lazyGridState.getPrefetchState(), function2M5976b1111111, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier1111115;
                paddingValues3 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                z6 = z1111117;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m5977b(Composer composer3, int i21111111111111111111111111111115) {
                        LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m5977b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 1024) != 0) {
            i13 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i4 | i14;
        } else {
            i13 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i18 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i5 & 64) != 0) {
                    i6 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                i15 = i6;
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i18 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i5 & 64) != 0) {
                    i6 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                i15 = i6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            int i111111110 = i15 >> 3;
            int i21111111111111111111111111111115 = i111111110 & 14;
            Function0 function0M5972a1111112 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111111115);
            int i21111111111111111111111111111116 = i15 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1111112 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i21111111111111111111111111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111111111111111111111111111115);
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111112);
                objMo14909L = compositionScopedCoroutineScopeCanceller1111112;
            }
            CoroutineScope coroutineScope1111112 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            GraphicsContext graphicsContext1111112 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
            int i21111111111111111111111111111117 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            int i21111111111111111111111111111118 = i15 & 57344;
            int i21111111111111111111111111111119 = i15;
            boolean z1111118 = z5;
            Modifier modifier1111116 = modifier3;
            Function2 function2M5976b1111112 = m5976b(function0M5972a1111112, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1111112, graphicsContext1111112, composerMo14944y, (524272 & i15) | (i21111111111111111111111111111116 & 3670016) | (29360128 & i111111110));
            if (z3) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            Orientation orientation1111113 = orientation;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M5972a1111112, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111116.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1111112, lazyLayoutSemanticStateM6104a1111112, orientation1111113, z4, z1111118, composerMo14944y, (i21111111111111111111111111111116 & 57344) | ((i21111111111111111111111111111119 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i21111111111111111111111111111115), lazyGridState.getBeyondBoundsInfo(), z1111118, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111113, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111111110 & 7168) | (3670016 & i111111110)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111113, z4, z1111118, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i21111111111111111111111111111117 | ((i21111111111111111111111111111119 >> 12) & 7168) | i21111111111111111111111111111118 | (458752 & i111111110), 64), lazyGridState.getPrefetchState(), function2M5976b1111112, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier1111116;
            paddingValues3 = paddingValuesM5383a;
            flingBehavior2 = flingBehaviorM4722a;
            z6 = z1111118;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i18 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i5 & 64) != 0) {
                    i6 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                i15 = i6;
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i18 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i5 & 64) != 0) {
                    i6 &= -3670017;
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                i15 = i6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-649686062, i15, i13, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            int i111111111 = i15 >> 3;
            int i211111111111111111111111111111110 = i111111111 & 14;
            Function0 function0M5972a1111113 = LazyGridItemProviderKt.m5972a(lazyGridState, function1, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111111110);
            int i211111111111111111111111111111111 = i15 >> 9;
            LazyLayoutSemanticState lazyLayoutSemanticStateM6104a1111113 = LazySemanticsKt.m6104a(lazyGridState, z5, composerMo14944y, (i211111111111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211111111111111111111111111111110);
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111113);
                objMo14909L = compositionScopedCoroutineScopeCanceller1111113;
            }
            CoroutineScope coroutineScope1111113 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            GraphicsContext graphicsContext1111113 = (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h());
            int i211111111111111111111111111111112 = i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            int i211111111111111111111111111111113 = i15 & 57344;
            int i211111111111111111111111111111114 = i15;
            boolean z1111119 = z5;
            Modifier modifier1111117 = modifier3;
            Function2 function2M5976b1111113 = m5976b(function0M5972a1111113, lazyGridState, lazyGridSlotsProvider, paddingValuesM5383a, z5, z3, horizontal, vertical, coroutineScope1111113, graphicsContext1111113, composerMo14944y, (524272 & i15) | (i211111111111111111111111111111111 & 3670016) | (29360128 & i111111111));
            if (z3) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            Orientation orientation1111114 = orientation;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M5972a1111113, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier1111117.mo2732j0(lazyGridState.getRemeasurementModifier()).mo2732j0(lazyGridState.getAwaitLayoutModifier()), function0M5972a1111113, lazyLayoutSemanticStateM6104a1111113, orientation1111114, z4, z1111119, composerMo14944y, (i211111111111111111111111111111111 & 57344) | ((i211111111111111111111111111111114 << 3) & 458752)), LazyGridBeyondBoundsModifierKt.m5921a(lazyGridState, composerMo14944y, i211111111111111111111111111111110), lazyGridState.getBeyondBoundsInfo(), z1111119, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation1111114, z4, composerMo14944y, (MutableVector.f25241f << 6) | (i111111111 & 7168) | (3670016 & i111111111)).mo2732j0(lazyGridState.getItemAnimator().getModifier()), lazyGridState, orientation1111114, z4, z1111119, flingBehaviorM4722a, lazyGridState.getInternalInteractionSource(), null, composer2, i211111111111111111111111111111112 | ((i211111111111111111111111111111114 >> 12) & 7168) | i211111111111111111111111111111113 | (458752 & i111111111), 64), lazyGridState.getPrefetchState(), function2M5976b1111113, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier1111117;
            paddingValues3 = paddingValuesM5383a;
            flingBehavior2 = flingBehaviorM4722a;
            z6 = z1111119;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m5977b(Composer composer3, int i211111111111111111111111111111115) {
                    LazyGridKt.m5975a(modifier4, lazyGridState, lazyGridSlotsProvider, paddingValues3, z6, z3, flingBehavior2, z4, vertical, horizontal, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m5977b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX INFO: renamed from: b */
    private static final Function2 m5976b(final Function0 function0, final LazyGridState lazyGridState, final LazyGridSlotsProvider lazyGridSlotsProvider, final PaddingValues paddingValues, final boolean z2, final boolean z3, final Arrangement.Horizontal horizontal, final Arrangement.Vertical vertical, final CoroutineScope coroutineScope, final GraphicsContext graphicsContext, Composer composer, int i3) {
        boolean z4;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1585069765, i3, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:161)");
        }
        if (((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(lazyGridState)) {
            z4 = true;
        } else if ((i3 & 48) == 32) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean zMo14935p = z4 | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(lazyGridSlotsProvider)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.mo14935p(paddingValues)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.mo14938s(z2)) || (i3 & 24576) == 16384) | ((((458752 & i3) ^ 196608) > 131072 && composer.mo14938s(z3)) || (i3 & 196608) == 131072) | ((((3670016 & i3) ^ 1572864) > 1048576 && composer.mo14935p(horizontal)) || (i3 & 1572864) == 1048576) | ((((29360128 & i3) ^ 12582912) > 8388608 && composer.mo14935p(vertical)) || (i3 & 12582912) == 8388608) | composer.mo14935p(graphicsContext);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function2<LazyLayoutMeasureScope, Constraints, LazyGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Type inference failed for: r35v0, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider] */
                /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider] */
                /* JADX INFO: renamed from: b */
                public final LazyGridMeasureResult m5978b(final LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j3) {
                    int i4;
                    float spacing;
                    long jM23610a;
                    int iM6048d;
                    int iM6080p;
                    ObservableScopeInvalidator.m6359a(lazyGridState.getMeasurementScopeInvalidator());
                    CheckScrollableContainerConstraintsKt.m3942a(j3, z3 ? Orientation.Vertical : Orientation.Horizontal);
                    int iMo4391b1 = z3 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5308b(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5389g(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b2 = z3 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5309c(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5388f(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b3 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getTop());
                    int iMo4391b4 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getBottom());
                    final int i5 = iMo4391b3 + iMo4391b4;
                    final int i6 = iMo4391b1 + iMo4391b2;
                    boolean z5 = z3;
                    int i7 = z5 ? i5 : i6;
                    if (z5 && !z2) {
                        i4 = iMo4391b3;
                    } else if (z5 && z2) {
                        i4 = iMo4391b4;
                    } else {
                        i4 = (z5 || z2) ? iMo4391b2 : iMo4391b1;
                    }
                    final int i8 = i7 - i4;
                    long jM23544o = ConstraintsKt.m23544o(j3, -i6, -i5);
                    final LazyGridItemProvider lazyGridItemProvider = (LazyGridItemProvider) function0.invoke();
                    final LazyGridSpanLayoutProvider lazyGridSpanLayoutProviderMo5968h = lazyGridItemProvider.mo5968h();
                    final LazyGridSlots lazyGridSlotsMo5918a = lazyGridSlotsProvider.mo5918a(lazyLayoutMeasureScope, j3);
                    int length = lazyGridSlotsMo5918a.getSizes().length;
                    lazyGridSpanLayoutProviderMo5968h.m6051h(length);
                    if (z3) {
                        Arrangement.Vertical vertical2 = vertical;
                        if (vertical2 == null) {
                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                        }
                        spacing = vertical2.getSpacing();
                    } else {
                        Arrangement.Horizontal horizontal2 = horizontal;
                        if (horizontal2 == null) {
                            throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                        }
                        spacing = horizontal2.getSpacing();
                    }
                    final int iMo4391b5 = lazyLayoutMeasureScope.mo4391b1(spacing);
                    final int itemCount = lazyGridItemProvider.getItemCount();
                    int iM23517k = z3 ? Constraints.m23517k(j3) - i5 : Constraints.m23518l(j3) - i6;
                    if (!z2 || iM23517k > 0) {
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    } else {
                        boolean z6 = z3;
                        if (!z6) {
                            iMo4391b1 += iM23517k;
                        }
                        if (z6) {
                            iMo4391b3 += iM23517k;
                        }
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    }
                    final long j4 = jM23610a;
                    final LazyGridState lazyGridState2 = lazyGridState;
                    final boolean z7 = z3;
                    final boolean z8 = z2;
                    final int i9 = i4;
                    final ?? r35 = new LazyGridMeasuredItemProvider(lazyGridItemProvider, lazyLayoutMeasureScope, iMo4391b5, lazyGridState2, z7, z8, i9, i8, j4) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1

                        /* JADX INFO: renamed from: d */
                        final /* synthetic */ LazyLayoutMeasureScope f8363d;

                        /* JADX INFO: renamed from: e */
                        final /* synthetic */ LazyGridState f8364e;

                        /* JADX INFO: renamed from: f */
                        final /* synthetic */ boolean f8365f;

                        /* JADX INFO: renamed from: g */
                        final /* synthetic */ boolean f8366g;

                        /* JADX INFO: renamed from: h */
                        final /* synthetic */ int f8367h;

                        /* JADX INFO: renamed from: i */
                        final /* synthetic */ int f8368i;

                        /* JADX INFO: renamed from: j */
                        final /* synthetic */ long f8369j;

                        {
                            this.f8363d = lazyLayoutMeasureScope;
                            this.f8364e = lazyGridState2;
                            this.f8365f = z7;
                            this.f8366g = z8;
                            this.f8367h = i9;
                            this.f8368i = i8;
                            this.f8369j = j4;
                        }

                        @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider
                        /* JADX INFO: renamed from: b */
                        public LazyGridMeasuredItem mo5980b(int index, Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, List placeables, long constraints, int lane, int span) {
                            return new LazyGridMeasuredItem(index, key, this.f8365f, crossAxisSize, mainAxisSpacing, this.f8366g, this.f8363d.getLayoutDirection(), this.f8367h, this.f8368i, placeables, this.f8369j, contentType, this.f8364e.getItemAnimator(), constraints, lane, span, null);
                        }
                    };
                    final boolean z9 = z3;
                    final ?? r9 = new LazyGridMeasuredLineProvider(z9, lazyGridSlotsMo5918a, itemCount, iMo4391b5, r35, lazyGridSpanLayoutProviderMo5968h) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1

                        /* JADX INFO: renamed from: g */
                        final /* synthetic */ boolean f8370g;

                        /* JADX INFO: renamed from: h */
                        final /* synthetic */ LazyGridSlots f8371h;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(z9, lazyGridSlotsMo5918a, itemCount, iMo4391b5, r35, lazyGridSpanLayoutProviderMo5968h);
                            this.f8370g = z9;
                            this.f8371h = lazyGridSlotsMo5918a;
                        }

                        @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider
                        /* JADX INFO: renamed from: b */
                        public LazyGridMeasuredLine mo5981b(int index, LazyGridMeasuredItem[] items, List spans, int mainAxisSpacing) {
                            return new LazyGridMeasuredLine(index, items, this.f8371h, spans, this.f8370g, mainAxisSpacing);
                        }
                    };
                    Function1<Integer, ArrayList<Pair<? extends Integer, ? extends Constraints>>> function1 = new Function1<Integer, ArrayList<Pair<? extends Integer, ? extends Constraints>>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final ArrayList m5982b(int i10) {
                            LazyGridSpanLayoutProvider.LineConfiguration lineConfigurationM6047c = lazyGridSpanLayoutProviderMo5968h.m6047c(i10);
                            int firstItemIndex = lineConfigurationM6047c.getFirstItemIndex();
                            ArrayList arrayList = new ArrayList(lineConfigurationM6047c.getSpans().size());
                            List spans = lineConfigurationM6047c.getSpans();
                            C0747xaa796ba c0747xaa796ba = r9;
                            int size = spans.size();
                            int i11 = 0;
                            for (int i12 = 0; i12 < size; i12++) {
                                int iM5914d = GridItemSpan.m5914d(((GridItemSpan) spans.get(i12)).getPackedValue());
                                arrayList.add(TuplesKt.m150704a(Integer.valueOf(firstItemIndex), Constraints.m23507a(c0747xaa796ba.m6023a(i11, iM5914d))));
                                firstItemIndex++;
                                i11 += iM5914d;
                            }
                            return arrayList;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m5982b(((Number) obj).intValue());
                        }
                    };
                    Snapshot.Companion companion = Snapshot.INSTANCE;
                    LazyGridState lazyGridState3 = lazyGridState;
                    Snapshot snapshotM16668d = companion.m16668d();
                    Function1 readObserver = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
                    Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
                    try {
                        int iM6074J = lazyGridState3.m6074J(lazyGridItemProvider, lazyGridState3.m6079o());
                        if (iM6074J < itemCount || itemCount <= 0) {
                            iM6048d = lazyGridSpanLayoutProviderMo5968h.m6048d(iM6074J);
                            iM6080p = lazyGridState3.m6080p();
                        } else {
                            iM6048d = lazyGridSpanLayoutProviderMo5968h.m6048d(itemCount - 1);
                            iM6080p = 0;
                        }
                        Unit unit = Unit.f175455a;
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        LazyGridMeasureResult lazyGridMeasureResultM5994d = LazyGridMeasureKt.m5994d(itemCount, r9, r35, iM23517k, i4, i8, iMo4391b5, iM6048d, iM6080p, lazyGridState.getScrollToBeConsumed(), jM23544o, z3, vertical, horizontal, z2, lazyLayoutMeasureScope, lazyGridState.getItemAnimator(), length, LazyLayoutBeyondBoundsStateKt.m6161a(lazyGridItemProvider, lazyGridState.getPinnedItems(), lazyGridState.getBeyondBoundsInfo()), coroutineScope, lazyGridState.getPlacementScopeInvalidator(), graphicsContext, function1, new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measureResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m5979b(int i10, int i11, Function1 function2) {
                                return lazyLayoutMeasureScope.mo6278o1(ConstraintsKt.m23538i(j3, i10 + i6), ConstraintsKt.m23537h(j3, i11 + i5), MapsKt.m151206k(), function2);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m5979b(((Number) obj).intValue(), ((Number) obj2).intValue(), (Function1) obj3);
                            }
                        });
                        LazyGridState.m6068k(lazyGridState, lazyGridMeasureResultM5994d, false, 2, null);
                        return lazyGridMeasureResultM5994d;
                    } catch (Throwable th) {
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        throw th;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m5978b((LazyLayoutMeasureScope) obj, ((Constraints) obj2).getValue());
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
