package io.ktor.network.selector;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.selector.ActorSelectorManager", m151441f = "ActorSelectorManager.kt", m151442l = {69, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "process")
final class ActorSelectorManager$process$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168389l;

    /* JADX INFO: renamed from: m */
    Object f168390m;

    /* JADX INFO: renamed from: n */
    Object f168391n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168392o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ActorSelectorManager f168393p;

    /* JADX INFO: renamed from: q */
    int f168394q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActorSelectorManager$process$1(ActorSelectorManager actorSelectorManager, Continuation continuation) {
        super(continuation);
        this.f168393p = actorSelectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168392o = obj;
        this.f168394q |= Integer.MIN_VALUE;
        return this.f168393p.m147531w(null, null, this);
    }
}
