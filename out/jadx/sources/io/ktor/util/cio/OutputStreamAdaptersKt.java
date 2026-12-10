package io.ktor.util.cio;

import com.json.C13832nb;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.jvm.javaio.BlockingKt;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Ljava/nio/charset/Charset;", C13832nb.f102271M, "Ljava/io/Writer;", "a", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/charset/Charset;)Ljava/io/Writer;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputStreamAdaptersKt {
    /* JADX INFO: renamed from: a */
    public static final Writer m148182a(ByteWriteChannel byteWriteChannel, Charset charset) {
        Intrinsics.m151744j(byteWriteChannel, "<this>");
        Intrinsics.m151744j(charset, "charset");
        return new OutputStreamWriter(BlockingKt.m149151g(byteWriteChannel, null, 1, null), charset);
    }
}
