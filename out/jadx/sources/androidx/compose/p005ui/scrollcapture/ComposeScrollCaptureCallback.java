package androidx.compose.p005ui.scrollcapture;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u00010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001d\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m150671d2 = {"Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;", "Landroid/view/ScrollCaptureCallback;", "Landroidx/compose/ui/semantics/SemanticsNode;", "node", "Landroidx/compose/ui/unit/IntRect;", "viewportBoundsInWindow", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/unit/IntRect;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;)V", "Landroid/view/ScrollCaptureSession;", "session", "captureArea", "e", "(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/IntRect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "signal", "Ljava/util/function/Consumer;", "Landroid/graphics/Rect;", "onReady", "", "onScrollCaptureSearch", "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V", "Ljava/lang/Runnable;", "onScrollCaptureStart", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V", "onComplete", "onScrollCaptureImageRequest", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V", "onScrollCaptureEnd", "(Ljava/lang/Runnable;)V", "a", "Landroidx/compose/ui/semantics/SemanticsNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/IntRect;", "c", "Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/scrollcapture/RelativeScroller;", "Landroidx/compose/ui/scrollcapture/RelativeScroller;", "scrollTracker", "", "f", "I", "requestCount", "ScrollCaptureSessionListener", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposeScrollCaptureCallback implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SemanticsNode node;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final IntRect viewportBoundsInWindow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ScrollCaptureSessionListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RelativeScroller scrollTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int requestCount;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface ScrollCaptureSessionListener {
        /* JADX INFO: renamed from: a */
        void mo21608a();

        /* JADX INFO: renamed from: b */
        void mo21609b();
    }

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", m151441f = "ComposeScrollCaptureCallback.android.kt", m151442l = {190}, m151443m = "invokeSuspend")
    static final class C17481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f29444l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Runnable f29446n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17481(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.f29446n = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ComposeScrollCaptureCallback.this.new C17481(this.f29446n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C17481) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f29444l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RelativeScroller relativeScroller = ComposeScrollCaptureCallback.this.scrollTracker;
                this.f29444l = 1;
                if (relativeScroller.m21622g(0.0f, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            ComposeScrollCaptureCallback.this.listener.mo21608a();
            this.f29446n.run();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", m151441f = "ComposeScrollCaptureCallback.android.kt", m151442l = {116}, m151443m = "invokeSuspend")
    static final class C17491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f29447l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ScrollCaptureSession f29449n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Rect f29450o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Consumer f29451p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17491(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.f29449n = scrollCaptureSession;
            this.f29450o = rect;
            this.f29451p = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ComposeScrollCaptureCallback.this.new C17491(this.f29449n, this.f29450o, this.f29451p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C17491) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f29447l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ComposeScrollCaptureCallback composeScrollCaptureCallback = ComposeScrollCaptureCallback.this;
                ScrollCaptureSession scrollCaptureSession = this.f29449n;
                IntRect intRectM18086d = RectHelper_androidKt.m18086d(this.f29450o);
                this.f29447l = 1;
                obj = composeScrollCaptureCallback.m21607e(scrollCaptureSession, intRectM18086d, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f29451p.accept(RectHelper_androidKt.m18084b((IntRect) obj));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", m151441f = "ComposeScrollCaptureCallback.android.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_AC3, 132}, m151443m = "onScrollCaptureImageRequest")
    static final class C17502 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f29452l;

        /* JADX INFO: renamed from: m */
        Object f29453m;

        /* JADX INFO: renamed from: n */
        Object f29454n;

        /* JADX INFO: renamed from: o */
        int f29455o;

        /* JADX INFO: renamed from: p */
        int f29456p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f29457q;

        /* JADX INFO: renamed from: s */
        int f29459s;

        C17502(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f29457q = obj;
            this.f29459s |= Integer.MIN_VALUE;
            return ComposeScrollCaptureCallback.this.m21607e(null, null, this);
        }
    }

    public ComposeScrollCaptureCallback(SemanticsNode semanticsNode, IntRect intRect, CoroutineScope coroutineScope, ScrollCaptureSessionListener scrollCaptureSessionListener) {
        this.node = semanticsNode;
        this.viewportBoundsInWindow = intRect;
        this.listener = scrollCaptureSessionListener;
        this.coroutineScope = CoroutineScopeKt.m158416j(coroutineScope, DisableAnimationMotionDurationScale.f29466b);
        this.scrollTracker = new RelativeScroller(intRect.m23619f(), new ComposeScrollCaptureCallback$scrollTracker$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m21607e(ScrollCaptureSession scrollCaptureSession, IntRect intRect, Continuation continuation) {
        C17502 c17502;
        int top;
        int bottom;
        ComposeScrollCaptureCallback composeScrollCaptureCallback;
        IntRect intRect2;
        int i3;
        ComposeScrollCaptureCallback composeScrollCaptureCallback2;
        ScrollCaptureSession scrollCaptureSession2;
        int i4;
        int iM21619c;
        int iM21619c2;
        IntRect intRectM23615c;
        NodeCoordinator nodeCoordinatorM21761e;
        Canvas canvasLockHardwareCanvas;
        if (continuation instanceof C17502) {
            c17502 = (C17502) continuation;
            int i5 = c17502.f29459s;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c17502.f29459s = i5 - Integer.MIN_VALUE;
            } else {
                c17502 = new C17502(continuation);
            }
        } else {
            c17502 = new C17502(continuation);
        }
        Object obj = c17502.f29457q;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c17502.f29459s;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = c17502.f29456p;
                int i8 = c17502.f29455o;
                IntRect intRect3 = (IntRect) c17502.f29454n;
                ScrollCaptureSession scrollCaptureSessionM21639a = AbstractC1753a.m21639a(c17502.f29453m);
                composeScrollCaptureCallback = (ComposeScrollCaptureCallback) c17502.f29452l;
                ResultKt.m150695b(obj);
                top = i8;
                intRect = intRect3;
                bottom = i7;
                scrollCaptureSession = scrollCaptureSessionM21639a;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c17502.f29456p;
                i3 = c17502.f29455o;
                intRect2 = (IntRect) c17502.f29454n;
                ScrollCaptureSession scrollCaptureSessionM21639a2 = AbstractC1753a.m21639a(c17502.f29453m);
                composeScrollCaptureCallback2 = (ComposeScrollCaptureCallback) c17502.f29452l;
                ResultKt.m150695b(obj);
                scrollCaptureSession2 = scrollCaptureSessionM21639a2;
            }
            iM21619c = composeScrollCaptureCallback2.scrollTracker.m21619c(i3);
            iM21619c2 = composeScrollCaptureCallback2.scrollTracker.m21619c(i4);
            intRectM23615c = IntRect.m23615c(intRect2, 0, iM21619c, 0, iM21619c2, 5, null);
            if (iM21619c == iM21619c2) {
                return IntRect.INSTANCE.m23628a();
            }
            nodeCoordinatorM21761e = composeScrollCaptureCallback2.node.m21761e();
            if (nodeCoordinatorM21761e != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                androidx.compose.p005ui.graphics.Canvas canvasM17578b = AndroidCanvas_androidKt.m17578b(canvasLockHardwareCanvas);
                canvasM17578b.mo17554b(-intRectM23615c.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), -intRectM23615c.getTop());
                nodeCoordinatorM21761e.m20601a2(canvasM17578b, null);
                return intRectM23615c.m23627n(0, MathKt.m151831d(composeScrollCaptureCallback2.scrollTracker.getScrollAmount()));
            } finally {
                scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        ResultKt.m150695b(obj);
        top = intRect.getTop();
        bottom = intRect.getBottom();
        RelativeScroller relativeScroller = this.scrollTracker;
        c17502.f29452l = this;
        c17502.f29453m = scrollCaptureSession;
        c17502.f29454n = intRect;
        c17502.f29455o = top;
        c17502.f29456p = bottom;
        c17502.f29459s = 1;
        if (relativeScroller.m21621f(top, bottom, c17502) == objF) {
            return objF;
        }
        composeScrollCaptureCallback = this;
        C17513 c17513 = new Function1<Long, Unit>() { // from class: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureImageRequest.3
            /* JADX INFO: renamed from: b */
            public final void m21610b(long j3) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m21610b(((Number) obj2).longValue());
                return Unit.f175455a;
            }
        };
        c17502.f29452l = composeScrollCaptureCallback;
        c17502.f29453m = scrollCaptureSession;
        c17502.f29454n = intRect;
        c17502.f29455o = top;
        c17502.f29456p = bottom;
        c17502.f29459s = 2;
        if (MonotonicFrameClockKt.m15291c(c17513, c17502) == objF) {
            return objF;
        }
        intRect2 = intRect;
        i3 = top;
        composeScrollCaptureCallback2 = composeScrollCaptureCallback;
        scrollCaptureSession2 = scrollCaptureSession;
        i4 = bottom;
        iM21619c = composeScrollCaptureCallback2.scrollTracker.m21619c(i3);
        iM21619c2 = composeScrollCaptureCallback2.scrollTracker.m21619c(i4);
        intRectM23615c = IntRect.m23615c(intRect2, 0, iM21619c, 0, iM21619c2, 5, null);
        if (iM21619c == iM21619c2) {
            return IntRect.INSTANCE.m23628a();
        }
        nodeCoordinatorM21761e = composeScrollCaptureCallback2.node.m21761e();
        if (nodeCoordinatorM21761e != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        androidx.compose.p005ui.graphics.Canvas canvasM17578b2 = AndroidCanvas_androidKt.m17578b(canvasLockHardwareCanvas);
        canvasM17578b2.mo17554b(-intRectM23615c.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), -intRectM23615c.getTop());
        nodeCoordinatorM21761e.m20601a2(canvasM17578b2, null);
        return intRectM23615c.m23627n(0, MathKt.m151831d(composeScrollCaptureCallback2.scrollTracker.getScrollAmount()));
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureEnd(Runnable onReady) {
        BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, NonCancellable.f180804b, null, new C17481(onReady, null), 2, null);
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureImageRequest(ScrollCaptureSession session, CancellationSignal signal, Rect captureArea, Consumer onComplete) {
        ComposeScrollCaptureCallback_androidKt.m21614c(this.coroutineScope, signal, new C17491(session, captureArea, onComplete, null));
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureSearch(CancellationSignal signal, Consumer onReady) {
        onReady.accept(RectHelper_androidKt.m18084b(this.viewportBoundsInWindow));
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureStart(ScrollCaptureSession session, CancellationSignal signal, Runnable onReady) {
        this.scrollTracker.m21620d();
        this.requestCount = 0;
        this.listener.mo21609b();
        onReady.run();
    }
}
