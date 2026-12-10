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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", m151441f = "Zip.kt", m151442l = {269}, m151443m = "invokeSuspend")
public final class FlowKt__ZipKt$combineTransformUnsafe$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181957l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181958m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow[] f181959n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f181960o;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n"}, m150671d2 = {"<anonymous>", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1", m151441f = "Zip.kt", m151442l = {269}, m151443m = "invokeSuspend")
    public static final class C252051 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f181961l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f181962m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f181963n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function3 f181964o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C252051(Function3 function3, Continuation continuation) {
            super(3, continuation);
            this.f181964o = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
            Intrinsics.m151749o();
            C252051 c252051 = new C252051(this.f181964o, continuation);
            c252051.f181962m = flowCollector;
            c252051.f181963n = objArr;
            return c252051.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f181961l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                FlowCollector flowCollector = (FlowCollector) this.f181962m;
                Object[] objArr = (Object[]) this.f181963n;
                Function3 function3 = this.f181964o;
                this.f181962m = null;
                this.f181961l = 1;
                if (function3.invoke(flowCollector, objArr, this) == objF) {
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
    public FlowKt__ZipKt$combineTransformUnsafe$1(Flow[] flowArr, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f181959n = flowArr;
        this.f181960o = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__ZipKt$combineTransformUnsafe$1 flowKt__ZipKt$combineTransformUnsafe$1 = new FlowKt__ZipKt$combineTransformUnsafe$1(this.f181959n, this.f181960o, continuation);
        flowKt__ZipKt$combineTransformUnsafe$1.f181958m = obj;
        return flowKt__ZipKt$combineTransformUnsafe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((FlowKt__ZipKt$combineTransformUnsafe$1) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181957l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FlowCollector flowCollector = (FlowCollector) this.f181958m;
            Flow[] flowArr = this.f181959n;
            Function0 function0M159216f = FlowKt__ZipKt.m159216f();
            Intrinsics.m151749o();
            C252051 c252051 = new C252051(this.f181960o, null);
            this.f181957l = 1;
            if (CombineKt.m159340a(flowCollector, flowArr, function0M159216f, c252051, this) == objF) {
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
