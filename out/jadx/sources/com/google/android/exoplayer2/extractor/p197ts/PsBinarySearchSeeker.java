package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class PsBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes6.dex */
    private static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final TimestampAdjuster f76186a;

        /* JADX INFO: renamed from: b */
        private final ParsableByteArray f76187b;

        private PsScrSeeker(TimestampAdjuster timestampAdjuster) {
            this.f76186a = timestampAdjuster;
            this.f76187b = new ParsableByteArray();
        }

        /* JADX INFO: renamed from: c */
        private BinarySearchSeeker.TimestampSearchResult m69939c(ParsableByteArray parsableByteArray, long j3, long j4) {
            int iM73859f = -1;
            long j5 = -9223372036854775807L;
            int iM73859f2 = -1;
            while (parsableByteArray.m73855a() >= 4) {
                if (PsBinarySearchSeeker.m69938k(parsableByteArray.m73858e(), parsableByteArray.m73859f()) != 442) {
                    parsableByteArray.m73854V(1);
                } else {
                    parsableByteArray.m73854V(4);
                    long jM69948l = PsDurationReader.m69948l(parsableByteArray);
                    if (jM69948l != C16907C.TIME_UNSET) {
                        long jM73941b = this.f76186a.m73941b(jM69948l);
                        if (jM73941b > j3) {
                            return j5 == C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m69299d(jM73941b, j4) : BinarySearchSeeker.TimestampSearchResult.m69300e(j4 + ((long) iM73859f2));
                        }
                        if (100000 + jM73941b > j3) {
                            return BinarySearchSeeker.TimestampSearchResult.m69300e(j4 + ((long) parsableByteArray.m73859f()));
                        }
                        iM73859f2 = parsableByteArray.m73859f();
                        j5 = jM73941b;
                    }
                    m69940d(parsableByteArray);
                    iM73859f = parsableByteArray.m73859f();
                }
            }
            return j5 != C16907C.TIME_UNSET ? BinarySearchSeeker.TimestampSearchResult.m69301f(j5, j4 + ((long) iM73859f)) : BinarySearchSeeker.TimestampSearchResult.f75242d;
        }

        /* JADX INFO: renamed from: d */
        private static void m69940d(ParsableByteArray parsableByteArray) {
            int iM69938k;
            int iM73860g = parsableByteArray.m73860g();
            if (parsableByteArray.m73855a() < 10) {
                parsableByteArray.m73853U(iM73860g);
                return;
            }
            parsableByteArray.m73854V(9);
            int iM73840H = parsableByteArray.m73840H() & 7;
            if (parsableByteArray.m73855a() < iM73840H) {
                parsableByteArray.m73853U(iM73860g);
                return;
            }
            parsableByteArray.m73854V(iM73840H);
            if (parsableByteArray.m73855a() < 4) {
                parsableByteArray.m73853U(iM73860g);
                return;
            }
            if (PsBinarySearchSeeker.m69938k(parsableByteArray.m73858e(), parsableByteArray.m73859f()) == 443) {
                parsableByteArray.m73854V(4);
                int iM73846N = parsableByteArray.m73846N();
                if (parsableByteArray.m73855a() < iM73846N) {
                    parsableByteArray.m73853U(iM73860g);
                    return;
                }
                parsableByteArray.m73854V(iM73846N);
            }
            while (parsableByteArray.m73855a() >= 4 && (iM69938k = PsBinarySearchSeeker.m69938k(parsableByteArray.m73858e(), parsableByteArray.m73859f())) != 442 && iM69938k != 441 && (iM69938k >>> 8) == 1) {
                parsableByteArray.m73854V(4);
                if (parsableByteArray.m73855a() < 2) {
                    parsableByteArray.m73853U(iM73860g);
                    return;
                }
                parsableByteArray.m73853U(Math.min(parsableByteArray.m73860g(), parsableByteArray.m73859f() + parsableByteArray.m73846N()));
            }
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public void mo69302a() {
            this.f76187b.m73850R(Util.f80622f);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo69303b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(20000L, extractorInput.getLength() - position);
            this.f76187b.m73849Q(iMin);
            extractorInput.peekFully(this.f76187b.m73858e(), 0, iMin);
            return m69939c(this.f76187b, j3, position);
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j3, long j4) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsScrSeeker(timestampAdjuster), j3, 0L, j3 + 1, 0L, j4, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m69938k(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }
}
