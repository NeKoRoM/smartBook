package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BufferedChannel$sendImpl$1 implements Function4 {

    /* JADX INFO: renamed from: b */
    public static final BufferedChannel$sendImpl$1 f180903b = new BufferedChannel$sendImpl$1();

    /* JADX INFO: renamed from: b */
    public final Void m158855b(ChannelSegment channelSegment, int i3, Object obj, long j3) {
        throw new IllegalStateException("unexpected");
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        return m158855b((ChannelSegment) obj, ((Number) obj2).intValue(), obj3, ((Number) obj4).longValue());
    }
}
