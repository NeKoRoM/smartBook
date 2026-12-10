package kotlinx.p402io.bytestring;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u001b"}, m150671d2 = {"Lkotlinx/io/bytestring/ByteString;", "", "", "data", "", "dummy", "<init>", "([BLjava/lang/Object;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "(Lkotlinx/io/bytestring/ByteString;)I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[B", "c", "I", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "kotlinx-io-bytestring"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ByteString implements Comparable<ByteString> {

    /* JADX INFO: renamed from: f */
    private static final ByteString f182529f = new ByteString(new byte[0], null);

    /* JADX INFO: renamed from: g */
    private static final char[] f182530g;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final byte[] data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int hashCode;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.m151743i(charArray, "toCharArray(...)");
        f182530g = charArray;
    }

    private ByteString(byte[] bArr, Object obj) {
        this.data = bArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ByteString other) {
        Intrinsics.m151744j(other, "other");
        if (other == this) {
            return 0;
        }
        byte[] bArr = this.data;
        byte[] bArr2 = other.data;
        int iMin = Math.min(m159814b(), other.m159814b());
        for (int i3 = 0; i3 < iMin; i3++) {
            int iM151746l = Intrinsics.m151746l(UByte.m150706b(bArr[i3]) & 255, UByte.m150706b(bArr2[i3]) & 255);
            if (iM151746l != 0) {
                return iM151746l;
            }
        }
        return Intrinsics.m151746l(m159814b(), other.m159814b());
    }

    /* JADX INFO: renamed from: b */
    public final int m159814b() {
        return this.data.length;
    }

    public boolean equals(Object other) {
        int i3;
        if (this == other) {
            return true;
        }
        if (other == null || ByteString.class != other.getClass()) {
            return false;
        }
        ByteString byteString = (ByteString) other;
        byte[] bArr = byteString.data;
        int length = bArr.length;
        byte[] bArr2 = this.data;
        if (length != bArr2.length) {
            return false;
        }
        int i4 = byteString.hashCode;
        if (i4 == 0 || (i3 = this.hashCode) == 0 || i4 == i3) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public int hashCode() {
        int i3 = this.hashCode;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.data);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (ByteStringKt.m159815a(this)) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(m159814b());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22 + (m159814b() * 2));
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        byte[] bArr = this.data;
        int iM159814b = m159814b();
        for (int i3 = 0; i3 < iM159814b; i3++) {
            byte b3 = bArr[i3];
            char[] cArr = f182530g;
            sb.append(cArr[(b3 >>> 4) & 15]);
            sb.append(cArr[b3 & Ascii.f52489SI]);
        }
        sb.append(')');
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
