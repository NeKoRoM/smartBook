package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt", "kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt"}, m150672k = 4, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChannelsKt {
    /* JADX INFO: renamed from: b */
    public static final void m158923b(ReceiveChannel receiveChannel, Throwable th) {
        ChannelsKt__Channels_commonKt.m158946a(receiveChannel, th);
    }

    /* JADX INFO: renamed from: s */
    public static final Object m158940s(ReceiveChannel receiveChannel, SendChannel sendChannel, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m158967s(receiveChannel, sendChannel, continuation);
    }

    /* JADX INFO: renamed from: t */
    public static final Object m158941t(ReceiveChannel receiveChannel, Collection collection, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m158968t(receiveChannel, collection, continuation);
    }

    /* JADX INFO: renamed from: u */
    public static final Object m158942u(ReceiveChannel receiveChannel, Continuation continuation) {
        return ChannelsKt__Channels_commonKt.m158948c(receiveChannel, continuation);
    }

    /* JADX INFO: renamed from: v */
    public static final Object m158943v(ReceiveChannel receiveChannel, Map map, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m158969u(receiveChannel, map, continuation);
    }

    /* JADX INFO: renamed from: w */
    public static final Object m158944w(SendChannel sendChannel, Object obj) {
        return ChannelsKt__ChannelsKt.m158945a(sendChannel, obj);
    }
}
