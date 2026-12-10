package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.en */
/* JADX INFO: loaded from: classes3.dex */
public class C20627en {

    /* JADX INFO: renamed from: a */
    private final String f147340a;

    /* JADX INFO: renamed from: b */
    private final byte[] f147341b;

    /* JADX INFO: renamed from: c */
    private final byte[] f147342c;

    public C20627en(String str, byte[] bArr, byte[] bArr2) {
        this.f147340a = str;
        this.f147341b = bArr;
        this.f147342c = bArr2;
    }

    @SuppressLint({"TrulyRandom"})
    /* JADX INFO: renamed from: a */
    public byte[] m132043a(byte[] bArr) throws Throwable {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f147341b, "AES");
        Cipher cipher = Cipher.getInstance(this.f147340a);
        cipher.init(1, secretKeySpec, new IvParameterSpec(this.f147342c));
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m132044a(byte[] bArr, int i3, int i4) throws Throwable {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f147341b, "AES");
        Cipher cipher = Cipher.getInstance(this.f147340a);
        cipher.init(2, secretKeySpec, new IvParameterSpec(this.f147342c));
        return cipher.doFinal(bArr, i3, i4);
    }
}
