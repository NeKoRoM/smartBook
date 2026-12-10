package kotlinx.coroutines.stream;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u000b\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¨\u0006\u000e"}, m150671d2 = {"Lkotlinx/coroutines/stream/StreamFlow;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/stream/Stream;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/stream/Stream;", "stream", "Lkotlinx/atomicfu/AtomicBoolean;", "consumed", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class StreamFlow<T> implements Flow<T> {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182430c = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed$volatile");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Stream stream;
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: kotlinx.coroutines.stream.StreamFlow$collect$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.stream.StreamFlow", m151441f = "Stream.kt", m151442l = {22}, m151443m = "collect")
    static final class C252381 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f182432l;

        /* JADX INFO: renamed from: m */
        Object f182433m;

        /* JADX INFO: renamed from: n */
        Object f182434n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f182435o;

        /* JADX INFO: renamed from: q */
        int f182437q;

        C252381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f182435o = obj;
            this.f182437q |= Integer.MIN_VALUE;
            return StreamFlow.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        C252381 c252381;
        StreamFlow<T> streamFlow;
        FlowCollector flowCollector2;
        Iterator it;
        if (continuation instanceof C252381) {
            c252381 = (C252381) continuation;
            int i3 = c252381.f182437q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c252381.f182437q = i3 - Integer.MIN_VALUE;
            } else {
                c252381 = new C252381(continuation);
            }
        } else {
            c252381 = new C252381(continuation);
        }
        Object obj = c252381.f182435o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c252381.f182437q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (!f182430c.compareAndSet(this, 0, 1)) {
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            try {
                streamFlow = this;
                flowCollector2 = flowCollector;
                it = this.stream.iterator();
            } catch (Throwable th) {
                th = th;
                streamFlow = this;
                streamFlow.stream.close();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c252381.f182434n;
            FlowCollector flowCollector3 = (FlowCollector) c252381.f182433m;
            streamFlow = (StreamFlow) c252381.f182432l;
            try {
                ResultKt.m150695b(obj);
                flowCollector2 = flowCollector3;
            } catch (Throwable th2) {
                th = th2;
                streamFlow.stream.close();
                throw th;
            }
        }
        while (it.hasNext()) {
            Object next = it.next();
            c252381.f182432l = streamFlow;
            c252381.f182433m = flowCollector2;
            c252381.f182434n = it;
            c252381.f182437q = 1;
            if (flowCollector2.emit(next, c252381) == objF) {
                return objF;
            }
        }
        streamFlow.stream.close();
        return Unit.f175455a;
    }
}
