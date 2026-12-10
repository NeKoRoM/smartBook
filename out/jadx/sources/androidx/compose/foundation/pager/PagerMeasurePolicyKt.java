package androidx.compose.foundation.pager;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¡\u0001\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0002\b\u001e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "itemProviderLambda", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "beyondViewportPageCount", "Landroidx/compose/ui/unit/Dp;", "pageSpacing", "Landroidx/compose/foundation/pager/PageSize;", "pageSize", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "snapPosition", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "pageCount", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerMeasurePolicyKt {
    /* JADX WARN: Code duplicated, block: B:103:0x0131  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX INFO: renamed from: a */
    public static final Function2 m6696a(final Function0 function0, final PagerState pagerState, final PaddingValues paddingValues, final boolean z2, final Orientation orientation, final int i3, final float f3, final PageSize pageSize, final Alignment.Horizontal horizontal, final Alignment.Vertical vertical, final SnapPosition snapPosition, final CoroutineScope coroutineScope, final Function0 function1, Composer composer, int i4, int i5) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1391419623, i4, i5, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:56)");
        }
        if (((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(pagerState)) {
            z3 = true;
        } else if ((i4 & 48) == 32) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z9 = z3 | ((((i4 & 896) ^ 384) > 256 && composer.mo14935p(paddingValues)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ 3072) > 2048 && composer.mo14938s(z2)) || (i4 & 3072) == 2048) | ((((57344 & i4) ^ 24576) > 16384 && composer.mo14935p(orientation)) || (i4 & 24576) == 16384) | ((((234881024 & i4) ^ 100663296) > 67108864 && composer.mo14935p(horizontal)) || (i4 & 100663296) == 67108864) | ((((1879048192 & i4) ^ DriveFile.MODE_READ_WRITE) > 536870912 && composer.mo14935p(vertical)) || (i4 & DriveFile.MODE_READ_WRITE) == 536870912);
        if (((3670016 & i4) ^ 1572864) > 1048576 && composer.mo14939t(f3)) {
            z4 = true;
        } else if ((1572864 & i4) == 1048576) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z10 = z9 | z4;
        if (((29360128 & i4) ^ 12582912) > 8388608 && composer.mo14935p(pageSize)) {
            z5 = true;
        } else if ((12582912 & i4) == 8388608) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z11 = z10 | z5;
        if (((i5 & 14) ^ 6) > 4 && composer.mo14935p(snapPosition)) {
            z6 = true;
        } else if ((i5 & 6) == 4) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z12 = z11 | z6;
        if (((i5 & 896) ^ 384) > 256 && composer.mo14935p(function1)) {
            z7 = true;
        } else if ((i5 & 384) == 256) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z13 = z7 | z12;
        if (((458752 & i4) ^ 196608) > 131072 && composer.mo14940u(i3)) {
            z8 = true;
        } else if ((i4 & 196608) == 131072) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean zMo14935p = z13 | z8 | composer.mo14935p(coroutineScope);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            Function2<LazyLayoutMeasureScope, Constraints, PagerMeasureResult> function2 = new Function2<LazyLayoutMeasureScope, Constraints, PagerMeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final PagerMeasureResult m6697b(final LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j3) {
                    int i6;
                    long jM23610a;
                    ObservableScopeInvalidator.m6359a(pagerState.getMeasurementScopeInvalidator());
                    Orientation orientation2 = orientation;
                    Orientation orientation3 = Orientation.Vertical;
                    boolean z14 = orientation2 == orientation3;
                    CheckScrollableContainerConstraintsKt.m3942a(j3, z14 ? orientation3 : Orientation.Horizontal);
                    int iMo4391b1 = z14 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5308b(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5389g(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b2 = z14 ? lazyLayoutMeasureScope.mo4391b1(paddingValues.mo5309c(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo4391b1(PaddingKt.m5388f(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo4391b3 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getTop());
                    int iMo4391b4 = lazyLayoutMeasureScope.mo4391b1(paddingValues.getBottom());
                    final int i7 = iMo4391b3 + iMo4391b4;
                    final int i8 = iMo4391b1 + iMo4391b2;
                    int i9 = z14 ? i7 : i8;
                    if (z14 && !z2) {
                        i6 = iMo4391b3;
                    } else if (z14 && z2) {
                        i6 = iMo4391b4;
                    } else {
                        i6 = (z14 || z2) ? iMo4391b2 : iMo4391b1;
                    }
                    int i10 = i9 - i6;
                    long jM23544o = ConstraintsKt.m23544o(j3, -i8, -i7);
                    pagerState.m6763c0(lazyLayoutMeasureScope);
                    int iMo4391b5 = lazyLayoutMeasureScope.mo4391b1(f3);
                    int iM23517k = z14 ? Constraints.m23517k(j3) - i7 : Constraints.m23518l(j3) - i8;
                    if (!z2 || iM23517k > 0) {
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    } else {
                        if (!z14) {
                            iMo4391b1 += iM23517k;
                        }
                        if (z14) {
                            iMo4391b3 += iM23517k;
                        }
                        jM23610a = IntOffsetKt.m23610a(iMo4391b1, iMo4391b3);
                    }
                    long j4 = jM23610a;
                    int iD = RangesKt.m151903d(pageSize.mo6648a(lazyLayoutMeasureScope, iM23517k, iMo4391b5), 0);
                    pagerState.m6764d0(ConstraintsKt.m23531b(0, orientation == orientation3 ? Constraints.m23518l(jM23544o) : iD, 0, orientation != orientation3 ? Constraints.m23517k(jM23544o) : iD, 5, null));
                    PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = (PagerLazyLayoutItemProvider) function0.invoke();
                    Snapshot.Companion companion = Snapshot.INSTANCE;
                    PagerState pagerState2 = pagerState;
                    SnapPosition snapPosition2 = snapPosition;
                    Snapshot snapshotM16668d = companion.m16668d();
                    Function1 readObserver = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
                    Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
                    try {
                        int iM6761U = pagerState2.m6761U(pagerLazyLayoutItemProvider, pagerState2.m6772u());
                        int iM6659e = PagerKt.m6659e(snapPosition2, iM23517k, iD, iMo4391b5, i6, i10, pagerState2.m6772u(), pagerState2.m6773v(), pagerState2.mo6622E());
                        Unit unit = Unit.f175455a;
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        int i11 = iM23517k;
                        int i12 = i6;
                        PagerMeasureResult pagerMeasureResultM6691h = PagerMeasureKt.m6691h(lazyLayoutMeasureScope, ((Number) function1.invoke()).intValue(), pagerLazyLayoutItemProvider, i11, i12, i10, iMo4391b5, iM6761U, iM6659e, jM23544o, orientation, vertical, horizontal, z2, j4, iD, i3, LazyLayoutBeyondBoundsStateKt.m6161a(pagerLazyLayoutItemProvider, pagerState.getPinnedPages(), pagerState.getBeyondBoundsInfo()), snapPosition, pagerState.getPlacementScopeInvalidator(), coroutineScope, new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$measureResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m6698b(int i13, int i14, Function1 function3) {
                                return lazyLayoutMeasureScope.mo6278o1(ConstraintsKt.m23538i(j3, i13 + i8), ConstraintsKt.m23537h(j3, i14 + i7), MapsKt.m151206k(), function3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m6698b(((Number) obj).intValue(), ((Number) obj2).intValue(), (Function1) obj3);
                            }
                        });
                        PagerState.m6742o(pagerState, pagerMeasureResultM6691h, false, 2, null);
                        return pagerMeasureResultM6691h;
                    } catch (Throwable th) {
                        companion.m16675n(snapshotM16668d, snapshotM16670f, readObserver);
                        throw th;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m6697b((LazyLayoutMeasureScope) obj, ((Constraints) obj2).getValue());
                }
            };
            composer.mo14902E(function2);
            objMo14909L = function2;
        }
        Function2 function3 = (Function2) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return function3;
    }
}
