package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n"}, m150671d2 = {"<anonymous>", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$1$1", m151441f = "Zip.kt", m151442l = {258, 258}, m151443m = "invokeSuspend")
public final class FlowKt__ZipKt$combineUnsafe$1$1 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181970l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181971m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181972n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f181973o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ZipKt$combineUnsafe$1$1(Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.f181973o = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
        Intrinsics.m151749o();
        FlowKt__ZipKt$combineUnsafe$1$1 flowKt__ZipKt$combineUnsafe$1$1 = new FlowKt__ZipKt$combineUnsafe$1$1(this.f181973o, continuation);
        flowKt__ZipKt$combineUnsafe$1$1.f181971m = flowCollector;
        flowKt__ZipKt$combineUnsafe$1$1.f181972n = objArr;
        return flowKt__ZipKt$combineUnsafe$1$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181970l;
        if (i3 != 0) {
            if (i3 == 1) {
                flowCollector = (FlowCollector) this.f181971m;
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
        flowCollector = (FlowCollector) this.f181971m;
        Object[] objArr = (Object[]) this.f181972n;
        Function2 function2 = this.f181973o;
        this.f181971m = flowCollector;
        this.f181970l = 1;
        obj = function2.invoke(objArr, this);
        if (obj == objF) {
            return objF;
        }
        this.f181971m = null;
        this.f181970l = 2;
        if (flowCollector.emit(obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
