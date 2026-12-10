package net.lingala.zip4j.crypto;

import java.util.Random;
import net.lingala.zip4j.crypto.engine.ZipCryptoEngine;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes10.dex */
public class StandardEncrypter implements IEncrypter {

    /* JADX INFO: renamed from: a */
    private ZipCryptoEngine f183570a;

    /* JADX INFO: renamed from: b */
    private byte[] f183571b;

    public StandardEncrypter(String str, int i3) throws ZipException {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("input password is null or empty in standard encrpyter constructor");
        }
        this.f183570a = new ZipCryptoEngine();
        this.f183571b = new byte[12];
        m161236d(str, i3);
    }

    /* JADX INFO: renamed from: b */
    protected static byte[] m161235b(int i3) throws ZipException {
        if (i3 <= 0) {
            throw new ZipException("size is either 0 or less than 0, cannot generate header for standard encryptor");
        }
        byte[] bArr = new byte[i3];
        Random random = new Random();
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = (byte) random.nextInt(256);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    private void m161236d(String str, int i3) throws ZipException {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
        }
        this.f183570a.m161249c(str);
        byte[] bArrM161235b = m161235b(12);
        this.f183571b = bArrM161235b;
        bArrM161235b[11] = (byte) (i3 >> 24);
        if (bArrM161235b.length < 12) {
            throw new ZipException("invalid header bytes generated, cannot perform standard encryption");
        }
        int i4 = 0;
        while (true) {
            byte[] bArr = this.f183571b;
            if (i4 >= bArr.length) {
                return;
            }
            int i5 = bArr[i4] & 255;
            bArr[i4] = (byte) (this.f183570a.m161248b() ^ i5);
            this.f183570a.m161250d((byte) i5);
            i4++;
        }
    }

    @Override // net.lingala.zip4j.crypto.IEncrypter
    /* JADX INFO: renamed from: a */
    public int mo161214a(byte[] bArr, int i3, int i4) throws ZipException {
        if (i4 < 0) {
            throw new ZipException("invalid length specified to decrpyt data");
        }
        while (i3 < i4) {
            try {
                int i5 = bArr[i3] & 255;
                bArr[i3] = (byte) ((this.f183570a.m161248b() & 255) ^ i5);
                this.f183570a.m161250d((byte) i5);
                i3++;
            } catch (Exception e3) {
                throw new ZipException(e3);
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m161237c() {
        return this.f183571b;
    }
}
