package androidx.constraintlayout.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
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
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2", m151441f = "MotionDragHandler.kt", m151442l = {166, 174, 183}, m151443m = "invokeSuspend")
final class MotionDragHandlerKt$detectDragGesturesWhenNeeded$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f31361l;

    /* JADX INFO: renamed from: m */
    Object f31362m;

    /* JADX INFO: renamed from: n */
    int f31363n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f31364o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f31365p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function1 f31366q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function2 f31367r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function0 f31368s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function0 f31369t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionDragHandlerKt$detectDragGesturesWhenNeeded$2(Function1 function1, Function1 function2, Function2 function3, Function0 function0, Function0 function4, Continuation continuation) {
        super(2, continuation);
        this.f31365p = function1;
        this.f31366q = function2;
        this.f31367r = function3;
        this.f31368s = function0;
        this.f31369t = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MotionDragHandlerKt$detectDragGesturesWhenNeeded$2 motionDragHandlerKt$detectDragGesturesWhenNeeded$2 = new MotionDragHandlerKt$detectDragGesturesWhenNeeded$2(this.f31365p, this.f31366q, this.f31367r, this.f31368s, this.f31369t, continuation);
        motionDragHandlerKt$detectDragGesturesWhenNeeded$2.f31364o = obj;
        return motionDragHandlerKt$detectDragGesturesWhenNeeded$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((MotionDragHandlerKt$detectDragGesturesWhenNeeded$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:23:0x0092). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        AwaitPointerEventScope awaitPointerEventScope2;
        final Ref.LongRef longRef;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f31363n;
        if (i3 != 0) {
            if (i3 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.f31364o;
                ResultKt.m150695b(obj);
            } else {
                if (i3 == 2) {
                    longRef = (Ref.LongRef) this.f31362m;
                    pointerInputChange = (PointerInputChange) this.f31361l;
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.f31364o;
                    ResultKt.m150695b(obj);
                    pointerInputChange2 = (PointerInputChange) obj;
                    if (pointerInputChange2 == null && !pointerInputChange2.m19410p()) {
                        long id = pointerInputChange.getId();
                        Function2<PointerInputChange, Offset, Unit> function2 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24169b(PointerInputChange pointerInputChange3, long j3) {
                                pointerInputChange3.m19396a();
                                longRef.f175968b = j3;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24169b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        this.f31364o = awaitPointerEventScope2;
                        this.f31361l = pointerInputChange;
                        this.f31362m = longRef;
                        this.f31363n = 2;
                        obj = DragGestureDetectorKt.m4585g(awaitPointerEventScope2, id, function2, this);
                        if (obj == objF) {
                            return objF;
                        }
                        pointerInputChange2 = (PointerInputChange) obj;
                        if (pointerInputChange2 == null) {
                        }
                        if (pointerInputChange2 != null) {
                            this.f31366q.invoke(Offset.m17453d(pointerInputChange2.getPosition()));
                            this.f31367r.invoke(pointerInputChange2, Offset.m17453d(longRef.f175968b));
                            long id2 = pointerInputChange2.getId();
                            final Function2 function3 = this.f31367r;
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2.2
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24170b(PointerInputChange pointerInputChange3) {
                                    function3.invoke(pointerInputChange3, Offset.m17453d(PointerEventKt.m19328g(pointerInputChange3)));
                                    pointerInputChange3.m19396a();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24170b((PointerInputChange) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            this.f31364o = null;
                            this.f31361l = null;
                            this.f31362m = null;
                            this.f31363n = 3;
                            obj = DragGestureDetectorKt.m4593o(awaitPointerEventScope2, id2, function1, this);
                            if (obj == objF) {
                                return objF;
                            }
                        }
                    } else if (pointerInputChange2 != null) {
                        this.f31366q.invoke(Offset.m17453d(pointerInputChange2.getPosition()));
                        this.f31367r.invoke(pointerInputChange2, Offset.m17453d(longRef.f175968b));
                        long id3 = pointerInputChange2.getId();
                        final Function2 function4 = this.f31367r;
                        Function1<PointerInputChange, Unit> function5 = new Function1<PointerInputChange, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2.2
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24170b(PointerInputChange pointerInputChange3) {
                                function4.invoke(pointerInputChange3, Offset.m17453d(PointerEventKt.m19328g(pointerInputChange3)));
                                pointerInputChange3.m19396a();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24170b((PointerInputChange) obj2);
                                return Unit.f175455a;
                            }
                        };
                        this.f31364o = null;
                        this.f31361l = null;
                        this.f31362m = null;
                        this.f31363n = 3;
                        obj = DragGestureDetectorKt.m4593o(awaitPointerEventScope2, id3, function5, this);
                        if (obj == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.f31369t.invoke();
            } else {
                this.f31368s.invoke();
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        awaitPointerEventScope = (AwaitPointerEventScope) this.f31364o;
        this.f31364o = awaitPointerEventScope;
        this.f31363n = 1;
        obj = TapGestureDetectorKt.m4801e(awaitPointerEventScope, true, null, this, 2, null);
        if (obj == objF) {
            return objF;
        }
        PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
        if (!((Boolean) this.f31365p.invoke(Offset.m17453d(pointerInputChange3.getPosition()))).booleanValue()) {
            return Unit.f175455a;
        }
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.f175968b = Offset.INSTANCE.m17474c();
        awaitPointerEventScope2 = awaitPointerEventScope;
        longRef = longRef2;
        pointerInputChange = pointerInputChange3;
        long id4 = pointerInputChange.getId();
        Function2<PointerInputChange, Offset, Unit> function6 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2.1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m24169b(PointerInputChange pointerInputChange4, long j3) {
                pointerInputChange4.m19396a();
                longRef.f175968b = j3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                m24169b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                return Unit.f175455a;
            }
        };
        this.f31364o = awaitPointerEventScope2;
        this.f31361l = pointerInputChange;
        this.f31362m = longRef;
        this.f31363n = 2;
        obj = DragGestureDetectorKt.m4585g(awaitPointerEventScope2, id4, function6, this);
        if (obj == objF) {
            return objF;
        }
        pointerInputChange2 = (PointerInputChange) obj;
        if (pointerInputChange2 == null) {
        }
        if (pointerInputChange2 != null) {
            this.f31366q.invoke(Offset.m17453d(pointerInputChange2.getPosition()));
            this.f31367r.invoke(pointerInputChange2, Offset.m17453d(longRef.f175968b));
            long id5 = pointerInputChange2.getId();
            final Function2 function7 = this.f31367r;
            Function1<PointerInputChange, Unit> function8 = new Function1<PointerInputChange, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m24170b(PointerInputChange pointerInputChange4) {
                    function7.invoke(pointerInputChange4, Offset.m17453d(PointerEventKt.m19328g(pointerInputChange4)));
                    pointerInputChange4.m19396a();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m24170b((PointerInputChange) obj2);
                    return Unit.f175455a;
                }
            };
            this.f31364o = null;
            this.f31361l = null;
            this.f31362m = null;
            this.f31363n = 3;
            obj = DragGestureDetectorKt.m4593o(awaitPointerEventScope2, id5, function8, this);
            if (obj == objF) {
                return objF;
            }
            if (((Boolean) obj).booleanValue()) {
                this.f31368s.invoke();
            } else {
                this.f31369t.invoke();
            }
        }
        return Unit.f175455a;
    }
}
