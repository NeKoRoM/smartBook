package kotlin.random;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b'\u0018\u0000 \u00062\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lkotlin/random/Random;", "", "<init>", "()V", "", "bitCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "i", "()I", "until", "j", "from", CampaignEx.JSON_KEY_AD_K, "(II)I", "", "m", "()J", C13832nb.f102296q, "(J)J", "o", "(JJ)J", "", "c", "()Z", "", "f", "()D", "", "g", "()F", "", "array", "fromIndex", "toIndex", "e", "([BII)[B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)[B", "Default", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class Random {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Random f176007c = PlatformImplementationsKt.f175734a.mo151460b();

    /* JADX INFO: renamed from: kotlin.random.Random$Default, reason: from kotlin metadata */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "bitCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "i", "()I", "until", "j", "from", CampaignEx.JSON_KEY_AD_K, "(II)I", "", "m", "()J", C13832nb.f102296q, "(J)J", "o", "(JJ)J", "", "c", "()Z", "", "f", "()D", "", "g", "()F", "", "array", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)[B", "fromIndex", "toIndex", "e", "([BII)[B", "defaultRandom", "Lkotlin/random/Random;", "Serialized", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion extends Random implements Serializable {

        /* JADX INFO: renamed from: kotlin.random.Random$Default$Serialized */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlin/random/Random$Default$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        private static final class Serialized implements Serializable {

            /* JADX INFO: renamed from: b */
            public static final Serialized f176008b = new Serialized();

            private Serialized() {
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: b */
        public int mo151835b(int bitCount) {
            return Random.f176007c.mo151835b(bitCount);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: c */
        public boolean mo151836c() {
            return Random.f176007c.mo151836c();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: d */
        public byte[] mo151837d(byte[] array) {
            Intrinsics.m151744j(array, "array");
            return Random.f176007c.mo151837d(array);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: e */
        public byte[] mo151847e(byte[] array, int fromIndex, int toIndex) {
            Intrinsics.m151744j(array, "array");
            return Random.f176007c.mo151847e(array, fromIndex, toIndex);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: f */
        public double mo151838f() {
            return Random.f176007c.mo151838f();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: g */
        public float mo151839g() {
            return Random.f176007c.mo151839g();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: i */
        public int mo151840i() {
            return Random.f176007c.mo151840i();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: j */
        public int mo151841j(int until) {
            return Random.f176007c.mo151841j(until);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: k */
        public int mo151848k(int from, int until) {
            return Random.f176007c.mo151848k(from, until);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: m */
        public long mo151842m() {
            return Random.f176007c.mo151842m();
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: n */
        public long mo151849n(long until) {
            return Random.f176007c.mo151849n(until);
        }

        @Override // kotlin.random.Random
        /* JADX INFO: renamed from: o */
        public long mo151850o(long from, long until) {
            return Random.f176007c.mo151850o(from, until);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo151835b(int bitCount);

    /* JADX INFO: renamed from: c */
    public boolean mo151836c() {
        return mo151835b(1) != 0;
    }

    /* JADX INFO: renamed from: d */
    public byte[] mo151837d(byte[] array) {
        Intrinsics.m151744j(array, "array");
        return mo151847e(array, 0, array.length);
    }

    /* JADX INFO: renamed from: e */
    public byte[] mo151847e(byte[] array, int fromIndex, int toIndex) {
        Intrinsics.m151744j(array, "array");
        if (fromIndex < 0 || fromIndex > array.length || toIndex < 0 || toIndex > array.length) {
            throw new IllegalArgumentException(("fromIndex (" + fromIndex + ") or toIndex (" + toIndex + ") are out of range: 0.." + array.length + '.').toString());
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex (" + fromIndex + ") must be not greater than toIndex (" + toIndex + ").").toString());
        }
        int i3 = (toIndex - fromIndex) / 4;
        for (int i4 = 0; i4 < i3; i4++) {
            int iMo151840i = mo151840i();
            array[fromIndex] = (byte) iMo151840i;
            array[fromIndex + 1] = (byte) (iMo151840i >>> 8);
            array[fromIndex + 2] = (byte) (iMo151840i >>> 16);
            array[fromIndex + 3] = (byte) (iMo151840i >>> 24);
            fromIndex += 4;
        }
        int i5 = toIndex - fromIndex;
        int iMo151835b = mo151835b(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            array[fromIndex + i6] = (byte) (iMo151835b >>> (i6 * 8));
        }
        return array;
    }

    /* JADX INFO: renamed from: f */
    public double mo151838f() {
        return PlatformRandomKt.m151845a(mo151835b(26), mo151835b(27));
    }

    /* JADX INFO: renamed from: g */
    public float mo151839g() {
        return mo151835b(24) / 1.6777216E7f;
    }

    /* JADX INFO: renamed from: i */
    public int mo151840i() {
        return mo151835b(32);
    }

    /* JADX INFO: renamed from: j */
    public int mo151841j(int until) {
        return mo151848k(0, until);
    }

    /* JADX INFO: renamed from: k */
    public int mo151848k(int from, int until) {
        int iMo151840i;
        int i3;
        int iMo151835b;
        RandomKt.m151853c(from, until);
        int i4 = until - from;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iMo151835b = mo151835b(RandomKt.m151855e(i4));
            } else {
                do {
                    iMo151840i = mo151840i() >>> 1;
                    i3 = iMo151840i % i4;
                } while ((iMo151840i - i3) + (i4 - 1) < 0);
                iMo151835b = i3;
            }
            return from + iMo151835b;
        }
        while (true) {
            int iMo151840i2 = mo151840i();
            if (from <= iMo151840i2 && iMo151840i2 < until) {
                return iMo151840i2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public long mo151842m() {
        return (((long) mo151840i()) << 32) + ((long) mo151840i());
    }

    /* JADX INFO: renamed from: n */
    public long mo151849n(long until) {
        return mo151850o(0L, until);
    }

    /* JADX INFO: renamed from: o */
    public long mo151850o(long from, long until) {
        long jMo151842m;
        long j3;
        long jMo151835b;
        int iMo151840i;
        RandomKt.m151854d(from, until);
        long j4 = until - from;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i3 = (int) j4;
                int i4 = (int) (j4 >>> 32);
                if (i3 != 0) {
                    iMo151840i = mo151835b(RandomKt.m151855e(i3));
                } else if (i4 == 1) {
                    iMo151840i = mo151840i();
                } else {
                    jMo151835b = (((long) mo151835b(RandomKt.m151855e(i4))) << 32) + (((long) mo151840i()) & 4294967295L);
                }
                jMo151835b = ((long) iMo151840i) & 4294967295L;
            } else {
                do {
                    jMo151842m = mo151842m() >>> 1;
                    j3 = jMo151842m % j4;
                } while ((jMo151842m - j3) + (j4 - 1) < 0);
                jMo151835b = j3;
            }
            return from + jMo151835b;
        }
        while (true) {
            long jMo151842m2 = mo151842m();
            if (from <= jMo151842m2 && jMo151842m2 < until) {
                return jMo151842m2;
            }
        }
    }
}
