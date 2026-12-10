package net.lingala.zip4j.crypto;

import com.applovin.exoplayer2.common.base.Ascii;
import net.lingala.zip4j.crypto.engine.ZipCryptoEngine;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes.dex */
public class StandardDecrypter implements IDecrypter {

    /* JADX INFO: renamed from: a */
    private FileHeader f183567a;

    /* JADX INFO: renamed from: b */
    private byte[] f183568b = new byte[4];

    /* JADX INFO: renamed from: c */
    private ZipCryptoEngine f183569c;

    public StandardDecrypter(FileHeader fileHeader, byte[] bArr) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("one of more of the input parameters were null in StandardDecryptor");
        }
        this.f183567a = fileHeader;
        this.f183569c = new ZipCryptoEngine();
        m161234b(bArr);
    }

    @Override // net.lingala.zip4j.crypto.IDecrypter
    /* JADX INFO: renamed from: a */
    public int mo161205a(byte[] bArr, int i3, int i4) throws ZipException {
        if (i3 < 0 || i4 < 0) {
            throw new ZipException("one of the input parameters were null in standard decrpyt data");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            try {
                byte bM161248b = (byte) (((bArr[i5] & 255) ^ this.f183569c.m161248b()) & 255);
                this.f183569c.m161250d(bM161248b);
                bArr[i5] = bM161248b;
            } catch (Exception e3) {
                throw new ZipException(e3);
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    public void m161234b(byte[] bArr) throws ZipException {
        byte[] bArrM161343f = this.f183567a.m161343f();
        byte[] bArr2 = this.f183568b;
        bArr2[3] = (byte) (bArrM161343f[3] & 255);
        byte b3 = bArrM161343f[3];
        byte b4 = (byte) ((b3 >> 8) & 255);
        bArr2[2] = b4;
        byte b5 = (byte) ((b3 >> Ascii.DLE) & 255);
        bArr2[1] = b5;
        byte b6 = (byte) ((b3 >> Ascii.CAN) & 255);
        int i3 = 0;
        bArr2[0] = b6;
        if (b4 > 0 || b5 > 0 || b6 > 0) {
            throw new IllegalStateException("Invalid CRC in File Header");
        }
        String strM161354q = this.f183567a.m161354q();
        if (!Zip4jUtil.m161581x(strM161354q)) {
            throw new ZipException("Wrong password!", 5);
        }
        this.f183569c.m161249c(strM161354q);
        try {
            byte b7 = bArr[0];
            while (i3 < 12) {
                ZipCryptoEngine zipCryptoEngine = this.f183569c;
                zipCryptoEngine.m161250d((byte) (zipCryptoEngine.m161248b() ^ b7));
                i3++;
                if (i3 != 12) {
                    b7 = bArr[i3];
                }
            }
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }
}
