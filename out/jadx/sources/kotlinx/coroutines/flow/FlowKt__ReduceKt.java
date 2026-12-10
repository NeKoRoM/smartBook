package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001ar\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022F\u0010\n\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001ax\u0010\u0010\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00028\u00012H\b\u0004\u0010\n\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u0086H¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013\u001a \u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013\u001aD\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001a\u001a\"\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001b\u0010\u0013\u001aF\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016H\u0086@¢\u0006\u0004\b\u001c\u0010\u001a\u001a \u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001d\u0010\u0013\u001a\"\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, m150671d2 = {"S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", "h", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "initial", "acc", "e", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "a", "Lkotlin/Function2;", "", "predicate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "kotlinx-coroutines-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
final /* synthetic */ class FlowKt__ReduceKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m159191a(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e3;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuation;
            int i3 = flowKt__ReduceKt$first$1.f181655o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.f181655o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuation);
        }
        Object obj = flowKt__ReduceKt$first$1.f181654n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$first$1.f181655o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowCollector2 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public Object emit(Object obj2, Continuation continuation2) {
                    objectRef2.f175969b = obj2;
                    throw new AbortFlowException(this);
                }
            };
            try {
                flowKt__ReduceKt$first$1.f181652l = objectRef2;
                flowKt__ReduceKt$first$1.f181653m = flowCollector2;
                flowKt__ReduceKt$first$1.f181655o = 1;
                if (flow.collect(flowCollector2, flowKt__ReduceKt$first$1) == objF) {
                    return objF;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e4) {
                objectRef = objectRef2;
                e3 = e4;
                flowCollector = flowCollector2;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowKt__ReduceKt$first$$inlined$collectWhile$1) flowKt__ReduceKt$first$1.f181653m;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$1.f181652l;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 != NullSurrogateKt.f182189a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m159192b(Flow flow, Function2 function2, Continuation continuation) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Function2 function3;
        Ref.ObjectRef objectRef;
        AbortFlowException e3;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuation;
            int i3 = flowKt__ReduceKt$first$3.f181660p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.f181660p = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuation);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuation);
        }
        Object obj = flowKt__ReduceKt$first$3.f181659o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$first$3.f181660p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowKt__ReduceKt$first$$inlined$collectWhile$2 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2(function2, objectRef2);
            try {
                flowKt__ReduceKt$first$3.f181656l = function2;
                flowKt__ReduceKt$first$3.f181657m = objectRef2;
                flowKt__ReduceKt$first$3.f181658n = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                flowKt__ReduceKt$first$3.f181660p = 1;
                if (flow.collect(flowKt__ReduceKt$first$$inlined$collectWhile$2, flowKt__ReduceKt$first$3) == objF) {
                    return objF;
                }
                function3 = function2;
                objectRef = objectRef2;
            } catch (AbortFlowException e4) {
                function3 = function2;
                objectRef = objectRef2;
                e3 = e4;
                flowCollector = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) flowKt__ReduceKt$first$3.f181658n;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$3.f181657m;
            function3 = (Function2) flowKt__ReduceKt$first$3.f181656l;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 != NullSurrogateKt.f182189a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m159193c(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e3;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) continuation;
            int i3 = flowKt__ReduceKt$firstOrNull$1.f181672o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$1.f181672o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuation);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuation);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.f181671n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$firstOrNull$1.f181672o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            FlowCollector flowCollector2 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public Object emit(Object obj2, Continuation continuation2) {
                    objectRef2.f175969b = obj2;
                    throw new AbortFlowException(this);
                }
            };
            try {
                flowKt__ReduceKt$firstOrNull$1.f181669l = objectRef2;
                flowKt__ReduceKt$firstOrNull$1.f181670m = flowCollector2;
                flowKt__ReduceKt$firstOrNull$1.f181672o = 1;
                if (flow.collect(flowCollector2, flowKt__ReduceKt$firstOrNull$1) == objF) {
                    return objF;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e4) {
                objectRef = objectRef2;
                e3 = e4;
                flowCollector = flowCollector2;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1) flowKt__ReduceKt$firstOrNull$1.f181670m;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$firstOrNull$1.f181669l;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        }
        return objectRef.f175969b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m159194d(Flow flow, Function2 function2, Continuation continuation) {
        FlowKt__ReduceKt$firstOrNull$3 flowKt__ReduceKt$firstOrNull$3;
        Ref.ObjectRef objectRef;
        AbortFlowException e3;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__ReduceKt$firstOrNull$3) {
            flowKt__ReduceKt$firstOrNull$3 = (FlowKt__ReduceKt$firstOrNull$3) continuation;
            int i3 = flowKt__ReduceKt$firstOrNull$3.f181676o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$3.f181676o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuation);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(continuation);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$3.f181675n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$firstOrNull$3.f181676o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            FlowCollector flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2(function2, objectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$3.f181673l = objectRef2;
                flowKt__ReduceKt$firstOrNull$3.f181674m = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                flowKt__ReduceKt$firstOrNull$3.f181676o = 1;
                if (flow.collect(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2, flowKt__ReduceKt$firstOrNull$3) == objF) {
                    return objF;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e4) {
                objectRef = objectRef2;
                e3 = e4;
                flowCollector = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) flowKt__ReduceKt$firstOrNull$3.f181674m;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$firstOrNull$3.f181673l;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        }
        return objectRef.f175969b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m159195e(Flow flow, Object obj, Function3 function3, Continuation continuation) {
        FlowKt__ReduceKt$fold$1 flowKt__ReduceKt$fold$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$fold$1) {
            flowKt__ReduceKt$fold$1 = (FlowKt__ReduceKt$fold$1) continuation;
            int i3 = flowKt__ReduceKt$fold$1.f181679n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$1.f181679n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$1 = new FlowKt__ReduceKt$fold$1(continuation);
            }
        } else {
            flowKt__ReduceKt$fold$1 = new FlowKt__ReduceKt$fold$1(continuation);
        }
        Object obj2 = flowKt__ReduceKt$fold$1.f181678m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$fold$1.f181679n;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = obj;
            FlowCollector flowKt__ReduceKt$fold$2 = new FlowKt__ReduceKt$fold$2(objectRef2, function3);
            flowKt__ReduceKt$fold$1.f181677l = objectRef2;
            flowKt__ReduceKt$fold$1.f181679n = 1;
            if (flow.collect(flowKt__ReduceKt$fold$2, flowKt__ReduceKt$fold$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$fold$1.f181677l;
            ResultKt.m150695b(obj2);
        }
        return objectRef.f175969b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m159196f(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$last$1 flowKt__ReduceKt$last$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$last$1) {
            flowKt__ReduceKt$last$1 = (FlowKt__ReduceKt$last$1) continuation;
            int i3 = flowKt__ReduceKt$last$1.f181688n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$last$1.f181688n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$last$1 = new FlowKt__ReduceKt$last$1(continuation);
            }
        } else {
            flowKt__ReduceKt$last$1 = new FlowKt__ReduceKt$last$1(continuation);
        }
        Object obj = flowKt__ReduceKt$last$1.f181687m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$last$1.f181688n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$last$2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    objectRef2.f175969b = obj2;
                    return Unit.f175455a;
                }
            };
            flowKt__ReduceKt$last$1.f181686l = objectRef2;
            flowKt__ReduceKt$last$1.f181688n = 1;
            if (flow.collect(flowCollector, flowKt__ReduceKt$last$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$last$1.f181686l;
            ResultKt.m150695b(obj);
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 != NullSurrogateKt.f182189a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m159197g(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$lastOrNull$1 flowKt__ReduceKt$lastOrNull$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$lastOrNull$1) {
            flowKt__ReduceKt$lastOrNull$1 = (FlowKt__ReduceKt$lastOrNull$1) continuation;
            int i3 = flowKt__ReduceKt$lastOrNull$1.f181692n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$lastOrNull$1.f181692n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$lastOrNull$1 = new FlowKt__ReduceKt$lastOrNull$1(continuation);
            }
        } else {
            flowKt__ReduceKt$lastOrNull$1 = new FlowKt__ReduceKt$lastOrNull$1(continuation);
        }
        Object obj = flowKt__ReduceKt$lastOrNull$1.f181691m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$lastOrNull$1.f181692n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$lastOrNull$2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    objectRef2.f175969b = obj2;
                    return Unit.f175455a;
                }
            };
            flowKt__ReduceKt$lastOrNull$1.f181690l = objectRef2;
            flowKt__ReduceKt$lastOrNull$1.f181692n = 1;
            if (flow.collect(flowCollector, flowKt__ReduceKt$lastOrNull$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$lastOrNull$1.f181690l;
            ResultKt.m150695b(obj);
        }
        return objectRef.f175969b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m159198h(Flow flow, Function3 function3, Continuation continuation) {
        FlowKt__ReduceKt$reduce$1 flowKt__ReduceKt$reduce$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$reduce$1) {
            flowKt__ReduceKt$reduce$1 = (FlowKt__ReduceKt$reduce$1) continuation;
            int i3 = flowKt__ReduceKt$reduce$1.f181696n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$1.f181696n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$1 = new FlowKt__ReduceKt$reduce$1(continuation);
            }
        } else {
            flowKt__ReduceKt$reduce$1 = new FlowKt__ReduceKt$reduce$1(continuation);
        }
        Object obj = flowKt__ReduceKt$reduce$1.f181695m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$reduce$1.f181696n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowKt__ReduceKt$reduce$2 = new FlowKt__ReduceKt$reduce$2(objectRef2, function3);
            flowKt__ReduceKt$reduce$1.f181694l = objectRef2;
            flowKt__ReduceKt$reduce$1.f181696n = 1;
            if (flow.collect(flowKt__ReduceKt$reduce$2, flowKt__ReduceKt$reduce$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$reduce$1.f181694l;
            ResultKt.m150695b(obj);
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 != NullSurrogateKt.f182189a) {
            return obj2;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final Object m159199i(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) continuation;
            int i3 = flowKt__ReduceKt$single$1.f181705n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.f181705n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(continuation);
            }
        } else {
            flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(continuation);
        }
        Object obj = flowKt__ReduceKt$single$1.f181704m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$single$1.f181705n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$single$2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    Ref.ObjectRef objectRef3 = objectRef2;
                    if (objectRef3.f175969b != NullSurrogateKt.f182189a) {
                        throw new IllegalArgumentException("Flow has more than one element");
                    }
                    objectRef3.f175969b = obj2;
                    return Unit.f175455a;
                }
            };
            flowKt__ReduceKt$single$1.f181703l = objectRef2;
            flowKt__ReduceKt$single$1.f181705n = 1;
            if (flow.collect(flowCollector, flowKt__ReduceKt$single$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$single$1.f181703l;
            ResultKt.m150695b(obj);
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 != NullSurrogateKt.f182189a) {
            return obj2;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m159200j(Flow flow, Continuation continuation) {
        FlowKt__ReduceKt$singleOrNull$1 flowKt__ReduceKt$singleOrNull$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e3;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__ReduceKt$singleOrNull$1) {
            flowKt__ReduceKt$singleOrNull$1 = (FlowKt__ReduceKt$singleOrNull$1) continuation;
            int i3 = flowKt__ReduceKt$singleOrNull$1.f181711o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$singleOrNull$1.f181711o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$singleOrNull$1 = new FlowKt__ReduceKt$singleOrNull$1(continuation);
            }
        } else {
            flowKt__ReduceKt$singleOrNull$1 = new FlowKt__ReduceKt$singleOrNull$1(continuation);
        }
        Object obj = flowKt__ReduceKt$singleOrNull$1.f181710n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$singleOrNull$1.f181711o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f175969b = NullSurrogateKt.f182189a;
            FlowCollector flowCollector2 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public Object emit(Object obj2, Continuation continuation2) {
                    Ref.ObjectRef objectRef3 = objectRef2;
                    Object obj3 = objectRef3.f175969b;
                    Symbol symbol = NullSurrogateKt.f182189a;
                    if (obj3 == symbol) {
                        objectRef3.f175969b = obj2;
                        return Unit.f175455a;
                    }
                    objectRef3.f175969b = symbol;
                    throw new AbortFlowException(this);
                }
            };
            try {
                flowKt__ReduceKt$singleOrNull$1.f181708l = objectRef2;
                flowKt__ReduceKt$singleOrNull$1.f181709m = flowCollector2;
                flowKt__ReduceKt$singleOrNull$1.f181711o = 1;
                if (flow.collect(flowCollector2, flowKt__ReduceKt$singleOrNull$1) == objF) {
                    return objF;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e4) {
                objectRef = objectRef2;
                e3 = e4;
                flowCollector = flowCollector2;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1) flowKt__ReduceKt$singleOrNull$1.f181709m;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$singleOrNull$1.f181708l;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, flowCollector);
            }
        }
        Object obj2 = objectRef.f175969b;
        if (obj2 == NullSurrogateKt.f182189a) {
            return null;
        }
        return obj2;
    }
}
