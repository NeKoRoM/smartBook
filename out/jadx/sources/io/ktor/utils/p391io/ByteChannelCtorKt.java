package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "content", "Lio/ktor/utils/io/ByteReadChannel;", "a", "([B)Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteChannelCtorKt {
    /* JADX INFO: renamed from: a */
    public static final ByteReadChannel m148486a(byte[] content) {
        Intrinsics.m151744j(content, "content");
        return ByteChannelKt.m148491e(content, 0, content.length);
    }
}
