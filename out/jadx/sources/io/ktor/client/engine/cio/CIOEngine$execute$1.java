package io.ktor.client.engine.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.CIOEngine", m151441f = "CIOEngine.kt", m151442l = {78, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "execute")
final class CIOEngine$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166503l;

    /* JADX INFO: renamed from: m */
    Object f166504m;

    /* JADX INFO: renamed from: n */
    Object f166505n;

    /* JADX INFO: renamed from: o */
    Object f166506o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f166507p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ CIOEngine f166508q;

    /* JADX INFO: renamed from: r */
    int f166509r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOEngine$execute$1(CIOEngine cIOEngine, Continuation continuation) {
        super(continuation);
        this.f166508q = cIOEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166507p = obj;
        this.f166509r |= Integer.MIN_VALUE;
        return this.f166508q.mo146134Z1(null, this);
    }
}
