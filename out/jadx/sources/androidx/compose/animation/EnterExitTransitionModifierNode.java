package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001aJ&\u0010%\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J \u0010'\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b'\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\b\u0012\u0010H\"\u0004\bI\u0010JR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001c\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bT\u0010UR*\u0010[\u001a\u00020\"2\u0006\u0010W\u001a\u00020\"8\u0002@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bX\u0010U\"\u0004\bY\u0010ZR$\u0010c\u001a\u0004\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR4\u0010l\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060f0d¢\u0006\u0002\bg8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR4\u0010o\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0f0d¢\u0006\u0002\bg8\u0006¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bn\u0010kR\u0013\u0010q\u001a\u0004\u0018\u00010\\8F¢\u0006\u0006\u001a\u0004\bp\u0010`\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006r"}, m150671d2 = {"Landroidx/compose/animation/EnterExitTransitionModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "transition", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "sizeAnimation", "Landroidx/compose/ui/unit/IntOffset;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/EnterTransition;", "enter", "Landroidx/compose/animation/ExitTransition;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "graphicsLayerBlock", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "targetState", "fullSize", "D2", "(Landroidx/compose/animation/EnterExitState;J)J", "", "b2", "()V", "F2", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "E2", TtmlNode.TAG_P, "Landroidx/compose/animation/core/Transition;", "getTransition", "()Landroidx/compose/animation/core/Transition;", "C2", "(Landroidx/compose/animation/core/Transition;)V", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "getSizeAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "A2", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", "r", "getOffsetAnimation", "z2", "s", "getSlideAnimation", "B2", "t", "Landroidx/compose/animation/EnterTransition;", "s2", "()Landroidx/compose/animation/EnterTransition;", "v2", "(Landroidx/compose/animation/EnterTransition;)V", "u", "Landroidx/compose/animation/ExitTransition;", "t2", "()Landroidx/compose/animation/ExitTransition;", "w2", "(Landroidx/compose/animation/ExitTransition;)V", "v", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "u2", "(Lkotlin/jvm/functions/Function0;)V", "w", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "getGraphicsLayerBlock", "()Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "x2", "(Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;)V", "x", "Z", "lookaheadConstraintsAvailable", "y", "J", "lookaheadSize", "value", "z", "y2", "(J)V", "lookaheadConstraints", "Landroidx/compose/ui/Alignment;", "A", "Landroidx/compose/ui/Alignment;", "getCurrentAlignment", "()Landroidx/compose/ui/Alignment;", "setCurrentAlignment", "(Landroidx/compose/ui/Alignment;)V", "currentAlignment", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "B", "Lkotlin/jvm/functions/Function1;", "getSizeTransitionSpec", "()Lkotlin/jvm/functions/Function1;", "sizeTransitionSpec", "C", "getSlideSpec", "slideSpec", "r2", "alignment", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class EnterExitTransitionModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Alignment currentAlignment;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Transition transition;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Transition.DeferredAnimation sizeAnimation;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Transition.DeferredAnimation offsetAnimation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Transition.DeferredAnimation slideAnimation;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private EnterTransition enter;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private ExitTransition exit;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Function0 isEnabled;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private GraphicsLayerBlockForEnterExit graphicsLayerBlock;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private long lookaheadSize = AnimationModifierKt.m2790c();

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private long lookaheadConstraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Function1 sizeTransitionSpec = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FiniteAnimationSpec invoke(Transition.Segment segment) {
            EnterExitState enterExitState = EnterExitState.PreEnter;
            EnterExitState enterExitState2 = EnterExitState.Visible;
            FiniteAnimationSpec animationSpec = null;
            if (segment.mo2716a(enterExitState, enterExitState2)) {
                ChangeSize changeSize = this.f4562g.getEnter().getData().getChangeSize();
                if (changeSize != null) {
                    animationSpec = changeSize.getAnimationSpec();
                }
            } else if (segment.mo2716a(enterExitState2, EnterExitState.PostExit)) {
                ChangeSize changeSize2 = this.f4562g.getExit().getData().getChangeSize();
                if (changeSize2 != null) {
                    animationSpec = changeSize2.getAnimationSpec();
                }
            } else {
                animationSpec = EnterExitTransitionKt.f4492d;
            }
            return animationSpec == null ? EnterExitTransitionKt.f4492d : animationSpec;
        }
    };

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Function1 slideSpec = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FiniteAnimationSpec invoke(Transition.Segment segment) {
            FiniteAnimationSpec animationSpec;
            FiniteAnimationSpec animationSpec2;
            EnterExitState enterExitState = EnterExitState.PreEnter;
            EnterExitState enterExitState2 = EnterExitState.Visible;
            if (segment.mo2716a(enterExitState, enterExitState2)) {
                Slide slide = this.f4563g.getEnter().getData().getSlide();
                return (slide == null || (animationSpec2 = slide.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4491c : animationSpec2;
            }
            if (!segment.mo2716a(enterExitState2, EnterExitState.PostExit)) {
                return EnterExitTransitionKt.f4491c;
            }
            Slide slide2 = this.f4563g.getExit().getData().getSlide();
            return (slide2 == null || (animationSpec = slide2.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4491c : animationSpec;
        }
    };

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4548a;

        static {
            int[] iArr = new int[EnterExitState.values().length];
            try {
                iArr[EnterExitState.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnterExitState.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnterExitState.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4548a = iArr;
        }
    }

    public EnterExitTransitionModifierNode(Transition transition, Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition.DeferredAnimation deferredAnimation3, EnterTransition enterTransition, ExitTransition exitTransition, Function0 function0, GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.transition = transition;
        this.sizeAnimation = deferredAnimation;
        this.offsetAnimation = deferredAnimation2;
        this.slideAnimation = deferredAnimation3;
        this.enter = enterTransition;
        this.exit = exitTransition;
        this.isEnabled = function0;
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
    }

    /* JADX INFO: renamed from: y2 */
    private final void m2907y2(long j3) {
        this.lookaheadConstraintsAvailable = true;
        this.lookaheadConstraints = j3;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m2908A2(Transition.DeferredAnimation deferredAnimation) {
        this.sizeAnimation = deferredAnimation;
    }

    /* JADX INFO: renamed from: B2 */
    public final void m2909B2(Transition.DeferredAnimation deferredAnimation) {
        this.slideAnimation = deferredAnimation;
    }

    /* JADX INFO: renamed from: C2 */
    public final void m2910C2(Transition transition) {
        this.transition = transition;
    }

    /* JADX INFO: renamed from: D2 */
    public final long m2911D2(EnterExitState targetState, long fullSize) {
        Function1 size;
        Function1 size2;
        int i3 = WhenMappings.f4548a[targetState.ordinal()];
        if (i3 == 1) {
            return fullSize;
        }
        if (i3 == 2) {
            ChangeSize changeSize = this.enter.getData().getChangeSize();
            return (changeSize == null || (size = changeSize.getSize()) == null) ? fullSize : ((IntSize) size.invoke(IntSize.m23632b(fullSize))).getPackedValue();
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ChangeSize changeSize2 = this.exit.getData().getChangeSize();
        return (changeSize2 == null || (size2 = changeSize2.getSize()) == null) ? fullSize : ((IntSize) size2.invoke(IntSize.m23632b(fullSize))).getPackedValue();
    }

    /* JADX INFO: renamed from: E2 */
    public final long m2912E2(EnterExitState targetState, long fullSize) {
        Function1 slideOffset;
        Function1 slideOffset2;
        Slide slide = this.enter.getData().getSlide();
        long jM23609a = (slide == null || (slideOffset2 = slide.getSlideOffset()) == null) ? IntOffset.INSTANCE.m23609a() : ((IntOffset) slideOffset2.invoke(IntSize.m23632b(fullSize))).getPackedValue();
        Slide slide2 = this.exit.getData().getSlide();
        long jM23609a2 = (slide2 == null || (slideOffset = slide2.getSlideOffset()) == null) ? IntOffset.INSTANCE.m23609a() : ((IntOffset) slideOffset.invoke(IntSize.m23632b(fullSize))).getPackedValue();
        int i3 = WhenMappings.f4548a[targetState.ordinal()];
        if (i3 == 1) {
            return IntOffset.INSTANCE.m23609a();
        }
        if (i3 == 2) {
            return jM23609a;
        }
        if (i3 == 3) {
            return jM23609a2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: F2 */
    public final long m2913F2(EnterExitState targetState, long fullSize) {
        int i3;
        if (this.currentAlignment != null && m2916r2() != null && !Intrinsics.m151739e(this.currentAlignment, m2916r2()) && (i3 = WhenMappings.f4548a[targetState.ordinal()]) != 1 && i3 != 2) {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ChangeSize changeSize = this.exit.getData().getChangeSize();
            if (changeSize == null) {
                return IntOffset.INSTANCE.m23609a();
            }
            long packedValue = ((IntSize) changeSize.getSize().invoke(IntSize.m23632b(fullSize))).getPackedValue();
            Alignment alignmentM2916r2 = m2916r2();
            Intrinsics.m151741g(alignmentM2916r2);
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            long jMo16908a = alignmentM2916r2.mo16908a(fullSize, packedValue, layoutDirection);
            Alignment alignment = this.currentAlignment;
            Intrinsics.m151741g(alignment);
            return IntOffset.m23604k(jMo16908a, alignment.mo16908a(fullSize, packedValue, layoutDirection));
        }
        return IntOffset.INSTANCE.m23609a();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        super.mo2914b2();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = AnimationModifierKt.m2790c();
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        State stateM3619a;
        State stateM3619a2;
        if (this.transition.m3604i() == this.transition.m3612q()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            Alignment alignmentM2916r2 = m2916r2();
            if (alignmentM2916r2 == null) {
                alignmentM2916r2 = Alignment.INSTANCE.m16923o();
            }
            this.currentAlignment = alignmentM2916r2;
        }
        if (measureScope.mo6277V0()) {
            final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
            long jM23642a = IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight());
            this.lookaheadSize = jM23642a;
            m2907y2(j3);
            return AbstractC1627e.m19872b(measureScope, IntSize.m23637g(jM23642a), IntSize.m23636f(jM23642a), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2924b(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2924b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            final Placeable placeableMo19637f1 = measurable.mo19637f0(j3);
            return AbstractC1627e.m19872b(measureScope, placeableMo19637f1.getWidth(), placeableMo19637f1.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$3$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2926b(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2926b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        final Function1 function1Init = this.graphicsLayerBlock.init();
        final Placeable placeableMo19637f2 = measurable.mo19637f0(j3);
        long jM23642a2 = IntSizeKt.m23642a(placeableMo19637f2.getWidth(), placeableMo19637f2.getHeight());
        final long j4 = AnimationModifierKt.m2791d(this.lookaheadSize) ? this.lookaheadSize : jM23642a2;
        Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
        State stateM3619a3 = deferredAnimation != null ? deferredAnimation.m3619a(this.sizeTransitionSpec, new Function1<EnterExitState, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2927b(EnterExitState enterExitState) {
                return this.f4555g.m2911D2(enterExitState, j4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntSize.m23632b(m2927b((EnterExitState) obj));
            }
        }) : null;
        if (stateM3619a3 != null) {
            jM23642a2 = ((IntSize) stateM3619a3.getValue()).getPackedValue();
        }
        long jM23535f = ConstraintsKt.m23535f(j3, jM23642a2);
        Transition.DeferredAnimation deferredAnimation2 = this.offsetAnimation;
        final long jM23609a = (deferredAnimation2 == null || (stateM3619a2 = deferredAnimation2.m3619a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                return EnterExitTransitionKt.f4491c;
            }
        }, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2929b(EnterExitState enterExitState) {
                return this.f4558g.m2913F2(enterExitState, j4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntOffset.m23595b(m2929b((EnterExitState) obj));
            }
        })) == null) ? IntOffset.INSTANCE.m23609a() : ((IntOffset) stateM3619a2.getValue()).getPackedValue();
        Transition.DeferredAnimation deferredAnimation3 = this.slideAnimation;
        long jM23609a2 = (deferredAnimation3 == null || (stateM3619a = deferredAnimation3.m3619a(this.slideSpec, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2930b(EnterExitState enterExitState) {
                return this.f4560g.m2912E2(enterExitState, j4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntOffset.m23595b(m2930b((EnterExitState) obj));
            }
        })) == null) ? IntOffset.INSTANCE.m23609a() : ((IntOffset) stateM3619a.getValue()).getPackedValue();
        Alignment alignment = this.currentAlignment;
        final long jM23605l = IntOffset.m23605l(alignment != null ? alignment.mo16908a(j4, jM23535f, LayoutDirection.Ltr) : IntOffset.INSTANCE.m23609a(), jM23609a2);
        return AbstractC1627e.m19872b(measureScope, IntSize.m23637g(jM23535f), IntSize.m23636f(jM23535f), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m2925b(Placeable.PlacementScope placementScope) {
                placementScope.m19815v(placeableMo19637f2, IntOffset.m23601h(jM23609a) + IntOffset.m23601h(jM23605l), IntOffset.m23602i(jM23609a) + IntOffset.m23602i(jM23605l), 0.0f, function1Init);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m2925b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: r2 */
    public final Alignment m2916r2() {
        Alignment alignment;
        if (this.transition.m3610o().mo2716a(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize changeSize = this.enter.getData().getChangeSize();
            if (changeSize == null || (alignment = changeSize.getAlignment()) == null) {
                ChangeSize changeSize2 = this.exit.getData().getChangeSize();
                if (changeSize2 != null) {
                    return changeSize2.getAlignment();
                }
                return null;
            }
        } else {
            ChangeSize changeSize3 = this.exit.getData().getChangeSize();
            if (changeSize3 == null || (alignment = changeSize3.getAlignment()) == null) {
                ChangeSize changeSize4 = this.enter.getData().getChangeSize();
                if (changeSize4 != null) {
                    return changeSize4.getAlignment();
                }
                return null;
            }
        }
        return alignment;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final EnterTransition getEnter() {
        return this.enter;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final ExitTransition getExit() {
        return this.exit;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m2919u2(Function0 function0) {
        this.isEnabled = function0;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m2920v2(EnterTransition enterTransition) {
        this.enter = enterTransition;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m2921w2(ExitTransition exitTransition) {
        this.exit = exitTransition;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m2922x2(GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m2923z2(Transition.DeferredAnimation deferredAnimation) {
        this.offsetAnimation = deferredAnimation;
    }
}
