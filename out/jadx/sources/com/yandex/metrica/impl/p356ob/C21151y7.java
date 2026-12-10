package com.yandex.metrica.impl.p356ob;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C21151y7 implements InterfaceC20614ea<String, byte[]> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: a */
    public String mo130023a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] mo130024b(@NotNull String str) {
        if (Intrinsics.m151739e("native", str)) {
            str = "JVM";
        }
        Charset charset = Charsets.UTF_8;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
