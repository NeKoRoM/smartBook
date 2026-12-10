package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.json.C14170v8;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import javax.crypto.KeyGenerator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.p400io.CloseableKt;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.c1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27200c1 extends Lambda implements Function0<Key> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27720a f192470g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27200c1(C27720a c27720a) {
        super(0);
        this.f192470g = c27720a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, FileNotFoundException {
        C27720a c27720a = this.f192470g;
        c27720a.getClass();
        Intrinsics.m151744j("cipherKey", C14170v8.h.f104159W);
        Intrinsics.m151744j("cipherKey", C14170v8.h.f104159W);
        Key key = c27720a.f193770d.getKey("cipherKey", null);
        if (key == null) {
            key = KeyGenerator.getInstance("AES").generateKey();
            c27720a.f193770d.setKeyEntry("cipherKey", key, null, null);
            FileOutputStream fileOutputStreamOpenFileOutput = c27720a.f193767a.openFileOutput(c27720a.f193768b, 0);
            try {
                c27720a.f193770d.store(fileOutputStreamOpenFileOutput, c27720a.f193769c);
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(fileOutputStreamOpenFileOutput, null);
                Intrinsics.m151743i(key, "generateKey().also { gen…        saveStore()\n    }");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(fileOutputStreamOpenFileOutput, th);
                    throw th2;
                }
            }
        }
        return key;
    }
}
