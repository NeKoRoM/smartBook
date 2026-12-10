package org.jose4j.keys;

import java.math.BigInteger;
import org.jose4j.base64url.Base64Url;
import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes14.dex */
public class BigEndianBigInteger {
    /* JADX INFO: renamed from: a */
    public static BigInteger m164039a(String str) {
        return m164040b(new Base64Url().m163814a(str));
    }

    /* JADX INFO: renamed from: b */
    public static BigInteger m164040b(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static String m164041c(BigInteger bigInteger) {
        return new Base64Url().m163818e(m164043e(bigInteger));
    }

    /* JADX INFO: renamed from: d */
    public static String m164042d(BigInteger bigInteger, int i3) {
        return new Base64Url().m163818e(m164044f(bigInteger, i3));
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m164043e(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            byte[] byteArray = bigInteger.toByteArray();
            return (bigInteger.bitLength() % 8 == 0 && byteArray[0] == 0 && byteArray.length > 1) ? ByteUtil.m164072m(byteArray, 1, byteArray.length - 1) : byteArray;
        }
        throw new IllegalArgumentException("Cannot convert negative values to an unsigned magnitude byte array: " + bigInteger);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m164044f(BigInteger bigInteger, int i3) {
        byte[] bArrM164043e = m164043e(bigInteger);
        return i3 > bArrM164043e.length ? ByteUtil.m164063d(new byte[i3 - bArrM164043e.length], bArrM164043e) : bArrM164043e;
    }
}
