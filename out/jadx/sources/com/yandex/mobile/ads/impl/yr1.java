package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class yr1 implements kv0 {
    @Override // com.yandex.mobile.ads.impl.kv0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Metadata mo138322a(mv0 mv0Var) {
        ByteBuffer byteBuffer = mv0Var.f151161d;
        byteBuffer.getClass();
        if (byteBuffer.position() != 0 || !byteBuffer.hasArray() || byteBuffer.arrayOffset() != 0) {
            throw new IllegalArgumentException();
        }
        if (mv0Var.m134518e()) {
            return null;
        }
        return mo116276a(mv0Var, byteBuffer);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected abstract Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer);
}
