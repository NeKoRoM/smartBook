package kotlinx.p402io;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlinx/io/Sink;", "Ljava/nio/ByteBuffer;", "source", "", "a", "(Lkotlinx/io/Sink;Ljava/nio/ByteBuffer;)I", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SinksJvmKt {
    /* JADX INFO: renamed from: a */
    public static final int m159800a(Sink sink, ByteBuffer source) {
        Intrinsics.m151744j(sink, "<this>");
        Intrinsics.m151744j(source, "source");
        long size = sink.getBufferField().getSize();
        BuffersJvmKt.m159789b(sink.getBufferField(), source);
        long size2 = sink.getBufferField().getSize() - size;
        sink.mo159782f0();
        return (int) size2;
    }
}
