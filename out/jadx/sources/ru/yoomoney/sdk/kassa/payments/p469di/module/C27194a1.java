package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.json.C14170v8;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.a1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27194a1 extends Lambda implements Function0<Key> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27720a f192461g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27194a1(C27720a c27720a) {
        super(0);
        this.f192461g = c27720a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        C27720a c27720a = this.f192461g;
        c27720a.getClass();
        Intrinsics.m151744j("cipherKey", C14170v8.h.f104159W);
        Key key = c27720a.f193770d.getKey("cipherKey", null);
        if (key != null) {
            return key;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
