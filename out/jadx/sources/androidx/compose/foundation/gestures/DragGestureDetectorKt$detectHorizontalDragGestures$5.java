package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import com.unity3d.mediation.LevelPlayAdError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", m151441f = "DragGestureDetector.kt", m151442l = {LevelPlayAdError.ERROR_CODE_IS_LOAD_FAILED_ALREADY_CALLED, LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, 640}, m151443m = "invokeSuspend")
final class DragGestureDetectorKt$detectHorizontalDragGestures$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f6537l;

    /* JADX INFO: renamed from: m */
    int f6538m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f6539n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f6540o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f6541p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function0 f6542q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function0 f6543r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureDetectorKt$detectHorizontalDragGestures$5(Function1 function1, Function2 function2, Function0 function0, Function0 function3, Continuation continuation) {
        super(2, continuation);
        this.f6540o = function1;
        this.f6541p = function2;
        this.f6542q = function0;
        this.f6543r = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$detectHorizontalDragGestures$5 dragGestureDetectorKt$detectHorizontalDragGestures$5 = new DragGestureDetectorKt$detectHorizontalDragGestures$5(this.f6540o, this.f6541p, this.f6542q, this.f6543r, continuation);
        dragGestureDetectorKt$detectHorizontalDragGestures$5.f6539n = obj;
        return dragGestureDetectorKt$detectHorizontalDragGestures$5;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((DragGestureDetectorKt$detectHorizontalDragGestures$5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        AwaitPointerEventScope awaitPointerEventScope2;
        Ref.FloatRef floatRef;
        PointerInputChange pointerInputChange;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6538m;
        if (i3 != 0) {
            if (i3 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.f6539n;
                ResultKt.m150695b(obj);
            } else {
                if (i3 == 2) {
                    floatRef = (Ref.FloatRef) this.f6537l;
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.f6539n;
                    ResultKt.m150695b(obj);
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        this.f6540o.invoke(Offset.m17453d(pointerInputChange.getPosition()));
                        this.f6541p.invoke(pointerInputChange, Boxing.m151436d(floatRef.f175966b));
                        long id = pointerInputChange.getId();
                        final Function2 function2 = this.f6541p;
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4608b(PointerInputChange pointerInputChange2) {
                                function2.invoke(pointerInputChange2, Float.valueOf(Offset.m17462m(PointerEventKt.m19328g(pointerInputChange2))));
                                pointerInputChange2.m19396a();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m4608b((PointerInputChange) obj2);
                                return Unit.f175455a;
                            }
                        };
                        this.f6539n = null;
                        this.f6537l = null;
                        this.f6538m = 3;
                        obj = DragGestureDetectorKt.m4594p(awaitPointerEventScope2, id, function1, this);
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
                this.f6542q.invoke();
            } else {
                this.f6543r.invoke();
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.f6539n;
        this.f6539n = awaitPointerEventScope3;
        this.f6538m = 1;
        Object objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope3, false, null, this, 2, null);
        if (objM4801e == objF) {
            return objF;
        }
        awaitPointerEventScope = awaitPointerEventScope3;
        obj = objM4801e;
        PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        long id2 = pointerInputChange2.getId();
        int type = pointerInputChange2.getType();
        Function2<PointerInputChange, Float, Unit> function3 = new Function2<PointerInputChange, Float, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m4609b(PointerInputChange pointerInputChange3, float f3) {
                pointerInputChange3.m19396a();
                floatRef2.f175966b = f3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                m4609b((PointerInputChange) obj2, ((Number) obj3).floatValue());
                return Unit.f175455a;
            }
        };
        this.f6539n = awaitPointerEventScope;
        this.f6537l = floatRef2;
        this.f6538m = 2;
        obj = DragGestureDetectorKt.m4582d(awaitPointerEventScope, id2, type, function3, this);
        if (obj == objF) {
            return objF;
        }
        awaitPointerEventScope2 = awaitPointerEventScope;
        floatRef = floatRef2;
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            this.f6540o.invoke(Offset.m17453d(pointerInputChange.getPosition()));
            this.f6541p.invoke(pointerInputChange, Boxing.m151436d(floatRef.f175966b));
            long id3 = pointerInputChange.getId();
            final Function2 function4 = this.f6541p;
            Function1<PointerInputChange, Unit> function5 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5.1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4608b(PointerInputChange pointerInputChange3) {
                    function4.invoke(pointerInputChange3, Float.valueOf(Offset.m17462m(PointerEventKt.m19328g(pointerInputChange3))));
                    pointerInputChange3.m19396a();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4608b((PointerInputChange) obj2);
                    return Unit.f175455a;
                }
            };
            this.f6539n = null;
            this.f6537l = null;
            this.f6538m = 3;
            obj = DragGestureDetectorKt.m4594p(awaitPointerEventScope2, id3, function5, this);
            if (obj == objF) {
                return objF;
            }
            if (((Boolean) obj).booleanValue()) {
                this.f6542q.invoke();
            } else {
                this.f6543r.invoke();
            }
        }
        return Unit.f175455a;
    }
}
