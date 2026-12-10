package org.jose4j.jwe.kdf;

import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;
import org.jose4j.lang.ByteUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes2.dex */
public class ConcatKeyDerivationFunction implements ConcatenationKeyDerivationFunctionWithSha256 {

    /* JADX INFO: renamed from: c */
    private static final Logger f186395c = LoggerFactory.m165259i(ConcatKeyDerivationFunction.class);

    /* JADX INFO: renamed from: a */
    private int f186396a;

    /* JADX INFO: renamed from: b */
    private MessageDigest f186397b;

    /* JADX INFO: renamed from: c */
    private boolean m163931c() {
        return false;
    }

    @Override // org.jose4j.jwe.kdf.ConcatenationKeyDerivationFunctionWithSha256
    /* JADX INFO: renamed from: a */
    public byte[] mo163932a(byte[] bArr, int i3, byte[] bArr2) {
        long jM163933b = m163933b(i3);
        if (m163931c()) {
            Logger logger = f186395c;
            logger.mo165249m("reps: {}", String.valueOf(jM163933b));
            logger.mo165249m("otherInfo: {}", ByteUtil.m164073n(bArr2));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i4 = 1; i4 <= jM163933b; i4++) {
            byte[] bArrM164065f = ByteUtil.m164065f(i4);
            if (m163931c()) {
                Logger logger2 = f186395c;
                logger2.mo165249m("rep {} hashing ", Integer.valueOf(i4));
                logger2.mo165249m(" counter: {}", ByteUtil.m164073n(bArrM164065f));
                logger2.mo165249m(" z: {}", ByteUtil.m164073n(bArr));
                logger2.mo165249m(" otherInfo: {}", ByteUtil.m164073n(bArr2));
            }
            this.f186397b.update(bArrM164065f);
            this.f186397b.update(bArr);
            this.f186397b.update(bArr2);
            byte[] bArrDigest = this.f186397b.digest();
            if (m163931c()) {
                f186395c.mo165243e(" k({}): {}", Integer.valueOf(i4), ByteUtil.m164073n(bArrDigest));
            }
            byteArrayOutputStream.write(bArrDigest, 0, bArrDigest.length);
        }
        int iM164062c = ByteUtil.m164062c(i3);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (m163931c()) {
            f186395c.mo165249m("derived key material: {}", ByteUtil.m164073n(byteArray));
        }
        if (byteArray.length != iM164062c) {
            byteArray = ByteUtil.m164072m(byteArray, 0, iM164062c);
            if (m163931c()) {
                f186395c.mo165243e("first {} bits of derived key material: {}", Integer.valueOf(i3), ByteUtil.m164073n(byteArray));
            }
        }
        if (m163931c()) {
            f186395c.mo165249m("final derived key material: {}", ByteUtil.m164073n(byteArray));
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: b */
    long m163933b(int i3) {
        return (int) Math.ceil(i3 / this.f186396a);
    }
}
