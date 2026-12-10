package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface PrimitiveSink {
    /* JADX INFO: renamed from: d */
    PrimitiveSink mo81385d(byte b3);

    /* JADX INFO: renamed from: e */
    PrimitiveSink mo81386e(int i3);

    /* JADX INFO: renamed from: f */
    PrimitiveSink mo81387f(long j3);

    /* JADX INFO: renamed from: g */
    PrimitiveSink mo81388g(byte[] bArr);

    /* JADX INFO: renamed from: h */
    PrimitiveSink mo81397h(CharSequence charSequence);

    /* JADX INFO: renamed from: i */
    PrimitiveSink mo81389i(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: j */
    PrimitiveSink mo81398j(CharSequence charSequence, Charset charset);
}
