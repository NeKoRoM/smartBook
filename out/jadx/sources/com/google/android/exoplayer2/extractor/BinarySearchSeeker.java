package com.google.android.exoplayer2.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class BinarySearchSeeker {

    /* JADX INFO: renamed from: a */
    protected final BinarySearchSeekMap f75223a;

    /* JADX INFO: renamed from: b */
    protected final TimestampSeeker f75224b;

    /* JADX INFO: renamed from: c */
    protected SeekOperationParams f75225c;

    /* JADX INFO: renamed from: d */
    private final int f75226d;

    /* JADX INFO: loaded from: classes14.dex */
    public static class BinarySearchSeekMap implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final SeekTimestampConverter f75227a;

        /* JADX INFO: renamed from: b */
        private final long f75228b;

        /* JADX INFO: renamed from: c */
        private final long f75229c;

        /* JADX INFO: renamed from: d */
        private final long f75230d;

        /* JADX INFO: renamed from: e */
        private final long f75231e;

        /* JADX INFO: renamed from: f */
        private final long f75232f;

        /* JADX INFO: renamed from: g */
        private final long f75233g;

        public BinarySearchSeekMap(SeekTimestampConverter seekTimestampConverter, long j3, long j4, long j5, long j6, long j7, long j8) {
            this.f75227a = seekTimestampConverter;
            this.f75228b = j3;
            this.f75229c = j4;
            this.f75230d = j5;
            this.f75231e = j6;
            this.f75232f = j7;
            this.f75233g = j8;
        }

        /* JADX INFO: renamed from: g */
        public long m69278g(long j3) {
            return this.f75227a.mo69279a(j3);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return this.f75228b;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            return new SeekMap.SeekPoints(new SeekPoint(j3, SeekOperationParams.m69287h(this.f75227a.mo69279a(j3), this.f75229c, this.f75230d, this.f75231e, this.f75232f, this.f75233g)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class DefaultSeekTimestampConverter implements SeekTimestampConverter {
        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
        /* JADX INFO: renamed from: a */
        public long mo69279a(long j3) {
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    protected static class SeekOperationParams {

        /* JADX INFO: renamed from: a */
        private final long f75234a;

        /* JADX INFO: renamed from: b */
        private final long f75235b;

        /* JADX INFO: renamed from: c */
        private final long f75236c;

        /* JADX INFO: renamed from: d */
        private long f75237d;

        /* JADX INFO: renamed from: e */
        private long f75238e;

        /* JADX INFO: renamed from: f */
        private long f75239f;

        /* JADX INFO: renamed from: g */
        private long f75240g;

        /* JADX INFO: renamed from: h */
        private long f75241h;

        protected SeekOperationParams(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
            this.f75234a = j3;
            this.f75235b = j4;
            this.f75237d = j5;
            this.f75238e = j6;
            this.f75239f = j7;
            this.f75240g = j8;
            this.f75236c = j9;
            this.f75241h = m69287h(j4, j5, j6, j7, j8, j9);
        }

        /* JADX INFO: renamed from: h */
        protected static long m69287h(long j3, long j4, long j5, long j6, long j7, long j8) {
            if (j6 + 1 >= j7 || j4 + 1 >= j5) {
                return j6;
            }
            long j9 = (long) ((j3 - j4) * ((j7 - j6) / (j5 - j4)));
            return Util.m74052r(((j9 + j6) - j8) - (j9 / 20), j6, j7 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public long m69288i() {
            return this.f75240g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public long m69289j() {
            return this.f75239f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public long m69290k() {
            return this.f75241h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public long m69291l() {
            return this.f75234a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public long m69292m() {
            return this.f75235b;
        }

        /* JADX INFO: renamed from: n */
        private void m69293n() {
            this.f75241h = m69287h(this.f75235b, this.f75237d, this.f75238e, this.f75239f, this.f75240g, this.f75236c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m69294o(long j3, long j4) {
            this.f75238e = j3;
            this.f75240g = j4;
            m69293n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m69295p(long j3, long j4) {
            this.f75237d = j3;
            this.f75239f = j4;
            m69293n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes3.dex */
    public interface SeekTimestampConverter {
        /* JADX INFO: renamed from: a */
        long mo69279a(long j3);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class TimestampSearchResult {

        /* JADX INFO: renamed from: d */
        public static final TimestampSearchResult f75242d = new TimestampSearchResult(-3, C16907C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a */
        private final int f75243a;

        /* JADX INFO: renamed from: b */
        private final long f75244b;

        /* JADX INFO: renamed from: c */
        private final long f75245c;

        private TimestampSearchResult(int i3, long j3, long j4) {
            this.f75243a = i3;
            this.f75244b = j3;
            this.f75245c = j4;
        }

        /* JADX INFO: renamed from: d */
        public static TimestampSearchResult m69299d(long j3, long j4) {
            return new TimestampSearchResult(-1, j3, j4);
        }

        /* JADX INFO: renamed from: e */
        public static TimestampSearchResult m69300e(long j3) {
            return new TimestampSearchResult(0, C16907C.TIME_UNSET, j3);
        }

        /* JADX INFO: renamed from: f */
        public static TimestampSearchResult m69301f(long j3, long j4) {
            return new TimestampSearchResult(-2, j3, j4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface TimestampSeeker {
        /* JADX INFO: renamed from: a */
        void mo69302a();

        /* JADX INFO: renamed from: b */
        TimestampSearchResult mo69303b(ExtractorInput extractorInput, long j3);
    }

    protected BinarySearchSeeker(SeekTimestampConverter seekTimestampConverter, TimestampSeeker timestampSeeker, long j3, long j4, long j5, long j6, long j7, long j8, int i3) {
        this.f75224b = timestampSeeker;
        this.f75226d = i3;
        this.f75223a = new BinarySearchSeekMap(seekTimestampConverter, j3, j4, j5, j6, j7, j8);
    }

    /* JADX INFO: renamed from: a */
    protected SeekOperationParams m69264a(long j3) {
        return new SeekOperationParams(j3, this.f75223a.m69278g(j3), this.f75223a.f75229c, this.f75223a.f75230d, this.f75223a.f75231e, this.f75223a.f75232f, this.f75223a.f75233g);
    }

    /* JADX INFO: renamed from: b */
    public final SeekMap m69265b() {
        return this.f75223a;
    }

    /* JADX INFO: renamed from: c */
    public int m69266c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        while (true) {
            SeekOperationParams seekOperationParams = (SeekOperationParams) Assertions.m73590i(this.f75225c);
            long jM69289j = seekOperationParams.m69289j();
            long jM69288i = seekOperationParams.m69288i();
            long jM69290k = seekOperationParams.m69290k();
            if (jM69288i - jM69289j <= this.f75226d) {
                m69268e(false, jM69289j);
                return m69270g(extractorInput, jM69289j, positionHolder);
            }
            if (!m69272i(extractorInput, jM69290k)) {
                return m69270g(extractorInput, jM69290k, positionHolder);
            }
            extractorInput.resetPeekPosition();
            TimestampSearchResult timestampSearchResultMo69303b = this.f75224b.mo69303b(extractorInput, seekOperationParams.m69292m());
            int i3 = timestampSearchResultMo69303b.f75243a;
            if (i3 == -3) {
                m69268e(false, jM69290k);
                return m69270g(extractorInput, jM69290k, positionHolder);
            }
            if (i3 == -2) {
                seekOperationParams.m69295p(timestampSearchResultMo69303b.f75244b, timestampSearchResultMo69303b.f75245c);
            } else {
                if (i3 != -1) {
                    if (i3 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m69272i(extractorInput, timestampSearchResultMo69303b.f75245c);
                    m69268e(true, timestampSearchResultMo69303b.f75245c);
                    return m69270g(extractorInput, timestampSearchResultMo69303b.f75245c, positionHolder);
                }
                seekOperationParams.m69294o(timestampSearchResultMo69303b.f75244b, timestampSearchResultMo69303b.f75245c);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m69267d() {
        return this.f75225c != null;
    }

    /* JADX INFO: renamed from: e */
    protected final void m69268e(boolean z2, long j3) {
        this.f75225c = null;
        this.f75224b.mo69302a();
        m69269f(z2, j3);
    }

    /* JADX INFO: renamed from: f */
    protected void m69269f(boolean z2, long j3) {
    }

    /* JADX INFO: renamed from: g */
    protected final int m69270g(ExtractorInput extractorInput, long j3, PositionHolder positionHolder) {
        if (j3 == extractorInput.getPosition()) {
            return 0;
        }
        positionHolder.f75315a = j3;
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m69271h(long j3) {
        SeekOperationParams seekOperationParams = this.f75225c;
        if (seekOperationParams == null || seekOperationParams.m69291l() != j3) {
            this.f75225c = m69264a(j3);
        }
    }

    /* JADX INFO: renamed from: i */
    protected final boolean m69272i(ExtractorInput extractorInput, long j3) {
        long position = j3 - extractorInput.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        extractorInput.skipFully((int) position);
        return true;
    }
}
