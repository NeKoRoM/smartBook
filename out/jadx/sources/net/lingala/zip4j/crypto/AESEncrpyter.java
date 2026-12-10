package net.lingala.zip4j.crypto;

import java.util.ArrayList;
import java.util.Random;
import net.lingala.zip4j.crypto.PBKDF2.MacBasedPRF;
import net.lingala.zip4j.crypto.PBKDF2.PBKDF2Engine;
import net.lingala.zip4j.crypto.PBKDF2.PBKDF2Parameters;
import net.lingala.zip4j.crypto.engine.AESEngine;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes5.dex */
public class AESEncrpyter implements IEncrypter {

    /* JADX INFO: renamed from: a */
    private String f183540a;

    /* JADX INFO: renamed from: b */
    private int f183541b;

    /* JADX INFO: renamed from: c */
    private AESEngine f183542c;

    /* JADX INFO: renamed from: d */
    private MacBasedPRF f183543d;

    /* JADX INFO: renamed from: e */
    private int f183544e;

    /* JADX INFO: renamed from: f */
    private int f183545f;

    /* JADX INFO: renamed from: g */
    private int f183546g;

    /* JADX INFO: renamed from: i */
    private byte[] f183548i;

    /* JADX INFO: renamed from: j */
    private byte[] f183549j;

    /* JADX INFO: renamed from: k */
    private byte[] f183550k;

    /* JADX INFO: renamed from: l */
    private byte[] f183551l;

    /* JADX INFO: renamed from: m */
    private boolean f183552m;

    /* JADX INFO: renamed from: h */
    private final int f183547h = 2;

    /* JADX INFO: renamed from: n */
    private int f183553n = 1;

    /* JADX INFO: renamed from: o */
    private byte[] f183554o = new byte[16];

    /* JADX INFO: renamed from: p */
    private byte[] f183555p = new byte[16];

    /* JADX INFO: renamed from: q */
    private byte[] f183556q = new byte[16];

    public AESEncrpyter(String str, int i3) throws ZipException {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("input password is empty or null in AES encrypter constructor");
        }
        if (i3 != 1 && i3 != 3) {
            throw new ZipException("Invalid key strength in AES encrypter constructor");
        }
        this.f183540a = str;
        this.f183541b = i3;
        this.f183552m = false;
        m161213g();
    }

    /* JADX INFO: renamed from: b */
    private byte[] m161211b(byte[] bArr, String str) throws ZipException {
        try {
            return new PBKDF2Engine(new PBKDF2Parameters("HmacSHA1", "ISO-8859-1", bArr, 1000)).m161228f(str, this.f183544e + this.f183545f + 2);
        } catch (Exception e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m161212c(int i3) throws ZipException {
        if (i3 != 8 && i3 != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i4 = i3 == 8 ? 2 : 0;
        if (i3 == 16) {
            i4 = 4;
        }
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i4; i5++) {
            int iNextInt = new Random().nextInt();
            int i6 = i5 * 4;
            bArr[i6] = (byte) (iNextInt >> 24);
            bArr[i6 + 1] = (byte) (iNextInt >> 16);
            bArr[i6 + 2] = (byte) (iNextInt >> 8);
            bArr[i6 + 3] = (byte) iNextInt;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    private void m161213g() throws ZipException {
        int i3 = this.f183541b;
        if (i3 == 1) {
            this.f183544e = 16;
            this.f183545f = 16;
            this.f183546g = 8;
        } else {
            if (i3 != 3) {
                throw new ZipException("invalid aes key strength, cannot determine key sizes");
            }
            this.f183544e = 32;
            this.f183545f = 32;
            this.f183546g = 16;
        }
        byte[] bArrM161212c = m161212c(this.f183546g);
        this.f183551l = bArrM161212c;
        byte[] bArrM161211b = m161211b(bArrM161212c, this.f183540a);
        if (bArrM161211b != null) {
            int length = bArrM161211b.length;
            int i4 = this.f183544e;
            int i5 = this.f183545f;
            if (length == i4 + i5 + 2) {
                byte[] bArr = new byte[i4];
                this.f183548i = bArr;
                this.f183549j = new byte[i5];
                this.f183550k = new byte[2];
                System.arraycopy(bArrM161211b, 0, bArr, 0, i4);
                System.arraycopy(bArrM161211b, this.f183544e, this.f183549j, 0, this.f183545f);
                System.arraycopy(bArrM161211b, this.f183544e + this.f183545f, this.f183550k, 0, 2);
                this.f183542c = new AESEngine(this.f183548i);
                MacBasedPRF macBasedPRF = new MacBasedPRF("HmacSHA1");
                this.f183543d = macBasedPRF;
                macBasedPRF.mo161219b(this.f183549j);
                return;
            }
        }
        throw new ZipException("invalid key generated, cannot decrypt file");
    }

    @Override // net.lingala.zip4j.crypto.IEncrypter
    /* JADX INFO: renamed from: a */
    public int mo161214a(byte[] bArr, int i3, int i4) throws ZipException {
        if (this.f183552m) {
            throw new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        if (i4 % 16 != 0) {
            this.f183552m = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        while (i5 < i4) {
            int i6 = i5 + 16;
            if (i6 > i4) {
                int i7 = i4 - i5;
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArr, i5 + i3, bArr2, 0, i7);
                arrayList.add(bArr2);
            } else {
                byte[] bArr3 = this.f183556q;
                System.arraycopy(bArr, i5 + i3, bArr3, 0, bArr3.length);
                arrayList.add(this.f183556q.clone());
            }
            i5 = i6;
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            byte[] bArr4 = (byte[]) arrayList.get(i8);
            byte[] bArr5 = new byte[bArr4.length];
            byte[] bArrM161550i = Raw.m161550i(this.f183553n, 16);
            this.f183554o = bArrM161550i;
            this.f183542c.m161246e(bArrM161550i, this.f183555p);
            for (int i9 = 0; i9 < bArr4.length; i9++) {
                bArr5[i9] = (byte) (bArr4[i9] ^ this.f183555p[i9]);
            }
            arrayList2.add(bArr5);
            this.f183543d.m161222e(bArr5);
            this.f183553n++;
        }
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            System.arraycopy(arrayList2.get(i10), 0, bArr, i3, ((byte[]) arrayList2.get(i10)).length);
            i3 += ((byte[]) arrayList2.get(i10)).length;
        }
        return i4;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m161215d() {
        return this.f183550k;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m161216e() {
        byte[] bArr = new byte[10];
        System.arraycopy(this.f183543d.m161221d(), 0, bArr, 0, 10);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m161217f() {
        return this.f183551l;
    }
}
