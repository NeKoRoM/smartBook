package kotlinx.p402io;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"kotlinx/io/SourcesJvmKt$asInputStream$1", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "toString", "()Ljava/lang/String;", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SourcesJvmKt$asInputStream$1 extends InputStream {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f182525b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Source f182526c;

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (((Boolean) this.f182525b.invoke()).booleanValue()) {
            throw new IOException("Underlying source is closed.");
        }
        return (int) Math.min(this.f182526c.getBufferField().getSize(), Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f182526c.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (((Boolean) this.f182525b.invoke()).booleanValue()) {
            throw new IOException("Underlying source is closed.");
        }
        if (this.f182526c.exhausted()) {
            return -1;
        }
        return this.f182526c.readByte() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] data, int offset, int byteCount) throws IOException {
        Intrinsics.m151744j(data, "data");
        if (((Boolean) this.f182525b.invoke()).booleanValue()) {
            throw new IOException("Underlying source is closed.");
        }
        _UtilKt.m159809b(data.length, offset, byteCount);
        return this.f182526c.mo159775F1(data, offset, byteCount + offset);
    }

    public String toString() {
        return this.f182526c + ".asInputStream()";
    }
}
