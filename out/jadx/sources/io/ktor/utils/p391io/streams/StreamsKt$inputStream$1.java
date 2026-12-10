package io.ktor.utils.p391io.streams;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.core.ByteReadPacket;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"io/ktor/utils/io/streams/StreamsKt$inputStream$1", "Ljava/io/InputStream;", "", "read", "()I", "available", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StreamsKt$inputStream$1 extends InputStream {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ByteReadPacket f170354b;

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.f170354b.m148879Y(), 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f170354b.release();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f170354b.m148892w()) {
            return -1;
        }
        return this.f170354b.readByte() & 255;
    }
}
