package io.ktor.utils.p391io.streams;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.core.ByteReadPacket;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"io/ktor/utils/io/streams/StreamsKt$readerUTF8$1", "Ljava/io/Reader;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", C13832nb.f102296q, "skip", "(J)J", "", "cbuf", "", "off", "len", "read", "([CII)I", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StreamsKt$readerUTF8$1 extends Reader {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ByteReadPacket f170356b;

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f170356b.release();
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int off, int len) {
        Intrinsics.m151744j(cbuf, "cbuf");
        return this.f170356b.m148893w0(cbuf, off, len);
    }

    @Override // java.io.Reader
    public long skip(long n2) {
        int i3;
        char[] cArr = StreamsKt.f170353a;
        int length = cArr.length;
        long j3 = 0;
        while (j3 < n2 && (i3 = read(cArr, 0, (int) Math.min(length, n2 - j3))) != -1) {
            j3 += (long) i3;
        }
        return j3;
    }
}
