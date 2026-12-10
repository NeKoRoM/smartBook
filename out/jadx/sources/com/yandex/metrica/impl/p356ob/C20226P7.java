package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C20226P7 implements InterfaceC20340Tm<File, C20101K7, String> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21124x7 f145887a;

    @VisibleForTesting
    public C20226P7(@NonNull C21124x7 c21124x7) {
        this.f145887a = c21124x7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20340Tm
    @Nullable
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public String mo130154a(@NonNull File file, @NonNull C20101K7 c20101k7) {
        byte[] bArrM131471a;
        FileInputStream fileInputStream;
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                try {
                    fileInputStream = new FileInputStream(new File(absolutePath));
                    try {
                        bArrM131471a = C20368V0.m131471a(fileInputStream, Integer.MAX_VALUE);
                        C20345U2.m131415a((Closeable) fileInputStream);
                    } catch (Throwable unused) {
                        C20345U2.m131415a((Closeable) fileInputStream);
                        bArrM131471a = null;
                    }
                } catch (Throwable unused2) {
                    fileInputStream = null;
                }
            } else {
                bArrM131471a = null;
            }
            if (!C20345U2.m131420a(bArrM131471a)) {
                return C20368V0.m131467a(AbstractC20603e.m131990a(this.f145887a.mo130024b(new C20126L7(bArrM131471a, c20101k7))));
            }
        } catch (Throwable unused3) {
        }
        return null;
    }
}
