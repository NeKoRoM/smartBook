package kotlinx.p402io;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"kotlinx/io/SinksJvmKt$asByteChannel$1", "Ljava/nio/channels/WritableByteChannel;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "isOpen", "()Z", "Ljava/nio/ByteBuffer;", "source", "", "write", "(Ljava/nio/ByteBuffer;)I", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SinksJvmKt$asByteChannel$1 implements WritableByteChannel {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Sink f182518b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function0 f182519c;

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f182518b.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !((Boolean) this.f182519c.invoke()).booleanValue();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.m151744j(source, "source");
        if (((Boolean) this.f182519c.invoke()).booleanValue()) {
            throw new IllegalStateException("Underlying sink is closed.");
        }
        return SinksJvmKt.m159800a(this.f182518b, source);
    }
}
