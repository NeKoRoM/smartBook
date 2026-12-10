package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V9 */
/* JADX INFO: loaded from: classes14.dex */
public class C20377V9<T> implements InterfaceC20402W9<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20402W9<T> f146488a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20627en f146489b;

    public C20377V9(@NonNull InterfaceC20402W9<T> interfaceC20402W9, @NonNull C20627en c20627en) {
        this.f146488a = interfaceC20402W9;
        this.f146489b = c20627en;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20402W9
    @NonNull
    /* JADX INFO: renamed from: a */
    public T mo130370a() {
        return this.f146488a.mo130370a();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20402W9
    @NonNull
    /* JADX INFO: renamed from: a */
    public T mo130371a(@NonNull byte[] bArr) throws IOException {
        try {
            C20627en c20627en = this.f146489b;
            c20627en.getClass();
            return this.f146488a.mo130371a(c20627en.m132044a(bArr, 0, bArr.length));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20402W9
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo130689a(@NonNull T t2) {
        try {
            return this.f146489b.m132043a(this.f146488a.mo130689a(t2));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
