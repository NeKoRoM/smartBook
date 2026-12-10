package io.ktor.util;

import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.InputArraysKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/io/InputStream;", "a", "(Lio/ktor/utils/io/core/Input;)Ljava/io/InputStream;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputJvmKt {
    /* JADX INFO: renamed from: a */
    public static final InputStream m148122a(final Input input) {
        Intrinsics.m151744j(input, "<this>");
        return new InputStream() { // from class: io.ktor.util.InputJvmKt$asStream$1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                input.close();
            }

            @Override // java.io.InputStream
            public int read() {
                if (input.m148892w()) {
                    return -1;
                }
                return input.readByte();
            }

            @Override // java.io.InputStream
            public int read(byte[] buffer, int offset, int length) {
                Intrinsics.m151744j(buffer, "buffer");
                if (input.m148892w()) {
                    return -1;
                }
                return InputArraysKt.m148896a(input, buffer, offset, length);
            }

            @Override // java.io.InputStream
            public long skip(long count) {
                return input.m148885i(count);
            }
        };
    }
}
