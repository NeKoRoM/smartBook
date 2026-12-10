package kotlinx.coroutines.debug.internal;

import _COROUTINE.ArtificialStackFrames;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u0012H\u0082\u0010¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0018\u001a\u00020\u00062\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\t2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t*\u00020\u0012H\u0082\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\u00062\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010,\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00050*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\"\u00103\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00105\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b-\u00100\"\u0004\b4\u00102R\"\u00109\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010.\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\"\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020<0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0011\u0010>\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b6\u00100R\u000b\u0010@\u001a\u00020?8\u0002X\u0082\u0004R\u000b\u0010B\u001a\u00020A8\u0002X\u0082\u0004¨\u0006D"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "f", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z", "Lkotlin/coroutines/Continuation;", "frame", "", "state", C13832nb.f102296q, "(Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "m", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/String;)V", "l", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "owner", "o", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "h", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "i", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "j", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)V", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)V", "Ljava/lang/StackTraceElement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/StackTraceElement;", "ARTIFICIAL_FRAME", "Ljava/text/SimpleDateFormat;", "c", "Ljava/text/SimpleDateFormat;", "dateFormat", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "capturedCoroutinesMap", "e", "Z", "getSanitizeStackTraces$kotlinx_coroutines_core", "()Z", "setSanitizeStackTraces$kotlinx_coroutines_core", "(Z)V", "sanitizeStackTraces", "setEnableCreationStackTraces$kotlinx_coroutines_core", "enableCreationStackTraces", "g", "getIgnoreCoroutinesWithEmptyContext", "setIgnoreCoroutinesWithEmptyContext", "ignoreCoroutinesWithEmptyContext", "Lkotlin/jvm/functions/Function1;", "dynamicAttach", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "callerInfoCache", "isInstalled", "Lkotlinx/atomicfu/AtomicInt;", "installations", "Lkotlinx/atomicfu/AtomicLong;", "sequenceNumber", "CoroutineOwner", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public final class DebugProbesImpl {

    /* JADX INFO: renamed from: a */
    public static final DebugProbesImpl f181236a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final StackTraceElement ARTIFICIAL_FRAME;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final SimpleDateFormat dateFormat;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ConcurrentWeakMap capturedCoroutinesMap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static boolean sanitizeStackTraces;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static boolean enableCreationStackTraces;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static boolean ignoreCoroutinesWithEmptyContext;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final Function1 dynamicAttach;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final ConcurrentWeakMap callerInfoCache;

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ DebugProbesImpl$DebugProbesImpl$VolatileWrapper$atomicfu$private f181245j;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000b\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0005¨\u0006\u001f"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/Result;", "result", "", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "c", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "info", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "a", "()Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "frame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class CoroutineOwner<T> implements Continuation<T>, CoroutineStackFrame {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Continuation delegate;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DebugCoroutineInfo info;

        /* JADX INFO: renamed from: a */
        private final StackTraceFrame m159053a() {
            return this.info.getCreationStackBottom();
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public CoroutineStackFrame getCallerFrame() {
            StackTraceFrame stackTraceFrameM159053a = m159053a();
            if (stackTraceFrameM159053a != null) {
                return stackTraceFrameM159053a.getCallerFrame();
            }
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return this.delegate.getContext();
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public StackTraceElement getStackTraceElement() {
            StackTraceFrame stackTraceFrameM159053a = m159053a();
            if (stackTraceFrameM159053a != null) {
                return stackTraceFrameM159053a.getStackTraceElement();
            }
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) {
            DebugProbesImpl.f181236a.m159045j(this);
            this.delegate.resumeWith(result);
        }

        public String toString() {
            return this.delegate.toString();
        }
    }

    static {
        DebugProbesImpl debugProbesImpl = new DebugProbesImpl();
        f181236a = debugProbesImpl;
        ARTIFICIAL_FRAME = new ArtificialStackFrames().m1b();
        dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        capturedCoroutinesMap = new ConcurrentWeakMap(false, 1, null);
        sanitizeStackTraces = true;
        ignoreCoroutinesWithEmptyContext = true;
        dynamicAttach = debugProbesImpl.m159041d();
        callerInfoCache = new ConcurrentWeakMap(true);
        f181245j = new DebugProbesImpl$DebugProbesImpl$VolatileWrapper$atomicfu$private(null);
    }

    private DebugProbesImpl() {
    }

    /* JADX INFO: renamed from: d */
    private final Function1 m159041d() {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            objM150685b = Result.m150685b((Function1) TypeIntrinsics.m151802f(objNewInstance, 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return (Function1) (Result.m150690g(objM150685b) ? null : objM150685b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final boolean m159042f(CoroutineOwner coroutineOwner) {
        Job job;
        CoroutineContext coroutineContextM159030c = coroutineOwner.info.m159030c();
        if (coroutineContextM159030c == null || (job = (Job) coroutineContextM159030c.get(Job.INSTANCE)) == null || !job.mo148634n()) {
            return false;
        }
        capturedCoroutinesMap.remove(coroutineOwner);
        return true;
    }

    /* JADX INFO: renamed from: h */
    private final CoroutineOwner m159043h(Continuation continuation) {
        CoroutineStackFrame coroutineStackFrame = continuation instanceof CoroutineStackFrame ? (CoroutineStackFrame) continuation : null;
        if (coroutineStackFrame != null) {
            return m159044i(coroutineStackFrame);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private final CoroutineOwner m159044i(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof CoroutineOwner)) {
            coroutineStackFrame = coroutineStackFrame.getCallerFrame();
            if (coroutineStackFrame == null) {
                return null;
            }
        }
        return (CoroutineOwner) coroutineStackFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m159045j(CoroutineOwner owner) {
        CoroutineStackFrame coroutineStackFrameM159046l;
        capturedCoroutinesMap.remove(owner);
        CoroutineStackFrame coroutineStackFrameM159033f = owner.info.m159033f();
        if (coroutineStackFrameM159033f == null || (coroutineStackFrameM159046l = m159046l(coroutineStackFrameM159033f)) == null) {
            return;
        }
        callerInfoCache.remove(coroutineStackFrameM159046l);
    }

    /* JADX INFO: renamed from: l */
    private final CoroutineStackFrame m159046l(CoroutineStackFrame coroutineStackFrame) {
        do {
            coroutineStackFrame = coroutineStackFrame.getCallerFrame();
            if (coroutineStackFrame == null) {
                return null;
            }
        } while (coroutineStackFrame.getStackTraceElement() == null);
        return coroutineStackFrame;
    }

    /* JADX INFO: renamed from: m */
    private final void m159047m(CoroutineStackFrame frame, String state) {
        boolean z2;
        if (m159051g()) {
            ConcurrentWeakMap concurrentWeakMap = callerInfoCache;
            DebugCoroutineInfo debugCoroutineInfo = (DebugCoroutineInfo) concurrentWeakMap.remove(frame);
            if (debugCoroutineInfo != null) {
                z2 = false;
            } else {
                CoroutineOwner coroutineOwnerM159044i = m159044i(frame);
                if (coroutineOwnerM159044i == null || (debugCoroutineInfo = coroutineOwnerM159044i.info) == null) {
                    return;
                }
                CoroutineStackFrame coroutineStackFrameM159033f = debugCoroutineInfo.m159033f();
                CoroutineStackFrame coroutineStackFrameM159046l = coroutineStackFrameM159033f != null ? m159046l(coroutineStackFrameM159033f) : null;
                if (coroutineStackFrameM159046l != null) {
                    concurrentWeakMap.remove(coroutineStackFrameM159046l);
                }
                z2 = true;
            }
            Intrinsics.m151742h(frame, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            debugCoroutineInfo.m159037j(state, (Continuation) frame, z2);
            CoroutineStackFrame coroutineStackFrameM159046l2 = m159046l(frame);
            if (coroutineStackFrameM159046l2 == null) {
                return;
            }
            concurrentWeakMap.put(coroutineStackFrameM159046l2, debugCoroutineInfo);
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m159048n(Continuation frame, String state) {
        if (m159051g()) {
            if (ignoreCoroutinesWithEmptyContext && frame.getContext() == EmptyCoroutineContext.f175698b) {
                return;
            }
            if (Intrinsics.m151739e(state, "RUNNING")) {
                CoroutineStackFrame coroutineStackFrame = frame instanceof CoroutineStackFrame ? (CoroutineStackFrame) frame : null;
                if (coroutineStackFrame == null) {
                    return;
                }
                m159047m(coroutineStackFrame, state);
                return;
            }
            CoroutineOwner coroutineOwnerM159043h = m159043h(frame);
            if (coroutineOwnerM159043h == null) {
                return;
            }
            m159049o(coroutineOwnerM159043h, frame, state);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m159049o(CoroutineOwner owner, Continuation frame, String state) {
        if (m159051g()) {
            owner.info.m159037j(state, frame, true);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m159050e() {
        return enableCreationStackTraces;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m159051g() {
        return DebugProbesImpl$DebugProbesImpl$VolatileWrapper$atomicfu$private.f181248a.get(f181245j) > 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m159052k(Continuation frame) {
        m159048n(frame, "RUNNING");
    }
}
