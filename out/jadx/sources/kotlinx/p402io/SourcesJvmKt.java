package kotlinx.p402io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlinx/io/Source;", "Ljava/nio/ByteBuffer;", "sink", "", "a", "(Lkotlinx/io/Source;Ljava/nio/ByteBuffer;)I", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SourcesJvmKt {
    /* JADX INFO: renamed from: a */
    public static final int m159801a(Source source, ByteBuffer sink) {
        Intrinsics.m151744j(source, "<this>");
        Intrinsics.m151744j(sink, "sink");
        if (source.getBuffer().getSize() == 0) {
            source.request(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (source.getBuffer().getSize() == 0) {
                return -1;
            }
        }
        return BuffersJvmKt.m159788a(source.getBuffer(), sink);
    }
}
