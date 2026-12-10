package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BufferedChannel$receiveImpl$1 implements Function3 {

    /* JADX INFO: renamed from: b */
    public static final BufferedChannel$receiveImpl$1 f180902b = new BufferedChannel$receiveImpl$1();

    /* JADX INFO: renamed from: b */
    public final Void m158854b(ChannelSegment channelSegment, int i3, long j3) {
        throw new IllegalStateException("unexpected");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m158854b((ChannelSegment) obj, ((Number) obj2).intValue(), ((Number) obj3).longValue());
    }
}
