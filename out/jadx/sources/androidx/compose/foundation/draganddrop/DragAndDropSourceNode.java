package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.p005ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.p005ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@ExperimentalFoundationApi
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018RC\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/foundation/draganddrop/DragAndDropSourceNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Lkotlin/coroutines/Continuation;", "", "dragAndDropSourceHandler", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/IntSize;", "size", "C", "(J)V", "r", "Lkotlin/jvm/functions/Function1;", "getDrawDragDecoration", "()Lkotlin/jvm/functions/Function1;", "z2", "(Lkotlin/jvm/functions/Function1;)V", "s", "Lkotlin/jvm/functions/Function2;", "x2", "()Lkotlin/jvm/functions/Function2;", "y2", "(Lkotlin/jvm/functions/Function2;)V", "t", "J", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DragAndDropSourceNode extends DelegatingNode implements LayoutAwareModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Function1 drawDragDecoration;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function2 dragAndDropSourceHandler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long size = IntSize.INSTANCE.m23641a();

    /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", m151441f = "DragAndDropSource.kt", m151442l = {113}, m151443m = "invokeSuspend")
    static final class C06061 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6182l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6183m;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ DragAndDropModifierNode f6185o;

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000_\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J?\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00032'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\bH\u0096A¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\f*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\f*\u00020\rH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0003\u001a\u00020\u001b*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u0015*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001e\u001a\u00020\u0015*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\u001a*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u0010*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u0010*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010!R\u0014\u0010%\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b&\u0010$R$\u0010.\u001a\u00020(2\u0006\u0010)\u001a\u00020(8V@VX\u0096\u000f¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, m150671d2 = {"androidx/compose/foundation/draganddrop/DragAndDropSourceNode$1$1", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "R", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "P0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/Dp;", "", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "getDensity", "()F", "density", "C1", "fontScale", "", "<anonymous parameter 0>", "getInterceptOutOfBoundsChildEvents", "()Z", "h1", "(Z)V", "interceptOutOfBoundsChildEvents", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class AnonymousClass1 implements DragAndDropSourceScope, PointerInputScope {

            /* JADX INFO: renamed from: b */
            private final /* synthetic */ PointerInputScope f6186b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ DragAndDropModifierNode f6187c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ DragAndDropSourceNode f6188d;

            AnonymousClass1(PointerInputScope pointerInputScope, DragAndDropModifierNode dragAndDropModifierNode, DragAndDropSourceNode dragAndDropSourceNode) {
                this.f6187c = dragAndDropModifierNode;
                this.f6188d = dragAndDropSourceNode;
                this.f6186b = pointerInputScope;
            }

            @Override // androidx.compose.p005ui.unit.FontScaling
            /* JADX INFO: renamed from: C1 */
            public float getFontScale() {
                return this.f6186b.getFontScale();
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: D1 */
            public float mo4383D1(float f3) {
                return this.f6186b.mo4383D1(f3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: G0 */
            public long mo4384G0(long j3) {
                return this.f6186b.mo4384G0(j3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: H1 */
            public int mo4385H1(long j3) {
                return this.f6186b.mo4385H1(j3);
            }

            @Override // androidx.compose.p005ui.unit.FontScaling
            /* JADX INFO: renamed from: O0 */
            public long mo4386O0(float f3) {
                return this.f6186b.mo4386O0(f3);
            }

            @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: P0 */
            public Object mo4387P0(Function2 function2, Continuation continuation) {
                return this.f6186b.mo4387P0(function2, continuation);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: R */
            public long mo4388R(long j3) {
                return this.f6186b.mo4388R(j3);
            }

            @Override // androidx.compose.p005ui.unit.FontScaling
            /* JADX INFO: renamed from: S */
            public float mo4389S(long j3) {
                return this.f6186b.mo4389S(j3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: U */
            public long mo4390U(float f3) {
                return this.f6186b.mo4390U(f3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: b1 */
            public int mo4391b1(float f3) {
                return this.f6186b.mo4391b1(f3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: f1 */
            public float mo4392f1(long j3) {
                return this.f6186b.mo4392f1(j3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            public float getDensity() {
                return this.f6186b.getDensity();
            }

            @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
            public ViewConfiguration getViewConfiguration() {
                return this.f6186b.getViewConfiguration();
            }

            @Override // androidx.compose.p005ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: h1 */
            public void mo4393h1(boolean z2) {
                this.f6186b.mo4393h1(z2);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: w */
            public float mo4394w(int i3) {
                return this.f6186b.mo4394w(i3);
            }

            @Override // androidx.compose.p005ui.unit.Density
            /* JADX INFO: renamed from: z0 */
            public float mo4395z0(float f3) {
                return this.f6186b.mo4395z0(f3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06061(DragAndDropModifierNode dragAndDropModifierNode, Continuation continuation) {
            super(2, continuation);
            this.f6185o = dragAndDropModifierNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06061 c06061 = DragAndDropSourceNode.this.new C06061(this.f6185o, continuation);
            c06061.f6183m = obj;
            return c06061;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            return ((C06061) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6182l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.f6183m;
                Function2 dragAndDropSourceHandler = DragAndDropSourceNode.this.getDragAndDropSourceHandler();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(pointerInputScope, this.f6185o, DragAndDropSourceNode.this);
                this.f6182l = 1;
                if (dragAndDropSourceHandler.invoke(anonymousClass1, this) == objF) {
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

    public DragAndDropSourceNode(Function1 function1, Function2 function2) {
        this.drawDragDecoration = function1;
        this.dragAndDropSourceHandler = function2;
        m20001r2(SuspendingPointerInputFilterKt.m19498a(new C06061((DragAndDropModifierNode) m20001r2(DragAndDropNodeKt.m17089a()), null)));
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public void mo4376C(long size) {
        this.size = size;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public final Function2 getDragAndDropSourceHandler() {
        return this.dragAndDropSourceHandler;
    }

    /* JADX INFO: renamed from: y2 */
    public final void m4379y2(Function2 function2) {
        this.dragAndDropSourceHandler = function2;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m4380z2(Function1 function1) {
        this.drawDragDecoration = function1;
    }
}
