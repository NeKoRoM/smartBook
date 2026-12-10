package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface Hasher extends PrimitiveSink {
    /* JADX INFO: renamed from: c */
    HashCode mo81396c();

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: d */
    Hasher mo81385d(byte b3);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: e */
    Hasher mo81386e(int i3);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: f */
    Hasher mo81387f(long j3);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: g */
    Hasher mo81388g(byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: h */
    Hasher mo81397h(CharSequence charSequence);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: i */
    Hasher mo81389i(byte[] bArr, int i3, int i4);

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: j */
    Hasher mo81398j(CharSequence charSequence, Charset charset);

    /* JADX INFO: renamed from: k */
    Hasher mo81399k(Object obj, Funnel funnel);
}
