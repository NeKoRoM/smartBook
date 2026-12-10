package androidx.view.compose;

import androidx.view.FullyDrawnReporter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1", m151441f = "ReportDrawn.kt", m151442l = {182}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ReportDrawnKt$ReportDrawnAfter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f1551l;

    /* JADX INFO: renamed from: m */
    int f1552m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FullyDrawnReporter f1553n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f1554o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReportDrawnKt$ReportDrawnAfter$1(FullyDrawnReporter fullyDrawnReporter, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f1553n = fullyDrawnReporter;
        this.f1554o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReportDrawnKt$ReportDrawnAfter$1(this.f1553n, this.f1554o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReportDrawnKt$ReportDrawnAfter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FullyDrawnReporter fullyDrawnReporter;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1552m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FullyDrawnReporter fullyDrawnReporter2 = this.f1553n;
            Function1 function1 = this.f1554o;
            fullyDrawnReporter2.m283c();
            if (!fullyDrawnReporter2.m285e()) {
                try {
                    this.f1551l = fullyDrawnReporter2;
                    this.f1552m = 1;
                    if (function1.invoke(this) == objF) {
                        return objF;
                    }
                    fullyDrawnReporter = fullyDrawnReporter2;
                    fullyDrawnReporter.m286g();
                } catch (Throwable th2) {
                    fullyDrawnReporter = fullyDrawnReporter2;
                    th = th2;
                    fullyDrawnReporter.m286g();
                    throw th;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fullyDrawnReporter = (FullyDrawnReporter) this.f1551l;
            try {
                ResultKt.m150695b(obj);
                fullyDrawnReporter.m286g();
            } catch (Throwable th3) {
                th = th3;
                fullyDrawnReporter.m286g();
                throw th;
            }
        }
        return Unit.f175455a;
    }
}
