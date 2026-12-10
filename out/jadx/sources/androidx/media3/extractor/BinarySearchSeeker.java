package androidx.media3.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public abstract class BinarySearchSeeker {

    /* JADX INFO: renamed from: a */
    protected final BinarySearchSeekMap f43957a;

    /* JADX INFO: renamed from: b */
    protected final TimestampSeeker f43958b;

    /* JADX INFO: renamed from: c */
    protected SeekOperationParams f43959c;

    /* JADX INFO: renamed from: d */
    private final int f43960d;

    public static class BinarySearchSeekMap implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final SeekTimestampConverter f43961a;

        /* JADX INFO: renamed from: b */
        private final long f43962b;

        /* JADX INFO: renamed from: c */
        private final long f43963c;

        /* JADX INFO: renamed from: d */
        private final long f43964d;

        /* JADX INFO: renamed from: e */
        private final long f43965e;

        /* JADX INFO: renamed from: f */
        private final long f43966f;

        /* JADX INFO: renamed from: g */
        private final long f43967g;

        public BinarySearchSeekMap(SeekTimestampConverter seekTimestampConverter, long j3, long j4, long j5, long j6, long j7, long j8) {
            this.f43961a = seekTimestampConverter;
            this.f43962b = j3;
            this.f43963c = j4;
            this.f43964d = j5;
            this.f43965e = j6;
            this.f43966f = j7;
            this.f43967g = j8;
        }

        /* JADX INFO: renamed from: g */
        public long m37197g(long j3) {
            return this.f43961a.mo37198a(j3);
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            return this.f43962b;
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            return new SeekMap.SeekPoints(new SeekPoint(j3, SeekOperationParams.m37206h(this.f43961a.mo37198a(j3), this.f43963c, this.f43964d, this.f43965e, this.f43966f, this.f43967g)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class DefaultSeekTimestampConverter implements SeekTimestampConverter {
        @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
        /* JADX INFO: renamed from: a */
        public long mo37198a(long j3) {
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    protected static class SeekOperationParams {

        /* JADX INFO: renamed from: a */
        private final long f43968a;

        /* JADX INFO: renamed from: b */
        private final long f43969b;

        /* JADX INFO: renamed from: c */
        private final long f43970c;

        /* JADX INFO: renamed from: d */
        private long f43971d;

        /* JADX INFO: renamed from: e */
        private long f43972e;

        /* JADX INFO: renamed from: f */
        private long f43973f;

        /* JADX INFO: renamed from: g */
        private long f43974g;

        /* JADX INFO: renamed from: h */
        private long f43975h;

        protected SeekOperationParams(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
            this.f43968a = j3;
            this.f43969b = j4;
            this.f43971d = j5;
            this.f43972e = j6;
            this.f43973f = j7;
            this.f43974g = j8;
            this.f43970c = j9;
            this.f43975h = m37206h(j4, j5, j6, j7, j8, j9);
        }

        /* JADX INFO: renamed from: h */
        protected static long m37206h(long j3, long j4, long j5, long j6, long j7, long j8) {
            if (j6 + 1 >= j7 || j4 + 1 >= j5) {
                return j6;
            }
            long j9 = (long) ((j3 - j4) * ((j7 - j6) / (j5 - j4)));
            return Util.m33022q(((j9 + j6) - j8) - (j9 / 20), j6, j7 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public long m37207i() {
            return this.f43974g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public long m37208j() {
            return this.f43973f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public long m37209k() {
            return this.f43975h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public long m37210l() {
            return this.f43968a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public long m37211m() {
            return this.f43969b;
        }

        /* JADX INFO: renamed from: n */
        private void m37212n() {
            this.f43975h = m37206h(this.f43969b, this.f43971d, this.f43972e, this.f43973f, this.f43974g, this.f43970c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m37213o(long j3, long j4) {
            this.f43972e = j3;
            this.f43974g = j4;
            m37212n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m37214p(long j3, long j4) {
            this.f43971d = j3;
            this.f43973f = j4;
            m37212n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes12.dex */
    public interface SeekTimestampConverter {
        /* JADX INFO: renamed from: a */
        long mo37198a(long j3);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class TimestampSearchResult {

        /* JADX INFO: renamed from: d */
        public static final TimestampSearchResult f43976d = new TimestampSearchResult(-3, C16907C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a */
        private final int f43977a;

        /* JADX INFO: renamed from: b */
        private final long f43978b;

        /* JADX INFO: renamed from: c */
        private final long f43979c;

        private TimestampSearchResult(int i3, long j3, long j4) {
            this.f43977a = i3;
            this.f43978b = j3;
            this.f43979c = j4;
        }

        /* JADX INFO: renamed from: d */
        public static TimestampSearchResult m37218d(long j3, long j4) {
            return new TimestampSearchResult(-1, j3, j4);
        }

        /* JADX INFO: renamed from: e */
        public static TimestampSearchResult m37219e(long j3) {
            return new TimestampSearchResult(0, C16907C.TIME_UNSET, j3);
        }

        /* JADX INFO: renamed from: f */
        public static TimestampSearchResult m37220f(long j3, long j4) {
            return new TimestampSearchResult(-2, j3, j4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes7.dex */
    public interface TimestampSeeker {
        /* JADX INFO: renamed from: a */
        void mo37221a();

        /* JADX INFO: renamed from: b */
        TimestampSearchResult mo37222b(ExtractorInput extractorInput, long j3);
    }

    protected BinarySearchSeeker(SeekTimestampConverter seekTimestampConverter, TimestampSeeker timestampSeeker, long j3, long j4, long j5, long j6, long j7, long j8, int i3) {
        this.f43958b = timestampSeeker;
        this.f43960d = i3;
        this.f43957a = new BinarySearchSeekMap(seekTimestampConverter, j3, j4, j5, j6, j7, j8);
    }

    /* JADX INFO: renamed from: a */
    protected SeekOperationParams m37183a(long j3) {
        return new SeekOperationParams(j3, this.f43957a.m37197g(j3), this.f43957a.f43963c, this.f43957a.f43964d, this.f43957a.f43965e, this.f43957a.f43966f, this.f43957a.f43967g);
    }

    /* JADX INFO: renamed from: b */
    public final SeekMap m37184b() {
        return this.f43957a;
    }

    /* JADX INFO: renamed from: c */
    public int m37185c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        while (true) {
            SeekOperationParams seekOperationParams = (SeekOperationParams) Assertions.m32648i(this.f43959c);
            long jM37208j = seekOperationParams.m37208j();
            long jM37207i = seekOperationParams.m37207i();
            long jM37209k = seekOperationParams.m37209k();
            if (jM37207i - jM37208j <= this.f43960d) {
                m37187e(false, jM37208j);
                return m37189g(extractorInput, jM37208j, positionHolder);
            }
            if (!m37191i(extractorInput, jM37209k)) {
                return m37189g(extractorInput, jM37209k, positionHolder);
            }
            extractorInput.resetPeekPosition();
            TimestampSearchResult timestampSearchResultMo37222b = this.f43958b.mo37222b(extractorInput, seekOperationParams.m37211m());
            int i3 = timestampSearchResultMo37222b.f43977a;
            if (i3 == -3) {
                m37187e(false, jM37209k);
                return m37189g(extractorInput, jM37209k, positionHolder);
            }
            if (i3 == -2) {
                seekOperationParams.m37214p(timestampSearchResultMo37222b.f43978b, timestampSearchResultMo37222b.f43979c);
            } else {
                if (i3 != -1) {
                    if (i3 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m37191i(extractorInput, timestampSearchResultMo37222b.f43979c);
                    m37187e(true, timestampSearchResultMo37222b.f43979c);
                    return m37189g(extractorInput, timestampSearchResultMo37222b.f43979c, positionHolder);
                }
                seekOperationParams.m37213o(timestampSearchResultMo37222b.f43978b, timestampSearchResultMo37222b.f43979c);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37186d() {
        return this.f43959c != null;
    }

    /* JADX INFO: renamed from: e */
    protected final void m37187e(boolean z2, long j3) {
        this.f43959c = null;
        this.f43958b.mo37221a();
        m37188f(z2, j3);
    }

    /* JADX INFO: renamed from: f */
    protected void m37188f(boolean z2, long j3) {
    }

    /* JADX INFO: renamed from: g */
    protected final int m37189g(ExtractorInput extractorInput, long j3, PositionHolder positionHolder) {
        if (j3 == extractorInput.getPosition()) {
            return 0;
        }
        positionHolder.f44084a = j3;
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m37190h(long j3) {
        SeekOperationParams seekOperationParams = this.f43959c;
        if (seekOperationParams == null || seekOperationParams.m37210l() != j3) {
            this.f43959c = m37183a(j3);
        }
    }

    /* JADX INFO: renamed from: i */
    protected final boolean m37191i(ExtractorInput extractorInput, long j3) {
        long position = j3 - extractorInput.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        extractorInput.skipFully((int) position);
        return true;
    }
}
