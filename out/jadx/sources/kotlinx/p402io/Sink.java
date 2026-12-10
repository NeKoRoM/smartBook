package kotlinx.p402io;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00068&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u0006\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lkotlinx/io/Sink;", "Lkotlinx/io/RawSink;", "", "flush", "()V", "f0", "Lkotlinx/io/Buffer;", "getBuffer", "()Lkotlinx/io/Buffer;", "getBuffer$annotations", "buffer", "Lkotlinx/io/RealSink;", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Sink extends RawSink {
    /* JADX INFO: renamed from: f0 */
    void mo159782f0();

    @Override // kotlinx.p402io.RawSink, java.io.Flushable
    void flush();

    Buffer getBuffer();
}
