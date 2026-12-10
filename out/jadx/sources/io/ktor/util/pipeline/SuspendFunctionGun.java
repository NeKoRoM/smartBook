package io.ktor.util.pipeline;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004Ba\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0001\u0012H\u0010\f\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0013\u0010\u001d\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0004\b\"\u0010!RV\u0010\f\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u000b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010\u001f\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010'\u001a\u0004\b%\u0010(\"\u0004\b)\u0010\u0016R\"\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m150671d2 = {"Lio/ktor/util/pipeline/SuspendFunctionGun;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "initial", "context", "", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/util/pipeline/PipelineInterceptorFunction;", "blocks", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/List;)V", "", DevicePublicKeyStringDef.DIRECT, "o", "(Z)Z", "Lkotlin/Result;", "result", TtmlNode.TAG_P, "(Ljava/lang/Object;)V", C13832nb.f102296q, "()V", "continuation", "m", "(Lkotlin/coroutines/Continuation;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subject", "f", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "c", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/coroutines/Continuation;", "Ljava/lang/Object;", "()Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "", "g", "[Lkotlin/coroutines/Continuation;", "suspensions", "", "h", "I", "lastSuspensionIndex", "i", "index", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SuspendFunctionGun<TSubject, TContext> extends PipelineContext<TSubject, TContext> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List blocks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Continuation continuation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Object subject;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Continuation[] suspensions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int lastSuspensionIndex;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendFunctionGun(Object initial, Object context, List blocks) {
        super(context);
        Intrinsics.m151744j(initial, "initial");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(blocks, "blocks");
        this.blocks = blocks;
        this.continuation = new SuspendFunctionGun$continuation$1(this);
        this.subject = initial;
        this.suspensions = new Continuation[blocks.size()];
        this.lastSuspensionIndex = -1;
    }

    /* JADX INFO: renamed from: m */
    private final void m148274m(Continuation continuation) {
        Continuation[] continuationArr = this.suspensions;
        int i3 = this.lastSuspensionIndex + 1;
        this.lastSuspensionIndex = i3;
        continuationArr[i3] = continuation;
    }

    /* JADX INFO: renamed from: n */
    private final void m148275n() {
        int i3 = this.lastSuspensionIndex;
        if (i3 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation[] continuationArr = this.suspensions;
        this.lastSuspensionIndex = i3 - 1;
        continuationArr[i3] = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final boolean m148276o(boolean direct) {
        int i3;
        do {
            i3 = this.index;
            if (i3 == this.blocks.size()) {
                if (direct) {
                    return true;
                }
                Result.Companion companion = Result.INSTANCE;
                m148277p(Result.m150685b(getSubject()));
                return false;
            }
            this.index = i3 + 1;
            try {
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m148277p(Result.m150685b(ResultKt.m150694a(th)));
                return false;
            }
        } while (((Function3) this.blocks.get(i3)).invoke(this, getSubject(), this.continuation) != IntrinsicsKt.m151432f());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m148277p(Object result) {
        int i3 = this.lastSuspensionIndex;
        if (i3 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation continuation = this.suspensions[i3];
        Intrinsics.m151741g(continuation);
        Continuation[] continuationArr = this.suspensions;
        int i4 = this.lastSuspensionIndex;
        this.lastSuspensionIndex = i4 - 1;
        continuationArr[i4] = null;
        if (!Result.m150690g(result)) {
            continuation.resumeWith(result);
            return;
        }
        Throwable thM150688e = Result.m150688e(result);
        Intrinsics.m151741g(thM150688e);
        continuation.resumeWith(Result.m150685b(ResultKt.m150694a(StackTraceRecoverKt.m148268a(thM150688e, continuation))));
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: a */
    public Object mo148229a(Object obj, Continuation continuation) {
        this.index = 0;
        if (this.blocks.size() == 0) {
            return obj;
        }
        m148278q(obj);
        if (this.lastSuspensionIndex < 0) {
            return mo148232e(continuation);
        }
        throw new IllegalStateException("Already started");
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: b */
    public void mo148230b() {
        this.index = this.blocks.size();
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: d, reason: from getter */
    public Object getSubject() {
        return this.subject;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: e */
    public Object mo148232e(Continuation continuation) {
        Object objF;
        if (this.index == this.blocks.size()) {
            objF = getSubject();
        } else {
            m148274m(IntrinsicsKt.m151429c(continuation));
            if (m148276o(true)) {
                m148275n();
                objF = getSubject();
            } else {
                objF = IntrinsicsKt.m151432f();
            }
        }
        if (objF == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objF;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: f */
    public Object mo148233f(Object obj, Continuation continuation) {
        m148278q(obj);
        return mo148232e(continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.continuation.getF175397b();
    }

    /* JADX INFO: renamed from: q */
    public void m148278q(Object obj) {
        Intrinsics.m151744j(obj, "<set-?>");
        this.subject = obj;
    }
}
