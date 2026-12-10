package kotlin.uuid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001c2\u00060\u0001j\u0002`\u0002:\u0001\u001dB\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001e"}, m150671d2 = {"Lkotlin/uuid/Uuid;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "mostSignificantBits", "leastSignificantBits", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getMostSignificantBits", "()J", "getMostSignificantBits$annotations", "()V", "c", "getLeastSignificantBits", "getLeastSignificantBits$annotations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalUuidApi
public final class Uuid implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final Uuid f180631f = new Uuid(0, 0);

    /* JADX INFO: renamed from: g */
    private static final Comparator f180632g = new Comparator() { // from class: kotlin.uuid.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Uuid.m158210b((Uuid) obj, (Uuid) obj2);
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long mostSignificantBits;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long leastSignificantBits;

    public Uuid(long j3, long j4) {
        this.mostSignificantBits = j3;
        this.leastSignificantBits = j4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m158210b(Uuid uuid, Uuid uuid2) {
        long j3 = uuid.mostSignificantBits;
        return j3 != uuid2.mostSignificantBits ? Long.compare(ULong.m150752b(j3) ^ Long.MIN_VALUE, ULong.m150752b(uuid2.mostSignificantBits) ^ Long.MIN_VALUE) : Long.compare(ULong.m150752b(uuid.leastSignificantBits) ^ Long.MIN_VALUE, ULong.m150752b(uuid2.leastSignificantBits) ^ Long.MIN_VALUE);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) other;
        return this.mostSignificantBits == uuid.mostSignificantBits && this.leastSignificantBits == uuid.leastSignificantBits;
    }

    public int hashCode() {
        long j3 = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) (j3 >> 32)) ^ ((int) j3);
    }

    public String toString() {
        byte[] bArr = new byte[36];
        UuidKt__UuidKt.m158212b(this.leastSignificantBits, bArr, 24, 6);
        bArr[23] = 45;
        UuidKt__UuidKt.m158212b(this.leastSignificantBits >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        UuidKt__UuidKt.m158212b(this.mostSignificantBits, bArr, 14, 2);
        bArr[13] = 45;
        UuidKt__UuidKt.m158212b(this.mostSignificantBits >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        UuidKt__UuidKt.m158212b(this.mostSignificantBits >>> 32, bArr, 0, 4);
        return StringsKt.m157977w(bArr);
    }
}
