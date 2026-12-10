package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "elementAtOrNull")
final class ChannelsKt__DeprecatedKt$elementAtOrNull$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f180995l;

    /* JADX INFO: renamed from: m */
    int f180996m;

    /* JADX INFO: renamed from: n */
    Object f180997n;

    /* JADX INFO: renamed from: o */
    Object f180998o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f180999p;

    /* JADX INFO: renamed from: q */
    int f181000q;

    ChannelsKt__DeprecatedKt$elementAtOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180999p = obj;
        this.f181000q |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158953e(null, 0, this);
    }
}
