package ru.yoomoney.sdk.kassa.payments.secure;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC27722c implements Function1<String, String> {

    /* JADX INFO: renamed from: b */
    public final int f193771b;

    /* JADX INFO: renamed from: c */
    public final Function0 f193772c;

    /* JADX INFO: renamed from: d */
    public final Function0 f193773d;

    /* JADX INFO: renamed from: f */
    public Lazy f193774f;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class a extends Lambda implements Function0<Cipher> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
            AbstractC27722c abstractC27722c = AbstractC27722c.this;
            cipher.init(abstractC27722c.f193771b, (Key) abstractC27722c.f193772c.invoke(), new IvParameterSpec((byte[]) abstractC27722c.f193773d.invoke()));
            return cipher;
        }
    }

    public AbstractC27722c(int i3, Function0 function0, Function0 function1) {
        this.f193771b = i3;
        this.f193772c = function0;
        this.f193773d = function1;
        m167142b();
    }

    public /* synthetic */ AbstractC27722c(int i3, Function0 function0, Function0 function1, int i4) {
        this(i3, function0, function1);
    }

    /* JADX INFO: renamed from: b */
    public final void m167142b() {
        this.f193774f = LazyKt.m150666b(new a());
    }
}
