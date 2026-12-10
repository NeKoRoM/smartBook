package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.p005ui.focus.FocusProperties;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNode;
import androidx.compose.p005ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.key.Key;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.KeyInputModifierNode;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerEventType;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BO\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\"\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"JO\u0010,\u001a\u00020\u00182=\u0010+\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180)\u0012\u0006\u0012\u0004\u0018\u00010*0#H\u0096@¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u00106JU\u00107\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010\u001aJ\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010\u001aJ\u0017\u0010=\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001a\u0010@\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020?H\u0016ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u001a\u0010B\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020?H\u0016ø\u0001\u0000¢\u0006\u0004\bB\u0010AJ*\u0010G\u001a\u00020\u00182\u0006\u0010C\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u0013\u0010J\u001a\u00020\u0018*\u00020IH\u0016¢\u0006\u0004\bJ\u0010KR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010S\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u00106R\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nRH\u0010u\u001a4\u0012\u0013\u0012\u00110p¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(q\u0012\u0013\u0012\u00110p¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(r\u0012\u0004\u0012\u00020\u000f\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR4\u0010w\u001a \b\u0001\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0)\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006x"}, m150671d2 = {"Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/foundation/gestures/DragGestureNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/foundation/gestures/ScrollableState;", "state", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "", "a3", "()V", "Y2", "W2", "Landroidx/compose/ui/input/pointer/PointerEvent;", NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/ui/unit/IntSize;", "size", "X2", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)V", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "G2", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "startedPosition", "K2", "(J)V", "Landroidx/compose/ui/unit/Velocity;", "velocity", "L2", "P2", "()Z", "Z2", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "b2", "Y0", "Landroidx/compose/ui/focus/FocusProperties;", "focusProperties", "r1", "(Landroidx/compose/ui/focus/FocusProperties;)V", "Landroidx/compose/ui/input/key/KeyEvent;", "u1", "(Landroid/view/KeyEvent;)Z", "i0", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "A", "Landroidx/compose/foundation/OverscrollEffect;", "B", "Landroidx/compose/foundation/gestures/FlingBehavior;", "C", "Z", "W1", "shouldAutoInvalidate", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "D", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "nestedScrollDispatcher", "Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "E", "Landroidx/compose/foundation/gestures/ScrollableContainerNode;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "F", "Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/ScrollingLogic;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/compose/foundation/gestures/ScrollingLogic;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "H", "Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "nestedScrollConnection", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "I", "Landroidx/compose/foundation/gestures/ContentInViewNode;", "contentInViewNode", "Landroidx/compose/foundation/gestures/ScrollConfig;", "J", "Landroidx/compose/foundation/gestures/ScrollConfig;", "scrollConfig", "", "x", "y", "K", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "L", "scrollByOffsetAction", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ScrollableNode extends DragGestureNode implements ObserverModifierNode, CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, KeyInputModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private FlingBehavior flingBehavior;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final NestedScrollDispatcher nestedScrollDispatcher;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ScrollableContainerNode scrollableContainerNode;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final DefaultFlingBehavior defaultFlingBehavior;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final ScrollingLogic scrollingLogic;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ScrollableNestedScrollConnection nestedScrollConnection;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ContentInViewNode contentInViewNode;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private ScrollConfig scrollConfig;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private Function2 scrollByAction;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Function2 scrollByOffsetAction;

    public ScrollableNode(ScrollableState scrollableState, OverscrollEffect overscrollEffect, FlingBehavior flingBehavior, Orientation orientation, boolean z2, boolean z3, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        super(ScrollableKt.f6789a, z2, mutableInteractionSource, orientation);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        this.scrollableContainerNode = (ScrollableContainerNode) m20001r2(new ScrollableContainerNode(z2));
        DefaultFlingBehavior defaultFlingBehavior = new DefaultFlingBehavior(SplineBasedDecayKt.m3160c(ScrollableKt.f6792d), null, 2, null);
        this.defaultFlingBehavior = defaultFlingBehavior;
        OverscrollEffect overscrollEffect2 = this.overscrollEffect;
        FlingBehavior flingBehavior2 = this.flingBehavior;
        ScrollingLogic scrollingLogic = new ScrollingLogic(scrollableState, overscrollEffect2, flingBehavior2 == null ? defaultFlingBehavior : flingBehavior2, orientation, z3, nestedScrollDispatcher);
        this.scrollingLogic = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection(scrollingLogic, z2);
        this.nestedScrollConnection = scrollableNestedScrollConnection;
        ContentInViewNode contentInViewNode = (ContentInViewNode) m20001r2(new ContentInViewNode(orientation, scrollingLogic, z3, bringIntoViewSpec));
        this.contentInViewNode = contentInViewNode;
        m20001r2(NestedScrollNodeKt.m19244a(scrollableNestedScrollConnection, nestedScrollDispatcher));
        m20001r2(FocusTargetModifierNodeKt.m17336a());
        m20001r2(new BringIntoViewResponderNode(contentInViewNode));
        m20001r2(new FocusedBoundsObserverNode(new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4753b(LayoutCoordinates layoutCoordinates) {
                ScrollableNode.this.contentInViewNode.m4537L2(layoutCoordinates);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4753b((LayoutCoordinates) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: W2 */
    private final void m4748W2() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    /* JADX INFO: renamed from: X2 */
    private final void m4749X2(PointerEvent event, long size) {
        List changes = event.getChanges();
        int size2 = changes.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (((PointerInputChange) changes.get(i3)).m19410p()) {
                return;
            }
        }
        ScrollConfig scrollConfig = this.scrollConfig;
        Intrinsics.m151741g(scrollConfig);
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ScrollableNode$processMouseWheelEvent$2$1(this, scrollConfig.mo4500a(DelegatableNodeKt.m19992i(this), event, size), null), 3, null);
        List changes2 = event.getChanges();
        int size3 = changes2.size();
        for (int i4 = 0; i4 < size3; i4++) {
            ((PointerInputChange) changes2.get(i4)).m19396a();
        }
    }

    /* JADX INFO: renamed from: Y2 */
    private final void m4750Y2() {
        this.scrollByAction = new Function2<Float, Float, Boolean>() { // from class: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1 */
            /* JADX INFO: loaded from: classes13.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", m151441f = "Scrollable.kt", m151442l = {522}, m151443m = "invokeSuspend")
            static final class C06411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f6847l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ ScrollableNode f6848m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ float f6849n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ float f6850o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C06411(ScrollableNode scrollableNode, float f3, float f4, Continuation continuation) {
                    super(2, continuation);
                    this.f6848m = scrollableNode;
                    this.f6849n = f3;
                    this.f6850o = f4;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06411(this.f6848m, this.f6849n, this.f6850o, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C06411) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f6847l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        ScrollingLogic scrollingLogic = this.f6848m.scrollingLogic;
                        long jM17475a = OffsetKt.m17475a(this.f6849n, this.f6850o);
                        this.f6847l = 1;
                        if (ScrollableKt.m4736j(scrollingLogic, jM17475a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
            }

            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m4758b(float f3, float f4) {
                BuildersKt__Builders_commonKt.m158294d(this.f6846g.m16944R1(), null, null, new C06411(this.f6846g, f3, f4, null), 3, null);
                return Boolean.TRUE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m4758b(((Number) obj).floatValue(), ((Number) obj2).floatValue());
            }
        };
        this.scrollByOffsetAction = new ScrollableNode$setScrollSemanticsActions$2(this, null);
    }

    /* JADX INFO: renamed from: a3 */
    private final void m4751a3() {
        ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode$updateDefaultFlingBehavior$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168125invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168125invoke() {
                this.f6854g.defaultFlingBehavior.m4558e(SplineBasedDecayKt.m3160c((Density) CompositionLocalConsumerModifierNodeKt.m19983a(this.f6854g, CompositionLocalsKt.m21159e())));
            }
        });
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: G2 */
    public Object mo4450G2(Function2 function2, Continuation continuation) {
        ScrollingLogic scrollingLogic = this.scrollingLogic;
        Object objM4790v = scrollingLogic.m4790v(MutatePriority.UserInput, new ScrollableNode$drag$2$1(function2, scrollingLogic, null), continuation);
        return objM4790v == IntrinsicsKt.m151432f() ? objM4790v : Unit.f175455a;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: K2 */
    public void mo4451K2(long startedPosition) {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: L2 */
    public void mo4452L2(long velocity) {
        BuildersKt__Builders_commonKt.m158294d(this.nestedScrollDispatcher.m19225e(), null, null, new ScrollableNode$onDragStopped$1(this, velocity, null), 3, null);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            m4750Y2();
        }
        Function2 function2 = this.scrollByAction;
        if (function2 != null) {
            SemanticsPropertiesKt.m21867T(semanticsPropertyReceiver, null, function2, 1, null);
        }
        Function2 function3 = this.scrollByOffsetAction;
        if (function3 != null) {
            SemanticsPropertiesKt.m21868U(semanticsPropertyReceiver, function3);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: P2 */
    public boolean getStartDragImmediately() {
        return this.scrollingLogic.m4791w();
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Boolean) getCanDrag().invoke((PointerInputChange) changes.get(i3))).booleanValue()) {
                super.mo3789R0(pointerEvent, pass, bounds);
                break;
            }
        }
        if (pass == PointerEventPass.Main && PointerEventType.m19343j(pointerEvent.getType(), PointerEventType.INSTANCE.m19352f())) {
            m4749X2(pointerEvent, bounds);
        }
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        m4751a3();
    }

    /* JADX INFO: renamed from: Z2 */
    public final void m4752Z2(ScrollableState state, Orientation orientation, OverscrollEffect overscrollEffect, boolean enabled, boolean reverseDirection, FlingBehavior flingBehavior, MutableInteractionSource interactionSource, BringIntoViewSpec bringIntoViewSpec) {
        boolean z2;
        if (getEnabled() != enabled) {
            this.nestedScrollConnection.m4743a(enabled);
            this.scrollableContainerNode.m4721s2(enabled);
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zM4783C = this.scrollingLogic.m4783C(state, orientation, overscrollEffect, reverseDirection, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.m4538O2(orientation, reverseDirection, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        m4631R2(ScrollableKt.f6789a, enabled, interactionSource, this.scrollingLogic.m4785p() ? Orientation.Vertical : Orientation.Horizontal, zM4783C);
        if (z2) {
            m4748W2();
            SemanticsModifierNodeKt.m20726b(this);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        m4751a3();
        this.scrollConfig = AndroidScrollable_androidKt.m4501a(this);
    }

    @Override // androidx.compose.p005ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: i0 */
    public boolean mo3793i0(KeyEvent event) {
        return false;
    }

    @Override // androidx.compose.p005ui.focus.FocusPropertiesModifierNode
    /* JADX INFO: renamed from: r1 */
    public void mo4057r1(FocusProperties focusProperties) {
        focusProperties.mo17275e(false);
    }

    @Override // androidx.compose.p005ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: u1 */
    public boolean mo3795u1(KeyEvent event) {
        long jM17475a;
        if (getEnabled()) {
            long jM19205a = KeyEvent_androidKt.m19205a(event);
            Key.Companion companion = Key.INSTANCE;
            if ((Key.m19171p(jM19205a, companion.m19184j()) || Key.m19171p(KeyEvent_androidKt.m19205a(event), companion.m19185k())) && KeyEventType.m19198f(KeyEvent_androidKt.m19206b(event), KeyEventType.INSTANCE.m19202a()) && !KeyEvent_androidKt.m19209e(event)) {
                if (this.scrollingLogic.m4785p()) {
                    int iM23636f = IntSize.m23636f(this.contentInViewNode.getViewportSize());
                    jM17475a = OffsetKt.m17475a(0.0f, Key.m19171p(KeyEvent_androidKt.m19205a(event), companion.m19185k()) ? iM23636f : -iM23636f);
                } else {
                    int iM23637g = IntSize.m23637g(this.contentInViewNode.getViewportSize());
                    jM17475a = OffsetKt.m17475a(Key.m19171p(KeyEvent_androidKt.m19205a(event), companion.m19185k()) ? iM23637g : -iM23637g, 0.0f);
                }
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ScrollableNode$onKeyEvent$1(this, jM17475a, null), 3, null);
                return true;
            }
        }
        return false;
    }
}
