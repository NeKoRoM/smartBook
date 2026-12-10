package nl.siegmann.epublib.util.commons.p415io;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class ByteOrderMark implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final ByteOrderMark f184305d = new ByteOrderMark(C16907C.UTF8_NAME, 239, 187, 191);

    /* JADX INFO: renamed from: f */
    public static final ByteOrderMark f184306f = new ByteOrderMark("UTF-16BE", 254, 255);

    /* JADX INFO: renamed from: g */
    public static final ByteOrderMark f184307g = new ByteOrderMark("UTF-16LE", 255, 254);

    /* JADX INFO: renamed from: b */
    private final String f184308b;

    /* JADX INFO: renamed from: c */
    private final int[] f184309c;

    public ByteOrderMark(String str, int... iArr) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("No charsetName specified");
        }
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("No bytes specified");
        }
        this.f184308b = str;
        int[] iArr2 = new int[iArr.length];
        this.f184309c = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
    }

    /* JADX INFO: renamed from: a */
    public int m161915a(int i3) {
        return this.f184309c[i3];
    }

    /* JADX INFO: renamed from: b */
    public String m161916b() {
        return this.f184308b;
    }

    /* JADX INFO: renamed from: c */
    public int m161917c() {
        return this.f184309c.length;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ByteOrderMark)) {
            return false;
        }
        ByteOrderMark byteOrderMark = (ByteOrderMark) obj;
        if (this.f184309c.length != byteOrderMark.m161917c()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = this.f184309c;
            if (i3 >= iArr.length) {
                return true;
            }
            if (iArr[i3] != byteOrderMark.m161915a(i3)) {
                return false;
            }
            i3++;
        }
    }

    public int hashCode() {
        int iHashCode = getClass().hashCode();
        for (int i3 : this.f184309c) {
            iHashCode += i3;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append(this.f184308b);
        sb.append(": ");
        for (int i3 = 0; i3 < this.f184309c.length; i3++) {
            if (i3 > 0) {
                sb.append(StringUtils.COMMA);
            }
            sb.append("0x");
            sb.append(Integer.toHexString(this.f184309c[i3] & 255).toUpperCase());
        }
        sb.append(']');
        return sb.toString();
    }
}
