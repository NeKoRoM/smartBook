package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.ScrollingContainerKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.collection.MutableVector;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0001\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "slots", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/ui/unit/Dp;", "mainAxisSpacing", "crossAxisSpacing", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZFFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0122  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:111:0x0136  */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:116:0x0142  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146  */
    /* JADX WARN: Code duplicated, block: B:121:0x0152  */
    /* JADX WARN: Code duplicated, block: B:127:0x0173  */
    /* JADX WARN: Code duplicated, block: B:129:0x017b  */
    /* JADX WARN: Code duplicated, block: B:136:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01be  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:165:0x021d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0333  */
    /* JADX WARN: Code duplicated, block: B:172:0x0348  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d  */
    /* JADX INFO: renamed from: a */
    public static final void m6452a(final LazyStaggeredGridState lazyStaggeredGridState, final Orientation orientation, final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider, Modifier modifier, PaddingValues paddingValues, boolean z2, FlingBehavior flingBehavior, boolean z3, float f3, float f4, final Function1 function1, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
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
        Modifier modifier2;
        PaddingValues paddingValuesM5383a;
        boolean z4;
        FlingBehavior flingBehaviorM4722a;
        boolean z5;
        int i19;
        float fM23553h;
        float fM23553h2;
        boolean z6;
        PaddingValues paddingValues2;
        FlingBehavior flingBehavior2;
        float f5;
        int i20;
        Modifier modifier3;
        Object objMo14909L;
        Composer composer2;
        final boolean z7;
        final Modifier modifier4;
        final PaddingValues paddingValues3;
        final FlingBehavior flingBehavior3;
        final boolean z8;
        final float f6;
        final float f7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i21;
        Composer composerMo14944y = composer.mo14944y(288295126);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(lazyStaggeredGridState) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(orientation) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? composerMo14944y.mo14935p(lazyGridStaggeredGridSlotsProvider) : composerMo14944y.mo14911N(lazyGridStaggeredGridSlotsProvider) ? 256 : 128;
        }
        int i22 = i5 & 8;
        if (i22 == 0) {
            if ((i3 & 3072) == 0) {
                i6 |= composerMo14944y.mo14935p(modifier) ? C13781a.f101803n : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(paddingValues)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14935p(flingBehavior)) {
                        i21 = 524288;
                    } else {
                        i21 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i21;
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((i5 & 1024) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378 && (i17 & 3) == 2 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier;
                    paddingValues3 = paddingValues;
                    z7 = z2;
                    flingBehavior3 = flingBehavior;
                    z8 = z3;
                    f6 = f3;
                    composer2 = composerMo14944y;
                    f7 = f4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i22 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i7 != 0) {
                            paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        } else {
                            paddingValuesM5383a = paddingValues;
                        }
                        if (i9 != 0) {
                            z4 = false;
                        } else {
                            z4 = z2;
                        }
                        if ((i5 & 64) != 0) {
                            flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                            i6 &= -3670017;
                        } else {
                            flingBehaviorM4722a = flingBehavior;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i13 != 0) {
                            i19 = 0;
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            i19 = 0;
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            fM23553h2 = C1840Dp.m23553h(i19);
                        } else {
                            fM23553h2 = f4;
                        }
                        z6 = z5;
                        paddingValues2 = paddingValuesM5383a;
                        flingBehavior2 = flingBehaviorM4722a;
                        f5 = fM23553h;
                        i20 = i6;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 64) != 0) {
                            i6 &= -3670017;
                        }
                        modifier3 = modifier;
                        paddingValues2 = paddingValues;
                        z4 = z2;
                        flingBehavior2 = flingBehavior;
                        z6 = z3;
                        f5 = f3;
                        fM23553h2 = f4;
                        i20 = i6;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                    }
                    int i23 = i20 & 14;
                    Function0 function0M6449a = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i23);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    int i24 = i20 >> 6;
                    int i25 = i24 & 7168;
                    int i26 = i20 >> 9;
                    int i27 = i20;
                    boolean z9 = z4;
                    Modifier modifier5 = modifier3;
                    Function2 function2M6518f = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i24 & 896) | i23 | i25 | ((i20 << 9) & 57344) | (i26 & 458752) | (i26 & 3670016) | ((i20 << 18) & 234881024));
                    int i28 = i27 >> 12;
                    int i29 = i27 >> 3;
                    composer2 = composerMo14944y;
                    LazyLayoutKt.m6267b(function0M6449a, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier5.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z9, composerMo14944y, (i28 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i23), orientation, z6, z9, composerMo14944y, ((i27 << 6) & 7168) | (i26 & 57344) | (i27 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i23), lazyStaggeredGridState.getBeyondBoundsInfo(), z9, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i25 | ((i27 << 12) & 458752) | (3670016 & i29)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z9, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i28 & 7168) | ((i27 << 3) & 1008) | (i29 & 57344) | (i29 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z9;
                    modifier4 = modifier5;
                    paddingValues3 = paddingValues2;
                    flingBehavior3 = flingBehavior2;
                    z8 = z6;
                    f6 = f5;
                    f7 = fM23553h2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m6453b(Composer composer3, int i30) {
                            LazyStaggeredGridKt.m6452a(lazyStaggeredGridState, orientation, lazyGridStaggeredGridSlotsProvider, modifier4, paddingValues3, z7, flingBehavior3, z8, f6, f7, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m6453b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            i11 = i5 & 128;
            if (i11 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((i5 & 1024) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i210 = i20 & 14;
                Function0 function0M6449a2 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i210);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                    objMo14909L = compositionScopedCoroutineScopeCanceller2;
                }
                int i211 = i20 >> 6;
                int i212 = i211 & 7168;
                int i213 = i20 >> 9;
                int i214 = i20;
                boolean z10 = z4;
                Modifier modifier6 = modifier3;
                Function2 function2M6518f2 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a2, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i211 & 896) | i210 | i212 | ((i20 << 9) & 57344) | (i213 & 458752) | (i213 & 3670016) | ((i20 << 18) & 234881024));
                int i215 = i214 >> 12;
                int i216 = i214 >> 3;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M6449a2, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier6.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a2, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z10, composerMo14944y, (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i210), orientation, z6, z10, composerMo14944y, ((i214 << 6) & 7168) | (i213 & 57344) | (i214 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i210), lazyStaggeredGridState.getBeyondBoundsInfo(), z10, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i212 | ((i214 << 12) & 458752) | (3670016 & i216)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z10, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i215 & 7168) | ((i214 << 3) & 1008) | (i216 & 57344) | (i216 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f2, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z10;
                modifier4 = modifier6;
                paddingValues3 = paddingValues2;
                flingBehavior3 = flingBehavior2;
                z8 = z6;
                f6 = f5;
                f7 = fM23553h2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i217 = i20 & 14;
                Function0 function0M6449a3 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i217);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                    objMo14909L = compositionScopedCoroutineScopeCanceller3;
                }
                int i218 = i20 >> 6;
                int i219 = i218 & 7168;
                int i2110 = i20 >> 9;
                int i2111 = i20;
                boolean z11 = z4;
                Modifier modifier7 = modifier3;
                Function2 function2M6518f3 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a3, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i218 & 896) | i217 | i219 | ((i20 << 9) & 57344) | (i2110 & 458752) | (i2110 & 3670016) | ((i20 << 18) & 234881024));
                int i2112 = i2111 >> 12;
                int i2113 = i2111 >> 3;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M6449a3, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier7.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a3, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z11, composerMo14944y, (i2112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i217), orientation, z6, z11, composerMo14944y, ((i2111 << 6) & 7168) | (i2110 & 57344) | (i2111 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i217), lazyStaggeredGridState.getBeyondBoundsInfo(), z11, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i219 | ((i2111 << 12) & 458752) | (3670016 & i2113)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z11, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i2112 & 7168) | ((i2111 << 3) & 1008) | (i2113 & 57344) | (i2113 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f3, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z11;
                modifier4 = modifier7;
                paddingValues3 = paddingValues2;
                flingBehavior3 = flingBehavior2;
                z8 = z6;
                f6 = f5;
                f7 = fM23553h2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6453b(Composer composer3, int i30) {
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridState, orientation, lazyGridStaggeredGridSlotsProvider, modifier4, paddingValues3, z7, flingBehavior3, z8, f6, f7, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6453b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            i11 = i5 & 128;
            if (i11 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            i13 = i5 & 256;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((i5 & 1024) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i2114 = i20 & 14;
                Function0 function0M6449a4 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2114);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                    objMo14909L = compositionScopedCoroutineScopeCanceller4;
                }
                int i2115 = i20 >> 6;
                int i2116 = i2115 & 7168;
                int i2117 = i20 >> 9;
                int i2118 = i20;
                boolean z12 = z4;
                Modifier modifier8 = modifier3;
                Function2 function2M6518f4 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a4, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i2115 & 896) | i2114 | i2116 | ((i20 << 9) & 57344) | (i2117 & 458752) | (i2117 & 3670016) | ((i20 << 18) & 234881024));
                int i2119 = i2118 >> 12;
                int i21110 = i2118 >> 3;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M6449a4, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier8.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a4, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z12, composerMo14944y, (i2119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i2114), orientation, z6, z12, composerMo14944y, ((i2118 << 6) & 7168) | (i2117 & 57344) | (i2118 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i2114), lazyStaggeredGridState.getBeyondBoundsInfo(), z12, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i2116 | ((i2118 << 12) & 458752) | (3670016 & i21110)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z12, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i2119 & 7168) | ((i2118 << 3) & 1008) | (i21110 & 57344) | (i21110 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f4, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z12;
                modifier4 = modifier8;
                paddingValues3 = paddingValues2;
                flingBehavior3 = flingBehavior2;
                z8 = z6;
                f6 = f5;
                f7 = fM23553h2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                } else {
                    if (i22 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    } else {
                        paddingValuesM5383a = paddingValues;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i5 & 64) != 0) {
                        flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        flingBehaviorM4722a = flingBehavior;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i13 != 0) {
                        i19 = 0;
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        i19 = 0;
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        fM23553h2 = C1840Dp.m23553h(i19);
                    } else {
                        fM23553h2 = f4;
                    }
                    z6 = z5;
                    paddingValues2 = paddingValuesM5383a;
                    flingBehavior2 = flingBehaviorM4722a;
                    f5 = fM23553h;
                    i20 = i6;
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
                }
                int i21111 = i20 & 14;
                Function0 function0M6449a5 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111);
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                    objMo14909L = compositionScopedCoroutineScopeCanceller5;
                }
                int i21112 = i20 >> 6;
                int i21113 = i21112 & 7168;
                int i21114 = i20 >> 9;
                int i21115 = i20;
                boolean z13 = z4;
                Modifier modifier9 = modifier3;
                Function2 function2M6518f5 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a5, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i21112 & 896) | i21111 | i21113 | ((i20 << 9) & 57344) | (i21114 & 458752) | (i21114 & 3670016) | ((i20 << 18) & 234881024));
                int i21116 = i21115 >> 12;
                int i21117 = i21115 >> 3;
                composer2 = composerMo14944y;
                LazyLayoutKt.m6267b(function0M6449a5, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier9.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a5, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z13, composerMo14944y, (i21116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21111), orientation, z6, z13, composerMo14944y, ((i21115 << 6) & 7168) | (i21114 & 57344) | (i21115 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i21111), lazyStaggeredGridState.getBeyondBoundsInfo(), z13, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i21113 | ((i21115 << 12) & 458752) | (3670016 & i21117)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z13, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i21116 & 7168) | ((i21115 << 3) & 1008) | (i21117 & 57344) | (i21117 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f5, composer2, 0, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z13;
                modifier4 = modifier9;
                paddingValues3 = paddingValues2;
                flingBehavior3 = flingBehavior2;
                z8 = z6;
                f6 = f5;
                f7 = fM23553h2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6453b(Composer composer3, int i30) {
                        LazyStaggeredGridKt.m6452a(lazyStaggeredGridState, orientation, lazyGridStaggeredGridSlotsProvider, modifier4, paddingValues3, z7, flingBehavior3, z8, f6, f7, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m6453b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14938s(z2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i6 |= i10;
        }
        if ((i3 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i6 |= i21;
        }
        i11 = i5 & 128;
        if (i11 != 0) {
            i6 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14938s(z3)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i6 |= i12;
        }
        i13 = i5 & 256;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i6 |= i14;
        }
        i15 = i5 & 512;
        if (i15 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i16;
        }
        if ((i5 & 1024) != 0) {
            i17 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i4 | i18;
        } else {
            i17 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i5 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i13 != 0) {
                    i19 = 0;
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    i19 = 0;
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    fM23553h2 = C1840Dp.m23553h(i19);
                } else {
                    fM23553h2 = f4;
                }
                z6 = z5;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                f5 = fM23553h;
                i20 = i6;
                modifier3 = modifier2;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i5 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i13 != 0) {
                    i19 = 0;
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    i19 = 0;
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    fM23553h2 = C1840Dp.m23553h(i19);
                } else {
                    fM23553h2 = f4;
                }
                z6 = z5;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                f5 = fM23553h;
                i20 = i6;
                modifier3 = modifier2;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
            }
            int i21118 = i20 & 14;
            Function0 function0M6449a6 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21118);
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                objMo14909L = compositionScopedCoroutineScopeCanceller6;
            }
            int i21119 = i20 >> 6;
            int i211110 = i21119 & 7168;
            int i211111 = i20 >> 9;
            int i211112 = i20;
            boolean z14 = z4;
            Modifier modifier10 = modifier3;
            Function2 function2M6518f6 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a6, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i21119 & 896) | i21118 | i211110 | ((i20 << 9) & 57344) | (i211111 & 458752) | (i211111 & 3670016) | ((i20 << 18) & 234881024));
            int i211113 = i211112 >> 12;
            int i211114 = i211112 >> 3;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M6449a6, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier10.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a6, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z14, composerMo14944y, (i211113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i21118), orientation, z6, z14, composerMo14944y, ((i211112 << 6) & 7168) | (i211111 & 57344) | (i211112 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i21118), lazyStaggeredGridState.getBeyondBoundsInfo(), z14, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i211110 | ((i211112 << 12) & 458752) | (3670016 & i211114)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z14, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i211113 & 7168) | ((i211112 << 3) & 1008) | (i211114 & 57344) | (i211114 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f6, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z14;
            modifier4 = modifier10;
            paddingValues3 = paddingValues2;
            flingBehavior3 = flingBehavior2;
            z8 = z6;
            f6 = f5;
            f7 = fM23553h2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i5 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i13 != 0) {
                    i19 = 0;
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    i19 = 0;
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    fM23553h2 = C1840Dp.m23553h(i19);
                } else {
                    fM23553h2 = f4;
                }
                z6 = z5;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                f5 = fM23553h;
                i20 = i6;
                modifier3 = modifier2;
            } else {
                if (i22 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                } else {
                    paddingValuesM5383a = paddingValues;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i5 & 64) != 0) {
                    flingBehaviorM4722a = ScrollableDefaults.f6780a.m4722a(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    flingBehaviorM4722a = flingBehavior;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i13 != 0) {
                    i19 = 0;
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    i19 = 0;
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    fM23553h2 = C1840Dp.m23553h(i19);
                } else {
                    fM23553h2 = f4;
                }
                z6 = z5;
                paddingValues2 = paddingValuesM5383a;
                flingBehavior2 = flingBehaviorM4722a;
                f5 = fM23553h;
                i20 = i6;
                modifier3 = modifier2;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(288295126, i20, i17, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)");
            }
            int i211115 = i20 & 14;
            Function0 function0M6449a7 = LazyStaggeredGridItemProviderKt.m6449a(lazyStaggeredGridState, function1, composerMo14944y, ((i17 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211115);
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                objMo14909L = compositionScopedCoroutineScopeCanceller7;
            }
            int i211116 = i20 >> 6;
            int i211117 = i211116 & 7168;
            int i211118 = i20 >> 9;
            int i211119 = i20;
            boolean z15 = z4;
            Modifier modifier11 = modifier3;
            Function2 function2M6518f7 = LazyStaggeredGridMeasurePolicyKt.m6518f(lazyStaggeredGridState, function0M6449a7, paddingValues2, z4, orientation, f5, fM23553h2, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope(), lazyGridStaggeredGridSlotsProvider, (GraphicsContext) composerMo14944y.mo14900C(CompositionLocalsKt.m21162h()), composerMo14944y, (i211116 & 896) | i211115 | i211117 | ((i20 << 9) & 57344) | (i211118 & 458752) | (i211118 & 3670016) | ((i20 << 18) & 234881024));
            int i2111110 = i211119 >> 12;
            int i2111111 = i211119 >> 3;
            composer2 = composerMo14944y;
            LazyLayoutKt.m6267b(function0M6449a7, ScrollingContainerKt.m4246a(LazyLayoutBeyondBoundsModifierLocalKt.m6159b(LazyLayoutSemanticsKt.m6318c(modifier11.mo2732j0(lazyStaggeredGridState.getRemeasurementModifier()).mo2732j0(lazyStaggeredGridState.getAwaitLayoutModifier()), function0M6449a7, LazyStaggeredGridSemanticsKt.m6562a(lazyStaggeredGridState, z15, composerMo14944y, (i2111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i211115), orientation, z6, z15, composerMo14944y, ((i211119 << 6) & 7168) | (i211118 & 57344) | (i211119 & 458752)), LazyStaggeredGridBeyondBoundsModifierKt.m6403a(lazyStaggeredGridState, composerMo14944y, i211115), lazyStaggeredGridState.getBeyondBoundsInfo(), z15, (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()), orientation, z6, composerMo14944y, (MutableVector.f25241f << 6) | i211117 | ((i211119 << 12) & 458752) | (3670016 & i2111111)).mo2732j0(lazyStaggeredGridState.getItemAnimator().getModifier()), lazyStaggeredGridState, orientation, z6, z15, flingBehavior2, lazyStaggeredGridState.getMutableInteractionSource(), null, composerMo14944y, (i2111110 & 7168) | ((i211119 << 3) & 1008) | (i2111111 & 57344) | (i2111111 & 458752), 64), lazyStaggeredGridState.getPrefetchState(), function2M6518f7, composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z15;
            modifier4 = modifier11;
            paddingValues3 = paddingValues2;
            flingBehavior3 = flingBehavior2;
            z8 = z6;
            f6 = f5;
            f7 = fM23553h2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6453b(Composer composer3, int i30) {
                    LazyStaggeredGridKt.m6452a(lazyStaggeredGridState, orientation, lazyGridStaggeredGridSlotsProvider, modifier4, paddingValues3, z7, flingBehavior3, z8, f6, f7, function1, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6453b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
