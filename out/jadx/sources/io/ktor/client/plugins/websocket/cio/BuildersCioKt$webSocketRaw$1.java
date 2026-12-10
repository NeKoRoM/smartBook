package io.ktor.client.plugins.websocket.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.websocket.cio.BuildersCioKt", m151441f = "buildersCio.kt", m151442l = {63, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY, 75, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 75, 75}, m151443m = "webSocketRaw")
final class BuildersCioKt$webSocketRaw$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167368l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167369m;

    /* JADX INFO: renamed from: n */
    int f167370n;

    BuildersCioKt$webSocketRaw$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167369m = obj;
        this.f167370n |= Integer.MIN_VALUE;
        return BuildersCioKt.m146662a(null, null, null, null, null, null, null, this);
    }
}
