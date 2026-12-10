package io.ktor.utils.p391io.core.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "value", "", "name", "", "a", "(JLjava/lang/String;)Ljava/lang/Void;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NumbersKt {
    /* JADX INFO: renamed from: a */
    public static final Void m149016a(long j3, String name) {
        Intrinsics.m151744j(name, "name");
        throw new IllegalArgumentException("Long value " + j3 + " of " + name + " doesn't fit into 32-bit integer");
    }
}
