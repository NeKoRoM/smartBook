package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", m151441f = "DragGestureDetector.kt", m151442l = {323, 324, 329}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6527l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6528m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f6529n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function0 f6530o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function0 f6531p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f6532q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation) {
        super(2, continuation);
        this.f6529n = function1;
        this.f6530o = function0;
        this.f6531p = function2;
        this.f6532q = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(this.f6529n, this.f6530o, this.f6531p, this.f6532q, continuation);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.f6528m = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009d A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x0086, B:35:0x008e, B:37:0x009d, B:39:0x00a9, B:40:0x00ac, B:41:0x00af, B:42:0x00b5, B:15:0x0028, B:27:0x005e, B:29:0x0062, B:18:0x0030, B:24:0x004d, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        PointerInputChange pointerInputChange;
        AwaitPointerEventScope awaitPointerEventScope2;
        List changes;
        int size;
        int i3;
        PointerInputChange pointerInputChange2;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f6527l;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f6528m;
                    ResultKt.m150695b(obj);
                } else {
                    if (i4 == 2) {
                        awaitPointerEventScope = (AwaitPointerEventScope) this.f6528m;
                        ResultKt.m150695b(obj);
                        pointerInputChange = (PointerInputChange) obj;
                        if (pointerInputChange != null) {
                            this.f6529n.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                            long id = pointerInputChange.getId();
                            final Function2 function2 = this.f6532q;
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4605b(PointerInputChange pointerInputChange3) {
                                    function2.invoke(pointerInputChange3, Offset.m17453d(PointerEventKt.m19328g(pointerInputChange3)));
                                    pointerInputChange3.m19396a();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m4605b((PointerInputChange) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            this.f6528m = awaitPointerEventScope;
                            this.f6527l = 3;
                            obj = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id, function1, this);
                            if (obj == objF) {
                                return objF;
                            }
                            awaitPointerEventScope2 = awaitPointerEventScope;
                        }
                        return Unit.f175455a;
                    }
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.f6528m;
                    ResultKt.m150695b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    changes = awaitPointerEventScope2.mo19268l1().getChanges();
                    size = changes.size();
                    for (i3 = 0; i3 < size; i3++) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    this.f6530o.invoke();
                } else {
                    this.f6531p.invoke();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.f6528m;
            this.f6528m = awaitPointerEventScope;
            this.f6527l = 1;
            obj = TapGestureDetectorKt.m4801e(awaitPointerEventScope, false, null, this, 2, null);
            if (obj == objF) {
                return objF;
            }
            long id2 = ((PointerInputChange) obj).getId();
            this.f6528m = awaitPointerEventScope;
            this.f6527l = 2;
            obj = DragGestureDetectorKt.m4584f(awaitPointerEventScope, id2, this);
            if (obj == objF) {
                return objF;
            }
            pointerInputChange = (PointerInputChange) obj;
            if (pointerInputChange != null) {
                this.f6529n.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                long id3 = pointerInputChange.getId();
                final Function2 function3 = this.f6532q;
                Function1<PointerInputChange, Unit> function4 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4605b(PointerInputChange pointerInputChange3) {
                        function3.invoke(pointerInputChange3, Offset.m17453d(PointerEventKt.m19328g(pointerInputChange3)));
                        pointerInputChange3.m19396a();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m4605b((PointerInputChange) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f6528m = awaitPointerEventScope;
                this.f6527l = 3;
                obj = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id3, function4, this);
                if (obj == objF) {
                    return objF;
                }
                awaitPointerEventScope2 = awaitPointerEventScope;
                if (((Boolean) obj).booleanValue()) {
                    changes = awaitPointerEventScope2.mo19268l1().getChanges();
                    size = changes.size();
                    while (i3 < size) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    this.f6530o.invoke();
                } else {
                    this.f6531p.invoke();
                }
            }
            return Unit.f175455a;
        } catch (CancellationException e3) {
            this.f6531p.invoke();
            throw e3;
        }
    }
}
