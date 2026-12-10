package net.lingala.zip4j.crypto;

import java.util.ArrayList;
import java.util.Arrays;
import net.lingala.zip4j.crypto.PBKDF2.MacBasedPRF;
import net.lingala.zip4j.crypto.PBKDF2.PBKDF2Engine;
import net.lingala.zip4j.crypto.PBKDF2.PBKDF2Parameters;
import net.lingala.zip4j.crypto.engine.AESEngine;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes12.dex */
public class AESDecrypter implements IDecrypter {

    /* JADX INFO: renamed from: a */
    private LocalFileHeader f183528a;

    /* JADX INFO: renamed from: b */
    private AESEngine f183529b;

    /* JADX INFO: renamed from: c */
    private MacBasedPRF f183530c;

    /* JADX INFO: renamed from: e */
    private int f183532e;

    /* JADX INFO: renamed from: f */
    private int f183533f;

    /* JADX INFO: renamed from: g */
    private int f183534g;

    /* JADX INFO: renamed from: h */
    private byte[] f183535h;

    /* JADX INFO: renamed from: i */
    private byte[] f183536i;

    /* JADX INFO: renamed from: j */
    private byte[] f183537j;

    /* JADX INFO: renamed from: k */
    private byte[] f183538k;

    /* JADX INFO: renamed from: d */
    private final int f183531d = 2;

    /* JADX INFO: renamed from: l */
    private int f183539l = 1;

    public AESDecrypter(LocalFileHeader localFileHeader, byte[] bArr, byte[] bArr2) throws ZipException {
        if (localFileHeader == null) {
            throw new ZipException("one of the input parameters is null in AESDecryptor Constructor");
        }
        this.f183528a = localFileHeader;
        this.f183538k = null;
        m161204g(bArr, bArr2);
    }

    /* JADX INFO: renamed from: b */
    private byte[] m161203b(byte[] bArr, String str) throws ZipException {
        try {
            return new PBKDF2Engine(new PBKDF2Parameters("HmacSHA1", "ISO-8859-1", bArr, 1000)).m161228f(str, this.f183532e + this.f183533f + 2);
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m161204g(byte[] bArr, byte[] bArr2) throws ZipException {
        LocalFileHeader localFileHeader = this.f183528a;
        if (localFileHeader == null) {
            throw new ZipException("invalid file header in init method of AESDecryptor");
        }
        AESExtraDataRecord aESExtraDataRecordM161379a = localFileHeader.m161379a();
        if (aESExtraDataRecordM161379a == null) {
            throw new ZipException("invalid aes extra data record - in init method of AESDecryptor");
        }
        int iM161272a = aESExtraDataRecordM161379a.m161272a();
        if (iM161272a == 1) {
            this.f183532e = 16;
            this.f183533f = 16;
            this.f183534g = 8;
        } else if (iM161272a == 2) {
            this.f183532e = 24;
            this.f183533f = 24;
            this.f183534g = 12;
        } else {
            if (iM161272a != 3) {
                throw new ZipException("invalid aes key strength for file: " + this.f183528a.m161386h());
            }
            this.f183532e = 32;
            this.f183533f = 32;
            this.f183534g = 16;
        }
        if (!Zip4jUtil.m161581x(this.f183528a.m161391m())) {
            throw new ZipException("empty or null password provided for AES Decryptor");
        }
        byte[] bArrM161203b = m161203b(bArr, this.f183528a.m161391m());
        if (bArrM161203b != null) {
            int length = bArrM161203b.length;
            int i3 = this.f183532e;
            int i4 = this.f183533f;
            if (length == i3 + i4 + 2) {
                byte[] bArr3 = new byte[i3];
                this.f183535h = bArr3;
                this.f183536i = new byte[i4];
                this.f183537j = new byte[2];
                System.arraycopy(bArrM161203b, 0, bArr3, 0, i3);
                System.arraycopy(bArrM161203b, this.f183532e, this.f183536i, 0, this.f183533f);
                System.arraycopy(bArrM161203b, this.f183532e + this.f183533f, this.f183537j, 0, 2);
                byte[] bArr4 = this.f183537j;
                if (bArr4 == null) {
                    throw new ZipException("invalid derived password verifier for AES");
                }
                if (!Arrays.equals(bArr2, bArr4)) {
                    throw new ZipException("Wrong Password for file: " + this.f183528a.m161386h());
                }
                this.f183529b = new AESEngine(this.f183535h);
                MacBasedPRF macBasedPRF = new MacBasedPRF("HmacSHA1");
                this.f183530c = macBasedPRF;
                macBasedPRF.mo161219b(this.f183536i);
                return;
            }
        }
        throw new ZipException("invalid derived key");
    }

    @Override // net.lingala.zip4j.crypto.IDecrypter
    /* JADX INFO: renamed from: a */
    public int mo161205a(byte[] bArr, int i3, int i4) throws ZipException {
        if (this.f183529b == null) {
            throw new ZipException("AES not initialized properly");
        }
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 16;
                byte[] bArr2 = i6 > i4 ? new byte[i4 - i5] : new byte[16];
                System.arraycopy(bArr, i5, bArr2, 0, bArr2.length);
                arrayList.add(bArr2);
                i5 = i6;
            }
            byte[] bArr3 = new byte[16];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                byte[] bArr4 = (byte[]) arrayList.get(i7);
                byte[] bArr5 = new byte[bArr4.length];
                this.f183530c.m161222e(bArr4);
                this.f183529b.m161246e(Raw.m161550i(this.f183539l, 16), bArr3);
                for (int i8 = 0; i8 < bArr4.length; i8++) {
                    bArr5[i8] = (byte) (bArr4[i8] ^ bArr3[i8]);
                }
                arrayList2.add(bArr5);
                this.f183539l++;
            }
            int length = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                System.arraycopy(arrayList2.get(i9), 0, bArr, length, ((byte[]) arrayList2.get(i9)).length);
                length += ((byte[]) arrayList2.get(i9)).length;
            }
            return i4;
        } catch (ZipException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new ZipException(e4);
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m161206c() {
        return this.f183530c.m161221d();
    }

    /* JADX INFO: renamed from: d */
    public int m161207d() {
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public int m161208e() {
        return this.f183534g;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m161209f() {
        return this.f183538k;
    }

    /* JADX INFO: renamed from: h */
    public void m161210h(byte[] bArr) {
        this.f183538k = bArr;
    }
}
