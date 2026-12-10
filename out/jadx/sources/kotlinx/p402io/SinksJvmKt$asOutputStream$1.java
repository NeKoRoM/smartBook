package kotlinx.p402io;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"kotlinx/io/SinksJvmKt$asOutputStream$1", "Ljava/io/OutputStream;", "", "byte", "", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "toString", "()Ljava/lang/String;", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SinksJvmKt$asOutputStream$1 extends OutputStream {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f182520b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Sink f182521c;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f182521c.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        if (((Boolean) this.f182520b.invoke()).booleanValue()) {
            return;
        }
        this.f182521c.flush();
    }

    public String toString() {
        return this.f182521c + ".asOutputStream()";
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        if (((Boolean) this.f182520b.invoke()).booleanValue()) {
            throw new IOException("Underlying sink is closed.");
        }
        Sink sink = this.f182521c;
        sink.getBufferField().m159786j((byte) i3);
        sink.mo159782f0();
    }

    @Override // java.io.OutputStream
    public void write(byte[] data, int offset, int byteCount) throws IOException {
        Intrinsics.m151744j(data, "data");
        if (((Boolean) this.f182520b.invoke()).booleanValue()) {
            throw new IOException("Underlying sink is closed.");
        }
        Sink sink = this.f182521c;
        sink.getBufferField().m159785i(data, offset, byteCount + offset);
        sink.mo159782f0();
    }
}
