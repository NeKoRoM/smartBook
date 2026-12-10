package org.apache.commons.p422io;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public class ByteOrderMark implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final ByteOrderMark f184558d = new ByteOrderMark(StandardCharsets.UTF_8.name(), 239, 187, 191);

    /* JADX INFO: renamed from: f */
    public static final ByteOrderMark f184559f = new ByteOrderMark(StandardCharsets.UTF_16BE.name(), 254, 255);

    /* JADX INFO: renamed from: g */
    public static final ByteOrderMark f184560g = new ByteOrderMark(StandardCharsets.UTF_16LE.name(), 255, 254);

    /* JADX INFO: renamed from: h */
    public static final ByteOrderMark f184561h = new ByteOrderMark("UTF-32BE", 0, 0, 254, 255);

    /* JADX INFO: renamed from: i */
    public static final ByteOrderMark f184562i = new ByteOrderMark("UTF-32LE", 255, 254, 0, 0);

    /* JADX INFO: renamed from: b */
    private final String f184563b;

    /* JADX INFO: renamed from: c */
    private final int[] f184564c;

    public ByteOrderMark(String str, int... iArr) {
        Objects.requireNonNull(str, "charsetName");
        Objects.requireNonNull(iArr, "bytes");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("No charsetName specified");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No bytes specified");
        }
        this.f184563b = str;
        this.f184564c = (int[]) iArr.clone();
    }

    /* JADX INFO: renamed from: a */
    public int m162176a(int i3) {
        return this.f184564c[i3];
    }

    /* JADX INFO: renamed from: b */
    public String m162177b() {
        return this.f184563b;
    }

    /* JADX INFO: renamed from: c */
    public int m162178c() {
        return this.f184564c.length;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ByteOrderMark)) {
            return false;
        }
        ByteOrderMark byteOrderMark = (ByteOrderMark) obj;
        if (this.f184564c.length != byteOrderMark.m162178c()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = this.f184564c;
            if (i3 >= iArr.length) {
                return true;
            }
            if (iArr[i3] != byteOrderMark.m162176a(i3)) {
                return false;
            }
            i3++;
        }
    }

    public int hashCode() {
        int iHashCode = getClass().hashCode();
        for (int i3 : this.f184564c) {
            iHashCode += i3;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append(this.f184563b);
        sb.append(": ");
        for (int i3 = 0; i3 < this.f184564c.length; i3++) {
            if (i3 > 0) {
                sb.append(StringUtils.COMMA);
            }
            sb.append("0x");
            sb.append(Integer.toHexString(this.f184564c[i3] & 255).toUpperCase(Locale.ROOT));
        }
        sb.append(']');
        return sb.toString();
    }
}
