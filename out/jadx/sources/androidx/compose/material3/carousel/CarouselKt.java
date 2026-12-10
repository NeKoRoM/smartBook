package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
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
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0091\u0001\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b21\u0010\u0016\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a}\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b21\u0010\u0016\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a»\u0001\u0010#\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c26\u0010!\u001a2\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020 0\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u000721\u0010\u0016\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010%\u001a\u00020\u001e*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010'\u001a\u00020\u001e*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b'\u0010&\u001aA\u00100\u001a\u00020\u0004*\u00020\u00042\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b2\u00103\u001a\u001f\u00104\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b4\u00103\u001a'\u00109\u001a\u00020\u001e2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u00020\u001eH\u0002¢\u0006\u0004\b9\u0010:\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, m150671d2 = {"Landroidx/compose/material3/carousel/CarouselState;", "state", "Landroidx/compose/ui/unit/Dp;", "preferredItemWidth", "Landroidx/compose/ui/Modifier;", "modifier", "itemSpacing", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "flingBehavior", "minSmallItemWidth", "maxSmallItemWidth", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Lkotlin/Function2;", "Landroidx/compose/material3/carousel/CarouselItemScope;", "", "Lkotlin/ParameterName;", "name", "itemIndex", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/carousel/CarouselState;FLandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;FFLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "itemWidth", "c", "(Landroidx/compose/material3/carousel/CarouselState;FLandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "availableSpace", "Landroidx/compose/material3/carousel/KeylineList;", "keylineList", "maxNonFocalVisibleItemCount", "a", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;ILandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)F", "e", "index", "Lkotlin/Function0;", "Landroidx/compose/material3/carousel/Strategy;", "strategy", "Landroidx/compose/material3/carousel/CarouselItemInfoImpl;", "carouselItemInfo", "Landroidx/compose/ui/graphics/Shape;", "clipShape", "i", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/material3/carousel/CarouselState;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/CarouselItemInfoImpl;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/material3/carousel/Strategy;)F", "h", "Landroidx/compose/material3/carousel/Keyline;", "before", "after", "unadjustedOffset", "j", "(Landroidx/compose/material3/carousel/Keyline;Landroidx/compose/material3/carousel/Keyline;F)F", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CarouselKt {
    /* JADX WARN: Code duplicated, block: B:103:0x0117  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:112:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:114:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x014b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0151  */
    /* JADX WARN: Code duplicated, block: B:122:0x016c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0179  */
    /* JADX WARN: Code duplicated, block: B:128:0x0197  */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:137:0x021e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0223  */
    /* JADX WARN: Code duplicated, block: B:140:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:147:0x02af  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:99:0x0107  */
    /* JADX INFO: renamed from: a */
    public static final void m13502a(final CarouselState carouselState, final Orientation orientation, final Function2 function2, final PaddingValues paddingValues, final int i3, Modifier modifier, float f3, TargetedFlingBehavior targetedFlingBehavior, final Function4 function4, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        float f4;
        int i8;
        TargetedFlingBehavior targetedFlingBehavior2;
        int i9;
        int i10;
        Modifier modifier2;
        float fM23553h;
        boolean z2;
        TargetedFlingBehavior targetedFlingBehavior3;
        Modifier modifier3;
        float fM13507f;
        float fM13506e;
        Object objMo14909L;
        final CarouselPageSize carouselPageSize;
        SnapPosition snapPositionM13580a;
        Composer composer2;
        Modifier modifier4;
        float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-2035733443);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(carouselState) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(orientation) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14935p(paddingValues) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 16) != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i11 = i5 & 32;
        if (i11 == 0) {
            if ((196608 & i4) == 0) {
                i6 |= composerMo14944y.mo14935p(modifier) ? 131072 : 65536;
            }
            i7 = i5 & 64;
            if (i7 != 0) {
                if ((1572864 & i4) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i8 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i8 = 524288;
                    }
                    i6 |= i8;
                }
                if ((i4 & 12582912) == 0) {
                    if ((i5 & 128) == 0) {
                        targetedFlingBehavior2 = targetedFlingBehavior;
                        int i12 = composerMo14944y.mo14935p(targetedFlingBehavior2) ? 8388608 : 4194304;
                        i6 |= i12;
                    } else {
                        targetedFlingBehavior2 = targetedFlingBehavior;
                    }
                    i6 |= i12;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                if ((i5 & 256) != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i6 |= i9;
                }
                i10 = i6;
                if ((38347923 & i10) == 38347922 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i7 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 128) != 0) {
                            z2 = false;
                            TargetedFlingBehavior targetedFlingBehaviorM13493e = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                            i10 &= -29360129;
                            targetedFlingBehavior3 = targetedFlingBehaviorM13493e;
                        } else {
                            z2 = false;
                            targetedFlingBehavior3 = targetedFlingBehavior2;
                        }
                        modifier3 = modifier2;
                        f4 = fM23553h;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 128) != 0) {
                            i10 &= -29360129;
                        }
                        modifier3 = modifier;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                        z2 = false;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
                    }
                    int i13 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                    fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i13);
                    fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i13);
                    if ((i10 & 896) == 256) {
                        z2 = true;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    carouselPageSize = (CarouselPageSize) objMo14909L;
                    snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
                    if (orientation == Orientation.Horizontal) {
                        composerMo14944y.mo14936q(-1618653092);
                        composer2 = composerMo14944y;
                        PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13512b(PagerScope pagerScope, int i14, Composer composer3, int i15) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(687111200, i15, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                                }
                                Object objMo14909L2 = composer3.mo14909L();
                                Composer.Companion companion = Composer.INSTANCE;
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new CarouselItemInfoImpl();
                                    composer3.mo14902E(objMo14909L2);
                                }
                                final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                    composer3.mo14902E(objMo14909L3);
                                }
                                CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                        @Override // androidx.compose.p005ui.graphics.Shape
                                        /* JADX INFO: renamed from: a */
                                        public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                            return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                CarouselState carouselState2 = carouselState;
                                boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                Object objMo14909L5 = composer3.mo14909L();
                                if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Strategy invoke() {
                                            return carouselPageSize2.m13527b();
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM13510i = CarouselKt.m13510i(companion2, i14, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                                Function4 function5 = function4;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i14), composer3, Integer.valueOf(i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        if (orientation == Orientation.Vertical) {
                            composer2.mo14936q(-1616959128);
                            PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13514b(PagerScope pagerScope, int i14, Composer composer3, int i15) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-817308503, i15, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                                    }
                                    Object objMo14909L2 = composer3.mo14909L();
                                    Composer.Companion companion = Composer.INSTANCE;
                                    if (objMo14909L2 == companion.m14946a()) {
                                        objMo14909L2 = new CarouselItemInfoImpl();
                                        composer3.mo14902E(objMo14909L2);
                                    }
                                    final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                    Object objMo14909L3 = composer3.mo14909L();
                                    if (objMo14909L3 == companion.m14946a()) {
                                        objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                        composer3.mo14902E(objMo14909L3);
                                    }
                                    CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                    Object objMo14909L4 = composer3.mo14909L();
                                    if (objMo14909L4 == companion.m14946a()) {
                                        objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                            @Override // androidx.compose.p005ui.graphics.Shape
                                            /* JADX INFO: renamed from: a */
                                            public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                                return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                            }
                                        };
                                        composer3.mo14902E(objMo14909L4);
                                    }
                                    CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    CarouselState carouselState2 = carouselState;
                                    boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                    final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                    Object objMo14909L5 = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                        objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Strategy invoke() {
                                                return carouselPageSize2.m13527b();
                                            }
                                        };
                                        composer3.mo14902E(objMo14909L5);
                                    }
                                    Modifier modifierM13510i = CarouselKt.m13510i(companion2, i14, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                                    Function4 function5 = function4;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                    Function2 function2M19970b = companion3.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i14), composer3, Integer.valueOf(i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function4
                                /* JADX INFO: renamed from: z */
                                public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                    m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1615314857);
                            composer2.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    targetedFlingBehavior2 = targetedFlingBehavior3;
                    f5 = f4;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier;
                    f5 = f4;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier4;
                    final float f6 = f5;
                    final TargetedFlingBehavior targetedFlingBehavior4 = targetedFlingBehavior2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13516b(Composer composer3, int i14) {
                            CarouselKt.m13502a(carouselState, orientation, function2, paddingValues, i3, modifier5, f6, targetedFlingBehavior4, function4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13516b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 1572864;
            f4 = f3;
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                    }
                    i6 |= i12;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                i6 |= i12;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            if ((i5 & 256) != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i6 |= i9;
            }
            i10 = i6;
            if ((38347923 & i10) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e2 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e2;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e3 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e3;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
                }
                int i14 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i14);
                fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i14);
                if ((i10 & 896) == 256) {
                    z2 = true;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                carouselPageSize = (CarouselPageSize) objMo14909L;
                snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
                if (orientation == Orientation.Horizontal) {
                    composerMo14944y.mo14936q(-1618653092);
                    composer2 = composerMo14944y;
                    PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13512b(PagerScope pagerScope, int i15, Composer composer3, int i16) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(687111200, i16, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i15, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i15), composer3, Integer.valueOf(i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    if (orientation == Orientation.Vertical) {
                        composer2.mo14936q(-1616959128);
                        PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13514b(PagerScope pagerScope, int i15, Composer composer3, int i16) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-817308503, i16, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                                }
                                Object objMo14909L2 = composer3.mo14909L();
                                Composer.Companion companion = Composer.INSTANCE;
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new CarouselItemInfoImpl();
                                    composer3.mo14902E(objMo14909L2);
                                }
                                final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                    composer3.mo14902E(objMo14909L3);
                                }
                                CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                        @Override // androidx.compose.p005ui.graphics.Shape
                                        /* JADX INFO: renamed from: a */
                                        public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                            return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                CarouselState carouselState2 = carouselState;
                                boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                Object objMo14909L5 = composer3.mo14909L();
                                if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Strategy invoke() {
                                            return carouselPageSize2.m13527b();
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM13510i = CarouselKt.m13510i(companion2, i15, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                                Function4 function5 = function4;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i15), composer3, Integer.valueOf(i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1615314857);
                        composer2.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                targetedFlingBehavior2 = targetedFlingBehavior3;
                f5 = f4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e4 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e4;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e5 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e5;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
                }
                int i15 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i15);
                fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i15);
                if ((i10 & 896) == 256) {
                    z2 = true;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                carouselPageSize = (CarouselPageSize) objMo14909L;
                snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
                if (orientation == Orientation.Horizontal) {
                    composerMo14944y.mo14936q(-1618653092);
                    composer2 = composerMo14944y;
                    PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13512b(PagerScope pagerScope, int i16, Composer composer3, int i17) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(687111200, i17, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i16, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i16), composer3, Integer.valueOf(i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    if (orientation == Orientation.Vertical) {
                        composer2.mo14936q(-1616959128);
                        PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13514b(PagerScope pagerScope, int i16, Composer composer3, int i17) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-817308503, i17, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                                }
                                Object objMo14909L2 = composer3.mo14909L();
                                Composer.Companion companion = Composer.INSTANCE;
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new CarouselItemInfoImpl();
                                    composer3.mo14902E(objMo14909L2);
                                }
                                final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                    composer3.mo14902E(objMo14909L3);
                                }
                                CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                        @Override // androidx.compose.p005ui.graphics.Shape
                                        /* JADX INFO: renamed from: a */
                                        public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                            return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                CarouselState carouselState2 = carouselState;
                                boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                Object objMo14909L5 = composer3.mo14909L();
                                if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Strategy invoke() {
                                            return carouselPageSize2.m13527b();
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM13510i = CarouselKt.m13510i(companion2, i16, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                                Function4 function5 = function4;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i16), composer3, Integer.valueOf(i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1615314857);
                        composer2.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                targetedFlingBehavior2 = targetedFlingBehavior3;
                f5 = f4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier4;
                final float f7 = f5;
                final TargetedFlingBehavior targetedFlingBehavior5 = targetedFlingBehavior2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13516b(Composer composer3, int i16) {
                        CarouselKt.m13502a(carouselState, orientation, function2, paddingValues, i3, modifier6, f7, targetedFlingBehavior5, function4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13516b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        i7 = i5 & 64;
        if (i7 != 0) {
            if ((1572864 & i4) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14939t(f4)) {
                    i8 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                    }
                    i6 |= i12;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                i6 |= i12;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            if ((i5 & 256) != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i6 |= i9;
            }
            i10 = i6;
            if ((38347923 & i10) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e6 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e6;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e7 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e7;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
                }
                int i16 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i16);
                fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i16);
                if ((i10 & 896) == 256) {
                    z2 = true;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                carouselPageSize = (CarouselPageSize) objMo14909L;
                snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
                if (orientation == Orientation.Horizontal) {
                    composerMo14944y.mo14936q(-1618653092);
                    composer2 = composerMo14944y;
                    PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13512b(PagerScope pagerScope, int i17, Composer composer3, int i18) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(687111200, i18, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i17, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i17), composer3, Integer.valueOf(i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    if (orientation == Orientation.Vertical) {
                        composer2.mo14936q(-1616959128);
                        PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13514b(PagerScope pagerScope, int i17, Composer composer3, int i18) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-817308503, i18, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                                }
                                Object objMo14909L2 = composer3.mo14909L();
                                Composer.Companion companion = Composer.INSTANCE;
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new CarouselItemInfoImpl();
                                    composer3.mo14902E(objMo14909L2);
                                }
                                final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                    composer3.mo14902E(objMo14909L3);
                                }
                                CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                        @Override // androidx.compose.p005ui.graphics.Shape
                                        /* JADX INFO: renamed from: a */
                                        public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                            return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                CarouselState carouselState2 = carouselState;
                                boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                Object objMo14909L5 = composer3.mo14909L();
                                if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Strategy invoke() {
                                            return carouselPageSize2.m13527b();
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM13510i = CarouselKt.m13510i(companion2, i17, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                                Function4 function5 = function4;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i17), composer3, Integer.valueOf(i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1615314857);
                        composer2.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                targetedFlingBehavior2 = targetedFlingBehavior3;
                f5 = f4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e8 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e8;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 128) != 0) {
                        z2 = false;
                        TargetedFlingBehavior targetedFlingBehaviorM13493e9 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                        i10 &= -29360129;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13493e9;
                    } else {
                        z2 = false;
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                    }
                    modifier3 = modifier2;
                    f4 = fM23553h;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
                }
                int i17 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i17);
                fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i17);
                if ((i10 & 896) == 256) {
                    z2 = true;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                carouselPageSize = (CarouselPageSize) objMo14909L;
                snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
                if (orientation == Orientation.Horizontal) {
                    composerMo14944y.mo14936q(-1618653092);
                    composer2 = composerMo14944y;
                    PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13512b(PagerScope pagerScope, int i18, Composer composer3, int i19) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(687111200, i19, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i18, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i18), composer3, Integer.valueOf(i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    if (orientation == Orientation.Vertical) {
                        composer2.mo14936q(-1616959128);
                        PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13514b(PagerScope pagerScope, int i18, Composer composer3, int i19) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-817308503, i19, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                                }
                                Object objMo14909L2 = composer3.mo14909L();
                                Composer.Companion companion = Composer.INSTANCE;
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new CarouselItemInfoImpl();
                                    composer3.mo14902E(objMo14909L2);
                                }
                                final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                    composer3.mo14902E(objMo14909L3);
                                }
                                CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                                Object objMo14909L4 = composer3.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                        @Override // androidx.compose.p005ui.graphics.Shape
                                        /* JADX INFO: renamed from: a */
                                        public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                            return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L4);
                                }
                                CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                CarouselState carouselState2 = carouselState;
                                boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                                final CarouselPageSize carouselPageSize2 = carouselPageSize;
                                Object objMo14909L5 = composer3.mo14909L();
                                if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Strategy invoke() {
                                            return carouselPageSize2.m13527b();
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM13510i = CarouselKt.m13510i(companion2, i18, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                                Function4 function5 = function4;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i18), composer3, Integer.valueOf(i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function4
                            /* JADX INFO: renamed from: z */
                            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1615314857);
                        composer2.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                targetedFlingBehavior2 = targetedFlingBehavior3;
                f5 = f4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier4;
                final float f8 = f5;
                final TargetedFlingBehavior targetedFlingBehavior6 = targetedFlingBehavior2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13516b(Composer composer3, int i18) {
                        CarouselKt.m13502a(carouselState, orientation, function2, paddingValues, i3, modifier7, f8, targetedFlingBehavior6, function4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13516b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 1572864;
        f4 = f3;
        if ((i4 & 12582912) == 0) {
            if ((i5 & 128) == 0) {
                targetedFlingBehavior2 = targetedFlingBehavior;
                if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                }
                i6 |= i12;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            i6 |= i12;
        } else {
            targetedFlingBehavior2 = targetedFlingBehavior;
        }
        if ((i5 & 256) != 0) {
            i6 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i6 |= i9;
        }
        i10 = i6;
        if ((38347923 & i10) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 128) != 0) {
                    z2 = false;
                    TargetedFlingBehavior targetedFlingBehaviorM13493e10 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                    i10 &= -29360129;
                    targetedFlingBehavior3 = targetedFlingBehaviorM13493e10;
                } else {
                    z2 = false;
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                }
                modifier3 = modifier2;
                f4 = fM23553h;
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 128) != 0) {
                    z2 = false;
                    TargetedFlingBehavior targetedFlingBehaviorM13493e11 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                    i10 &= -29360129;
                    targetedFlingBehavior3 = targetedFlingBehaviorM13493e11;
                } else {
                    z2 = false;
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                }
                modifier3 = modifier2;
                f4 = fM23553h;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
            }
            int i18 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i18);
            fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i18);
            if ((i10 & 896) == 256) {
                z2 = true;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                composerMo14944y.mo14902E(objMo14909L);
            }
            carouselPageSize = (CarouselPageSize) objMo14909L;
            snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
            if (orientation == Orientation.Horizontal) {
                composerMo14944y.mo14936q(-1618653092);
                composer2 = composerMo14944y;
                PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13512b(PagerScope pagerScope, int i19, Composer composer3, int i110) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(687111200, i110, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                        }
                        Object objMo14909L2 = composer3.mo14909L();
                        Composer.Companion companion = Composer.INSTANCE;
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new CarouselItemInfoImpl();
                            composer3.mo14902E(objMo14909L2);
                        }
                        final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                        Object objMo14909L3 = composer3.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                            composer3.mo14902E(objMo14909L3);
                        }
                        CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                        Object objMo14909L4 = composer3.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                @Override // androidx.compose.p005ui.graphics.Shape
                                /* JADX INFO: renamed from: a */
                                public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                    return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                }
                            };
                            composer3.mo14902E(objMo14909L4);
                        }
                        CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        CarouselState carouselState2 = carouselState;
                        boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                        final CarouselPageSize carouselPageSize2 = carouselPageSize;
                        Object objMo14909L5 = composer3.mo14909L();
                        if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Strategy invoke() {
                                    return carouselPageSize2.m13527b();
                                }
                            };
                            composer3.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM13510i = CarouselKt.m13510i(companion2, i19, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                        Function4 function5 = function4;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer3, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer3.mo14928i();
                        if (composer3.getInserting()) {
                            composer3.mo14915R(function0M19969a);
                        } else {
                            composer3.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer3);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i19), composer3, Integer.valueOf(i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        composer3.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                        m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                if (orientation == Orientation.Vertical) {
                    composer2.mo14936q(-1616959128);
                    PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13514b(PagerScope pagerScope, int i19, Composer composer3, int i110) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-817308503, i110, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i19, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i19), composer3, Integer.valueOf(i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-1615314857);
                    composer2.mo14933n();
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            targetedFlingBehavior2 = targetedFlingBehavior3;
            f5 = f4;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 128) != 0) {
                    z2 = false;
                    TargetedFlingBehavior targetedFlingBehaviorM13493e12 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                    i10 &= -29360129;
                    targetedFlingBehavior3 = targetedFlingBehaviorM13493e12;
                } else {
                    z2 = false;
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                }
                modifier3 = modifier2;
                f4 = fM23553h;
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 128) != 0) {
                    z2 = false;
                    TargetedFlingBehavior targetedFlingBehaviorM13493e13 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i10 & 14) | 384, 2);
                    i10 &= -29360129;
                    targetedFlingBehavior3 = targetedFlingBehaviorM13493e13;
                } else {
                    z2 = false;
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                }
                modifier3 = modifier2;
                f4 = fM23553h;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2035733443, i10, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)");
            }
            int i19 = ((i10 >> 9) & 14) | (i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            fM13507f = m13507f(paddingValues, orientation, composerMo14944y, i19);
            fM13506e = m13506e(paddingValues, orientation, composerMo14944y, i19);
            if ((i10 & 896) == 256) {
                z2 = true;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new CarouselPageSize(function2, fM13507f, fM13506e);
                composerMo14944y.mo14902E(objMo14909L);
            }
            carouselPageSize = (CarouselPageSize) objMo14909L;
            snapPositionM13580a = KeylineSnapPositionKt.m13580a(carouselPageSize);
            if (orientation == Orientation.Horizontal) {
                composerMo14944y.mo14936q(-1618653092);
                composer2 = composerMo14944y;
                PagerKt.m6655a(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(0.0f, paddingValues.getTop(), 0.0f, paddingValues.getBottom(), 5, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(687111200, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13512b(PagerScope pagerScope, int i110, Composer composer3, int i111) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(687111200, i111, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:267)");
                        }
                        Object objMo14909L2 = composer3.mo14909L();
                        Composer.Companion companion = Composer.INSTANCE;
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new CarouselItemInfoImpl();
                            composer3.mo14902E(objMo14909L2);
                        }
                        final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                        Object objMo14909L3 = composer3.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                            composer3.mo14902E(objMo14909L3);
                        }
                        CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                        Object objMo14909L4 = composer3.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$clipShape$1$1
                                @Override // androidx.compose.p005ui.graphics.Shape
                                /* JADX INFO: renamed from: a */
                                public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                    return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                }
                            };
                            composer3.mo14902E(objMo14909L4);
                        }
                        CarouselKt$Carousel$1$clipShape$1$1 carouselKt$Carousel$1$clipShape$1$1 = (CarouselKt$Carousel$1$clipShape$1$1) objMo14909L4;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        CarouselState carouselState2 = carouselState;
                        boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                        final CarouselPageSize carouselPageSize2 = carouselPageSize;
                        Object objMo14909L5 = composer3.mo14909L();
                        if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Strategy invoke() {
                                    return carouselPageSize2.m13527b();
                                }
                            };
                            composer3.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM13510i = CarouselKt.m13510i(companion2, i110, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$1$clipShape$1$1);
                        Function4 function5 = function4;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer3, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer3.mo14928i();
                        if (composer3.getInserting()) {
                            composer3.mo14915R(function0M19969a);
                        } else {
                            composer3.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer3);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i110), composer3, Integer.valueOf(i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                        composer3.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function4
                    /* JADX INFO: renamed from: z */
                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                        m13512b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                if (orientation == Orientation.Vertical) {
                    composer2.mo14936q(-1616959128);
                    PagerKt.m6656b(carouselState.getPagerState(), modifier3, PaddingKt.m5387e(PaddingKt.m5389g(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, PaddingKt.m5388f(paddingValues, (LayoutDirection) composer2.mo14900C(CompositionLocalsKt.m21165k())), 0.0f, 10, null), carouselPageSize, i3, f4, null, targetedFlingBehavior3, false, false, null, null, snapPositionM13580a, ComposableLambdaKt.m16516e(-817308503, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13514b(PagerScope pagerScope, int i110, Composer composer3, int i111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-817308503, i111, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:310)");
                            }
                            Object objMo14909L2 = composer3.mo14909L();
                            Composer.Companion companion = Composer.INSTANCE;
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new CarouselItemInfoImpl();
                                composer3.mo14902E(objMo14909L2);
                            }
                            final CarouselItemInfoImpl carouselItemInfoImpl = (CarouselItemInfoImpl) objMo14909L2;
                            Object objMo14909L3 = composer3.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new CarouselItemScopeImpl(carouselItemInfoImpl);
                                composer3.mo14902E(objMo14909L3);
                            }
                            CarouselItemScopeImpl carouselItemScopeImpl = (CarouselItemScopeImpl) objMo14909L3;
                            Object objMo14909L4 = composer3.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Shape() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$clipShape$1$1
                                    @Override // androidx.compose.p005ui.graphics.Shape
                                    /* JADX INFO: renamed from: a */
                                    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                                        return new Outline.Rectangle(carouselItemInfoImpl.mo13494a());
                                    }
                                };
                                composer3.mo14902E(objMo14909L4);
                            }
                            CarouselKt$Carousel$2$clipShape$1$1 carouselKt$Carousel$2$clipShape$1$1 = (CarouselKt$Carousel$2$clipShape$1$1) objMo14909L4;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            CarouselState carouselState2 = carouselState;
                            boolean zMo14935p = composer3.mo14935p(carouselPageSize);
                            final CarouselPageSize carouselPageSize2 = carouselPageSize;
                            Object objMo14909L5 = composer3.mo14909L();
                            if (zMo14935p || objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function0<Strategy>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$2$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Strategy invoke() {
                                        return carouselPageSize2.m13527b();
                                    }
                                };
                                composer3.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM13510i = CarouselKt.m13510i(companion2, i110, carouselState2, (Function0) objMo14909L5, carouselItemInfoImpl, carouselKt$Carousel$2$clipShape$1$1);
                            Function4 function5 = function4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM13510i);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function5.mo2346z(carouselItemScopeImpl, Integer.valueOf(i110), composer3, Integer.valueOf(i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function4
                        /* JADX INFO: renamed from: z */
                        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                            m13514b((PagerScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ((i10 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (57344 & i10) | ((i10 >> 3) & 458752) | (29360128 & i10), 3072, 3904);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-1615314857);
                    composer2.mo14933n();
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            targetedFlingBehavior2 = targetedFlingBehavior3;
            f5 = f4;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier8 = modifier4;
            final float f9 = f5;
            final TargetedFlingBehavior targetedFlingBehavior7 = targetedFlingBehavior2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$Carousel$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13516b(Composer composer3, int i110) {
                    CarouselKt.m13502a(carouselState, orientation, function2, paddingValues, i3, modifier8, f9, targetedFlingBehavior7, function4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13516b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:115:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x0158  */
    /* JADX WARN: Code duplicated, block: B:119:0x015c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0164  */
    /* JADX WARN: Code duplicated, block: B:123:0x016a  */
    /* JADX WARN: Code duplicated, block: B:125:0x017f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x0192  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:152:0x0200  */
    /* JADX WARN: Code duplicated, block: B:155:0x024d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0262  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x0106  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static final void m13503b(final CarouselState carouselState, final float f3, Modifier modifier, float f4, TargetedFlingBehavior targetedFlingBehavior, float f5, float f6, PaddingValues paddingValues, final Function4 function4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final float f7;
        int i7;
        final TargetedFlingBehavior targetedFlingBehavior2;
        int i8;
        float fM13491c;
        int i9;
        int i10;
        float fM13490b;
        int i11;
        int i12;
        PaddingValues paddingValues2;
        int i13;
        int i14;
        int i15;
        Modifier modifier2;
        float fM23553h;
        PaddingValues paddingValuesM5383a;
        float f8;
        int i16;
        final float f9;
        final Density density;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objMo14909L;
        final float f10;
        final float f11;
        final Modifier modifier3;
        final PaddingValues paddingValues3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i17;
        Composer composerMo14944y = composer.mo14944y(-1825706865);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(carouselState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        int i18 = i4 & 4;
        if (i18 == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    f7 = f4;
                    if (composerMo14944y.mo14939t(f7)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        targetedFlingBehavior2 = targetedFlingBehavior;
                        if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                            i17 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i17;
                    } else {
                        targetedFlingBehavior2 = targetedFlingBehavior;
                    }
                    i17 = Segment.SIZE;
                    i5 |= i17;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        fM13491c = f5;
                        if (composerMo14944y.mo14939t(fM13491c)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 64;
                    if (i10 != 0) {
                        i5 |= 1572864;
                        fM13490b = f6;
                    } else {
                        fM13490b = f6;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14939t(fM13490b)) {
                                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i11 = 524288;
                            }
                            i5 |= i11;
                        }
                    }
                    i12 = i4 & 128;
                    if (i12 != 0) {
                        i5 |= 12582912;
                        paddingValues2 = paddingValues;
                    } else {
                        paddingValues2 = paddingValues;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(paddingValues2)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i4 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i14 = 67108864;
                            } else {
                                i14 = 33554432;
                            }
                            i5 |= i14;
                        }
                        i15 = i5;
                        if ((i15 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i18 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i6 != 0) {
                                    fM23553h = C1840Dp.m23553h(0);
                                } else {
                                    fM23553h = f7;
                                }
                                if ((i4 & 16) != 0) {
                                    TargetedFlingBehavior targetedFlingBehaviorM13493e = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                    i15 &= -57345;
                                    targetedFlingBehavior2 = targetedFlingBehaviorM13493e;
                                }
                                if (i8 != 0) {
                                    fM13491c = CarouselDefaults.f21983a.m13491c();
                                }
                                if (i10 != 0) {
                                    fM13490b = CarouselDefaults.f21983a.m13490b();
                                }
                                if (i12 != 0) {
                                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                } else {
                                    paddingValuesM5383a = paddingValues2;
                                }
                                f8 = fM13490b;
                                i16 = i15;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 16) != 0) {
                                    i15 &= -57345;
                                }
                                modifier2 = modifier;
                                fM23553h = f7;
                                targetedFlingBehavior2 = targetedFlingBehavior2;
                                paddingValuesM5383a = paddingValues2;
                                f8 = fM13490b;
                                i16 = i15;
                            }
                            f9 = fM13491c;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                            }
                            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            Orientation orientation = Orientation.Horizontal;
                            boolean zMo14935p = composerMo14944y.mo14935p(density);
                            if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean zMo14911N = zMo14935p | z2 | composerMo14944y.mo14911N(carouselState);
                            if ((i16 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = zMo14911N | z3 | ((3670016 & i16) == 1048576);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                final float f12 = f8;
                                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final KeylineList m13517b(float f13, float f14) {
                                        Density density2 = density;
                                        return KeylinesKt.m13584c(density2, f13, density2.mo4383D1(f3), f14, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f12));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            Function2 function2 = (Function2) objMo14909L;
                            int i19 = i16 << 9;
                            m13502a(carouselState, orientation, function2, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128) | (i16 & 234881024), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            targetedFlingBehavior2 = targetedFlingBehavior2;
                            f10 = f9;
                            f11 = f8;
                            modifier3 = modifier2;
                            f7 = fM23553h;
                            paddingValues3 = paddingValuesM5383a;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier;
                            paddingValues3 = paddingValues2;
                            f11 = fM13490b;
                            f10 = fM13491c;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13518b(Composer composer2, int i20) {
                                    CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m13518b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    i15 = i5;
                    if ((i15 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e2 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e2;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e3 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e3;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation2 = Orientation.Horizontal;
                        boolean zMo14935p2 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N2 = zMo14935p2 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N2 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f13 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f14, float f15) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f14, density2.mo4383D1(f3), f15, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f13));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f14 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f15, float f16) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f15, density2.mo4383D1(f3), f16, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f14));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function3 = (Function2) objMo14909L;
                        int i110 = i16 << 9;
                        m13502a(carouselState, orientation2, function3, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e4 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e4;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e5 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e5;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation3 = Orientation.Horizontal;
                        boolean zMo14935p3 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N3 = zMo14935p3 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N3 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f15 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f16, float f17) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f16, density2.mo4383D1(f3), f17, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f15));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f16 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f17, float f18) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f17, density2.mo4383D1(f3), f18, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f16));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function5 = (Function2) objMo14909L;
                        int i111 = i16 << 9;
                        m13502a(carouselState, orientation3, function5, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13518b(Composer composer2, int i20) {
                                CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13518b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                fM13491c = f5;
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    fM13490b = f6;
                } else {
                    fM13490b = f6;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(fM13490b)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 12582912;
                    paddingValues2 = paddingValues;
                } else {
                    paddingValues2 = paddingValues;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i5 |= i14;
                    }
                    i15 = i5;
                    if ((i15 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e6 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e6;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e7 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e7;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation4 = Orientation.Horizontal;
                        boolean zMo14935p4 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N4 = zMo14935p4 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N4 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f17 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f18, float f19) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f18, density2.mo4383D1(f3), f19, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f17));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f18 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f19, float f110) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f19, density2.mo4383D1(f3), f110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f18));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function6 = (Function2) objMo14909L;
                        int i112 = i16 << 9;
                        m13502a(carouselState, orientation4, function6, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e8 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e8;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e9 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e9;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation5 = Orientation.Horizontal;
                        boolean zMo14935p5 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N5 = zMo14935p5 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N5 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f19 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f110, float f111) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f110, density2.mo4383D1(f3), f111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f19));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f110 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f111, float f112) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f111, density2.mo4383D1(f3), f112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f110));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function7 = (Function2) objMo14909L;
                        int i113 = i16 << 9;
                        m13502a(carouselState, orientation5, function7, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13518b(Composer composer2, int i20) {
                                CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13518b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e10 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e10;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation6 = Orientation.Horizontal;
                    boolean zMo14935p6 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N6 = zMo14935p6 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N6 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f111 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f112, float f113) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f112, density2.mo4383D1(f3), f113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f112 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f113, float f114) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f113, density2.mo4383D1(f3), f114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f112));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function8 = (Function2) objMo14909L;
                    int i114 = i16 << 9;
                    m13502a(carouselState, orientation6, function8, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i114) | (3670016 & i114) | (i114 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e12 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e12;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e13 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e13;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation7 = Orientation.Horizontal;
                    boolean zMo14935p7 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N7 = zMo14935p7 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N7 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f113 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f114, float f115) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f114, density2.mo4383D1(f3), f115, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f113));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f114 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f115, float f116) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f115, density2.mo4383D1(f3), f116, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f114));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function9 = (Function2) objMo14909L;
                    int i115 = i16 << 9;
                    m13502a(carouselState, orientation7, function9, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i115) | (3670016 & i115) | (i115 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            f7 = f4;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                        i17 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i17;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                i17 = Segment.SIZE;
                i5 |= i17;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    fM13491c = f5;
                    if (composerMo14944y.mo14939t(fM13491c)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    fM13490b = f6;
                } else {
                    fM13490b = f6;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(fM13490b)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 12582912;
                    paddingValues2 = paddingValues;
                } else {
                    paddingValues2 = paddingValues;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i5 |= i14;
                    }
                    i15 = i5;
                    if ((i15 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e14 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e14;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e15 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e15;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation8 = Orientation.Horizontal;
                        boolean zMo14935p8 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N8 = zMo14935p8 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N8 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f115 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f116, float f117) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f116, density2.mo4383D1(f3), f117, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f115));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f116 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f117, float f118) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f117, density2.mo4383D1(f3), f118, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f116));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function10 = (Function2) objMo14909L;
                        int i116 = i16 << 9;
                        m13502a(carouselState, orientation8, function10, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i116) | (3670016 & i116) | (i116 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e16 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e16;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e17 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e17;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation9 = Orientation.Horizontal;
                        boolean zMo14935p9 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N9 = zMo14935p9 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N9 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f117 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f118, float f119) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f118, density2.mo4383D1(f3), f119, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f117));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f118 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f119, float f1110) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f119, density2.mo4383D1(f3), f1110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f118));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function11 = (Function2) objMo14909L;
                        int i117 = i16 << 9;
                        m13502a(carouselState, orientation9, function11, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i117) | (3670016 & i117) | (i117 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13518b(Composer composer2, int i20) {
                                CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13518b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e18 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e18;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e19 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e19;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation10 = Orientation.Horizontal;
                    boolean zMo14935p10 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N10 = zMo14935p10 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N10 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f119 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1110, float f1111) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1110, density2.mo4383D1(f3), f1111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f119));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f1110 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1111, float f1112) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1111, density2.mo4383D1(f3), f1112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1110));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function12 = (Function2) objMo14909L;
                    int i118 = i16 << 9;
                    m13502a(carouselState, orientation10, function12, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i118) | (3670016 & i118) | (i118 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e110 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e110;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e111 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e111;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation11 = Orientation.Horizontal;
                    boolean zMo14935p11 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N11 = zMo14935p11 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N11 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f1111 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1112, float f1113) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1112, density2.mo4383D1(f3), f1113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f1112 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1113, float f1114) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1113, density2.mo4383D1(f3), f1114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1112));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function13 = (Function2) objMo14909L;
                    int i119 = i16 << 9;
                    m13502a(carouselState, orientation11, function13, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i119) | (3670016 & i119) | (i119 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            fM13491c = f5;
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                fM13490b = f6;
            } else {
                fM13490b = f6;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(fM13490b)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                paddingValues2 = paddingValues;
            } else {
                paddingValues2 = paddingValues;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i5 |= i14;
                }
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e112 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e112;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e113 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e113;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation12 = Orientation.Horizontal;
                    boolean zMo14935p12 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N12 = zMo14935p12 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N12 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f1113 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1114, float f1115) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1114, density2.mo4383D1(f3), f1115, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1113));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f1114 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1115, float f1116) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1115, density2.mo4383D1(f3), f1116, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1114));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function14 = (Function2) objMo14909L;
                    int i1110 = i16 << 9;
                    m13502a(carouselState, orientation12, function14, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1110) | (3670016 & i1110) | (i1110 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e114 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e114;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e115 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e115;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation13 = Orientation.Horizontal;
                    boolean zMo14935p13 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N13 = zMo14935p13 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N13 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f1115 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1116, float f1117) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1116, density2.mo4383D1(f3), f1117, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1115));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f1116 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1117, float f1118) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1117, density2.mo4383D1(f3), f1118, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1116));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function15 = (Function2) objMo14909L;
                    int i1111 = i16 << 9;
                    m13502a(carouselState, orientation13, function15, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1111) | (3670016 & i1111) | (i1111 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            i15 = i5;
            if ((i15 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e116 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e116;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e117 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e117;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation14 = Orientation.Horizontal;
                boolean zMo14935p14 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N14 = zMo14935p14 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N14 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1117 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1118, float f1119) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1118, density2.mo4383D1(f3), f1119, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1117));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1118 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1119, float f11110) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1119, density2.mo4383D1(f3), f11110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1118));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function16 = (Function2) objMo14909L;
                int i1112 = i16 << 9;
                m13502a(carouselState, orientation14, function16, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1112) | (3670016 & i1112) | (i1112 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e118 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e118;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e119 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e119;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation15 = Orientation.Horizontal;
                boolean zMo14935p15 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N15 = zMo14935p15 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N15 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1119 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f11110, float f11111) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f11110, density2.mo4383D1(f3), f11111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1119));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f11110 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f11111, float f11112) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f11111, density2.mo4383D1(f3), f11112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11110));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function17 = (Function2) objMo14909L;
                int i1113 = i16 << 9;
                m13502a(carouselState, orientation15, function17, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1113) | (3670016 & i1113) | (i1113 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13518b(Composer composer2, int i20) {
                        CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13518b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                f7 = f4;
                if (composerMo14944y.mo14939t(f7)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                        i17 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i17;
                } else {
                    targetedFlingBehavior2 = targetedFlingBehavior;
                }
                i17 = Segment.SIZE;
                i5 |= i17;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    fM13491c = f5;
                    if (composerMo14944y.mo14939t(fM13491c)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                    fM13490b = f6;
                } else {
                    fM13490b = f6;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(fM13490b)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                    i5 |= 12582912;
                    paddingValues2 = paddingValues;
                } else {
                    paddingValues2 = paddingValues;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i5 |= i14;
                    }
                    i15 = i5;
                    if ((i15 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e1110 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e1110;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e1111 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e1111;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation16 = Orientation.Horizontal;
                        boolean zMo14935p16 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N16 = zMo14935p16 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N16 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f11111 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f11112, float f11113) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f11112, density2.mo4383D1(f3), f11113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11111));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f11112 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f11113, float f11114) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f11113, density2.mo4383D1(f3), f11114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11112));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function18 = (Function2) objMo14909L;
                        int i1114 = i16 << 9;
                        m13502a(carouselState, orientation16, function18, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1114) | (3670016 & i1114) | (i1114 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e1112 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e1112;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        } else {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f7;
                            }
                            if ((i4 & 16) != 0) {
                                TargetedFlingBehavior targetedFlingBehaviorM13493e1113 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                                i15 &= -57345;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13493e1113;
                            }
                            if (i8 != 0) {
                                fM13491c = CarouselDefaults.f21983a.m13491c();
                            }
                            if (i10 != 0) {
                                fM13490b = CarouselDefaults.f21983a.m13490b();
                            }
                            if (i12 != 0) {
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            } else {
                                paddingValuesM5383a = paddingValues2;
                            }
                            f8 = fM13490b;
                            i16 = i15;
                        }
                        f9 = fM13491c;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation17 = Orientation.Horizontal;
                        boolean zMo14935p17 = composerMo14944y.mo14935p(density);
                        if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zMo14911N17 = zMo14935p17 | z2 | composerMo14944y.mo14911N(carouselState);
                        if ((i16 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14911N17 | z3 | ((3670016 & i16) == 1048576);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            final float f11113 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f11114, float f11115) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f11114, density2.mo4383D1(f3), f11115, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11113));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            final float f11114 = f8;
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13517b(float f11115, float f11116) {
                                    Density density2 = density;
                                    return KeylinesKt.m13584c(density2, f11115, density2.mo4383D1(f3), f11116, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11114));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function19 = (Function2) objMo14909L;
                        int i1115 = i16 << 9;
                        m13502a(carouselState, orientation17, function19, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1115) | (3670016 & i1115) | (i1115 & 29360128) | (i16 & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior2 = targetedFlingBehavior2;
                        f10 = f9;
                        f11 = f8;
                        modifier3 = modifier2;
                        f7 = fM23553h;
                        paddingValues3 = paddingValuesM5383a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13518b(Composer composer2, int i20) {
                                CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13518b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1114 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1114;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1115 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1115;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation18 = Orientation.Horizontal;
                    boolean zMo14935p18 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N18 = zMo14935p18 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N18 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f11115 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f11116, float f11117) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f11116, density2.mo4383D1(f3), f11117, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11115));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f11116 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f11117, float f11118) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f11117, density2.mo4383D1(f3), f11118, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11116));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function110 = (Function2) objMo14909L;
                    int i1116 = i16 << 9;
                    m13502a(carouselState, orientation18, function110, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1116) | (3670016 & i1116) | (i1116 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1116 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1116;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1117 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1117;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation19 = Orientation.Horizontal;
                    boolean zMo14935p19 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N19 = zMo14935p19 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N19 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f11117 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f11118, float f11119) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f11118, density2.mo4383D1(f3), f11119, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11117));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f11118 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f11119, float f111110) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f11119, density2.mo4383D1(f3), f111110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11118));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function111 = (Function2) objMo14909L;
                    int i1117 = i16 << 9;
                    m13502a(carouselState, orientation19, function111, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1117) | (3670016 & i1117) | (i1117 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            fM13491c = f5;
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                fM13490b = f6;
            } else {
                fM13490b = f6;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(fM13490b)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                paddingValues2 = paddingValues;
            } else {
                paddingValues2 = paddingValues;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i5 |= i14;
                }
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1118 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1118;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e1119 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e1119;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation110 = Orientation.Horizontal;
                    boolean zMo14935p110 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N110 = zMo14935p110 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N110 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f11119 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111110, float f111111) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111110, density2.mo4383D1(f3), f111111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11119));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f111110 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111111, float f111112) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111111, density2.mo4383D1(f3), f111112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111110));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function112 = (Function2) objMo14909L;
                    int i1118 = i16 << 9;
                    m13502a(carouselState, orientation110, function112, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1118) | (3670016 & i1118) | (i1118 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11110 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11110;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11111 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11111;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation111 = Orientation.Horizontal;
                    boolean zMo14935p111 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N111 = zMo14935p111 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N111 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f111111 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111112, float f111113) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111112, density2.mo4383D1(f3), f111113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111111));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f111112 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111113, float f111114) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111113, density2.mo4383D1(f3), f111114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111112));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function113 = (Function2) objMo14909L;
                    int i1119 = i16 << 9;
                    m13502a(carouselState, orientation111, function113, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i1119) | (3670016 & i1119) | (i1119 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            i15 = i5;
            if ((i15 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e11112 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e11112;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e11113 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e11113;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation112 = Orientation.Horizontal;
                boolean zMo14935p112 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N112 = zMo14935p112 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N112 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f111113 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f111114, float f111115) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f111114, density2.mo4383D1(f3), f111115, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111113));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f111114 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f111115, float f111116) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f111115, density2.mo4383D1(f3), f111116, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111114));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function114 = (Function2) objMo14909L;
                int i11110 = i16 << 9;
                m13502a(carouselState, orientation112, function114, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11110) | (3670016 & i11110) | (i11110 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e11114 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e11114;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e11115 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e11115;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation113 = Orientation.Horizontal;
                boolean zMo14935p113 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N113 = zMo14935p113 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N113 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f111115 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f111116, float f111117) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f111116, density2.mo4383D1(f3), f111117, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111115));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f111116 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f111117, float f111118) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f111117, density2.mo4383D1(f3), f111118, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111116));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function115 = (Function2) objMo14909L;
                int i11111 = i16 << 9;
                m13502a(carouselState, orientation113, function115, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11111) | (3670016 & i11111) | (i11111 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13518b(Composer composer2, int i20) {
                        CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13518b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        f7 = f4;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                targetedFlingBehavior2 = targetedFlingBehavior;
                if (composerMo14944y.mo14935p(targetedFlingBehavior2)) {
                    i17 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i17;
            } else {
                targetedFlingBehavior2 = targetedFlingBehavior;
            }
            i17 = Segment.SIZE;
            i5 |= i17;
        } else {
            targetedFlingBehavior2 = targetedFlingBehavior;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                fM13491c = f5;
                if (composerMo14944y.mo14939t(fM13491c)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                i5 |= 1572864;
                fM13490b = f6;
            } else {
                fM13490b = f6;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(fM13490b)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 128;
            if (i12 != 0) {
                i5 |= 12582912;
                paddingValues2 = paddingValues;
            } else {
                paddingValues2 = paddingValues;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i5 |= i14;
                }
                i15 = i5;
                if ((i15 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11116 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11116;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11117 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11117;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation114 = Orientation.Horizontal;
                    boolean zMo14935p114 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N114 = zMo14935p114 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N114 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f111117 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111118, float f111119) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111118, density2.mo4383D1(f3), f111119, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111117));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f111118 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f111119, float f1111110) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f111119, density2.mo4383D1(f3), f1111110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111118));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function116 = (Function2) objMo14909L;
                    int i11112 = i16 << 9;
                    m13502a(carouselState, orientation114, function116, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11112) | (3670016 & i11112) | (i11112 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11118 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11118;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    } else {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f7;
                        }
                        if ((i4 & 16) != 0) {
                            TargetedFlingBehavior targetedFlingBehaviorM13493e11119 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                            i15 &= -57345;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13493e11119;
                        }
                        if (i8 != 0) {
                            fM13491c = CarouselDefaults.f21983a.m13491c();
                        }
                        if (i10 != 0) {
                            fM13490b = CarouselDefaults.f21983a.m13490b();
                        }
                        if (i12 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues2;
                        }
                        f8 = fM13490b;
                        i16 = i15;
                    }
                    f9 = fM13491c;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation115 = Orientation.Horizontal;
                    boolean zMo14935p115 = composerMo14944y.mo14935p(density);
                    if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zMo14911N115 = zMo14935p115 | z2 | composerMo14944y.mo14911N(carouselState);
                    if ((i16 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14911N115 | z3 | ((3670016 & i16) == 1048576);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        final float f111119 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1111110, float f1111111) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1111110, density2.mo4383D1(f3), f1111111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f111119));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        final float f1111110 = f8;
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13517b(float f1111111, float f1111112) {
                                Density density2 = density;
                                return KeylinesKt.m13584c(density2, f1111111, density2.mo4383D1(f3), f1111112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111110));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function117 = (Function2) objMo14909L;
                    int i11113 = i16 << 9;
                    m13502a(carouselState, orientation115, function117, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11113) | (3670016 & i11113) | (i11113 & 29360128) | (i16 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior2 = targetedFlingBehavior2;
                    f10 = f9;
                    f11 = f8;
                    modifier3 = modifier2;
                    f7 = fM23553h;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13518b(Composer composer2, int i20) {
                            CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13518b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            i15 = i5;
            if ((i15 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111110 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111110;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111111 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111111;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation116 = Orientation.Horizontal;
                boolean zMo14935p116 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N116 = zMo14935p116 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N116 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1111111 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111112, float f1111113) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111112, density2.mo4383D1(f3), f1111113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111111));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1111112 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111113, float f1111114) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111113, density2.mo4383D1(f3), f1111114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111112));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function118 = (Function2) objMo14909L;
                int i11114 = i16 << 9;
                m13502a(carouselState, orientation116, function118, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11114) | (3670016 & i11114) | (i11114 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111112 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111112;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111113 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111113;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation117 = Orientation.Horizontal;
                boolean zMo14935p117 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N117 = zMo14935p117 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N117 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1111113 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111114, float f1111115) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111114, density2.mo4383D1(f3), f1111115, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111113));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1111114 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111115, float f1111116) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111115, density2.mo4383D1(f3), f1111116, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111114));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function119 = (Function2) objMo14909L;
                int i11115 = i16 << 9;
                m13502a(carouselState, orientation117, function119, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11115) | (3670016 & i11115) | (i11115 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13518b(Composer composer2, int i20) {
                        CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13518b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        fM13491c = f5;
        i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            fM13490b = f6;
        } else {
            fM13490b = f6;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(fM13490b)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
        }
        i12 = i4 & 128;
        if (i12 != 0) {
            i5 |= 12582912;
            paddingValues2 = paddingValues;
        } else {
            paddingValues2 = paddingValues;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
        }
        if ((i4 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i5 |= i14;
            }
            i15 = i5;
            if ((i15 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111114 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111114;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111115 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111115;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation118 = Orientation.Horizontal;
                boolean zMo14935p118 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N118 = zMo14935p118 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N118 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1111115 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111116, float f1111117) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111116, density2.mo4383D1(f3), f1111117, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111115));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1111116 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111117, float f1111118) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111117, density2.mo4383D1(f3), f1111118, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111116));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function1110 = (Function2) objMo14909L;
                int i11116 = i16 << 9;
                m13502a(carouselState, orientation118, function1110, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11116) | (3670016 & i11116) | (i11116 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111116 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111116;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f7;
                    }
                    if ((i4 & 16) != 0) {
                        TargetedFlingBehavior targetedFlingBehaviorM13493e111117 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                        i15 &= -57345;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13493e111117;
                    }
                    if (i8 != 0) {
                        fM13491c = CarouselDefaults.f21983a.m13491c();
                    }
                    if (i10 != 0) {
                        fM13490b = CarouselDefaults.f21983a.m13490b();
                    }
                    if (i12 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues2;
                    }
                    f8 = fM13490b;
                    i16 = i15;
                }
                f9 = fM13491c;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation119 = Orientation.Horizontal;
                boolean zMo14935p119 = composerMo14944y.mo14935p(density);
                if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zMo14911N119 = zMo14935p119 | z2 | composerMo14944y.mo14911N(carouselState);
                if ((i16 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14911N119 | z3 | ((3670016 & i16) == 1048576);
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    final float f1111117 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111118, float f1111119) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111118, density2.mo4383D1(f3), f1111119, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111117));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    final float f1111118 = f8;
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13517b(float f1111119, float f11111110) {
                            Density density2 = density;
                            return KeylinesKt.m13584c(density2, f1111119, density2.mo4383D1(f3), f11111110, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111118));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function1111 = (Function2) objMo14909L;
                int i11117 = i16 << 9;
                m13502a(carouselState, orientation119, function1111, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11117) | (3670016 & i11117) | (i11117 & 29360128) | (i16 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior2 = targetedFlingBehavior2;
                f10 = f9;
                f11 = f8;
                modifier3 = modifier2;
                f7 = fM23553h;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13518b(Composer composer2, int i20) {
                        CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13518b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 100663296;
        i15 = i5;
        if ((i15 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f7;
                }
                if ((i4 & 16) != 0) {
                    TargetedFlingBehavior targetedFlingBehaviorM13493e111118 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                    i15 &= -57345;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13493e111118;
                }
                if (i8 != 0) {
                    fM13491c = CarouselDefaults.f21983a.m13491c();
                }
                if (i10 != 0) {
                    fM13490b = CarouselDefaults.f21983a.m13490b();
                }
                if (i12 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                f8 = fM13490b;
                i16 = i15;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f7;
                }
                if ((i4 & 16) != 0) {
                    TargetedFlingBehavior targetedFlingBehaviorM13493e111119 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                    i15 &= -57345;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13493e111119;
                }
                if (i8 != 0) {
                    fM13491c = CarouselDefaults.f21983a.m13491c();
                }
                if (i10 != 0) {
                    fM13490b = CarouselDefaults.f21983a.m13490b();
                }
                if (i12 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                f8 = fM13490b;
                i16 = i15;
            }
            f9 = fM13491c;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            Orientation orientation1110 = Orientation.Horizontal;
            boolean zMo14935p1110 = composerMo14944y.mo14935p(density);
            if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N1110 = zMo14935p1110 | z2 | composerMo14944y.mo14911N(carouselState);
            if ((i16 & 458752) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zMo14911N1110 | z3 | ((3670016 & i16) == 1048576);
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final float f1111119 = f8;
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13517b(float f11111110, float f11111111) {
                        Density density2 = density;
                        return KeylinesKt.m13584c(density2, f11111110, density2.mo4383D1(f3), f11111111, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f1111119));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f11111110 = f8;
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13517b(float f11111111, float f11111112) {
                        Density density2 = density;
                        return KeylinesKt.m13584c(density2, f11111111, density2.mo4383D1(f3), f11111112, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11111110));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function2 function1112 = (Function2) objMo14909L;
            int i11118 = i16 << 9;
            m13502a(carouselState, orientation1110, function1112, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11118) | (3670016 & i11118) | (i11118 & 29360128) | (i16 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            targetedFlingBehavior2 = targetedFlingBehavior2;
            f10 = f9;
            f11 = f8;
            modifier3 = modifier2;
            f7 = fM23553h;
            paddingValues3 = paddingValuesM5383a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f7;
                }
                if ((i4 & 16) != 0) {
                    TargetedFlingBehavior targetedFlingBehaviorM13493e1111110 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                    i15 &= -57345;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13493e1111110;
                }
                if (i8 != 0) {
                    fM13491c = CarouselDefaults.f21983a.m13491c();
                }
                if (i10 != 0) {
                    fM13490b = CarouselDefaults.f21983a.m13490b();
                }
                if (i12 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                f8 = fM13490b;
                i16 = i15;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f7;
                }
                if ((i4 & 16) != 0) {
                    TargetedFlingBehavior targetedFlingBehaviorM13493e1111111 = CarouselDefaults.f21983a.m13493e(carouselState, null, composerMo14944y, (i15 & 14) | 384, 2);
                    i15 &= -57345;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13493e1111111;
                }
                if (i8 != 0) {
                    fM13491c = CarouselDefaults.f21983a.m13491c();
                }
                if (i10 != 0) {
                    fM13490b = CarouselDefaults.f21983a.m13490b();
                }
                if (i12 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues2;
                }
                f8 = fM13490b;
                i16 = i15;
            }
            f9 = fM13491c;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1825706865, i16, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            Orientation orientation1111 = Orientation.Horizontal;
            boolean zMo14935p1111 = composerMo14944y.mo14935p(density);
            if ((i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zMo14911N1111 = zMo14935p1111 | z2 | composerMo14944y.mo14911N(carouselState);
            if ((i16 & 458752) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zMo14911N1111 | z3 | ((3670016 & i16) == 1048576);
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                final float f11111111 = f8;
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13517b(float f11111112, float f11111113) {
                        Density density2 = density;
                        return KeylinesKt.m13584c(density2, f11111112, density2.mo4383D1(f3), f11111113, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11111111));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                final float f11111112 = f8;
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13517b(float f11111113, float f11111114) {
                        Density density2 = density;
                        return KeylinesKt.m13584c(density2, f11111113, density2.mo4383D1(f3), f11111114, ((Number) ((Function0) carouselState.getItemCountState().getValue()).invoke()).intValue(), density2.mo4383D1(f9), density2.mo4383D1(f11111112));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13517b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function2 function1113 = (Function2) objMo14909L;
            int i11119 = i16 << 9;
            m13502a(carouselState, orientation1111, function1113, paddingValuesM5383a, 2, modifier2, fM23553h, targetedFlingBehavior2, function4, composerMo14944y, (i16 & 14) | 24624 | ((i16 >> 12) & 7168) | (458752 & i11119) | (3670016 & i11119) | (i11119 & 29360128) | (i16 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            targetedFlingBehavior2 = targetedFlingBehavior2;
            f10 = f9;
            f11 = f8;
            modifier3 = modifier2;
            f7 = fM23553h;
            paddingValues3 = paddingValuesM5383a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13518b(Composer composer2, int i20) {
                    CarouselKt.m13503b(carouselState, f3, modifier3, f7, targetedFlingBehavior2, f10, f11, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13518b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x015c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164  */
    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0115  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m13504c(final CarouselState carouselState, final float f3, Modifier modifier, float f4, TargetedFlingBehavior targetedFlingBehavior, PaddingValues paddingValues, final Function4 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        float fM23553h;
        int i7;
        TargetedFlingBehavior targetedFlingBehaviorM13492d;
        int i8;
        PaddingValues paddingValues2;
        int i9;
        int i10;
        boolean z2;
        int i11;
        final float f5;
        TargetedFlingBehavior targetedFlingBehavior2;
        PaddingValues paddingValuesM5383a;
        final Density density;
        boolean z3;
        Object objMo14909L;
        final TargetedFlingBehavior targetedFlingBehavior3;
        final PaddingValues paddingValues3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(529322840);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(carouselState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        int i13 = i4 & 4;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    fM23553h = f4;
                    if (composerMo14944y.mo14939t(fM23553h)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        targetedFlingBehaviorM13492d = targetedFlingBehavior;
                        if (composerMo14944y.mo14935p(targetedFlingBehaviorM13492d)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i12;
                    } else {
                        targetedFlingBehaviorM13492d = targetedFlingBehavior;
                    }
                    i12 = Segment.SIZE;
                    i5 |= i12;
                } else {
                    targetedFlingBehaviorM13492d = targetedFlingBehavior;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) == 599186 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                            }
                            z2 = false;
                            if (i8 != 0) {
                                i11 = i5;
                                paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                                f5 = fM23553h;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            } else {
                                i11 = i5;
                                f5 = fM23553h;
                                targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                                paddingValuesM5383a = paddingValues2;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                            z2 = false;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                        }
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        Orientation orientation = Orientation.Horizontal;
                        boolean zMo14935p = composerMo14944y.mo14935p(density);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z2 = true;
                        }
                        z3 = z2 | zMo14935p;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final KeylineList m13519b(float f6, float f7) {
                                    Density density2 = density;
                                    return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function2 function2 = (Function2) objMo14909L;
                        int i14 = i11 << 9;
                        m13502a(carouselState, orientation, function2, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i14) | (3670016 & i14) | (i14 & 29360128) | ((i11 << 6) & 234881024), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        targetedFlingBehavior3 = targetedFlingBehavior2;
                        paddingValues3 = paddingValuesM5383a;
                    } else {
                        composerMo14944y.mo14930k();
                        f5 = fM23553h;
                        targetedFlingBehavior3 = targetedFlingBehaviorM13492d;
                        paddingValues3 = paddingValues2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier3 = modifier2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13520b(Composer composer2, int i15) {
                                CarouselKt.m13504c(carouselState, f3, modifier3, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13520b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                paddingValues2 = paddingValues;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation2 = Orientation.Horizontal;
                    boolean zMo14935p2 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p2;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function3 = (Function2) objMo14909L;
                    int i15 = i11 << 9;
                    m13502a(carouselState, orientation2, function3, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i15) | (3670016 & i15) | (i15 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation3 = Orientation.Horizontal;
                    boolean zMo14935p3 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p3;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function5 = (Function2) objMo14909L;
                    int i16 = i11 << 9;
                    m13502a(carouselState, orientation3, function5, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i16) | (3670016 & i16) | (i16 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13520b(Composer composer2, int i17) {
                            CarouselKt.m13504c(carouselState, f3, modifier4, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13520b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            fM23553h = f4;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    targetedFlingBehaviorM13492d = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehaviorM13492d)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    targetedFlingBehaviorM13492d = targetedFlingBehavior;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                targetedFlingBehaviorM13492d = targetedFlingBehavior;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation4 = Orientation.Horizontal;
                    boolean zMo14935p4 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function6 = (Function2) objMo14909L;
                    int i17 = i11 << 9;
                    m13502a(carouselState, orientation4, function6, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation5 = Orientation.Horizontal;
                    boolean zMo14935p5 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p5;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function7 = (Function2) objMo14909L;
                    int i18 = i11 << 9;
                    m13502a(carouselState, orientation5, function7, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i18) | (3670016 & i18) | (i18 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13520b(Composer composer2, int i19) {
                            CarouselKt.m13504c(carouselState, f3, modifier5, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13520b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            paddingValues2 = paddingValues;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation6 = Orientation.Horizontal;
                boolean zMo14935p6 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p6;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function8 = (Function2) objMo14909L;
                int i19 = i11 << 9;
                m13502a(carouselState, orientation6, function8, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation7 = Orientation.Horizontal;
                boolean zMo14935p7 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p7;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function9 = (Function2) objMo14909L;
                int i110 = i11 << 9;
                m13502a(carouselState, orientation7, function9, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13520b(Composer composer2, int i111) {
                        CarouselKt.m13504c(carouselState, f3, modifier6, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13520b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                fM23553h = f4;
                if (composerMo14944y.mo14939t(fM23553h)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    targetedFlingBehaviorM13492d = targetedFlingBehavior;
                    if (composerMo14944y.mo14935p(targetedFlingBehaviorM13492d)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    targetedFlingBehaviorM13492d = targetedFlingBehavior;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                targetedFlingBehaviorM13492d = targetedFlingBehavior;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation8 = Orientation.Horizontal;
                    boolean zMo14935p8 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p8;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function10 = (Function2) objMo14909L;
                    int i111 = i11 << 9;
                    m13502a(carouselState, orientation8, function10, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                        }
                        z2 = false;
                        if (i8 != 0) {
                            i11 = i5;
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        } else {
                            i11 = i5;
                            f5 = fM23553h;
                            targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                            paddingValuesM5383a = paddingValues2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                    }
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    Orientation orientation9 = Orientation.Horizontal;
                    boolean zMo14935p9 = composerMo14944y.mo14935p(density);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z2 = true;
                    }
                    z3 = z2 | zMo14935p9;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final KeylineList m13519b(float f6, float f7) {
                                Density density2 = density;
                                return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function2 function11 = (Function2) objMo14909L;
                    int i112 = i11 << 9;
                    m13502a(carouselState, orientation9, function11, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | ((i11 << 6) & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    targetedFlingBehavior3 = targetedFlingBehavior2;
                    paddingValues3 = paddingValuesM5383a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13520b(Composer composer2, int i113) {
                            CarouselKt.m13504c(carouselState, f3, modifier7, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13520b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            paddingValues2 = paddingValues;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation10 = Orientation.Horizontal;
                boolean zMo14935p10 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p10;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function12 = (Function2) objMo14909L;
                int i113 = i11 << 9;
                m13502a(carouselState, orientation10, function12, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation11 = Orientation.Horizontal;
                boolean zMo14935p11 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p11;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function13 = (Function2) objMo14909L;
                int i114 = i11 << 9;
                m13502a(carouselState, orientation11, function13, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i114) | (3670016 & i114) | (i114 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier8 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13520b(Composer composer2, int i115) {
                        CarouselKt.m13504c(carouselState, f3, modifier8, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13520b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        fM23553h = f4;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                targetedFlingBehaviorM13492d = targetedFlingBehavior;
                if (composerMo14944y.mo14935p(targetedFlingBehaviorM13492d)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                targetedFlingBehaviorM13492d = targetedFlingBehavior;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            targetedFlingBehaviorM13492d = targetedFlingBehavior;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation12 = Orientation.Horizontal;
                boolean zMo14935p12 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function14 = (Function2) objMo14909L;
                int i115 = i11 << 9;
                m13502a(carouselState, orientation12, function14, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i115) | (3670016 & i115) | (i115 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                    }
                    z2 = false;
                    if (i8 != 0) {
                        i11 = i5;
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    } else {
                        i11 = i5;
                        f5 = fM23553h;
                        targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                        paddingValuesM5383a = paddingValues2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                Orientation orientation13 = Orientation.Horizontal;
                boolean zMo14935p13 = composerMo14944y.mo14935p(density);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                }
                z3 = z2 | zMo14935p13;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final KeylineList m13519b(float f6, float f7) {
                            Density density2 = density;
                            return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function2 function15 = (Function2) objMo14909L;
                int i116 = i11 << 9;
                m13502a(carouselState, orientation13, function15, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i116) | (3670016 & i116) | (i116 & 29360128) | ((i11 << 6) & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                targetedFlingBehavior3 = targetedFlingBehavior2;
                paddingValues3 = paddingValuesM5383a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13520b(Composer composer2, int i117) {
                        CarouselKt.m13504c(carouselState, f3, modifier9, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13520b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        paddingValues2 = paddingValues;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((599187 & i5) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                }
                z2 = false;
                if (i8 != 0) {
                    i11 = i5;
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                } else {
                    i11 = i5;
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    paddingValuesM5383a = paddingValues2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                }
                z2 = false;
                if (i8 != 0) {
                    i11 = i5;
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                } else {
                    i11 = i5;
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    paddingValuesM5383a = paddingValues2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            Orientation orientation14 = Orientation.Horizontal;
            boolean zMo14935p14 = composerMo14944y.mo14935p(density);
            if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            }
            z3 = z2 | zMo14935p14;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13519b(float f6, float f7) {
                        Density density2 = density;
                        return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13519b(float f6, float f7) {
                        Density density2 = density;
                        return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function2 function16 = (Function2) objMo14909L;
            int i117 = i11 << 9;
            m13502a(carouselState, orientation14, function16, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i117) | (3670016 & i117) | (i117 & 29360128) | ((i11 << 6) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            targetedFlingBehavior3 = targetedFlingBehavior2;
            paddingValues3 = paddingValuesM5383a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                }
                z2 = false;
                if (i8 != 0) {
                    i11 = i5;
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                } else {
                    i11 = i5;
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    paddingValuesM5383a = paddingValues2;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    targetedFlingBehaviorM13492d = CarouselDefaults.f21983a.m13492d(composerMo14944y, 6);
                }
                z2 = false;
                if (i8 != 0) {
                    i11 = i5;
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                } else {
                    i11 = i5;
                    f5 = fM23553h;
                    targetedFlingBehavior2 = targetedFlingBehaviorM13492d;
                    paddingValuesM5383a = paddingValues2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(529322840, i11, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            Orientation orientation15 = Orientation.Horizontal;
            boolean zMo14935p15 = composerMo14944y.mo14935p(density);
            if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            }
            z3 = z2 | zMo14935p15;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13519b(float f6, float f7) {
                        Density density2 = density;
                        return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function2<Float, Float, KeylineList>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final KeylineList m13519b(float f6, float f7) {
                        Density density2 = density;
                        return KeylinesKt.m13585d(density2, f6, density2.mo4383D1(f3), f7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m13519b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function2 function17 = (Function2) objMo14909L;
            int i118 = i11 << 9;
            m13502a(carouselState, orientation15, function17, paddingValuesM5383a, 0, modifier2, f5, targetedFlingBehavior2, function4, composerMo14944y, (i11 & 14) | 24624 | ((i11 >> 6) & 7168) | (458752 & i118) | (3670016 & i118) | (i118 & 29360128) | ((i11 << 6) & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            targetedFlingBehavior3 = targetedFlingBehavior2;
            paddingValues3 = paddingValuesM5383a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier10 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13520b(Composer composer2, int i119) {
                    CarouselKt.m13504c(carouselState, f3, modifier10, f5, targetedFlingBehavior3, paddingValues3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13520b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private static final float m13506e(PaddingValues paddingValues, Orientation orientation, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1018496720, i3, -1, "androidx.compose.material3.carousel.calculateAfterContentPadding (Carousel.kt:353)");
        }
        composer.mo14936q(-587616383);
        float bottom = orientation == Orientation.Vertical ? paddingValues.getBottom() : PaddingKt.m5388f(paddingValues, (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k()));
        composer.mo14933n();
        float fMo4383D1 = ((Density) composer.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(bottom);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fMo4383D1;
    }

    /* JADX INFO: renamed from: f */
    private static final float m13507f(PaddingValues paddingValues, Orientation orientation, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1896839347, i3, -1, "androidx.compose.material3.carousel.calculateBeforeContentPadding (Carousel.kt:341)");
        }
        composer.mo14936q(295830617);
        float top = orientation == Orientation.Vertical ? paddingValues.getTop() : PaddingKt.m5389g(paddingValues, (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k()));
        composer.mo14933n();
        float fMo4383D1 = ((Density) composer.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(top);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fMo4383D1;
    }

    /* JADX INFO: renamed from: g */
    public static final float m13508g(CarouselState carouselState, Strategy strategy) {
        float fM13595e = strategy.m13595e() + strategy.getItemSpacing();
        return ((carouselState.getPagerState().m6772u() * fM13595e) + (carouselState.getPagerState().m6773v() * fM13595e)) - KeylineSnapPositionKt.m13581b(strategy, carouselState.getPagerState().m6772u(), carouselState.getPagerState().mo6622E());
    }

    /* JADX INFO: renamed from: h */
    public static final float m13509h(CarouselState carouselState, Strategy strategy) {
        float fMo6622E = carouselState.getPagerState().mo6622E();
        return RangesKt.m151902c(((strategy.m13595e() * fMo6622E) + (strategy.getItemSpacing() * (fMo6622E - 1))) - strategy.getAvailableSpace(), 0.0f);
    }

    /* JADX INFO: renamed from: i */
    public static final Modifier m13510i(Modifier modifier, final int i3, final CarouselState carouselState, final Function0 function0, final CarouselItemInfoImpl carouselItemInfoImpl, final Shape shape) {
        return LayoutModifierKt.m19681a(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.carousel.CarouselKt$carouselItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final MeasureResult m13521b(MeasureScope measureScope, Measurable measurable, long j3) {
                final Strategy strategy = (Strategy) function0.invoke();
                if (!strategy.getIsValid()) {
                    return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$carouselItem$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m13522b(Placeable.PlacementScope placementScope) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13522b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }
                final boolean z2 = carouselState.getPagerState().m6747B().getOrientation() == Orientation.Vertical;
                final boolean z3 = measureScope.getLayoutDirection() == LayoutDirection.Rtl;
                float fM13595e = strategy.m13595e();
                final Placeable placeableMo19637f0 = measurable.mo19637f0(z2 ? Constraints.m23509c(j3, Constraints.m23520n(j3), Constraints.m23518l(j3), MathKt.m151831d(fM13595e), MathKt.m151831d(fM13595e)) : Constraints.m23509c(j3, MathKt.m151831d(fM13595e), MathKt.m151831d(fM13595e), Constraints.m23519m(j3), Constraints.m23517k(j3)));
                int width = placeableMo19637f0.getWidth();
                int height = placeableMo19637f0.getHeight();
                final CarouselState carouselState2 = carouselState;
                final int i4 = i3;
                final CarouselItemInfoImpl carouselItemInfoImpl2 = carouselItemInfoImpl;
                final Shape shape2 = shape;
                return AbstractC1627e.m19872b(measureScope, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt$carouselItem$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13523b(Placeable.PlacementScope placementScope) {
                        Placeable placeable = placeableMo19637f0;
                        final CarouselState carouselState3 = carouselState2;
                        final Strategy strategy2 = strategy;
                        final int i5 = i4;
                        final boolean z4 = z2;
                        final CarouselItemInfoImpl carouselItemInfoImpl3 = carouselItemInfoImpl2;
                        final Shape shape3 = shape2;
                        final boolean z5 = z3;
                        Placeable.PlacementScope.m19805w(placementScope, placeable, 0, 0, 0.0f, new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.carousel.CarouselKt.carouselItem.1.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13524b(GraphicsLayerScope graphicsLayerScope) {
                                float fM13508g = CarouselKt.m13508g(carouselState3, strategy2);
                                float fM13509h = CarouselKt.m13509h(carouselState3, strategy2);
                                KeylineList keylineListM13591h = Strategy.m13591h(strategy2, fM13508g, fM13509h, false, 4, null);
                                KeylineList keylineListM13597g = strategy2.m13597g(fM13508g, fM13509h, true);
                                float fM13595e2 = ((i5 * (strategy2.m13595e() + strategy2.getItemSpacing())) + (strategy2.m13595e() / 2.0f)) - fM13508g;
                                Keyline keylineM13557n = keylineListM13591h.m13557n(fM13595e2);
                                Keyline keylineM13556m = keylineListM13591h.m13556m(fM13595e2);
                                Keyline keylineM13569d = KeylineListKt.m13569d(keylineM13557n, keylineM13556m, CarouselKt.m13511j(keylineM13557n, keylineM13556m, fM13595e2));
                                boolean zM151739e = Intrinsics.m151739e(keylineM13557n, keylineM13556m);
                                float fM17535g = (z4 ? Size.m17535g(graphicsLayerScope.getSize()) : strategy2.m13595e()) / 2.0f;
                                float fM13595e3 = (z4 ? strategy2.m13595e() : Size.m17535g(graphicsLayerScope.getSize())) / 2.0f;
                                float fM17537i = (z4 ? Size.m17537i(graphicsLayerScope.getSize()) : keylineM13569d.getSize()) / 2.0f;
                                float size = (z4 ? keylineM13569d.getSize() : Size.m17535g(graphicsLayerScope.getSize())) / 2.0f;
                                Rect rect = new Rect(fM17535g - fM17537i, fM13595e3 - size, fM17535g + fM17537i, fM13595e3 + size);
                                carouselItemInfoImpl3.m13499f(keylineM13569d.getSize());
                                CarouselItemInfoImpl carouselItemInfoImpl4 = carouselItemInfoImpl3;
                                Iterator<Keyline> it = keylineListM13597g.iterator();
                                if (!it.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                Keyline next = it.next();
                                if (it.hasNext()) {
                                    float size2 = next.getSize();
                                    do {
                                        Keyline next2 = it.next();
                                        float size3 = next2.getSize();
                                        if (Float.compare(size2, size3) > 0) {
                                            next = next2;
                                            size2 = size3;
                                        }
                                    } while (it.hasNext());
                                }
                                carouselItemInfoImpl4.m13498e(next.getSize());
                                carouselItemInfoImpl3.m13497d(keylineListM13597g.m13552h().getSize());
                                carouselItemInfoImpl3.m13496c(rect);
                                graphicsLayerScope.mo17937s(!Intrinsics.m151739e(rect, new Rect(0.0f, 0.0f, Size.m17537i(graphicsLayerScope.getSize()), Size.m17535g(graphicsLayerScope.getSize()))));
                                graphicsLayerScope.mo17914B0(shape3);
                                float offset = keylineM13569d.getOffset() - fM13595e2;
                                if (zM151739e) {
                                    offset += (fM13595e2 - keylineM13569d.getUnadjustedOffset()) / keylineM13569d.getSize();
                                }
                                if (z4) {
                                    graphicsLayerScope.mo17925d(offset);
                                    return;
                                }
                                if (z5) {
                                    offset = -offset;
                                }
                                graphicsLayerScope.mo17934l(offset);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13524b((GraphicsLayerScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13523b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m13521b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final float m13511j(Keyline keyline, Keyline keyline2, float f3) {
        if (Intrinsics.m151739e(keyline, keyline2)) {
            return 1.0f;
        }
        return (f3 - keyline.getUnadjustedOffset()) / (keyline2.getUnadjustedOffset() - keyline.getUnadjustedOffset());
    }
}
