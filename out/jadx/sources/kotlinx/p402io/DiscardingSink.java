package kotlinx.p402io;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m150671d2 = {"Lkotlinx/io/DiscardingSink;", "Lkotlinx/io/RawSink;", "Lkotlinx/io/Buffer;", "source", "", "byteCount", "", "o", "(Lkotlinx/io/Buffer;J)V", "flush", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class DiscardingSink implements RawSink {
    @Override // kotlinx.p402io.RawSink
    public void close() {
    }

    @Override // kotlinx.p402io.RawSink, java.io.Flushable
    public void flush() {
    }

    @Override // kotlinx.p402io.RawSink
    /* JADX INFO: renamed from: o */
    public void mo159787o(Buffer source, long byteCount) throws EOFException {
        Intrinsics.m151744j(source, "source");
        source.skip(byteCount);
    }
}
