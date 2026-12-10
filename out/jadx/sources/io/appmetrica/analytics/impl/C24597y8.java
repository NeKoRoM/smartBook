package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.StateSerializer;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y8 */
/* JADX INFO: loaded from: classes8.dex */
public class C24597y8 implements StateSerializer {

    /* JADX INFO: renamed from: a */
    public final StateSerializer f165992a;

    /* JADX INFO: renamed from: b */
    public final AESEncrypter f165993b;

    public C24597y8(@NonNull StateSerializer<Object> stateSerializer, @NonNull AESEncrypter aESEncrypter) {
        this.f165992a = stateSerializer;
        this.f165993b = aESEncrypter;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return this.f165992a.defaultValue();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final byte[] toByteArray(@NonNull Object obj) {
        try {
            return this.f165993b.encrypt(this.f165992a.toByteArray(obj));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object toState(@NonNull byte[] bArr) throws IOException {
        try {
            return this.f165992a.toState(this.f165993b.decrypt(bArr));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }
}
