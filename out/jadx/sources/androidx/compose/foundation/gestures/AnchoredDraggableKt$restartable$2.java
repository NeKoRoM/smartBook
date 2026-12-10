package androidx.compose.foundation.gestures;

import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "I", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", m151441f = "AnchoredDraggable.kt", m151442l = {1114}, m151443m = "invokeSuspend")
final class AnchoredDraggableKt$restartable$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6234l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6235m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f6236n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f6237o;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"<anonymous>", "", "I", "latestInputs", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class C06141<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Ref.ObjectRef f6238b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineScope f6239c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function2 f6240d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "I", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", m151441f = "AnchoredDraggable.kt", m151442l = {1120}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f6241l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Function2 f6242m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Object f6243n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutineScope f6244o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function2 function2, Object obj, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.f6242m = function2;
                this.f6243n = obj;
                this.f6244o = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f6242m, this.f6243n, this.f6244o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f6241l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function2 function2 = this.f6242m;
                    Object obj2 = this.f6243n;
                    this.f6241l = 1;
                    if (function2.invoke(obj2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                CoroutineScopeKt.m158410d(this.f6244o, new AnchoredDragFinishedSignal());
                return Unit.f175455a;
            }
        }

        C06141(Ref.ObjectRef objectRef, CoroutineScope coroutineScope, Function2 function2) {
            this.f6238b = objectRef;
            this.f6239c = coroutineScope;
            this.f6240d = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnchoredDraggableKt$restartable$2$1$emit$1 anchoredDraggableKt$restartable$2$1$emit$1;
            C06141<T> c06141;
            if (continuation instanceof AnchoredDraggableKt$restartable$2$1$emit$1) {
                anchoredDraggableKt$restartable$2$1$emit$1 = (AnchoredDraggableKt$restartable$2$1$emit$1) continuation;
                int i3 = anchoredDraggableKt$restartable$2$1$emit$1.f6250q;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anchoredDraggableKt$restartable$2$1$emit$1.f6250q = i3 - Integer.MIN_VALUE;
                } else {
                    anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
                }
            } else {
                anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
            }
            Object obj2 = anchoredDraggableKt$restartable$2$1$emit$1.f6248o;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anchoredDraggableKt$restartable$2$1$emit$1.f6250q;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                Job job = (Job) this.f6238b.f175969b;
                if (job != null) {
                    job.mo148631c(new AnchoredDragFinishedSignal());
                    anchoredDraggableKt$restartable$2$1$emit$1.f6245l = this;
                    anchoredDraggableKt$restartable$2$1$emit$1.f6246m = obj;
                    anchoredDraggableKt$restartable$2$1$emit$1.f6247n = job;
                    anchoredDraggableKt$restartable$2$1$emit$1.f6250q = 1;
                    if (job.mo148636r0(anchoredDraggableKt$restartable$2$1$emit$1) == objF) {
                        return objF;
                    }
                }
                c06141 = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = anchoredDraggableKt$restartable$2$1$emit$1.f6246m;
                c06141 = (C06141) anchoredDraggableKt$restartable$2$1$emit$1.f6245l;
                ResultKt.m150695b(obj2);
            }
            Ref.ObjectRef objectRef = c06141.f6238b;
            CoroutineScope coroutineScope = c06141.f6239c;
            objectRef.f175969b = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(c06141.f6240d, obj, coroutineScope, null), 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$restartable$2(Function0 function0, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f6236n = function0;
        this.f6237o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AnchoredDraggableKt$restartable$2 anchoredDraggableKt$restartable$2 = new AnchoredDraggableKt$restartable$2(this.f6236n, this.f6237o, continuation);
        anchoredDraggableKt$restartable$2.f6235m = obj;
        return anchoredDraggableKt$restartable$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AnchoredDraggableKt$restartable$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6234l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f6235m;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Flow flowM15833p = SnapshotStateKt.m15833p(this.f6236n);
            C06141 c06141 = new C06141(objectRef, coroutineScope, this.f6237o);
            this.f6234l = 1;
            if (flowM15833p.collect(c06141, this) == objF) {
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
