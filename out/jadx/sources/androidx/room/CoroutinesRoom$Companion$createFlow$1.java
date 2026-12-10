package androidx.room;

import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\r\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u00040\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/jvm/JvmSuppressWildcards;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.room.CoroutinesRoom$Companion$createFlow$1", m151441f = "CoroutinesRoom.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "invokeSuspend")
final class CoroutinesRoom$Companion$createFlow$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f47043l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f47044m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f47045n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RoomDatabase f47046o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String[] f47047p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Callable f47048q;

    /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1", m151441f = "CoroutinesRoom.kt", m151442l = {136}, m151443m = "invokeSuspend")
    static final class C33711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f47049l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f47050m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ boolean f47051n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ RoomDatabase f47052o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ FlowCollector f47053p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ String[] f47054q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ Callable f47055r;

        /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1", m151441f = "CoroutinesRoom.kt", m151442l = {127, TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f47056l;

            /* JADX INFO: renamed from: m */
            int f47057m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ RoomDatabase f47058n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutinesRoom$Companion$createFlow$1$1$observer$1 f47059o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Channel f47060p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ Callable f47061q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ Channel f47062r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(RoomDatabase roomDatabase, CoroutinesRoom$Companion$createFlow$1$1$observer$1 coroutinesRoom$Companion$createFlow$1$1$observer$1, Channel channel, Callable callable, Channel channel2, Continuation continuation) {
                super(2, continuation);
                this.f47058n = roomDatabase;
                this.f47059o = coroutinesRoom$Companion$createFlow$1$1$observer$1;
                this.f47060p = channel;
                this.f47061q = callable;
                this.f47062r = channel2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f47058n, this.f47059o, this.f47060p, this.f47061q, this.f47062r, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0047 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:21:0x0048  */
            /* JADX WARN: Code duplicated, block: B:24:0x0053 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x003d, B:22:0x004b, B:24:0x0053, B:14:0x0025, B:17:0x0037), top: B:31:0x0008 }] */
            /* JADX WARN: Code duplicated, block: B:26:0x0068 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:27:0x0069  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0066 -> B:8:0x0015). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                    int r1 = r6.f47057m
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L29
                    if (r1 == r3) goto L21
                    if (r1 != r2) goto L19
                    java.lang.Object r1 = r6.f47056l
                    kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                    kotlin.ResultKt.m150695b(r7)     // Catch: java.lang.Throwable -> L17
                L15:
                    r7 = r1
                    goto L3d
                L17:
                    r7 = move-exception
                    goto L77
                L19:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L21:
                    java.lang.Object r1 = r6.f47056l
                    kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                    kotlin.ResultKt.m150695b(r7)     // Catch: java.lang.Throwable -> L17
                    goto L4b
                L29:
                    kotlin.ResultKt.m150695b(r7)
                    androidx.room.RoomDatabase r7 = r6.f47058n
                    androidx.room.InvalidationTracker r7 = r7.getInvalidationTracker()
                    androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1 r1 = r6.f47059o
                    r7.m40424b(r1)
                    kotlinx.coroutines.channels.Channel r7 = r6.f47060p     // Catch: java.lang.Throwable -> L17
                    kotlinx.coroutines.channels.ChannelIterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L17
                L3d:
                    r6.f47056l = r7     // Catch: java.lang.Throwable -> L17
                    r6.f47057m = r3     // Catch: java.lang.Throwable -> L17
                    java.lang.Object r1 = r7.mo158840a(r6)     // Catch: java.lang.Throwable -> L17
                    if (r1 != r0) goto L48
                    return r0
                L48:
                    r5 = r1
                    r1 = r7
                    r7 = r5
                L4b:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L17
                    boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L17
                    if (r7 == 0) goto L69
                    r1.next()     // Catch: java.lang.Throwable -> L17
                    java.util.concurrent.Callable r7 = r6.f47061q     // Catch: java.lang.Throwable -> L17
                    java.lang.Object r7 = r7.call()     // Catch: java.lang.Throwable -> L17
                    kotlinx.coroutines.channels.Channel r4 = r6.f47062r     // Catch: java.lang.Throwable -> L17
                    r6.f47056l = r1     // Catch: java.lang.Throwable -> L17
                    r6.f47057m = r2     // Catch: java.lang.Throwable -> L17
                    java.lang.Object r7 = r4.mo147631H(r7, r6)     // Catch: java.lang.Throwable -> L17
                    if (r7 != r0) goto L15
                    return r0
                L69:
                    androidx.room.RoomDatabase r7 = r6.f47058n
                    androidx.room.InvalidationTracker r7 = r7.getInvalidationTracker()
                    androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1 r0 = r6.f47059o
                    r7.m40437o(r0)
                    kotlin.Unit r7 = kotlin.Unit.f175455a
                    return r7
                L77:
                    androidx.room.RoomDatabase r0 = r6.f47058n
                    androidx.room.InvalidationTracker r0 = r0.getInvalidationTracker()
                    androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1 r1 = r6.f47059o
                    r0.m40437o(r1)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom$Companion$createFlow$1.C33711.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C33711(boolean z2, RoomDatabase roomDatabase, FlowCollector flowCollector, String[] strArr, Callable callable, Continuation continuation) {
            super(2, continuation);
            this.f47051n = z2;
            this.f47052o = roomDatabase;
            this.f47053p = flowCollector;
            this.f47054q = strArr;
            this.f47055r = callable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C33711 c33711 = new C33711(this.f47051n, this.f47052o, this.f47053p, this.f47054q, this.f47055r, continuation);
            c33711.f47050m = obj;
            return c33711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C33711) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Type inference failed for: r7v0, types: [androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContinuationInterceptor continuationInterceptorM40402b;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f47049l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f47050m;
                final Channel channelM158891b = ChannelKt.m158891b(-1, null, null, 6, null);
                final String[] strArr = this.f47054q;
                ?? r7 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1
                    @Override // androidx.room.InvalidationTracker.Observer
                    /* JADX INFO: renamed from: c */
                    public void mo40400c(Set tables2) {
                        Intrinsics.m151744j(tables2, "tables");
                        channelM158891b.mo147629A(Unit.f175455a);
                    }
                };
                channelM158891b.mo147629A(Unit.f175455a);
                TransactionElement transactionElement = (TransactionElement) coroutineScope.getCoroutineContext().get(TransactionElement.INSTANCE);
                if (transactionElement == null || (continuationInterceptorM40402b = transactionElement.getTransactionDispatcher()) == null) {
                    continuationInterceptorM40402b = this.f47051n ? CoroutinesRoomKt.m40402b(this.f47052o) : CoroutinesRoomKt.m40401a(this.f47052o);
                }
                Channel channelM158891b2 = ChannelKt.m158891b(0, null, null, 7, null);
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, continuationInterceptorM40402b, null, new AnonymousClass1(this.f47052o, r7, channelM158891b, this.f47055r, channelM158891b2, null), 2, null);
                FlowCollector flowCollector = this.f47053p;
                this.f47049l = 1;
                if (FlowKt.m159122w(flowCollector, channelM158891b2, this) == objF) {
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
    CoroutinesRoom$Companion$createFlow$1(boolean z2, RoomDatabase roomDatabase, String[] strArr, Callable callable, Continuation continuation) {
        super(2, continuation);
        this.f47045n = z2;
        this.f47046o = roomDatabase;
        this.f47047p = strArr;
        this.f47048q = callable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutinesRoom$Companion$createFlow$1 coroutinesRoom$Companion$createFlow$1 = new CoroutinesRoom$Companion$createFlow$1(this.f47045n, this.f47046o, this.f47047p, this.f47048q, continuation);
        coroutinesRoom$Companion$createFlow$1.f47044m = obj;
        return coroutinesRoom$Companion$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((CoroutinesRoom$Companion$createFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f47043l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C33711 c33711 = new C33711(this.f47045n, this.f47046o, (FlowCollector) this.f47044m, this.f47047p, this.f47048q, null);
            this.f47043l = 1;
            if (CoroutineScopeKt.m158413g(c33711, this) == objF) {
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
