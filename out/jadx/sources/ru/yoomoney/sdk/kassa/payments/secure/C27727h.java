package ru.yoomoney.sdk.kassa.payments.secure;

import android.content.SharedPreferences;
import android.util.Base64;
import com.json.C14170v8;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.extensions.C27268i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.h */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C27727h {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f193778a;

    public C27727h(SharedPreferences sp) {
        Intrinsics.m151744j(sp, "sp");
        this.f193778a = sp;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m167144a() {
        Intrinsics.m151744j("cipherIv", C14170v8.h.f104159W);
        String string = this.f193778a.getString("cipherIv", null);
        if (string != null) {
            return Base64.decode(string, 0);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m167145b() {
        Intrinsics.m151744j("cipherIv", C14170v8.h.f104159W);
        byte[] bArrM167144a = m167144a();
        if (bArrM167144a != null) {
            return bArrM167144a;
        }
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        C27268i.m167006b(this.f193778a, "cipherIv", Base64.encodeToString(bArr, 0));
        return bArr;
    }
}
