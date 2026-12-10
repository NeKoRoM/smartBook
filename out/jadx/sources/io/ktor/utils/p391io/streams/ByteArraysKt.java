package io.ktor.utils.p391io.streams;

import io.ktor.utils.p391io.pool.DefaultPool;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", "a", "Lio/ktor/utils/io/pool/DefaultPool;", "()Lio/ktor/utils/io/pool/DefaultPool;", "ByteArrayPool", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteArraysKt {

    /* JADX INFO: renamed from: a */
    private static final DefaultPool f170350a = new DefaultPool<byte[]>() { // from class: io.ktor.utils.io.streams.ByteArraysKt$ByteArrayPool$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.p391io.pool.DefaultPool
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public final byte[] mo146819e() {
            return new byte[4096];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.p391io.pool.DefaultPool
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final void mo148016j(byte[] instance) {
            Intrinsics.m151744j(instance, "instance");
            if (instance.length == 4096) {
                super.mo148016j(instance);
                return;
            }
            throw new IllegalArgumentException(("Unable to recycle buffer of wrong size: " + instance.length + " != 4096").toString());
        }
    };

    /* JADX INFO: renamed from: a */
    public static final DefaultPool m149192a() {
        return f170350a;
    }
}
