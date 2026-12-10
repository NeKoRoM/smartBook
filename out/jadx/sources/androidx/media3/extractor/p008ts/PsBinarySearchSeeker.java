package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
final class PsBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final TimestampAdjuster f45486a;

        /* JADX INFO: renamed from: b */
        private final ParsableByteArray f45487b;

        private PsScrSeeker(TimestampAdjuster timestampAdjuster) {
            this.f45486a = timestampAdjuster;
            this.f45487b = new ParsableByteArray();
        }

        /* JADX INFO: renamed from: c */
        private BinarySearchSeeker.TimestampSearchResult m38377c(ParsableByteArray parsableByteArray, long j3, long j4) {
            int iM32858f = -1;
            long j5 = -9223372036854775807L;
            int iM32858f2 = -1;
            while (parsableByteArray.m32854a() >= 4) {
                if (PsBinarySearchSeeker.m38376k(parsableByteArray.m32857e(), parsableByteArray.m32858f()) != 442) {
                    parsableByteArray.m32853V(1);
                } else {
                    parsableByteArray.m32853V(4);
                    long jM38386l = PsDurationReader.m38386l(parsableByteArray);
                    if (jM38386l != C16907C.TIME_UNSET) {
                        long jM32906b = this.f45486a.m32906b(jM38386l);
                        if (jM32906b > j3) {
                            return j5 == C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m37218d(jM32906b, j4) : BinarySearchSeeker.TimestampSearchResult.m37219e(j4 + ((long) iM32858f2));
                        }
                        if (100000 + jM32906b > j3) {
                            return BinarySearchSeeker.TimestampSearchResult.m37219e(j4 + ((long) parsableByteArray.m32858f()));
                        }
                        iM32858f2 = parsableByteArray.m32858f();
                        j5 = jM32906b;
                    }
                    m38378d(parsableByteArray);
                    iM32858f = parsableByteArray.m32858f();
                }
            }
            return j5 != C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m37220f(j5, j4 + ((long) iM32858f)) : BinarySearchSeeker.TimestampSearchResult.f43976d;
        }

        /* JADX INFO: renamed from: d */
        private static void m38378d(ParsableByteArray parsableByteArray) {
            int iM38376k;
            int iM32859g = parsableByteArray.m32859g();
            if (parsableByteArray.m32854a() < 10) {
                parsableByteArray.m32852U(iM32859g);
                return;
            }
            parsableByteArray.m32853V(9);
            int iM32839H = parsableByteArray.m32839H() & 7;
            if (parsableByteArray.m32854a() < iM32839H) {
                parsableByteArray.m32852U(iM32859g);
                return;
            }
            parsableByteArray.m32853V(iM32839H);
            if (parsableByteArray.m32854a() < 4) {
                parsableByteArray.m32852U(iM32859g);
                return;
            }
            if (PsBinarySearchSeeker.m38376k(parsableByteArray.m32857e(), parsableByteArray.m32858f()) == 443) {
                parsableByteArray.m32853V(4);
                int iM32845N = parsableByteArray.m32845N();
                if (parsableByteArray.m32854a() < iM32845N) {
                    parsableByteArray.m32852U(iM32859g);
                    return;
                }
                parsableByteArray.m32853V(iM32845N);
            }
            while (parsableByteArray.m32854a() >= 4 && (iM38376k = PsBinarySearchSeeker.m38376k(parsableByteArray.m32857e(), parsableByteArray.m32858f())) != 442 && iM38376k != 441 && (iM38376k >>> 8) == 1) {
                parsableByteArray.m32853V(4);
                if (parsableByteArray.m32854a() < 2) {
                    parsableByteArray.m32852U(iM32859g);
                    return;
                }
                parsableByteArray.m32852U(Math.min(parsableByteArray.m32859g(), parsableByteArray.m32858f() + parsableByteArray.m32845N()));
            }
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public void mo37221a() {
            this.f45487b.m32849R(Util.f39948f);
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo37222b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(20000L, extractorInput.getLength() - position);
            this.f45487b.m32848Q(iMin);
            extractorInput.peekFully(this.f45487b.m32857e(), 0, iMin);
            return m38377c(this.f45487b, j3, position);
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j3, long j4) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsScrSeeker(timestampAdjuster), j3, 0L, j3 + 1, 0L, j4, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m38376k(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }
}
