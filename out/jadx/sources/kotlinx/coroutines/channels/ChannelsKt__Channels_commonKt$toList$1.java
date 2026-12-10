package kotlinx.coroutines.channels;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m151441f = "Channels.common.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "toList")
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180949l;

    /* JADX INFO: renamed from: m */
    Object f180950m;

    /* JADX INFO: renamed from: n */
    Object f180951n;

    /* JADX INFO: renamed from: o */
    Object f180952o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f180953p;

    /* JADX INFO: renamed from: q */
    int f180954q;

    ChannelsKt__Channels_commonKt$toList$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180953p = obj;
        this.f180954q |= Integer.MIN_VALUE;
        return ChannelsKt.m158942u(null, this);
    }
}
