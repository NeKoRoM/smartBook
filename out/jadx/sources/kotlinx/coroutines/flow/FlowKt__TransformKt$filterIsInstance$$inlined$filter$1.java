package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 176)
@SourceDebugExtension
public final class FlowKt__TransformKt$filterIsInstance$$inlined$filter$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181758b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    public static final class C251791 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181759l;

        /* JADX INFO: renamed from: m */
        int f181760m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ FlowKt__TransformKt$filterIsInstance$$inlined$filter$1 f181761n;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181759l = obj;
            this.f181760m |= Integer.MIN_VALUE;
            return this.f181761n.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    @SourceDebugExtension
    public static final class C251802<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FlowCollector f181762b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
        @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", m151441f = "Transform.kt", m151442l = {50}, m151443m = "emit")
        public static final class AnonymousClass1 extends ContinuationImpl {

            /* JADX INFO: renamed from: l */
            /* synthetic */ Object f181763l;

            /* JADX INFO: renamed from: m */
            int f181764m;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f181763l = obj;
                this.f181764m |= Integer.MIN_VALUE;
                return C251802.this.emit(null, this);
            }
        }

        public C251802(FlowCollector flowCollector) {
            this.f181762b = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i3 = anonymousClass1.f181764m;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f181764m = i3 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.f181763l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anonymousClass1.f181764m;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                FlowCollector flowCollector = this.f181762b;
                Intrinsics.m151750p(3, "R");
                if (obj instanceof Object) {
                    anonymousClass1.f181764m = 1;
                    if (flowCollector.emit(obj, anonymousClass1) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj2);
            }
            return Unit.f175455a;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.f181758b;
        Intrinsics.m151749o();
        Object objCollect = flow.collect(new C251802(flowCollector), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
