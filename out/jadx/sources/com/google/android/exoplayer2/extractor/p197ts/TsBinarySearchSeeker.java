package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class TsBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes6.dex */
    private static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final TimestampAdjuster f76224a;

        /* JADX INFO: renamed from: b */
        private final ParsableByteArray f76225b = new ParsableByteArray();

        /* JADX INFO: renamed from: c */
        private final int f76226c;

        /* JADX INFO: renamed from: d */
        private final int f76227d;

        public TsPcrSeeker(int i3, TimestampAdjuster timestampAdjuster, int i4) {
            this.f76226c = i3;
            this.f76224a = timestampAdjuster;
            this.f76227d = i4;
        }

        /* JADX INFO: renamed from: c */
        private BinarySearchSeeker.TimestampSearchResult m69963c(ParsableByteArray parsableByteArray, long j3, long j4) {
            int iM70000a;
            int iM70000a2;
            int iM73860g = parsableByteArray.m73860g();
            long j5 = -1;
            long j6 = -1;
            long j7 = -9223372036854775807L;
            while (parsableByteArray.m73855a() >= 188 && (iM70000a2 = (iM70000a = TsUtil.m70000a(parsableByteArray.m73858e(), parsableByteArray.m73859f(), iM73860g)) + 188) <= iM73860g) {
                long jM70002c = TsUtil.m70002c(parsableByteArray, iM70000a, this.f76226c);
                if (jM70002c != C16907C.TIME_UNSET) {
                    long jM73941b = this.f76224a.m73941b(jM70002c);
                    if (jM73941b > j3) {
                        return j7 == C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m69299d(jM73941b, j4) : BinarySearchSeeker.TimestampSearchResult.m69300e(j4 + j6);
                    }
                    if (100000 + jM73941b > j3) {
                        return BinarySearchSeeker.TimestampSearchResult.m69300e(j4 + ((long) iM70000a));
                    }
                    j6 = iM70000a;
                    j7 = jM73941b;
                }
                parsableByteArray.m73853U(iM70000a2);
                j5 = iM70000a2;
            }
            return j7 != C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m69301f(j7, j4 + j5) : BinarySearchSeeker.TimestampSearchResult.f75242d;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public void mo69302a() {
            this.f76225b.m73850R(Util.f80622f);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo69303b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(this.f76227d, extractorInput.getLength() - position);
            this.f76225b.m73849Q(iMin);
            extractorInput.peekFully(this.f76225b.m73858e(), 0, iMin);
            return m69963c(this.f76225b, j3, position);
        }
    }

    public TsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j3, long j4, int i3, int i4) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new TsPcrSeeker(i3, timestampAdjuster, i4), j3, 0L, j3 + 1, 0L, j4, 188L, 940);
    }
}
