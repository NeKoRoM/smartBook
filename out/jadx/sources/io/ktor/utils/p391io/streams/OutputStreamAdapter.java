package io.ktor.utils.p391io.streams;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.MemoryJvmKt;
import io.ktor.utils.p391io.core.Output;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/streams/OutputStreamAdapter;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/bits/Memory;", "source", "", "offset", "length", "", C13832nb.f102296q, "(Ljava/nio/ByteBuffer;II)V", "m", "()V", "Ljava/io/OutputStream;", CampaignEx.JSON_KEY_AD_K, "Ljava/io/OutputStream;", "stream", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class OutputStreamAdapter extends Output {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final OutputStream stream;

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: m */
    protected void mo148825m() throws IOException {
        this.stream.close();
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: n */
    protected void mo148826n(ByteBuffer source, int offset, int length) throws IOException {
        Intrinsics.m151744j(source, "source");
        if (source.hasArray() && !source.isReadOnly()) {
            this.stream.write(source.array(), source.arrayOffset() + offset, length);
            return;
        }
        byte[] bArr = (byte[]) ByteArraysKt.m149192a().mo147450E1();
        ByteBuffer byteBufferM148724d = MemoryJvmKt.m148724d(source, offset, length);
        while (true) {
            try {
                int iMin = Math.min(byteBufferM148724d.remaining(), bArr.length);
                if (iMin == 0) {
                    ByteArraysKt.m149192a().mo148996J0(bArr);
                    return;
                } else {
                    byteBufferM148724d.get(bArr, 0, iMin);
                    this.stream.write(bArr, 0, iMin);
                }
            } catch (Throwable th) {
                ByteArraysKt.m149192a().mo148996J0(bArr);
                throw th;
            }
        }
    }
}
