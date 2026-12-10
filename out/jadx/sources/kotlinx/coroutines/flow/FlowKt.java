package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__ShareKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, m150672k = 4, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FlowKt {
    /* JADX INFO: renamed from: A */
    public static final Object m159069A(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159191a(flow, continuation);
    }

    /* JADX INFO: renamed from: B */
    public static final Object m159070B(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__ReduceKt.m159192b(flow, function2, continuation);
    }

    /* JADX INFO: renamed from: C */
    public static final Object m159071C(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159193c(flow, continuation);
    }

    /* JADX INFO: renamed from: D */
    public static final Object m159072D(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__ReduceKt.m159194d(flow, function2, continuation);
    }

    /* JADX INFO: renamed from: E */
    public static final ReceiveChannel m159073E(CoroutineScope coroutineScope, long j3) {
        return FlowKt__DelayKt.m159148a(coroutineScope, j3);
    }

    /* JADX INFO: renamed from: F */
    public static final Flow m159074F(Function2 function2) {
        return FlowKt__BuildersKt.m159129d(function2);
    }

    /* JADX INFO: renamed from: G */
    public static final Flow m159075G(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.m159215e(flow, flow2, function3);
    }

    /* JADX INFO: renamed from: H */
    public static final Flow m159076H(Object obj) {
        return FlowKt__BuildersKt.m159130e(obj);
    }

    /* JADX INFO: renamed from: I */
    public static final Flow m159077I(Flow flow, CoroutineContext coroutineContext) {
        return FlowKt__ContextKt.m159145d(flow, coroutineContext);
    }

    /* JADX INFO: renamed from: J */
    public static final Object m159078J(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159196f(flow, continuation);
    }

    /* JADX INFO: renamed from: K */
    public static final Object m159079K(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159197g(flow, continuation);
    }

    /* JADX INFO: renamed from: L */
    public static final Job m159080L(Flow flow, CoroutineScope coroutineScope) {
        return FlowKt__CollectKt.m159140d(flow, coroutineScope);
    }

    /* JADX INFO: renamed from: M */
    public static final Flow m159081M(Flow flow, Function2 function2) {
        return FlowKt__MergeKt.m159182a(flow, function2);
    }

    /* JADX INFO: renamed from: N */
    public static final Flow m159082N(Iterable iterable) {
        return FlowKt__MergeKt.m159183b(iterable);
    }

    /* JADX INFO: renamed from: O */
    public static final Flow m159083O(Flow... flowArr) {
        return FlowKt__MergeKt.m159184c(flowArr);
    }

    /* JADX INFO: renamed from: P */
    public static final Flow m159084P(Flow flow, Function3 function3) {
        return FlowKt__EmittersKt.m159167d(flow, function3);
    }

    /* JADX INFO: renamed from: Q */
    public static final Flow m159085Q(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.m159210b(flow, function2);
    }

    /* JADX INFO: renamed from: R */
    public static final Flow m159086R(Flow flow, Function2 function2) {
        return FlowKt__EmittersKt.m159168e(flow, function2);
    }

    /* JADX INFO: renamed from: S */
    public static final SharedFlow m159087S(SharedFlow sharedFlow, Function2 function2) {
        return FlowKt__ShareKt.m159205e(sharedFlow, function2);
    }

    /* JADX INFO: renamed from: T */
    public static final ReceiveChannel m159088T(Flow flow, CoroutineScope coroutineScope) {
        return FlowKt__ChannelsKt.m159135e(flow, coroutineScope);
    }

    /* JADX INFO: renamed from: U */
    public static final Flow m159089U(ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.m159136f(receiveChannel);
    }

    /* JADX INFO: renamed from: V */
    public static final Object m159090V(Flow flow, Function3 function3, Continuation continuation) {
        return FlowKt__ReduceKt.m159198h(flow, function3, continuation);
    }

    /* JADX INFO: renamed from: W */
    public static final SharedFlow m159091W(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, int i3) {
        return FlowKt__ShareKt.m159206f(flow, coroutineScope, sharingStarted, i3);
    }

    /* JADX INFO: renamed from: X */
    public static final Object m159092X(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159199i(flow, continuation);
    }

    /* JADX INFO: renamed from: Y */
    public static final Object m159093Y(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.m159200j(flow, continuation);
    }

    /* JADX INFO: renamed from: Z */
    public static final StateFlow m159094Z(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, Object obj) {
        return FlowKt__ShareKt.m159207g(flow, coroutineScope, sharingStarted, obj);
    }

    /* JADX INFO: renamed from: a */
    public static final Flow m159095a(Iterable iterable) {
        return FlowKt__BuildersKt.m159126a(iterable);
    }

    /* JADX INFO: renamed from: a0 */
    public static final Flow m159096a0(Flow flow, int i3) {
        return FlowKt__LimitKt.m159180f(flow, i3);
    }

    /* JADX INFO: renamed from: b */
    public static final SharedFlow m159097b(MutableSharedFlow mutableSharedFlow) {
        return FlowKt__ShareKt.m159201a(mutableSharedFlow);
    }

    /* JADX INFO: renamed from: b0 */
    public static final Object m159098b0(Flow flow, Collection collection, Continuation continuation) {
        return FlowKt__CollectionKt.m159141a(flow, collection, continuation);
    }

    /* JADX INFO: renamed from: c */
    public static final StateFlow m159099c(MutableStateFlow mutableStateFlow) {
        return FlowKt__ShareKt.m159202b(mutableStateFlow);
    }

    /* JADX INFO: renamed from: c0 */
    public static final Flow m159100c0(Flow flow, Function3 function3) {
        return FlowKt__MergeKt.m159185d(flow, function3);
    }

    /* JADX INFO: renamed from: d */
    public static final Flow m159101d(Flow flow, int i3, BufferOverflow bufferOverflow) {
        return FlowKt__ContextKt.m159142a(flow, i3, bufferOverflow);
    }

    /* JADX INFO: renamed from: d0 */
    public static final Flow m159102d0(Flow flow, Function3 function3) {
        return FlowKt__LimitKt.m159181g(flow, function3);
    }

    /* JADX INFO: renamed from: e0 */
    public static final Flow m159104e0(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.m159217g(flow, flow2, function3);
    }

    /* JADX INFO: renamed from: f */
    public static final Flow m159105f(Function2 function2) {
        return FlowKt__BuildersKt.m159127b(function2);
    }

    /* JADX INFO: renamed from: g */
    public static final Flow m159106g(Flow flow, Function3 function3) {
        return FlowKt__ErrorsKt.m159169a(flow, function3);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m159107h(Flow flow, FlowCollector flowCollector, Continuation continuation) {
        return FlowKt__ErrorsKt.m159170b(flow, flowCollector, continuation);
    }

    /* JADX INFO: renamed from: i */
    public static final Flow m159108i(Function2 function2) {
        return FlowKt__BuildersKt.m159128c(function2);
    }

    /* JADX INFO: renamed from: j */
    public static final Object m159109j(Flow flow, Continuation continuation) {
        return FlowKt__CollectKt.m159137a(flow, continuation);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m159110k(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__CollectKt.m159138b(flow, function2, continuation);
    }

    /* JADX INFO: renamed from: l */
    public static final Flow m159111l(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.m159212b(flow, flow2, function3);
    }

    /* JADX INFO: renamed from: m */
    public static final Flow m159112m(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        return FlowKt__ZipKt.m159213c(flow, flow2, flow3, function4);
    }

    /* JADX INFO: renamed from: n */
    public static final Flow m159113n(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        return FlowKt__ZipKt.m159214d(flow, flow2, flow3, flow4, function5);
    }

    /* JADX INFO: renamed from: o */
    public static final Flow m159114o(ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.m159132b(receiveChannel);
    }

    /* JADX INFO: renamed from: p */
    public static final Object m159115p(Flow flow, Continuation continuation) {
        return FlowKt__CountKt.m159146a(flow, continuation);
    }

    /* JADX INFO: renamed from: q */
    public static final Object m159116q(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__CountKt.m159147b(flow, function2, continuation);
    }

    /* JADX INFO: renamed from: r */
    public static final Flow m159117r(Flow flow) {
        return FlowKt__DistinctKt.m159160e(flow);
    }

    /* JADX INFO: renamed from: s */
    public static final Flow m159118s(Flow flow, Function2 function2) {
        return FlowKt__DistinctKt.m159161f(flow, function2);
    }

    /* JADX INFO: renamed from: t */
    public static final Flow m159119t(Flow flow, Function1 function1) {
        return FlowKt__DistinctKt.m159162g(flow, function1);
    }

    /* JADX INFO: renamed from: u */
    public static final Flow m159120u(Flow flow, int i3) {
        return FlowKt__LimitKt.m159177c(flow, i3);
    }

    /* JADX INFO: renamed from: v */
    public static final Flow m159121v(Flow flow, Function2 function2) {
        return FlowKt__LimitKt.m159178d(flow, function2);
    }

    /* JADX INFO: renamed from: w */
    public static final Object m159122w(FlowCollector flowCollector, ReceiveChannel receiveChannel, Continuation continuation) {
        return FlowKt__ChannelsKt.m159133c(flowCollector, receiveChannel, continuation);
    }

    /* JADX INFO: renamed from: x */
    public static final Object m159123x(FlowCollector flowCollector, Flow flow, Continuation continuation) {
        return FlowKt__CollectKt.m159139c(flowCollector, flow, continuation);
    }

    /* JADX INFO: renamed from: y */
    public static final void m159124y(FlowCollector flowCollector) {
        FlowKt__EmittersKt.m159165b(flowCollector);
    }

    /* JADX INFO: renamed from: z */
    public static final Flow m159125z(Flow flow) {
        return FlowKt__TransformKt.m159209a(flow);
    }
}
