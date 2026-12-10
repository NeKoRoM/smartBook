package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.core.AbstractC0566l;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.ParentDataModifier;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002CDB'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u0011*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R1\u00100\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R,\u00107\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b02018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\r\u001a\u00020\u000b8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b?\u0010-R\u0014\u0010A\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010@R\u0014\u0010B\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G²\u0006\u0014\u0010F\u001a\u00020E\"\u0004\b\u0000\u0010\u00018\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "Landroidx/compose/animation/core/Transition;", "transition", "Landroidx/compose/ui/Alignment;", "contentAlignment", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/unit/IntSize;", "fullSize", "currentSize", "Landroidx/compose/ui/unit/IntOffset;", "g", "(JJ)J", "Landroidx/compose/animation/ContentTransform;", "Landroidx/compose/animation/SizeTransform;", "sizeTransform", "c", "(Landroidx/compose/animation/ContentTransform;Landroidx/compose/animation/SizeTransform;)Landroidx/compose/animation/ContentTransform;", "contentTransform", "Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/animation/ContentTransform;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "a", "Landroidx/compose/animation/core/Transition;", "o", "()Landroidx/compose/animation/core/Transition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Alignment;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/Alignment;", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/Alignment;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection$animation_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "r", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "m", "()J", "s", "(J)V", "measuredSize", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/runtime/State;", "e", "Landroidx/collection/MutableScatterMap;", C13832nb.f102296q, "()Landroidx/collection/MutableScatterMap;", "targetSizeMap", "f", "Landroidx/compose/runtime/State;", "getAnimatedSize$animation_release", "()Landroidx/compose/runtime/State;", TtmlNode.TAG_P, "(Landroidx/compose/runtime/State;)V", "animatedSize", "l", "()Ljava/lang/Object;", "initialState", "targetState", "ChildData", "SizeModifier", "", "shouldAnimateSize", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnimatedContentTransitionScopeImpl<S> implements AnimatedContentTransitionScope<S> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Transition transition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Alignment contentAlignment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState measuredSize = SnapshotStateKt__SnapshotStateKt.m15856e(IntSize.m23632b(IntSize.INSTANCE.m23641a()), null, 2, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableScatterMap targetSizeMap = ScatterMapKt.m2608d();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private State animatedSize;

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u0005¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData;", "Landroidx/compose/ui/layout/ParentDataModifier;", "", "isTarget", "<init>", "(Z)V", "Landroidx/compose/ui/unit/Density;", "", "parentData", "x", "(Landroidx/compose/ui/unit/Density;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "a", "()Z", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class ChildData implements ParentDataModifier {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final MutableState isTarget;

        public ChildData(boolean z2) {
            this.isTarget = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.valueOf(z2), null, 2, null);
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: X */
        public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
            return AbstractC1436b.m17024b(this, obj, function2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m2729a() {
            return ((Boolean) this.isTarget.getValue()).booleanValue();
        }

        /* JADX INFO: renamed from: b */
        public final void m2730b(boolean z2) {
            this.isTarget.setValue(Boolean.valueOf(z2));
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: c0 */
        public /* synthetic */ boolean mo2731c0(Function1 function1) {
            return AbstractC1436b.m17023a(this, function1);
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: j0 */
        public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
            return AbstractC1435a.m16988a(this, modifier);
        }

        @Override // androidx.compose.p005ui.layout.ParentDataModifier
        /* JADX INFO: renamed from: x */
        public Object mo2733x(Density density, Object obj) {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R-\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifier;", "Landroidx/compose/animation/LayoutModifierWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "Landroidx/compose/animation/core/Transition;", "sizeAnimation", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/SizeTransform;", "sizeTransform", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/runtime/State;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "getSizeAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "c", "Landroidx/compose/runtime/State;", "a", "()Landroidx/compose/runtime/State;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    final class SizeModifier extends LayoutModifierWithPassThroughIntrinsics {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Transition.DeferredAnimation sizeAnimation;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final State sizeTransform;

        public SizeModifier(Transition.DeferredAnimation deferredAnimation, State state) {
            this.sizeAnimation = deferredAnimation;
            this.sizeTransform = state;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final State getSizeTransform() {
            return this.sizeTransform;
        }

        @Override // androidx.compose.p005ui.layout.LayoutModifier
        /* JADX INFO: renamed from: m */
        public MeasureResult mo2735m(MeasureScope measureScope, Measurable measurable, long j3) {
            final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
            Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = AnimatedContentTransitionScopeImpl.this;
            Function1<Transition.Segment<S>, FiniteAnimationSpec<IntSize>> function1 = new Function1<Transition.Segment<S>, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                    FiniteAnimationSpec finiteAnimationSpecMo3147c;
                    State state = (State) animatedContentTransitionScopeImpl.getTargetSizeMap().m2595d(segment.getInitialState());
                    long packedValue = state != null ? ((IntSize) state.getValue()).getPackedValue() : IntSize.INSTANCE.m23641a();
                    State state2 = (State) animatedContentTransitionScopeImpl.getTargetSizeMap().m2595d(segment.getTargetState());
                    long packedValue2 = state2 != null ? ((IntSize) state2.getValue()).getPackedValue() : IntSize.INSTANCE.m23641a();
                    SizeTransform sizeTransform = (SizeTransform) this.getSizeTransform().getValue();
                    return (sizeTransform == null || (finiteAnimationSpecMo3147c = sizeTransform.mo3147c(packedValue, packedValue2)) == null) ? AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null) : finiteAnimationSpecMo3147c;
                }
            };
            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2 = AnimatedContentTransitionScopeImpl.this;
            State stateM3619a = deferredAnimation.m3619a(function1, new Function1<S, IntSize>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final long m2738b(Object obj) {
                    State state = (State) animatedContentTransitionScopeImpl2.getTargetSizeMap().m2595d(obj);
                    return state != null ? ((IntSize) state.getValue()).getPackedValue() : IntSize.INSTANCE.m23641a();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return IntSize.m23632b(m2738b(obj));
                }
            });
            AnimatedContentTransitionScopeImpl.this.m2724p(stateM3619a);
            final long jM23642a = measureScope.mo6277V0() ? IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight()) : ((IntSize) stateM3619a.getValue()).getPackedValue();
            int iM23637g = IntSize.m23637g(jM23642a);
            int iM23636f = IntSize.m23636f(jM23642a);
            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = AnimatedContentTransitionScopeImpl.this;
            return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2736b(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.m19799k(placementScope, placeableMo19637f0, animatedContentTransitionScopeImpl3.getContentAlignment().mo16908a(IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight()), jM23642a, LayoutDirection.Ltr), 0.0f, 2, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2736b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
    }

    public AnimatedContentTransitionScopeImpl(Transition transition, Alignment alignment, LayoutDirection layoutDirection) {
        this.transition = transition;
        this.contentAlignment = alignment;
        this.layoutDirection = layoutDirection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final long m2712g(long fullSize, long currentSize) {
        return getContentAlignment().mo16908a(fullSize, currentSize, LayoutDirection.Ltr);
    }

    /* JADX INFO: renamed from: i */
    private static final boolean m2713i(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: j */
    private static final void m2714j(MutableState mutableState, boolean z2) {
        mutableState.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final long m2715l() {
        State state = this.animatedSize;
        return state != null ? ((IntSize) state.getValue()).getPackedValue() : m2721m();
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean mo2716a(Object obj, Object obj2) {
        return AbstractC0566l.m3759a(this, obj, obj2);
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    /* JADX INFO: renamed from: b */
    public Object getTargetState() {
        return this.transition.m3610o().getTargetState();
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    /* JADX INFO: renamed from: c */
    public ContentTransform mo2701c(ContentTransform contentTransform, SizeTransform sizeTransform) {
        contentTransform.m2822e(sizeTransform);
        return contentTransform;
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    /* JADX INFO: renamed from: d */
    public Object getInitialState() {
        return this.transition.m3610o().getInitialState();
    }

    /* JADX INFO: renamed from: h */
    public final Modifier m2719h(ContentTransform contentTransform, Composer composer, int i3) {
        Modifier modifier;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(93755870, i3, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:573)");
        }
        boolean zMo14935p = composer.mo14935p(this);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        State stateM15832o = SnapshotStateKt.m15832o(contentTransform.getSizeTransform(), composer, 0);
        if (Intrinsics.m151739e(this.transition.m3604i(), this.transition.m3612q())) {
            m2714j(mutableState, false);
        } else if (stateM15832o.getValue() != null) {
            m2714j(mutableState, true);
        }
        if (m2713i(mutableState)) {
            composer.mo14936q(249037309);
            Transition.DeferredAnimation deferredAnimationM3660c = androidx.compose.animation.core.TransitionKt.m3660c(this.transition, VectorConvertersKt.m3695h(IntSize.INSTANCE), null, composer, 0, 2);
            boolean zMo14935p2 = composer.mo14935p(deferredAnimationM3660c);
            Object objMo14909L2 = composer.mo14909L();
            if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                SizeTransform sizeTransform = (SizeTransform) stateM15832o.getValue();
                objMo14909L2 = ((sizeTransform == null || sizeTransform.getClip()) ? ClipKt.m17132b(Modifier.INSTANCE) : Modifier.INSTANCE).mo2732j0(new SizeModifier(deferredAnimationM3660c, stateM15832o));
                composer.mo14902E(objMo14909L2);
            }
            modifier = (Modifier) objMo14909L2;
            composer.mo14933n();
        } else {
            composer.mo14936q(249353726);
            composer.mo14933n();
            this.animatedSize = null;
            modifier = Modifier.INSTANCE;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return modifier;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public Alignment getContentAlignment() {
        return this.contentAlignment;
    }

    /* JADX INFO: renamed from: m */
    public final long m2721m() {
        return ((IntSize) this.measuredSize.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final MutableScatterMap getTargetSizeMap() {
        return this.targetSizeMap;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Transition getTransition() {
        return this.transition;
    }

    /* JADX INFO: renamed from: p */
    public final void m2724p(State state) {
        this.animatedSize = state;
    }

    /* JADX INFO: renamed from: q */
    public void m2725q(Alignment alignment) {
        this.contentAlignment = alignment;
    }

    /* JADX INFO: renamed from: r */
    public final void m2726r(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
    }

    /* JADX INFO: renamed from: s */
    public final void m2727s(long j3) {
        this.measuredSize.setValue(IntSize.m23632b(j3));
    }
}
