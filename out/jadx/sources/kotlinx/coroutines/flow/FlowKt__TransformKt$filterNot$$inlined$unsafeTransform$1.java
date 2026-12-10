package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\b"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 176)
@SourceDebugExtension
public final class FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181773b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function2 f181774c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    public static final class C251821 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181775l;

        /* JADX INFO: renamed from: m */
        int f181776m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1 f181777n;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181775l = obj;
            this.f181776m |= Integer.MIN_VALUE;
            return this.f181777n.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    @SourceDebugExtension
    public static final class C251832<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FlowCollector f181778b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function2 f181779c;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
        @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", m151441f = "Transform.kt", m151442l = {50, 50}, m151443m = "emit")
        public static final class AnonymousClass1 extends ContinuationImpl {

            /* JADX INFO: renamed from: l */
            /* synthetic */ Object f181780l;

            /* JADX INFO: renamed from: m */
            int f181781m;

            /* JADX INFO: renamed from: o */
            Object f181783o;

            /* JADX INFO: renamed from: p */
            Object f181784p;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f181780l = obj;
                this.f181781m |= Integer.MIN_VALUE;
                return C251832.this.emit(null, this);
            }
        }

        public C251832(FlowCollector flowCollector, Function2 function2) {
            this.f181778b = flowCollector;
            this.f181779c = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            Object obj2;
            FlowCollector flowCollector;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i3 = anonymousClass1.f181781m;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f181781m = i3 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj3 = anonymousClass1.f181780l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anonymousClass1.f181781m;
            if (i4 != 0) {
                if (i4 == 1) {
                    flowCollector = (FlowCollector) anonymousClass1.f181784p;
                    obj2 = anonymousClass1.f181783o;
                    ResultKt.m150695b(obj3);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj3);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj3);
            FlowCollector flowCollector2 = this.f181778b;
            Function2 function2 = this.f181779c;
            anonymousClass1.f181783o = obj;
            anonymousClass1.f181784p = flowCollector2;
            anonymousClass1.f181781m = 1;
            Object objInvoke = function2.invoke(obj, anonymousClass1);
            if (objInvoke == objF) {
                return objF;
            }
            obj2 = obj;
            flowCollector = flowCollector2;
            obj3 = objInvoke;
            if (!((Boolean) obj3).booleanValue()) {
                anonymousClass1.f181783o = null;
                anonymousClass1.f181784p = null;
                anonymousClass1.f181781m = 2;
                if (flowCollector.emit(obj2, anonymousClass1) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.f181773b.collect(new C251832(flowCollector, this.f181774c), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
