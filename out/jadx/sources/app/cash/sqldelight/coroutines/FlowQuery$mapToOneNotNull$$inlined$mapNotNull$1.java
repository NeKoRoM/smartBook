package app.cash.sqldelight.coroutines;

import app.cash.sqldelight.Query;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowQuery$mapToOneNotNull$$inlined$mapNotNull$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f49547b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CoroutineContext f49548c;

    /* JADX INFO: renamed from: app.cash.sqldelight.coroutines.FlowQuery$mapToOneNotNull$$inlined$mapNotNull$1$2 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class C37212<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FlowCollector f49549b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineContext f49550c;

        /* JADX INFO: renamed from: app.cash.sqldelight.coroutines.FlowQuery$mapToOneNotNull$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "app.cash.sqldelight.coroutines.FlowQuery$mapToOneNotNull$$inlined$mapNotNull$1$2", m151441f = "FlowExtensions.kt", m151442l = {220, 221}, m151443m = "emit")
        @SourceDebugExtension
        public static final class AnonymousClass1 extends ContinuationImpl {

            /* JADX INFO: renamed from: l */
            /* synthetic */ Object f49551l;

            /* JADX INFO: renamed from: m */
            int f49552m;

            /* JADX INFO: renamed from: n */
            Object f49553n;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f49551l = obj;
                this.f49552m |= Integer.MIN_VALUE;
                return C37212.this.emit(null, this);
            }
        }

        public C37212(FlowCollector flowCollector, CoroutineContext coroutineContext) {
            this.f49549b = flowCollector;
            this.f49550c = coroutineContext;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            FlowCollector flowCollector;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i3 = anonymousClass1.f49552m;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f49552m = i3 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.f49551l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anonymousClass1.f49552m;
            if (i4 != 0) {
                if (i4 == 1) {
                    flowCollector = (FlowCollector) anonymousClass1.f49553n;
                    ResultKt.m150695b(obj2);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj2);
            FlowCollector flowCollector2 = this.f49549b;
            CoroutineContext coroutineContext = this.f49550c;
            FlowQuery$mapToOneNotNull$1$1 flowQuery$mapToOneNotNull$1$1 = new FlowQuery$mapToOneNotNull$1$1((Query) obj, null);
            anonymousClass1.f49553n = flowCollector2;
            anonymousClass1.f49552m = 1;
            Object objM158288g = BuildersKt.m158288g(coroutineContext, flowQuery$mapToOneNotNull$1$1, anonymousClass1);
            if (objM158288g == objF) {
                return objF;
            }
            obj2 = objM158288g;
            flowCollector = flowCollector2;
            if (obj2 != null) {
                anonymousClass1.f49553n = null;
                anonymousClass1.f49552m = 2;
                if (flowCollector.emit(obj2, anonymousClass1) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.f49547b.collect(new C37212(flowCollector, this.f49548c), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
