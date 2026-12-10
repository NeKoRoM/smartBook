package androidx.compose.material3.internal;

import androidx.compose.runtime.SnapshotStateKt;
import com.json.mediationsdk.logger.IronSourceError;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "I", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", m151441f = "AnchoredDraggable.kt", m151442l = {IronSourceError.ERROR_NT_LOAD_NO_CONFIG}, m151443m = "invokeSuspend")
final class AnchoredDraggableKt$restartable$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f22178l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f22179m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f22180n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f22181o;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"<anonymous>", "", "I", "latestInputs", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class C13251<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Ref.ObjectRef f22182b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineScope f22183c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function2 f22184d;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "I", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", m151441f = "AnchoredDraggable.kt", m151442l = {722}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f22185l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Function2 f22186m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Object f22187n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutineScope f22188o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function2 function2, Object obj, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.f22186m = function2;
                this.f22187n = obj;
                this.f22188o = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f22186m, this.f22187n, this.f22188o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f22185l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function2 function2 = this.f22186m;
                    Object obj2 = this.f22187n;
                    this.f22185l = 1;
                    if (function2.invoke(obj2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                CoroutineScopeKt.m158410d(this.f22188o, new AnchoredDragFinishedSignal());
                return Unit.f175455a;
            }
        }

        C13251(Ref.ObjectRef objectRef, CoroutineScope coroutineScope, Function2 function2) {
            this.f22182b = objectRef;
            this.f22183c = coroutineScope;
            this.f22184d = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnchoredDraggableKt$restartable$2$1$emit$1 anchoredDraggableKt$restartable$2$1$emit$1;
            C13251<T> c13251;
            if (continuation instanceof AnchoredDraggableKt$restartable$2$1$emit$1) {
                anchoredDraggableKt$restartable$2$1$emit$1 = (AnchoredDraggableKt$restartable$2$1$emit$1) continuation;
                int i3 = anchoredDraggableKt$restartable$2$1$emit$1.f22194q;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anchoredDraggableKt$restartable$2$1$emit$1.f22194q = i3 - Integer.MIN_VALUE;
                } else {
                    anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
                }
            } else {
                anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
            }
            Object obj2 = anchoredDraggableKt$restartable$2$1$emit$1.f22192o;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anchoredDraggableKt$restartable$2$1$emit$1.f22194q;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                Job job = (Job) this.f22182b.f175969b;
                if (job != null) {
                    job.mo148631c(new AnchoredDragFinishedSignal());
                    anchoredDraggableKt$restartable$2$1$emit$1.f22189l = this;
                    anchoredDraggableKt$restartable$2$1$emit$1.f22190m = obj;
                    anchoredDraggableKt$restartable$2$1$emit$1.f22191n = job;
                    anchoredDraggableKt$restartable$2$1$emit$1.f22194q = 1;
                    if (job.mo148636r0(anchoredDraggableKt$restartable$2$1$emit$1) == objF) {
                        return objF;
                    }
                }
                c13251 = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = anchoredDraggableKt$restartable$2$1$emit$1.f22190m;
                c13251 = (C13251) anchoredDraggableKt$restartable$2$1$emit$1.f22189l;
                ResultKt.m150695b(obj2);
            }
            Ref.ObjectRef objectRef = c13251.f22182b;
            CoroutineScope coroutineScope = c13251.f22183c;
            objectRef.f175969b = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(c13251.f22184d, obj, coroutineScope, null), 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$restartable$2(Function0 function0, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f22180n = function0;
        this.f22181o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AnchoredDraggableKt$restartable$2 anchoredDraggableKt$restartable$2 = new AnchoredDraggableKt$restartable$2(this.f22180n, this.f22181o, continuation);
        anchoredDraggableKt$restartable$2.f22179m = obj;
        return anchoredDraggableKt$restartable$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AnchoredDraggableKt$restartable$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f22178l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f22179m;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Flow flowM15833p = SnapshotStateKt.m15833p(this.f22180n);
            C13251 c13251 = new C13251(objectRef, coroutineScope, this.f22181o);
            this.f22178l = 1;
            if (flowM15833p.collect(c13251, this) == objF) {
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
