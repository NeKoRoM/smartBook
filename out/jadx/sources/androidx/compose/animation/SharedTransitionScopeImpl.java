package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.OutlineKt;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LookaheadScope;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalSharedTransitionApi
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001TB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJO\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010\"\u001a\u00020!*\u00020!H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001aH\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001aH\u0000¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b0\u0010/R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R+\u0010<\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00118V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010I\u001a\u00020!8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b.\u0010E\u001a\u0004\bB\u0010F\"\u0004\bG\u0010HR$\u0010L\u001a\u0004\u0018\u00010!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010E\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020,0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010NR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000b0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010QR\u0014\u0010S\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010F¨\u0006U"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScopeImpl;", "Landroidx/compose/animation/SharedTransitionScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "lookaheadScope", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Landroidx/compose/ui/layout/LookaheadScope;Lkotlinx/coroutines/CoroutineScope;)V", "", "s", "()V", "Landroidx/compose/animation/SharedElement;", "sharedElement", "Landroidx/compose/animation/BoundsAnimation;", "boundsAnimation", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "placeHolderSize", "", "renderOnlyWhenVisible", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "sharedContentState", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "clipInOverlayDuringTransition", "", "zIndexInOverlay", "renderInOverlayDuringTransition", "Landroidx/compose/animation/SharedElementInternalState;", "l", "(Landroidx/compose/animation/SharedElement;Landroidx/compose/animation/BoundsAnimation;Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;ZLandroidx/compose/animation/SharedTransitionScope$SharedContentState;Landroidx/compose/animation/SharedTransitionScope$OverlayClip;FZLandroidx/compose/runtime/Composer;I)Landroidx/compose/animation/SharedElementInternalState;", "", C14170v8.h.f104159W, "r", "(Ljava/lang/Object;)Landroidx/compose/animation/SharedElement;", "Landroidx/compose/ui/layout/LayoutCoordinates;", C13832nb.f102296q, "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "scope", "e", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "sharedElementState", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/animation/SharedElementInternalState;)V", "j", "Landroidx/compose/animation/LayerRenderer;", "renderer", "h", "(Landroidx/compose/animation/LayerRenderer;)V", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "m", "()Z", CampaignEx.JSON_KEY_AD_Q, "(Z)V", "isTransitionActive", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "observeAnimatingBlock", "Lkotlin/Function1;", "g", "Lkotlin/jvm/functions/Function1;", "updateTransitionActiveness", "Landroidx/compose/ui/layout/LayoutCoordinates;", "()Landroidx/compose/ui/layout/LayoutCoordinates;", TtmlNode.TAG_P, "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "root", "getNullableLookaheadRoot$animation_release", "o", "nullableLookaheadRoot", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "renderers", "Landroidx/collection/MutableScatterMap;", "Landroidx/collection/MutableScatterMap;", "sharedElements", "lookaheadRoot", "ShapeBasedClip", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class SharedTransitionScopeImpl implements SharedTransitionScope, LookaheadScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ LookaheadScope f4649c;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public LayoutCoordinates root;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private LayoutCoordinates nullableLookaheadRoot;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState isTransitionActive = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function0 observeAnimatingBlock = new Function0<Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$observeAnimatingBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168104invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168104invoke() {
            MutableScatterMap mutableScatterMap = this.f4659g.sharedElements;
            Object[] objArr = mutableScatterMap.keys;
            Object[] objArr2 = mutableScatterMap.values;
            long[] jArr = mutableScatterMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            if (((SharedElement) objArr2[i6]).m3035l()) {
                                return;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        return;
                    }
                }
                if (i3 == length) {
                    return;
                } else {
                    i3++;
                }
            }
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 updateTransitionActiveness = new Function1<SharedTransitionScope, Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$updateTransitionActiveness$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m3108b(SharedTransitionScope sharedTransitionScope) {
            this.f4683g.m3091s();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m3108b((SharedTransitionScope) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SnapshotStateList renderers = SnapshotStateKt.m15823f();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableScatterMap sharedElements = new MutableScatterMap(0, 1, null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScopeImpl$ShapeBasedClip;", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "state", "Landroidx/compose/ui/geometry/Rect;", "bounds", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/graphics/Path;", "a", "(Landroidx/compose/animation/SharedTransitionScope$SharedContentState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/ui/graphics/Shape;", "getClipShape", "()Landroidx/compose/ui/graphics/Shape;", "clipShape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/Path;", "path", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class ShapeBasedClip implements SharedTransitionScope.OverlayClip {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Shape clipShape;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Path path;

        @Override // androidx.compose.animation.SharedTransitionScope.OverlayClip
        /* JADX INFO: renamed from: a */
        public Path mo3075a(SharedTransitionScope.SharedContentState state, Rect bounds, LayoutDirection layoutDirection, Density density) {
            this.path.reset();
            OutlineKt.m18019a(this.path, this.clipShape.mo3980a(bounds.m17498q(), layoutDirection, density));
            this.path.mo17662g(bounds.m17501t());
            return this.path;
        }
    }

    public SharedTransitionScopeImpl(LookaheadScope lookaheadScope, CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
        this.f4649c = lookaheadScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final SharedElementInternalState m3088l(SharedElement sharedElement, BoundsAnimation boundsAnimation, SharedTransitionScope.PlaceHolderSize placeHolderSize, boolean z2, SharedTransitionScope.SharedContentState sharedContentState, SharedTransitionScope.OverlayClip overlayClip, float f3, boolean z3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2066772852, i3, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1032)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            SharedElementInternalState sharedElementInternalState = new SharedElementInternalState(sharedElement, boundsAnimation, placeHolderSize, z2, overlayClip, z3, sharedContentState, f3);
            composer.mo14902E(sharedElementInternalState);
            objMo14909L = sharedElementInternalState;
        }
        SharedElementInternalState sharedElementInternalState2 = (SharedElementInternalState) objMo14909L;
        sharedContentState.m3083g(sharedElementInternalState2);
        sharedElementInternalState2.m3047D(sharedElement);
        sharedElementInternalState2.m3046C(z2);
        sharedElementInternalState2.m3067u(boundsAnimation);
        sharedElementInternalState2.m3044A(placeHolderSize);
        sharedElementInternalState2.m3071y(overlayClip);
        sharedElementInternalState2.m3049F(f3);
        sharedElementInternalState2.m3045B(z3);
        sharedElementInternalState2.m3048E(sharedContentState);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return sharedElementInternalState2;
    }

    /* JADX INFO: renamed from: q */
    private void m3089q(boolean z2) {
        this.isTransitionActive.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final SharedElement m3090r(Object key) {
        SharedElement sharedElement = (SharedElement) this.sharedElements.m2595d(key);
        if (sharedElement != null) {
            return sharedElement;
        }
        SharedElement sharedElement2 = new SharedElement(key, this);
        this.sharedElements.m2516u(key, sharedElement2);
        return sharedElement2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0018->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0 A[LOOP:2: B:26:0x006d->B:36:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3 A[EDGE_INSN: B:63:0x00a3->B:37:0x00a3 BREAK  A[LOOP:2: B:26:0x006d->B:36:0x00a0], SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    public final void m3091s() {
        boolean z2;
        MutableScatterMap mutableScatterMap = this.sharedElements;
        Object[] objArr = mutableScatterMap.keys;
        Object[] objArr2 = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            z2 = false;
            break;
        }
        int i3 = 0;
        loop0: while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((j3 & 255) < 128) {
                        int i6 = (i3 << 3) + i5;
                        Object obj = objArr[i6];
                        if (((SharedElement) objArr2[i6]).m3035l()) {
                            z2 = true;
                            break loop0;
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 == 8) {
                    if (i3 == length) {
                        i3++;
                    }
                }
                z2 = false;
                break;
            }
            if (i3 == length) {
                z2 = false;
                break;
            }
            i3++;
        }
        if (z2 != mo3074m()) {
            m3089q(z2);
            if (!z2) {
                MutableScatterMap mutableScatterMap2 = this.sharedElements;
                Object[] objArr3 = mutableScatterMap2.keys;
                Object[] objArr4 = mutableScatterMap2.values;
                long[] jArr2 = mutableScatterMap2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j4 = jArr2[i7];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i7 != length2) {
                                break;
                                break;
                            }
                            i7++;
                        } else {
                            int i8 = 8 - ((~(i7 - length2)) >>> 31);
                            for (int i9 = 0; i9 < i8; i9++) {
                                if ((j4 & 255) < 128) {
                                    int i10 = (i7 << 3) + i9;
                                    Object obj2 = objArr3[i10];
                                    ((SharedElement) objArr4[i10]).m3037n();
                                }
                                j4 >>= 8;
                            }
                            if (i8 != 8) {
                                break;
                            } else if (i7 != length2) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
            }
        }
        MutableScatterMap mutableScatterMap3 = this.sharedElements;
        Object[] objArr5 = mutableScatterMap3.keys;
        Object[] objArr6 = mutableScatterMap3.values;
        long[] jArr3 = mutableScatterMap3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i11 = 0;
            while (true) {
                long j5 = jArr3[i11];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length3)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j5 & 255) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj3 = objArr5[i14];
                            ((SharedElement) objArr6[i14]).m3040s();
                        }
                        j5 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length3) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        SharedTransitionScopeKt.m3115g().m16834o(this, this.updateTransitionActiveness, this.observeAnimatingBlock);
    }

    /* JADX INFO: renamed from: e */
    public final void m3092e(ContentDrawScope scope) {
        SnapshotStateList snapshotStateList = this.renderers;
        if (snapshotStateList.size() > 1) {
            CollectionsKt.m151059D(snapshotStateList, new Comparator() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$drawInOverlay$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    LayerRenderer layerRenderer = (LayerRenderer) obj;
                    LayerRenderer layerRenderer2 = (LayerRenderer) obj2;
                    return ComparisonsKt.m151394d(Float.valueOf((layerRenderer.mo2953a() == 0.0f && (layerRenderer instanceof SharedElementInternalState) && ((SharedElementInternalState) layerRenderer).getParentState() == null) ? -1.0f : layerRenderer.mo2953a()), Float.valueOf((layerRenderer2.mo2953a() == 0.0f && (layerRenderer2 instanceof SharedElementInternalState) && ((SharedElementInternalState) layerRenderer2).getParentState() == null) ? -1.0f : layerRenderer2.mo2953a()));
                }
            });
        }
        SnapshotStateList snapshotStateList2 = this.renderers;
        int size = snapshotStateList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((LayerRenderer) snapshotStateList2.get(i3)).mo2954e(scope);
        }
    }

    /* JADX INFO: renamed from: f */
    public final LayoutCoordinates m3093f() {
        LayoutCoordinates layoutCoordinates = this.nullableLookaheadRoot;
        if (layoutCoordinates != null) {
            return layoutCoordinates;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    /* JADX INFO: renamed from: g */
    public final LayoutCoordinates m3094g() {
        LayoutCoordinates layoutCoordinates = this.root;
        if (layoutCoordinates != null) {
            return layoutCoordinates;
        }
        Intrinsics.m151734B("root");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m3095h(LayerRenderer renderer) {
        this.renderers.add(renderer);
    }

    /* JADX INFO: renamed from: i */
    public final void m3096i(LayerRenderer renderer) {
        this.renderers.remove(renderer);
    }

    /* JADX INFO: renamed from: j */
    public final void m3097j(SharedElementInternalState sharedElementState) {
        SharedElement sharedElementM3063p = sharedElementState.m3063p();
        sharedElementM3063p.m3027b(sharedElementState);
        this.updateTransitionActiveness.invoke(this);
        SharedTransitionScopeKt.m3115g().m16834o(sharedElementM3063p.getScope(), this.updateTransitionActiveness, this.observeAnimatingBlock);
        Iterator<T> it = this.renderers.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            LayerRenderer layerRenderer = (LayerRenderer) it.next();
            SharedElementInternalState sharedElementInternalState = layerRenderer instanceof SharedElementInternalState ? (SharedElementInternalState) layerRenderer : null;
            if (Intrinsics.m151739e(sharedElementInternalState != null ? sharedElementInternalState.m3063p() : null, sharedElementState.m3063p())) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == this.renderers.size() - 1 || i3 == -1) {
            this.renderers.add(sharedElementState);
        } else {
            this.renderers.add(i3 + 1, sharedElementState);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3098k(SharedElementInternalState sharedElementState) {
        SharedElement sharedElementM3063p = sharedElementState.m3063p();
        sharedElementM3063p.m3038o(sharedElementState);
        this.updateTransitionActiveness.invoke(this);
        SharedTransitionScopeKt.m3115g().m16834o(sharedElementM3063p.getScope(), this.updateTransitionActiveness, this.observeAnimatingBlock);
        this.renderers.remove(sharedElementState);
        if (sharedElementM3063p.getStates().isEmpty()) {
            BuildersKt__Builders_commonKt.m158294d(sharedElementM3063p.getScope().coroutineScope, null, null, new SharedTransitionScopeImpl$onStateRemoved$1$1(sharedElementM3063p, null), 3, null);
        }
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    /* JADX INFO: renamed from: m */
    public boolean mo3074m() {
        return ((Boolean) this.isTransitionActive.getValue()).booleanValue();
    }

    @Override // androidx.compose.p005ui.layout.LookaheadScope
    /* JADX INFO: renamed from: n */
    public LayoutCoordinates mo3099n(LayoutCoordinates layoutCoordinates) {
        return this.f4649c.mo3099n(layoutCoordinates);
    }

    /* JADX INFO: renamed from: o */
    public final void m3100o(LayoutCoordinates layoutCoordinates) {
        this.nullableLookaheadRoot = layoutCoordinates;
    }

    /* JADX INFO: renamed from: p */
    public final void m3101p(LayoutCoordinates layoutCoordinates) {
        this.root = layoutCoordinates;
    }
}
