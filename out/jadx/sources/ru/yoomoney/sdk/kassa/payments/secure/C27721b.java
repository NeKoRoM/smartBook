package ru.yoomoney.sdk.kassa.payments.secure;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.b */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C27721b {
    /* JADX INFO: renamed from: a */
    public static final KeyStore m167141a(Context context, char[] cArr, InterfaceC27341r interfaceC27341r) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("BouncyCastle");
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("bc.keystore");
            try {
                keyStore.load(fileInputStreamOpenFileInput, cArr);
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(fileInputStreamOpenFileInput, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(fileInputStreamOpenFileInput, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e3) {
            interfaceC27341r.mo167025a(new C27404o0(e3));
            keyStore.load(null);
        }
        Intrinsics.m151743i(keyStore, "getInstance(KEYSTORE_TYP…oad(null)\n        }\n    }");
        return keyStore;
    }
}
