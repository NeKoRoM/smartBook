package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fn */
/* JADX INFO: loaded from: classes8.dex */
public class C20654fn implements InterfaceC20789kn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20627en f147413a;

    C20654fn() {
        this(new C20600dn(C20219P0.m130902i().m130910f()));
    }

    C20654fn(@NonNull C20600dn c20600dn) {
        this(new C20627en(AESEncrypter.DEFAULT_ALGORITHM, c20600dn.m131987b(), c20600dn.m131986a()));
    }

    @VisibleForTesting
    C20654fn(@NonNull C20627en c20627en) {
        this.f147413a = c20627en;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20789kn
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20762jn mo132131a(@NonNull C20766k0 c20766k0) {
        String strEncodeToString;
        String strM132433p = c20766k0.m132433p();
        if (TextUtils.isEmpty(strM132433p)) {
            strEncodeToString = null;
        } else {
            try {
                byte[] bArrM132043a = this.f147413a.m132043a(strM132433p.getBytes(C16907C.UTF8_NAME));
                if (bArrM132043a != null) {
                    strEncodeToString = Base64.encodeToString(bArrM132043a, 0);
                } else {
                    strEncodeToString = null;
                }
            } catch (Throwable unused) {
            }
        }
        return new C20762jn(c20766k0.mo131277f(strEncodeToString), EnumC20843mn.AES_VALUE_ENCRYPTION);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20789kn
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo132132a(@Nullable byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            C20627en c20627en = this.f147413a;
            c20627en.getClass();
            return c20627en.m132044a(bArrDecode, 0, bArrDecode.length);
        } catch (Throwable unused) {
            return bArr2;
        }
    }
}
