package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/SharingCommand;", "count", "", "Lkotlin/ParameterName;", "name", "value"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m151441f = "SharingStarted.kt", m151442l = {174, 176, 178, 179, 181}, m151443m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f182027l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f182028m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ int f182029n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ StartedWhileSubscribed f182030o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartedWhileSubscribed$command$1(StartedWhileSubscribed startedWhileSubscribed, Continuation continuation) {
        super(3, continuation);
        this.f182030o = startedWhileSubscribed;
    }

    /* JADX INFO: renamed from: g */
    public final Object m159302g(FlowCollector flowCollector, int i3, Continuation continuation) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.f182030o, continuation);
        startedWhileSubscribed$command$1.f182028m = flowCollector;
        startedWhileSubscribed$command$1.f182029n = i3;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m159302g((FlowCollector) obj, ((Number) obj2).intValue(), (Continuation) obj3);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        SharingCommand sharingCommand;
        long j3;
        SharingCommand sharingCommand2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f182027l;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    flowCollector = (FlowCollector) this.f182028m;
                    ResultKt.m150695b(obj);
                    if (this.f182030o.replayExpiration > 0) {
                        sharingCommand = SharingCommand.STOP;
                        this.f182028m = flowCollector;
                        this.f182027l = 3;
                        if (flowCollector.emit(sharingCommand, this) == objF) {
                            return objF;
                        }
                        j3 = this.f182030o.replayExpiration;
                        this.f182028m = flowCollector;
                        this.f182027l = 4;
                        if (DelayKt.m158438b(j3, this) == objF) {
                            return objF;
                        }
                    }
                } else if (i3 == 3) {
                    flowCollector = (FlowCollector) this.f182028m;
                    ResultKt.m150695b(obj);
                    j3 = this.f182030o.replayExpiration;
                    this.f182028m = flowCollector;
                    this.f182027l = 4;
                    if (DelayKt.m158438b(j3, this) == objF) {
                        return objF;
                    }
                } else if (i3 == 4) {
                    flowCollector = (FlowCollector) this.f182028m;
                    ResultKt.m150695b(obj);
                } else if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                this.f182028m = null;
                this.f182027l = 5;
                if (flowCollector.emit(sharingCommand2, this) == objF) {
                    return objF;
                }
            }
            ResultKt.m150695b(obj);
        } else {
            ResultKt.m150695b(obj);
            flowCollector = (FlowCollector) this.f182028m;
            if (this.f182029n > 0) {
                SharingCommand sharingCommand3 = SharingCommand.START;
                this.f182027l = 1;
                if (flowCollector.emit(sharingCommand3, this) == objF) {
                    return objF;
                }
            } else {
                long j4 = this.f182030o.stopTimeout;
                this.f182028m = flowCollector;
                this.f182027l = 2;
                if (DelayKt.m158438b(j4, this) == objF) {
                    return objF;
                }
                if (this.f182030o.replayExpiration > 0) {
                    sharingCommand = SharingCommand.STOP;
                    this.f182028m = flowCollector;
                    this.f182027l = 3;
                    if (flowCollector.emit(sharingCommand, this) == objF) {
                        return objF;
                    }
                    j3 = this.f182030o.replayExpiration;
                    this.f182028m = flowCollector;
                    this.f182027l = 4;
                    if (DelayKt.m158438b(j3, this) == objF) {
                        return objF;
                    }
                }
                sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                this.f182028m = null;
                this.f182027l = 5;
                if (flowCollector.emit(sharingCommand2, this) == objF) {
                    return objF;
                }
            }
        }
        return Unit.f175455a;
    }
}
