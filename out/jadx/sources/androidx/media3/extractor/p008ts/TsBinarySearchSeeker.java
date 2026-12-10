package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
final class TsBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final TimestampAdjuster f45524a;

        /* JADX INFO: renamed from: b */
        private final ParsableByteArray f45525b = new ParsableByteArray();

        /* JADX INFO: renamed from: c */
        private final int f45526c;

        /* JADX INFO: renamed from: d */
        private final int f45527d;

        public TsPcrSeeker(int i3, TimestampAdjuster timestampAdjuster, int i4) {
            this.f45526c = i3;
            this.f45524a = timestampAdjuster;
            this.f45527d = i4;
        }

        /* JADX INFO: renamed from: c */
        private BinarySearchSeeker.TimestampSearchResult m38401c(ParsableByteArray parsableByteArray, long j3, long j4) {
            int iM38438a;
            int iM38438a2;
            int iM32859g = parsableByteArray.m32859g();
            long j5 = -1;
            long j6 = -1;
            long j7 = -9223372036854775807L;
            while (parsableByteArray.m32854a() >= 188 && (iM38438a2 = (iM38438a = TsUtil.m38438a(parsableByteArray.m32857e(), parsableByteArray.m32858f(), iM32859g)) + 188) <= iM32859g) {
                long jM38440c = TsUtil.m38440c(parsableByteArray, iM38438a, this.f45526c);
                if (jM38440c != C16907C.TIME_UNSET) {
                    long jM32906b = this.f45524a.m32906b(jM38440c);
                    if (jM32906b > j3) {
                        return j7 == C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m37218d(jM32906b, j4) : BinarySearchSeeker.TimestampSearchResult.m37219e(j4 + j6);
                    }
                    if (100000 + jM32906b > j3) {
                        return BinarySearchSeeker.TimestampSearchResult.m37219e(j4 + ((long) iM38438a));
                    }
                    j6 = iM38438a;
                    j7 = jM32906b;
                }
                parsableByteArray.m32852U(iM38438a2);
                j5 = iM38438a2;
            }
            return j7 != C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m37220f(j7, j4 + j5) : BinarySearchSeeker.TimestampSearchResult.f43976d;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public void mo37221a() {
            this.f45525b.m32849R(Util.f39948f);
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo37222b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(this.f45527d, extractorInput.getLength() - position);
            this.f45525b.m32848Q(iMin);
            extractorInput.peekFully(this.f45525b.m32857e(), 0, iMin);
            return m38401c(this.f45525b, j3, position);
        }
    }

    public TsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j3, long j4, int i3, int i4) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new TsPcrSeeker(i3, timestampAdjuster, i4), j3, 0L, j3 + 1, 0L, j4, 188L, 940);
    }
}
