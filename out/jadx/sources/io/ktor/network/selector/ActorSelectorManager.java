package io.ktor.network.selector;

import androidx.compose.animation.core.AbstractC0565k;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u0014R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0013R&\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0013R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066"}, m150671d2 = {"Lio/ktor/network/selector/ActorSelectorManager;", "Lio/ktor/network/selector/SelectorManagerSupport;", "Ljava/io/Closeable;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lio/ktor/network/selector/LockFreeMPSCQueue;", "Lio/ktor/network/selector/Selectable;", "mb", "Ljava/nio/channels/Selector;", "selector", "", "w", "(Lio/ktor/network/selector/LockFreeMPSCQueue;Ljava/nio/channels/Selector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Y", "(Ljava/nio/channels/Selector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "()V", "x", "(Lio/ktor/network/selector/LockFreeMPSCQueue;Ljava/nio/channels/Selector;)V", "K", "(Lio/ktor/network/selector/LockFreeMPSCQueue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "selectable", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Lio/ktor/network/selector/Selectable;)V", CampaignEx.JSON_KEY_AD_K, CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "selectorRef", "Ljava/nio/channels/Selector;", "Ljava/util/concurrent/atomic/AtomicLong;", "f", "Ljava/util/concurrent/atomic/AtomicLong;", "wakeup", "", "inSelect", "Lio/ktor/network/selector/ActorSelectorManager$ContinuationHolder;", "Lkotlin/coroutines/Continuation;", "g", "Lio/ktor/network/selector/ActorSelectorManager$ContinuationHolder;", "continuation", "closed", "h", "Lio/ktor/network/selector/LockFreeMPSCQueue;", "selectionQueue", "i", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ContinuationHolder", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ActorSelectorManager extends SelectorManagerSupport implements Closeable, CoroutineScope {
    private volatile boolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicLong wakeup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ContinuationHolder continuation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LockFreeMPSCQueue selectionQueue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;
    private volatile boolean inSelect;

    @Nullable
    private volatile Selector selectorRef;

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.network.selector.ActorSelectorManager$1", m151441f = "ActorSelectorManager.kt", m151442l = {43}, m151443m = "invokeSuspend")
    static final class C247281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f168383l;

        /* JADX INFO: renamed from: m */
        Object f168384m;

        /* JADX INFO: renamed from: n */
        Object f168385n;

        /* JADX INFO: renamed from: o */
        int f168386o;

        C247281(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ActorSelectorManager.this.new C247281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247281) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.nio.channels.spi.AbstractSelector] */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.nio.channels.Selector] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.nio.channels.Selector] */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.network.selector.ActorSelectorManager, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v3, types: [io.ktor.network.selector.ActorSelectorManager, io.ktor.network.selector.SelectorManagerSupport] */
        /* JADX WARN: Type inference failed for: r1v4, types: [io.ktor.network.selector.ActorSelectorManager, io.ktor.network.selector.SelectorManagerSupport] */
        /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.network.selector.ActorSelectorManager] */
        /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.network.selector.ActorSelectorManager] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            ?? r2;
            Closeable closeable;
            Throwable th;
            ?? r3;
            Closeable closeable2;
            Closeable closeable3;
            ?? r4;
            ?? r5;
            ?? r6;
            ?? r7;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f168386o;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AbstractSelector abstractSelectorOpenSelector = ActorSelectorManager.this.getProvider().openSelector();
                    if (abstractSelectorOpenSelector == null) {
                        throw new IllegalStateException("openSelector() = null");
                    }
                    ActorSelectorManager.this.selectorRef = abstractSelectorOpenSelector;
                    r2 = ActorSelectorManager.this;
                    try {
                        LockFreeMPSCQueue lockFreeMPSCQueue = ((ActorSelectorManager) r2).selectionQueue;
                        this.f168383l = abstractSelectorOpenSelector;
                        this.f168384m = r2;
                        this.f168385n = abstractSelectorOpenSelector;
                        this.f168386o = 1;
                        if (r2.m147531w(lockFreeMPSCQueue, abstractSelectorOpenSelector, this) == objF) {
                            return objF;
                        }
                        AbstractSelector abstractSelector = abstractSelectorOpenSelector;
                        closeable2 = abstractSelector;
                        r7 = abstractSelector;
                        r6 = r2;
                        ((ActorSelectorManager) r6).closed = true;
                        ((ActorSelectorManager) r6).selectionQueue.m147548b();
                        ((ActorSelectorManager) r6).selectorRef = null;
                        r5 = r7;
                        r4 = r6;
                        closeable3 = closeable2;
                    } catch (Throwable th2) {
                        closeable = abstractSelectorOpenSelector;
                        th = th2;
                        r3 = closeable;
                        ((ActorSelectorManager) r2).closed = true;
                        ((ActorSelectorManager) r2).selectionQueue.m147548b();
                        r2.m147586c(r3, th);
                        ((ActorSelectorManager) r2).closed = true;
                        ((ActorSelectorManager) r2).selectionQueue.m147548b();
                        ((ActorSelectorManager) r2).selectorRef = null;
                        r5 = r3;
                        r4 = r2;
                        closeable3 = closeable;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3 = (AbstractSelector) this.f168385n;
                    r2 = (ActorSelectorManager) this.f168384m;
                    closeable = (Closeable) this.f168383l;
                    try {
                        ResultKt.m150695b(obj);
                        r7 = r3;
                        r6 = r2;
                        closeable2 = closeable;
                        ((ActorSelectorManager) r6).closed = true;
                        ((ActorSelectorManager) r6).selectionQueue.m147548b();
                        ((ActorSelectorManager) r6).selectorRef = null;
                        r5 = r7;
                        r4 = r6;
                        closeable3 = closeable2;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            ((ActorSelectorManager) r2).closed = true;
                            ((ActorSelectorManager) r2).selectionQueue.m147548b();
                            r2.m147586c(r3, th);
                            ((ActorSelectorManager) r2).closed = true;
                            ((ActorSelectorManager) r2).selectionQueue.m147548b();
                            ((ActorSelectorManager) r2).selectorRef = null;
                            r5 = r3;
                            r4 = r2;
                            closeable3 = closeable;
                        } catch (Throwable th4) {
                            ((ActorSelectorManager) r2).closed = true;
                            ((ActorSelectorManager) r2).selectionQueue.m147548b();
                            ((ActorSelectorManager) r2).selectorRef = null;
                            r2.m147586c(r3, null);
                            throw th4;
                        }
                    }
                }
                r4.m147586c(r5, null);
                while (true) {
                    Selectable selectable = (Selectable) ((ActorSelectorManager) r4).selectionQueue.m147550d();
                    if (selectable == null) {
                        Unit unit = Unit.f175455a;
                        CloseableKt.m151481a(closeable3, null);
                        return Unit.f175455a;
                    }
                    r4.m147585b(selectable, new ClosedSendChannelException("Failed to apply interest: selector closed"));
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.m151481a(closeable, th5);
                    throw th6;
                }
            }
        }
    }

    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/selector/ActorSelectorManager$ContinuationHolder;", "R", "Lkotlin/coroutines/Continuation;", "C", "", "<init>", "()V", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "ref", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class ContinuationHolder<R, C extends Continuation<? super R>> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final AtomicReference ref = new AtomicReference(null);

        /* JADX INFO: renamed from: b */
        public final boolean m147536b(Object value) {
            Continuation continuation = (Continuation) this.ref.getAndSet(null);
            if (continuation == null) {
                return false;
            }
            continuation.resumeWith(Result.m150685b(value));
            return true;
        }
    }

    public ActorSelectorManager(CoroutineContext context) {
        Intrinsics.m151744j(context, "context");
        this.wakeup = new AtomicLong();
        this.continuation = new ContinuationHolder();
        this.selectionQueue = new LockFreeMPSCQueue();
        this.coroutineContext = context.plus(new CoroutineName("selector"));
        BuildersKt__Builders_commonKt.m158294d(this, null, null, new C247281(null), 3, null);
    }

    /* JADX INFO: renamed from: K */
    private final Object m147521K(LockFreeMPSCQueue lockFreeMPSCQueue, Continuation continuation) {
        Selectable selectable = (Selectable) lockFreeMPSCQueue.m147550d();
        return selectable == null ? m147522W(lockFreeMPSCQueue, continuation) : selectable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: W */
    public final Object m147522W(LockFreeMPSCQueue lockFreeMPSCQueue, Continuation continuation) {
        ActorSelectorManager$receiveOrNullSuspend$1 actorSelectorManager$receiveOrNullSuspend$1;
        ActorSelectorManager actorSelectorManager;
        Object objF;
        if (continuation instanceof ActorSelectorManager$receiveOrNullSuspend$1) {
            actorSelectorManager$receiveOrNullSuspend$1 = (ActorSelectorManager$receiveOrNullSuspend$1) continuation;
            int i3 = actorSelectorManager$receiveOrNullSuspend$1.f168399p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$receiveOrNullSuspend$1.f168399p = i3 - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuation);
            }
        } else {
            actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuation);
        }
        Object obj = actorSelectorManager$receiveOrNullSuspend$1.f168397n;
        Object objF2 = IntrinsicsKt.m151432f();
        int i4 = actorSelectorManager$receiveOrNullSuspend$1.f168399p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            actorSelectorManager = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lockFreeMPSCQueue = (LockFreeMPSCQueue) actorSelectorManager$receiveOrNullSuspend$1.f168396m;
            actorSelectorManager = (ActorSelectorManager) actorSelectorManager$receiveOrNullSuspend$1.f168395l;
            ResultKt.m150695b(obj);
        }
        do {
            Selectable selectable = (Selectable) lockFreeMPSCQueue.m147550d();
            if (selectable != null) {
                return selectable;
            }
            objF = null;
            if (actorSelectorManager.closed) {
                return null;
            }
            actorSelectorManager$receiveOrNullSuspend$1.f168395l = actorSelectorManager;
            actorSelectorManager$receiveOrNullSuspend$1.f168396m = lockFreeMPSCQueue;
            actorSelectorManager$receiveOrNullSuspend$1.f168399p = 1;
            ContinuationHolder continuationHolder = actorSelectorManager.continuation;
            if (lockFreeMPSCQueue.m147549c() && !actorSelectorManager.closed) {
                if (!AbstractC0565k.m3758a(continuationHolder.ref, null, actorSelectorManager$receiveOrNullSuspend$1)) {
                    throw new IllegalStateException("Continuation is already set");
                }
                if ((lockFreeMPSCQueue.m147549c() && !actorSelectorManager.closed) || !AbstractC0565k.m3758a(continuationHolder.ref, actorSelectorManager$receiveOrNullSuspend$1, null)) {
                    objF = IntrinsicsKt.m151432f();
                }
            }
            if (objF == null) {
                objF = Unit.f175455a;
            }
            if (objF == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(actorSelectorManager$receiveOrNullSuspend$1);
            }
        } while (objF != objF2);
        return objF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Y */
    public final Object m147523Y(Selector selector, Continuation continuation) throws IOException {
        ActorSelectorManager$select$1 actorSelectorManager$select$1;
        ActorSelectorManager actorSelectorManager;
        int iSelectNow;
        if (continuation instanceof ActorSelectorManager$select$1) {
            actorSelectorManager$select$1 = (ActorSelectorManager$select$1) continuation;
            int i3 = actorSelectorManager$select$1.f168404p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$select$1.f168404p = i3 - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuation);
            }
        } else {
            actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuation);
        }
        Object obj = actorSelectorManager$select$1.f168402n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = actorSelectorManager$select$1.f168404p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            this.inSelect = true;
            actorSelectorManager$select$1.f168400l = this;
            actorSelectorManager$select$1.f168401m = selector;
            actorSelectorManager$select$1.f168404p = 1;
            if (YieldKt.m158666a(actorSelectorManager$select$1) == objF) {
                return objF;
            }
            actorSelectorManager = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            selector = (Selector) actorSelectorManager$select$1.f168401m;
            actorSelectorManager = (ActorSelectorManager) actorSelectorManager$select$1.f168400l;
            ResultKt.m150695b(obj);
        }
        if (actorSelectorManager.wakeup.get() == 0) {
            iSelectNow = selector.select(500L);
            actorSelectorManager.inSelect = false;
        } else {
            actorSelectorManager.inSelect = false;
            actorSelectorManager.wakeup.set(0L);
            iSelectNow = selector.selectNow();
        }
        return Boxing.m151437e(iSelectNow);
    }

    /* JADX INFO: renamed from: Z */
    private final void m147524Z() {
        Selector selector;
        if (this.wakeup.incrementAndGet() == 1 && this.inSelect && (selector = this.selectorRef) != null) {
            selector.wakeup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0099 -> B:19:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b3 -> B:19:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c3 -> B:19:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00f8 -> B:44:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:53:0x0082
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: w */
    public final java.lang.Object m147531w(io.ktor.network.selector.LockFreeMPSCQueue r11, java.nio.channels.Selector r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.m147531w(io.ktor.network.selector.LockFreeMPSCQueue, java.nio.channels.Selector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: x */
    private final void m147532x(LockFreeMPSCQueue mb, Selector selector) {
        while (true) {
            Selectable selectable = (Selectable) mb.m147550d();
            if (selectable == null) {
                return;
            } else {
                m147584a(selector, selectable);
            }
        }
    }

    @Override // io.ktor.network.selector.SelectorManager
    /* JADX INFO: renamed from: T */
    public void mo147533T(Selectable selectable) {
        SelectionKey selectionKeyKeyFor;
        Intrinsics.m151744j(selectable, "selectable");
        m147585b(selectable, new ClosedChannelException());
        Selector selector = this.selectorRef;
        if (selector == null || (selectionKeyKeyFor = selectable.getChannel().keyFor(selector)) == null) {
            return;
        }
        Intrinsics.m151743i(selectionKeyKeyFor, "keyFor(selector)");
        selectionKeyKeyFor.cancel();
        m147524Z();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        this.selectionQueue.m147548b();
        if (this.continuation.m147536b(Unit.f175455a)) {
            return;
        }
        m147524Z();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport
    /* JADX INFO: renamed from: k */
    protected void mo147534k(Selectable selectable) {
        Intrinsics.m151744j(selectable, "selectable");
        try {
            if (this.selectionQueue.m147547a(selectable)) {
                this.continuation.m147536b(Unit.f175455a);
                m147524Z();
            } else {
                if (!selectable.getChannel().isOpen()) {
                    throw new ClosedChannelException();
                }
                throw new ClosedSelectorException();
            }
        } catch (Throwable th) {
            m147585b(selectable, th);
        }
    }
}
