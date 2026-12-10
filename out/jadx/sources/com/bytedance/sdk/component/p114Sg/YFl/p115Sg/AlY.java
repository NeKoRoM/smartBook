package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public class AlY implements Serializable, Comparable<AlY> {
    final byte[] AlY;

    /* JADX INFO: renamed from: vc */
    transient String f63978vc;

    /* JADX INFO: renamed from: wN */
    transient int f63979wN;
    static final char[] YFl = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: Sg */
    public static final Charset f63976Sg = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: tN */
    public static final AlY f63977tN = YFl(new byte[0]);

    AlY(byte[] bArr) {
        this.AlY = bArr;
    }

    static int YFl(String str, int i3) {
        int length = str.length();
        int iCharCount = 0;
        int i4 = 0;
        while (iCharCount < length) {
            if (i4 == i3) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i4++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    public static AlY YFl(byte... bArr) {
        if (bArr != null) {
            return new AlY((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte[] AlY() {
        return (byte[]) this.AlY.clone();
    }

    /* JADX INFO: renamed from: Sg */
    public String mo56834Sg() {
        byte[] bArr = this.AlY;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = YFl;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i4] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr);
    }

    public byte YFl(int i3) {
        return this.AlY[i3];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(AlY alY) {
        int iMo56835tN = mo56835tN();
        int iMo56835tN2 = alY.mo56835tN();
        int iMin = Math.min(iMo56835tN, iMo56835tN2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iYFl = YFl(i3) & 255;
            int iYFl2 = alY.YFl(i3) & 255;
            if (iYFl != iYFl2) {
                return iYFl < iYFl2 ? -1 : 1;
            }
        }
        if (iMo56835tN == iMo56835tN2) {
            return 0;
        }
        return iMo56835tN < iMo56835tN2 ? -1 : 1;
    }

    public AlY YFl(int i3, int i4) {
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.AlY;
        if (i4 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.AlY.length + ")");
        }
        int i5 = i4 - i3;
        if (i5 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i3 == 0 && i4 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i5];
        System.arraycopy(bArr, i3, bArr2, 0, i5);
        return new AlY(bArr2);
    }

    public String YFl() {
        String str = this.f63978vc;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.AlY, f63976Sg);
        this.f63978vc = str2;
        return str2;
    }

    public boolean YFl(int i3, AlY alY, int i4, int i5) {
        return alY.YFl(i4, this.AlY, i3, i5);
    }

    public boolean YFl(int i3, byte[] bArr, int i4, int i5) {
        if (i3 < 0) {
            return false;
        }
        byte[] bArr2 = this.AlY;
        return i3 <= bArr2.length - i5 && i4 >= 0 && i4 <= bArr.length - i5 && NjR.YFl(bArr2, i3, bArr, i4, i5);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AlY) {
            AlY alY = (AlY) obj;
            int iMo56835tN = alY.mo56835tN();
            byte[] bArr = this.AlY;
            if (iMo56835tN == bArr.length && alY.YFl(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i3 = this.f63979wN;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.AlY);
        this.f63979wN = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: tN */
    public int mo56835tN() {
        return this.AlY.length;
    }

    public String toString() {
        if (this.AlY.length == 0) {
            return "[size=0]";
        }
        String strYFl = YFl();
        int iYFl = YFl(strYFl, 64);
        if (iYFl == -1) {
            if (this.AlY.length <= 64) {
                return "[hex=" + mo56834Sg() + C14170v8.i.f104248e;
            }
            return "[size=" + this.AlY.length + " hex=" + YFl(0, 64).mo56834Sg() + "…]";
        }
        String strReplace = strYFl.substring(0, iYFl).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iYFl >= strYFl.length()) {
            return "[text=" + strReplace + C14170v8.i.f104248e;
        }
        return "[size=" + this.AlY.length + " text=" + strReplace + "…]";
    }
}
