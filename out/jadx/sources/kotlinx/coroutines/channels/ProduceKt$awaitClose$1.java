package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ProduceKt", m151441f = "Produce.kt", m151442l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED}, m151443m = "awaitClose")
final class ProduceKt$awaitClose$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181154l;

    /* JADX INFO: renamed from: m */
    Object f181155m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181156n;

    /* JADX INFO: renamed from: o */
    int f181157o;

    ProduceKt$awaitClose$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181156n = obj;
        this.f181157o |= Integer.MIN_VALUE;
        return ProduceKt.m158981a(null, null, this);
    }
}
