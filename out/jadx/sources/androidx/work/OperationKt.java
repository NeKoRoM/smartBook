package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, m150671d2 = {"Landroidx/work/Operation;", "Landroidx/work/Operation$State$SUCCESS;", "a", "(Landroidx/work/Operation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "work-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OperationKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m41926a(Operation operation, Continuation continuation) throws Throwable {
        OperationKt$await$1 operationKt$await$1;
        Object obj;
        if (continuation instanceof OperationKt$await$1) {
            operationKt$await$1 = (OperationKt$await$1) continuation;
            int i3 = operationKt$await$1.f48744n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                operationKt$await$1.f48744n = i3 - Integer.MIN_VALUE;
            } else {
                operationKt$await$1 = new OperationKt$await$1(continuation);
            }
        } else {
            operationKt$await$1 = new OperationKt$await$1(continuation);
        }
        Object objM158345v = operationKt$await$1.f48743m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = operationKt$await$1.f48744n;
        if (i4 == 0) {
            ResultKt.m150695b(objM158345v);
            ListenableFuture result = operation.mo41924a();
            Intrinsics.m151743i(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    if (cause == null) {
                        throw e3;
                    }
                    throw cause;
                }
            } else {
                operationKt$await$1.f48742l = result;
                operationKt$await$1.f48744n = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(operationKt$await$1), 1);
                cancellableContinuationImpl.m158328C();
                result.addListener(new ListenableFutureKt$await$2$1(cancellableContinuationImpl, result), DirectExecutor.INSTANCE);
                cancellableContinuationImpl.mo158298O(new ListenableFutureKt$await$2$2(result));
                objM158345v = cancellableContinuationImpl.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(operationKt$await$1);
                }
                if (objM158345v == objF) {
                    return objF;
                }
            }
            Intrinsics.m151743i(obj, "result.await()");
            return obj;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objM158345v);
        obj = objM158345v;
        Intrinsics.m151743i(obj, "result.await()");
        return obj;
    }
}
