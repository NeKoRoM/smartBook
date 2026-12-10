package kotlinx.coroutines.flow.internal;

import com.google.api.Service;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m151441f = "Combine.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 76}, m151443m = "invokeSuspend")
final class CombineKt$combineInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f182117l;

    /* JADX INFO: renamed from: m */
    Object f182118m;

    /* JADX INFO: renamed from: n */
    int f182119n;

    /* JADX INFO: renamed from: o */
    int f182120o;

    /* JADX INFO: renamed from: p */
    int f182121p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f182122q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Flow[] f182123r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function0 f182124s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function3 f182125t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ FlowCollector f182126u;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m151441f = "Combine.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
    static final class C252161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f182127l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow[] f182128m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f182129n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AtomicInteger f182130o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Channel f182131p;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Channel f182132b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f182133c;

            AnonymousClass1(Channel channel, int i3) {
                this.f182132b = channel;
                this.f182133c = i3;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
                if (continuation instanceof CombineKt$combineInternal$2$1$1$emit$1) {
                    combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) continuation;
                    int i3 = combineKt$combineInternal$2$1$1$emit$1.f182136n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        combineKt$combineInternal$2$1$1$emit$1.f182136n = i3 - Integer.MIN_VALUE;
                    } else {
                        combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, continuation);
                    }
                } else {
                    combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, continuation);
                }
                Object obj2 = combineKt$combineInternal$2$1$1$emit$1.f182134l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = combineKt$combineInternal$2$1$1$emit$1.f182136n;
                if (i4 != 0) {
                    if (i4 == 1) {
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
                Channel channel = this.f182132b;
                IndexedValue indexedValue = new IndexedValue(this.f182133c, obj);
                combineKt$combineInternal$2$1$1$emit$1.f182136n = 1;
                if (channel.mo147631H(indexedValue, combineKt$combineInternal$2$1$1$emit$1) == objF) {
                    return objF;
                }
                combineKt$combineInternal$2$1$1$emit$1.f182136n = 2;
                if (YieldKt.m158666a(combineKt$combineInternal$2$1$1$emit$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C252161(Flow[] flowArr, int i3, AtomicInteger atomicInteger, Channel channel, Continuation continuation) {
            super(2, continuation);
            this.f182128m = flowArr;
            this.f182129n = i3;
            this.f182130o = atomicInteger;
            this.f182131p = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C252161(this.f182128m, this.f182129n, this.f182130o, this.f182131p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C252161) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f182127l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow[] flowArr = this.f182128m;
                    int i4 = this.f182129n;
                    Flow flow = flowArr[i4];
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f182131p, i4);
                    this.f182127l = 1;
                    if (flow.collect(anonymousClass1, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                if (this.f182130o.decrementAndGet() == 0) {
                    SendChannel.DefaultImpls.m158990a(this.f182131p, null, 1, null);
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                if (this.f182130o.decrementAndGet() == 0) {
                    SendChannel.DefaultImpls.m158990a(this.f182131p, null, 1, null);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$combineInternal$2(Flow[] flowArr, Function0 function0, Function3 function3, FlowCollector flowCollector, Continuation continuation) {
        super(2, continuation);
        this.f182123r = flowArr;
        this.f182124s = function0;
        this.f182125t = function3;
        this.f182126u = flowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.f182123r, this.f182124s, this.f182125t, this.f182126u, continuation);
        combineKt$combineInternal$2.f182122q = obj;
        return combineKt$combineInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CombineKt$combineInternal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[LOOP:0: B:28:0x00c9->B:48:?, LOOP_START, PHI: r6 r10
      0x00c9: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c4, B:48:?] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r10v8 kotlin.collections.IndexedValue) = (r10v7 kotlin.collections.IndexedValue), (r10v21 kotlin.collections.IndexedValue) binds: [B:25:0x00c4, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    /* JADX WARN: Code duplicated, block: B:43:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee A[EDGE_INSN: B:46:0x00ee->B:35:0x00ee BREAK  A[LOOP:0: B:28:0x00c9->B:48:?], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0134 -> B:45:0x0136). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
