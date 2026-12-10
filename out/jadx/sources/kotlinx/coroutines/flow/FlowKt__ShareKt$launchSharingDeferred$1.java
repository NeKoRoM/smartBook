package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", m151441f = "Share.kt", m151442l = {336}, m151443m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181725l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181726m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f181727n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CompletableDeferred f181728o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ShareKt$launchSharingDeferred$1(Flow flow, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.f181727n = flow;
        this.f181728o = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.f181727n, this.f181728o, continuation);
        flowKt__ShareKt$launchSharingDeferred$1.f181726m = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181725l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.f181726m;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Flow flow = this.f181727n;
                final CompletableDeferred completableDeferred = this.f181728o;
                FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Ref.ObjectRef objectRef2 = objectRef;
                        MutableStateFlow mutableStateFlow = (MutableStateFlow) objectRef2.f175969b;
                        if (mutableStateFlow != null) {
                            mutableStateFlow.setValue(obj2);
                        } else {
                            CoroutineScope coroutineScope2 = coroutineScope;
                            CompletableDeferred completableDeferred2 = completableDeferred;
                            MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(obj2);
                            completableDeferred2.mo158355w(new ReadonlyStateFlow(mutableStateFlowM159308a, JobKt.m158535n(coroutineScope2.getCoroutineContext())));
                            objectRef2.f175969b = mutableStateFlowM159308a;
                        }
                        return Unit.f175455a;
                    }
                };
                this.f181725l = 1;
                if (flow.collect(flowCollector, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f181728o.mo158354e(th);
            throw th;
        }
    }
}
