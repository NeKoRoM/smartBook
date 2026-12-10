package io.ktor.utils.p391io.internal.jvm;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "delta", "size", "", "a", "(II)Ljava/lang/Void;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ErrorsKt {
    /* JADX INFO: renamed from: a */
    public static final Void m149129a(int i3, int i4) {
        throw new IllegalStateException("Wrong buffer position change: " + i3 + ". Position should be moved forward only by at most size bytes (size = " + i4 + ')');
    }
}
