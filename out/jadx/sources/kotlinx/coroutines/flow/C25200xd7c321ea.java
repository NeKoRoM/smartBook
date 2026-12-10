package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", m151441f = "Zip.kt", m151442l = {269}, m151443m = "invokeSuspend")
public final class C25200xd7c321ea extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181931l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181932m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow[] f181933n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function7 f181934o;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, m150671d2 = {"<anonymous>", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", m151441f = "Zip.kt", m151442l = {270}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f181935l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f181936m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f181937n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function7 f181938o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, Function7 function7) {
            super(3, continuation);
            this.f181938o = function7;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.f181938o);
            anonymousClass1.f181936m = flowCollector;
            anonymousClass1.f181937n = objArr;
            return anonymousClass1.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f181935l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                FlowCollector flowCollector = (FlowCollector) this.f181936m;
                Object[] objArr = (Object[]) this.f181937n;
                Function7 function7 = this.f181938o;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                this.f181935l = 1;
                InlineMarker.m151732c(6);
                Object objMo16466H = function7.mo16466H(flowCollector, obj2, obj3, obj4, obj5, obj6, this);
                InlineMarker.m151732c(7);
                if (objMo16466H == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25200xd7c321ea(Flow[] flowArr, Continuation continuation, Function7 function7) {
        super(2, continuation);
        this.f181933n = flowArr;
        this.f181934o = function7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C25200xd7c321ea c25200xd7c321ea = new C25200xd7c321ea(this.f181933n, continuation, this.f181934o);
        c25200xd7c321ea.f181932m = obj;
        return c25200xd7c321ea;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((C25200xd7c321ea) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181931l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FlowCollector flowCollector = (FlowCollector) this.f181932m;
            Flow[] flowArr = this.f181933n;
            Function0 function0M159216f = FlowKt__ZipKt.m159216f();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.f181934o);
            this.f181931l = 1;
            if (CombineKt.m159340a(flowCollector, flowArr, function0M159216f, anonymousClass1, this) == objF) {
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
