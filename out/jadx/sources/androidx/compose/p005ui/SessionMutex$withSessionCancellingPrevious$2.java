package androidx.compose.p005ui;

import androidx.compose.animation.core.AbstractC0565k;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", m151441f = "SessionMutex.kt", m151442l = {67, 69}, m151443m = "invokeSuspend")
final class SessionMutex$withSessionCancellingPrevious$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f26016l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f26017m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f26018n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AtomicReference f26019o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f26020p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionMutex$withSessionCancellingPrevious$2(Function1 function1, AtomicReference atomicReference, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f26018n = function1;
        this.f26019o = atomicReference;
        this.f26020p = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.f26018n, this.f26019o, this.f26020p, continuation);
        sessionMutex$withSessionCancellingPrevious$2.f26017m = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SessionMutex.Session session;
        Job job;
        SessionMutex.Session session2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f26016l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f26017m;
                session = new SessionMutex.Session(JobKt.m158535n(coroutineScope.getCoroutineContext()), this.f26018n.invoke(coroutineScope));
                SessionMutex.Session session3 = (SessionMutex.Session) this.f26019o.getAndSet(session);
                if (session3 != null && (job = session3.getJob()) != null) {
                    this.f26017m = session;
                    this.f26016l = 1;
                    if (JobKt.m158528g(job, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    session2 = (SessionMutex.Session) this.f26017m;
                    try {
                        ResultKt.m150695b(obj);
                        AbstractC0565k.m3758a(this.f26019o, session2, null);
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC0565k.m3758a(this.f26019o, session2, null);
                        throw th;
                    }
                }
                session = (SessionMutex.Session) this.f26017m;
                ResultKt.m150695b(obj);
            }
            Function2 function2 = this.f26020p;
            Object value = session.getValue();
            this.f26017m = session;
            this.f26016l = 2;
            obj = function2.invoke(value, this);
            if (obj == objF) {
                return objF;
            }
            session2 = session;
            AbstractC0565k.m3758a(this.f26019o, session2, null);
            return obj;
        } catch (Throwable th2) {
            th = th2;
            session2 = session;
            AbstractC0565k.m3758a(this.f26019o, session2, null);
            throw th;
        }
    }
}
