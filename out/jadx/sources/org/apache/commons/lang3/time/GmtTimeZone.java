package org.apache.commons.lang3.time;

import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
class GmtTimeZone extends TimeZone {

    /* JADX INFO: renamed from: b */
    private final int f185903b;

    /* JADX INFO: renamed from: c */
    private final String f185904c;

    GmtTimeZone(boolean z2, int i3, int i4) {
        if (i3 >= 24) {
            throw new IllegalArgumentException(i3 + " hours out of range");
        }
        if (i4 >= 60) {
            throw new IllegalArgumentException(i4 + " minutes out of range");
        }
        int i5 = ((i3 * 60) + i4) * MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        this.f185903b = z2 ? -i5 : i5;
        StringBuilder sb = new StringBuilder(9);
        sb.append("GMT");
        sb.append(z2 ? '-' : '+');
        StringBuilder sbM163584a = m163584a(sb, i3);
        sbM163584a.append(':');
        this.f185904c = m163584a(sbM163584a, i4).toString();
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m163584a(StringBuilder sb, int i3) {
        sb.append((char) ((i3 / 10) + 48));
        sb.append((char) ((i3 % 10) + 48));
        return sb;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GmtTimeZone) && this.f185904c == ((GmtTimeZone) obj).f185904c;
    }

    @Override // java.util.TimeZone
    public String getID() {
        return this.f185904c;
    }

    @Override // java.util.TimeZone
    public int getOffset(int i3, int i4, int i5, int i6, int i7, int i8) {
        return this.f185903b;
    }

    @Override // java.util.TimeZone
    public int getRawOffset() {
        return this.f185903b;
    }

    public int hashCode() {
        return this.f185903b;
    }

    @Override // java.util.TimeZone
    public boolean inDaylightTime(Date date) {
        return false;
    }

    @Override // java.util.TimeZone
    public void setRawOffset(int i3) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return "[GmtTimeZone id=\"" + this.f185904c + "\",offset=" + this.f185903b + ']';
    }

    @Override // java.util.TimeZone
    public boolean useDaylightTime() {
        return false;
    }
}
