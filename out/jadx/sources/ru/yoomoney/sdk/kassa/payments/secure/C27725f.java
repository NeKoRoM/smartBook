package ru.yoomoney.sdk.kassa.payments.secure;

import android.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27200c1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27203d1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.f */
/* JADX INFO: loaded from: classes7.dex */
public final class C27725f extends AbstractC27722c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27725f(C27200c1 getKey, C27203d1 getIv) {
        super(1, getKey, getIv, 0);
        Intrinsics.m151744j(getKey, "getKey");
        Intrinsics.m151744j(getIv, "getIv");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws BadPaddingException, IllegalBlockSizeException {
        String input = (String) obj;
        Intrinsics.m151744j(input, "input");
        byte[] input2 = input.getBytes(C27723d.f193776a);
        Intrinsics.m151743i(input2, "this as java.lang.String).getBytes(charset)");
        Intrinsics.m151744j(input2, "input");
        Lazy lazy = this.f193774f;
        if (lazy == null) {
            Intrinsics.m151734B("cipher");
            lazy = null;
        }
        byte[] bArrDoFinal = ((Cipher) lazy.getValue()).doFinal(input2);
        Intrinsics.m151743i(bArrDoFinal, "cipher.value.doFinal(input)");
        String strEncodeToString = Base64.encodeToString(bArrDoFinal, 0);
        Intrinsics.m151743i(strEncodeToString, "encodeToString(invoke(in…harset)), Base64.DEFAULT)");
        return strEncodeToString;
    }
}
