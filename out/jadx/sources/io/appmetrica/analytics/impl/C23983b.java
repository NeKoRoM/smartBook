package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b */
/* JADX INFO: loaded from: classes.dex */
public final class C23983b implements InterfaceC23388C8 {

    /* JADX INFO: renamed from: a */
    public final AESEncrypter f164375a;

    public C23983b() {
        this(new C23956a(C24235ka.m145367h().m145374e()));
    }

    public C23983b(AESEncrypter aESEncrypter) {
        this.f164375a = aESEncrypter;
    }

    public C23983b(C23956a c23956a) {
        this(new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c23956a.m144848b(), c23956a.m144847a()));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final EnumC23438E8 m144883a() {
        return EnumC23438E8.AES_VALUE_ENCRYPTION;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // io.appmetrica.analytics.impl.InterfaceC23388C8
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24545w8 mo144015a(@NonNull C23794T5 c23794t5) {
        String strEncodeToString;
        String value = c23794t5.getValue();
        if (TextUtils.isEmpty(value)) {
            strEncodeToString = null;
        } else {
            try {
                byte[] bArrEncrypt = this.f164375a.encrypt(value.getBytes(C16907C.UTF8_NAME));
                if (bArrEncrypt != null) {
                    strEncodeToString = Base64.encodeToString(bArrEncrypt, 0);
                } else {
                    strEncodeToString = null;
                }
            } catch (Throwable unused) {
            }
        }
        c23794t5.setValue(strEncodeToString);
        return new C24545w8(c23794t5, EnumC23438E8.AES_VALUE_ENCRYPTION);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23388C8
    @NonNull
    /* JADX INFO: renamed from: a */
    public final byte[] mo144016a(@Nullable byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            return this.f164375a.decrypt(Base64.decode(bArr, 0));
        } catch (Throwable unused) {
            return bArr2;
        }
    }
}
