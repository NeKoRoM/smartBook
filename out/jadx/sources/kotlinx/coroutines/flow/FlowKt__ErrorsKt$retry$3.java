package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u00042\u0015\u0010\b\u001a\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "cause", "", "Lkotlin/ParameterName;", "name", "attempt", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", m151441f = "Errors.kt", m151442l = {91}, m151443m = "invokeSuspend")
final class FlowKt__ErrorsKt$retry$3 extends SuspendLambda implements Function4<FlowCollector<Object>, Throwable, Long, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f181521l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181522m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ long f181523n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f181524o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f181525p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ErrorsKt$retry$3(long j3, Function2 function2, Continuation continuation) {
        super(4, continuation);
        this.f181524o = j3;
        this.f181525p = function2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m159174g(FlowCollector flowCollector, Throwable th, long j3, Continuation continuation) {
        FlowKt__ErrorsKt$retry$3 flowKt__ErrorsKt$retry$3 = new FlowKt__ErrorsKt$retry$3(this.f181524o, this.f181525p, continuation);
        flowKt__ErrorsKt$retry$3.f181522m = th;
        flowKt__ErrorsKt$retry$3.f181523n = j3;
        return flowKt__ErrorsKt$retry$3.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181521l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Throwable th = (Throwable) this.f181522m;
            if (this.f181523n < this.f181524o) {
                Function2 function2 = this.f181525p;
                this.f181521l = 1;
                obj = function2.invoke(th, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return Boxing.m151433a(z);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        boolean z2 = ((Boolean) obj).booleanValue();
        return Boxing.m151433a(z2);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        return m159174g((FlowCollector) obj, (Throwable) obj2, ((Number) obj3).longValue(), (Continuation) obj4);
    }
}
