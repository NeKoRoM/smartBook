package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\n"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", m151441f = "Zip.kt", m151442l = {29, 29}, m151443m = "invokeSuspend")
final class FlowKt__ZipKt$combine$1$1 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181885l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181886m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181887n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f181888o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ZipKt$combine$1$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.f181888o = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
        FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(this.f181888o, continuation);
        flowKt__ZipKt$combine$1$1.f181886m = flowCollector;
        flowKt__ZipKt$combine$1$1.f181887n = objArr;
        return flowKt__ZipKt$combine$1$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181885l;
        if (i3 != 0) {
            if (i3 == 1) {
                flowCollector = (FlowCollector) this.f181886m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        flowCollector = (FlowCollector) this.f181886m;
        Object[] objArr = (Object[]) this.f181887n;
        Function3 function3 = this.f181888o;
        Object obj2 = objArr[0];
        Object obj3 = objArr[1];
        this.f181886m = flowCollector;
        this.f181885l = 1;
        obj = function3.invoke(obj2, obj3, this);
        if (obj == objF) {
            return objF;
        }
        this.f181886m = null;
        this.f181885l = 2;
        if (flowCollector.emit(obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
