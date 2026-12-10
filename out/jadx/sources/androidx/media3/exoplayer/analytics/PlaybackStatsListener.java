package androidx.media3.exoplayer.analytics;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* JADX INFO: renamed from: a */
    private final PlaybackSessionManager f40962a;

    /* JADX INFO: renamed from: b */
    private final Map f40963b;

    /* JADX INFO: renamed from: c */
    private final Map f40964c;

    /* JADX INFO: renamed from: d */
    private final Callback f40965d;

    /* JADX INFO: renamed from: e */
    private final boolean f40966e;

    /* JADX INFO: renamed from: f */
    private final Timeline.Period f40967f;

    /* JADX INFO: renamed from: g */
    private PlaybackStats f40968g;

    /* JADX INFO: renamed from: h */
    private String f40969h;

    /* JADX INFO: renamed from: i */
    private long f40970i;

    /* JADX INFO: renamed from: j */
    private int f40971j;

    /* JADX INFO: renamed from: k */
    private int f40972k;

    /* JADX INFO: renamed from: l */
    private Exception f40973l;

    /* JADX INFO: renamed from: m */
    private long f40974m;

    /* JADX INFO: renamed from: n */
    private long f40975n;

    /* JADX INFO: renamed from: o */
    private Format f40976o;

    /* JADX INFO: renamed from: p */
    private Format f40977p;

    /* JADX INFO: renamed from: q */
    private VideoSize f40978q;

    /* JADX INFO: loaded from: classes11.dex */
    public interface Callback {
        /* JADX INFO: renamed from: a */
        void m34378a(AnalyticsListener.EventTime eventTime, PlaybackStats playbackStats);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PlaybackStatsTracker {

        /* JADX INFO: renamed from: A */
        private long f40979A;

        /* JADX INFO: renamed from: B */
        private long f40980B;

        /* JADX INFO: renamed from: C */
        private long f40981C;

        /* JADX INFO: renamed from: D */
        private long f40982D;

        /* JADX INFO: renamed from: E */
        private long f40983E;

        /* JADX INFO: renamed from: F */
        private int f40984F;

        /* JADX INFO: renamed from: G */
        private int f40985G;

        /* JADX INFO: renamed from: H */
        private int f40986H;

        /* JADX INFO: renamed from: I */
        private long f40987I;

        /* JADX INFO: renamed from: J */
        private boolean f40988J;

        /* JADX INFO: renamed from: K */
        private boolean f40989K;

        /* JADX INFO: renamed from: L */
        private boolean f40990L;

        /* JADX INFO: renamed from: M */
        private boolean f40991M;

        /* JADX INFO: renamed from: N */
        private boolean f40992N;

        /* JADX INFO: renamed from: O */
        private long f40993O;

        /* JADX INFO: renamed from: P */
        private Format f40994P;

        /* JADX INFO: renamed from: Q */
        private Format f40995Q;

        /* JADX INFO: renamed from: R */
        private long f40996R;

        /* JADX INFO: renamed from: S */
        private long f40997S;

        /* JADX INFO: renamed from: T */
        private float f40998T;

        /* JADX INFO: renamed from: a */
        private final boolean f40999a;

        /* JADX INFO: renamed from: b */
        private final long[] f41000b = new long[16];

        /* JADX INFO: renamed from: c */
        private final List f41001c;

        /* JADX INFO: renamed from: d */
        private final List f41002d;

        /* JADX INFO: renamed from: e */
        private final List f41003e;

        /* JADX INFO: renamed from: f */
        private final List f41004f;

        /* JADX INFO: renamed from: g */
        private final List f41005g;

        /* JADX INFO: renamed from: h */
        private final List f41006h;

        /* JADX INFO: renamed from: i */
        private final boolean f41007i;

        /* JADX INFO: renamed from: j */
        private long f41008j;

        /* JADX INFO: renamed from: k */
        private boolean f41009k;

        /* JADX INFO: renamed from: l */
        private boolean f41010l;

        /* JADX INFO: renamed from: m */
        private boolean f41011m;

        /* JADX INFO: renamed from: n */
        private int f41012n;

        /* JADX INFO: renamed from: o */
        private int f41013o;

        /* JADX INFO: renamed from: p */
        private int f41014p;

        /* JADX INFO: renamed from: q */
        private int f41015q;

        /* JADX INFO: renamed from: r */
        private long f41016r;

        /* JADX INFO: renamed from: s */
        private int f41017s;

        /* JADX INFO: renamed from: t */
        private long f41018t;

        /* JADX INFO: renamed from: u */
        private long f41019u;

        /* JADX INFO: renamed from: v */
        private long f41020v;

        /* JADX INFO: renamed from: w */
        private long f41021w;

        /* JADX INFO: renamed from: x */
        private long f41022x;

        /* JADX INFO: renamed from: y */
        private long f41023y;

        /* JADX INFO: renamed from: z */
        private long f41024z;

        public PlaybackStatsTracker(boolean z2, AnalyticsListener.EventTime eventTime) {
            this.f40999a = z2;
            this.f41001c = z2 ? new ArrayList() : Collections.emptyList();
            this.f41002d = z2 ? new ArrayList() : Collections.emptyList();
            this.f41003e = z2 ? new ArrayList() : Collections.emptyList();
            this.f41004f = z2 ? new ArrayList() : Collections.emptyList();
            this.f41005g = z2 ? new ArrayList() : Collections.emptyList();
            this.f41006h = z2 ? new ArrayList() : Collections.emptyList();
            boolean z3 = false;
            this.f40986H = 0;
            this.f40987I = eventTime.f40839a;
            this.f41008j = C16907C.TIME_UNSET;
            this.f41016r = C16907C.TIME_UNSET;
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
            if (mediaPeriodId != null && mediaPeriodId.m36008c()) {
                z3 = true;
            }
            this.f41007i = z3;
            this.f41019u = -1L;
            this.f41018t = -1L;
            this.f41017s = -1;
            this.f40998T = 1.0f;
        }

        /* JADX INFO: renamed from: b */
        private long[] m34379b(long j3) {
            List list = this.f41002d;
            long[] jArr = (long[]) list.get(list.size() - 1);
            return new long[]{j3, jArr[1] + ((long) ((j3 - jArr[0]) * this.f40998T))};
        }

        /* JADX INFO: renamed from: c */
        private static boolean m34380c(int i3, int i4) {
            return ((i3 != 1 && i3 != 2 && i3 != 14) || i4 == 1 || i4 == 2 || i4 == 14 || i4 == 3 || i4 == 4 || i4 == 9 || i4 == 11) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m34381d(int i3) {
            return i3 == 4 || i3 == 7;
        }

        /* JADX INFO: renamed from: e */
        private static boolean m34382e(int i3) {
            return i3 == 3 || i3 == 4 || i3 == 9;
        }

        /* JADX INFO: renamed from: f */
        private static boolean m34383f(int i3) {
            return i3 == 6 || i3 == 7 || i3 == 10;
        }

        /* JADX INFO: renamed from: g */
        private void m34384g(long j3) {
            Format format;
            int i3;
            if (this.f40986H == 3 && (format = this.f40995Q) != null && (i3 = format.f38943j) != -1) {
                long j4 = (long) ((j3 - this.f40997S) * this.f40998T);
                this.f41024z += j4;
                this.f40979A += j4 * ((long) i3);
            }
            this.f40997S = j3;
        }

        /* JADX INFO: renamed from: h */
        private void m34385h(long j3) {
            Format format;
            if (this.f40986H == 3 && (format = this.f40994P) != null) {
                long j4 = (long) ((j3 - this.f40996R) * this.f40998T);
                int i3 = format.f38953t;
                if (i3 != -1) {
                    this.f41020v += j4;
                    this.f41021w += ((long) i3) * j4;
                }
                int i4 = format.f38943j;
                if (i4 != -1) {
                    this.f41022x += j4;
                    this.f41023y += j4 * ((long) i4);
                }
            }
            this.f40996R = j3;
        }

        /* JADX INFO: renamed from: i */
        private void m34386i(AnalyticsListener.EventTime eventTime, Format format) {
            int i3;
            if (Util.m32981c(this.f40995Q, format)) {
                return;
            }
            m34384g(eventTime.f40839a);
            if (format != null && this.f41019u == -1 && (i3 = format.f38943j) != -1) {
                this.f41019u = i3;
            }
            this.f40995Q = format;
            if (this.f40999a) {
                this.f41004f.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: j */
        private void m34387j(long j3) {
            if (m34383f(this.f40986H)) {
                long j4 = j3 - this.f40993O;
                long j5 = this.f41016r;
                if (j5 == C16907C.TIME_UNSET || j4 > j5) {
                    this.f41016r = j4;
                }
            }
        }

        /* JADX INFO: renamed from: k */
        private void m34388k(long j3, long j4) {
            if (this.f40999a) {
                if (this.f40986H != 3) {
                    if (j4 == C16907C.TIME_UNSET) {
                        return;
                    }
                    if (!this.f41002d.isEmpty()) {
                        List list = this.f41002d;
                        long j5 = ((long[]) list.get(list.size() - 1))[1];
                        if (j5 != j4) {
                            this.f41002d.add(new long[]{j3, j5});
                        }
                    }
                }
                if (j4 != C16907C.TIME_UNSET) {
                    this.f41002d.add(new long[]{j3, j4});
                } else {
                    if (this.f41002d.isEmpty()) {
                        return;
                    }
                    this.f41002d.add(m34379b(j3));
                }
            }
        }

        /* JADX INFO: renamed from: l */
        private void m34389l(AnalyticsListener.EventTime eventTime, Format format) {
            int i3;
            int i4;
            if (Util.m32981c(this.f40994P, format)) {
                return;
            }
            m34385h(eventTime.f40839a);
            if (format != null) {
                if (this.f41017s == -1 && (i4 = format.f38953t) != -1) {
                    this.f41017s = i4;
                }
                if (this.f41018t == -1 && (i3 = format.f38943j) != -1) {
                    this.f41018t = i3;
                }
            }
            this.f40994P = format;
            if (this.f40999a) {
                this.f41003e.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: q */
        private int m34390q(Player player) {
            int playbackState = player.getPlaybackState();
            if (this.f40988J && this.f40989K) {
                return 5;
            }
            if (this.f40991M) {
                return 13;
            }
            if (!this.f40989K) {
                return this.f40992N ? 1 : 0;
            }
            if (this.f40990L) {
                return 14;
            }
            if (playbackState == 4) {
                return 11;
            }
            if (playbackState != 2) {
                if (playbackState == 3) {
                    if (player.getPlayWhenReady()) {
                        return player.getPlaybackSuppressionReason() != 0 ? 9 : 3;
                    }
                    return 4;
                }
                if (playbackState != 1 || this.f40986H == 0) {
                    return this.f40986H;
                }
                return 12;
            }
            int i3 = this.f40986H;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 14) {
                return 2;
            }
            if (player.getPlayWhenReady()) {
                return player.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }

        /* JADX INFO: renamed from: r */
        private void m34391r(int i3, AnalyticsListener.EventTime eventTime) {
            Assertions.m32640a(eventTime.f40839a >= this.f40987I);
            long j3 = eventTime.f40839a;
            long j4 = j3 - this.f40987I;
            long[] jArr = this.f41000b;
            int i4 = this.f40986H;
            jArr[i4] = jArr[i4] + j4;
            if (this.f41008j == C16907C.TIME_UNSET) {
                this.f41008j = j3;
            }
            this.f41011m |= m34380c(i4, i3);
            this.f41009k |= m34382e(i3);
            this.f41010l |= i3 == 11;
            if (!m34381d(this.f40986H) && m34381d(i3)) {
                this.f41012n++;
            }
            if (i3 == 5) {
                this.f41014p++;
            }
            if (!m34383f(this.f40986H) && m34383f(i3)) {
                this.f41015q++;
                this.f40993O = eventTime.f40839a;
            }
            if (m34383f(this.f40986H) && this.f40986H != 7 && i3 == 7) {
                this.f41013o++;
            }
            m34387j(eventTime.f40839a);
            this.f40986H = i3;
            this.f40987I = eventTime.f40839a;
            if (this.f40999a) {
                this.f41001c.add(new PlaybackStats.EventTimeAndPlaybackState(eventTime, i3));
            }
        }

        /* JADX INFO: renamed from: a */
        public PlaybackStats m34392a(boolean z2) {
            long[] jArr;
            List list;
            long[] jArr2 = this.f41000b;
            List list2 = this.f41002d;
            if (z2) {
                jArr = jArr2;
                list = list2;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long[] jArrCopyOf = Arrays.copyOf(this.f41000b, 16);
                long jMax = Math.max(0L, jElapsedRealtime - this.f40987I);
                int i3 = this.f40986H;
                jArrCopyOf[i3] = jArrCopyOf[i3] + jMax;
                m34387j(jElapsedRealtime);
                m34385h(jElapsedRealtime);
                m34384g(jElapsedRealtime);
                ArrayList arrayList = new ArrayList(this.f41002d);
                if (this.f40999a && this.f40986H == 3) {
                    arrayList.add(m34379b(jElapsedRealtime));
                }
                jArr = jArrCopyOf;
                list = arrayList;
            }
            int i4 = (this.f41011m || !this.f41009k) ? 1 : 0;
            long j3 = i4 != 0 ? C16907C.TIME_UNSET : jArr[2];
            int i5 = jArr[1] > 0 ? 1 : 0;
            List arrayList2 = z2 ? this.f41003e : new ArrayList(this.f41003e);
            List arrayList3 = z2 ? this.f41004f : new ArrayList(this.f41004f);
            List arrayList4 = z2 ? this.f41001c : new ArrayList(this.f41001c);
            long j4 = this.f41008j;
            boolean z3 = this.f40989K;
            int i6 = !this.f41009k ? 1 : 0;
            boolean z4 = this.f41010l;
            int i7 = i4 ^ 1;
            int i8 = this.f41012n;
            int i9 = this.f41013o;
            int i10 = this.f41014p;
            int i11 = this.f41015q;
            long j5 = this.f41016r;
            boolean z5 = this.f41007i;
            long[] jArr3 = jArr;
            long j6 = this.f41020v;
            long j7 = this.f41021w;
            long j8 = this.f41022x;
            long j9 = this.f41023y;
            long j10 = this.f41024z;
            long j11 = this.f40979A;
            int i12 = this.f41017s;
            int i13 = i12 == -1 ? 0 : 1;
            long j12 = this.f41018t;
            int i14 = j12 == -1 ? 0 : 1;
            long j13 = this.f41019u;
            int i15 = j13 == -1 ? 0 : 1;
            long j14 = this.f40980B;
            long j15 = this.f40981C;
            long j16 = this.f40982D;
            long j17 = this.f40983E;
            int i16 = this.f40984F;
            return new PlaybackStats(1, jArr3, arrayList4, list, j4, z3 ? 1 : 0, i6, z4 ? 1 : 0, i5, j3, i7, i8, i9, i10, i11, j5, z5 ? 1 : 0, arrayList2, arrayList3, j6, j7, j8, j9, j10, j11, i13, i14, i12, j12, i15, j13, j14, j15, j16, j17, i16 > 0 ? 1 : 0, i16, this.f40985G, this.f41005g, this.f41006h);
        }

        /* JADX INFO: renamed from: m */
        public void m34393m(Player player, AnalyticsListener.EventTime eventTime, boolean z2, long j3, boolean z3, int i3, boolean z4, boolean z5, PlaybackException playbackException, Exception exc, long j4, long j5, Format format, Format format2, VideoSize videoSize) {
            long j6 = C16907C.TIME_UNSET;
            if (j3 != C16907C.TIME_UNSET) {
                m34388k(eventTime.f40839a, j3);
                this.f40988J = true;
            }
            if (player.getPlaybackState() != 2) {
                this.f40988J = false;
            }
            int playbackState = player.getPlaybackState();
            if (playbackState == 1 || playbackState == 4 || z3) {
                this.f40990L = false;
            }
            if (playbackException != null) {
                this.f40991M = true;
                this.f40984F++;
                if (this.f40999a) {
                    this.f41005g.add(new PlaybackStats.EventTimeAndException(eventTime, playbackException));
                }
            } else if (player.mo31917c() == null) {
                this.f40991M = false;
            }
            if (this.f40989K && !this.f40990L) {
                Tracks currentTracks = player.getCurrentTracks();
                if (!currentTracks.m32488c(2)) {
                    m34389l(eventTime, null);
                }
                if (!currentTracks.m32488c(1)) {
                    m34386i(eventTime, null);
                }
            }
            if (format != null) {
                m34389l(eventTime, format);
            }
            if (format2 != null) {
                m34386i(eventTime, format2);
            }
            Format format3 = this.f40994P;
            if (format3 != null && format3.f38953t == -1 && videoSize != null) {
                m34389l(eventTime, format3.m31843b().m31916p0(videoSize.f39651b).m31895U(videoSize.f39652c).m31882H());
            }
            if (z5) {
                this.f40992N = true;
            }
            if (z4) {
                this.f40983E++;
            }
            this.f40982D += (long) i3;
            this.f40980B += j4;
            this.f40981C += j5;
            if (exc != null) {
                this.f40985G++;
                if (this.f40999a) {
                    this.f41006h.add(new PlaybackStats.EventTimeAndException(eventTime, exc));
                }
            }
            int iM34390q = m34390q(player);
            float f3 = player.getPlaybackParameters().f39299b;
            if (this.f40986H != iM34390q || this.f40998T != f3) {
                long j7 = eventTime.f40839a;
                if (z2) {
                    j6 = eventTime.f40843e;
                }
                m34388k(j7, j6);
                m34385h(eventTime.f40839a);
                m34384g(eventTime.f40839a);
            }
            this.f40998T = f3;
            if (this.f40986H != iM34390q) {
                m34391r(iM34390q, eventTime);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m34394n(AnalyticsListener.EventTime eventTime, boolean z2, long j3) {
            int i3 = 11;
            if (this.f40986H != 11 && !z2) {
                i3 = 15;
            }
            m34388k(eventTime.f40839a, j3);
            m34385h(eventTime.f40839a);
            m34384g(eventTime.f40839a);
            m34391r(i3, eventTime);
        }

        /* JADX INFO: renamed from: o */
        public void m34395o() {
            this.f40989K = true;
        }

        /* JADX INFO: renamed from: p */
        public void m34396p() {
            this.f40990L = true;
            this.f40988J = false;
        }
    }

    /* JADX INFO: renamed from: C0 */
    private Pair m34375C0(AnalyticsListener.Events events, String str) {
        MediaSource.MediaPeriodId mediaPeriodId;
        AnalyticsListener.EventTime eventTime = null;
        boolean zMo34330f = false;
        for (int i3 = 0; i3 < events.m34153d(); i3++) {
            AnalyticsListener.EventTime eventTimeM34152c = events.m34152c(events.m34151b(i3));
            boolean zMo34330f2 = this.f40962a.mo34330f(eventTimeM34152c, str);
            if (eventTime == null || ((zMo34330f2 && !zMo34330f) || (zMo34330f2 == zMo34330f && eventTimeM34152c.f40839a > eventTime.f40839a))) {
                eventTime = eventTimeM34152c;
                zMo34330f = zMo34330f2;
            }
        }
        Assertions.m32644e(eventTime);
        if (!zMo34330f && (mediaPeriodId = eventTime.f40842d) != null && mediaPeriodId.m36008c()) {
            long jM32372i = eventTime.f40840b.mo32285l(eventTime.f40842d.f42654a, this.f40967f).m32372i(eventTime.f40842d.f42655b);
            if (jM32372i == Long.MIN_VALUE) {
                jM32372i = this.f40967f.f39478f;
            }
            long jM32381r = jM32372i + this.f40967f.m32381r();
            long j3 = eventTime.f40839a;
            Timeline timeline = eventTime.f40840b;
            int i4 = eventTime.f40841c;
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f40842d;
            AnalyticsListener.EventTime eventTime2 = new AnalyticsListener.EventTime(j3, timeline, i4, new MediaSource.MediaPeriodId(mediaPeriodId2.f42654a, mediaPeriodId2.f42657d, mediaPeriodId2.f42655b), Util.m33016n1(jM32381r), eventTime.f40840b, eventTime.f40845g, eventTime.f40846h, eventTime.f40847i, eventTime.f40848j);
            zMo34330f = this.f40962a.mo34330f(eventTime2, str);
            eventTime = eventTime2;
        }
        return Pair.create(eventTime, Boolean.valueOf(zMo34330f));
    }

    /* JADX INFO: renamed from: D0 */
    private boolean m34376D0(AnalyticsListener.Events events, String str, int i3) {
        return events.m34150a(i3) && this.f40962a.mo34330f(events.m34152c(i3), str);
    }

    /* JADX INFO: renamed from: E0 */
    private void m34377E0(AnalyticsListener.Events events) {
        for (int i3 = 0; i3 < events.m34153d(); i3++) {
            int iM34151b = events.m34151b(i3);
            AnalyticsListener.EventTime eventTimeM34152c = events.m34152c(iM34151b);
            if (iM34151b == 0) {
                this.f40962a.mo34331g(eventTimeM34152c);
            } else if (iM34151b == 11) {
                this.f40962a.mo34328d(eventTimeM34152c, this.f40971j);
            } else {
                this.f40962a.mo34326b(eventTimeM34152c);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: A */
    public void mo34074A(AnalyticsListener.EventTime eventTime, int i3, long j3) {
        this.f40972k = i3;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: A0 */
    public void mo34369A0(AnalyticsListener.EventTime eventTime, String str) {
        ((PlaybackStatsTracker) Assertions.m32644e((PlaybackStatsTracker) this.f40963b.get(str))).m34395o();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void mo34075B(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC2581a.m34443j0(this, eventTime, str, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ void mo34076B0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC2581a.m34457q0(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void mo34077C(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34464v(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void mo34078D(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AbstractC2581a.m34437g0(this, eventTime, tracks);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: E */
    public void mo34370E(AnalyticsListener.EventTime eventTime, String str, boolean z2) {
        PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) Assertions.m32644e((PlaybackStatsTracker) this.f40963b.remove(str));
        AnalyticsListener.EventTime eventTime2 = (AnalyticsListener.EventTime) Assertions.m32644e((AnalyticsListener.EventTime) this.f40964c.remove(str));
        playbackStatsTracker.m34394n(eventTime, z2, str.equals(this.f40969h) ? this.f40970i : C16907C.TIME_UNSET);
        PlaybackStats playbackStatsM34392a = playbackStatsTracker.m34392a(true);
        this.f40968g = PlaybackStats.m34374a(this.f40968g, playbackStatsM34392a);
        Callback callback = this.f40965d;
        if (callback != null) {
            callback.m34378a(eventTime2, playbackStatsM34392a);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: F */
    public void mo34079F(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.f40978q = videoSize;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void mo34080G(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34423Z(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void mo34081H(AnalyticsListener.EventTime eventTime, long j3, int i3) {
        AbstractC2581a.m34453o0(this, eventTime, j3, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: I */
    public void mo34082I(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        int i3 = mediaLoadData.f42642b;
        if (i3 == 2 || i3 == 0) {
            this.f40976o = mediaLoadData.f42643c;
        } else if (i3 == 1) {
            this.f40977p = mediaLoadData.f42643c;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: J */
    public void mo34083J(Player player, AnalyticsListener.Events events) {
        if (events.m34153d() == 0) {
            return;
        }
        m34377E0(events);
        for (String str : this.f40963b.keySet()) {
            Pair pairM34375C0 = m34375C0(events, str);
            PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) this.f40963b.get(str);
            boolean zM34376D0 = m34376D0(events, str, 11);
            boolean zM34376D1 = m34376D0(events, str, 1018);
            boolean zM34376D2 = m34376D0(events, str, 1011);
            boolean zM34376D3 = m34376D0(events, str, 1000);
            boolean zM34376D4 = m34376D0(events, str, 10);
            boolean z2 = m34376D0(events, str, 1003) || m34376D0(events, str, 1024);
            boolean zM34376D5 = m34376D0(events, str, 1006);
            boolean zM34376D6 = m34376D0(events, str, 1004);
            playbackStatsTracker.m34393m(player, (AnalyticsListener.EventTime) pairM34375C0.first, ((Boolean) pairM34375C0.second).booleanValue(), str.equals(this.f40969h) ? this.f40970i : C16907C.TIME_UNSET, zM34376D0, zM34376D1 ? this.f40972k : 0, zM34376D2, zM34376D3, zM34376D4 ? player.mo31917c() : null, z2 ? this.f40973l : null, zM34376D5 ? this.f40974m : 0L, zM34376D5 ? this.f40975n : 0L, zM34376D6 ? this.f40976o : null, zM34376D6 ? this.f40977p : null, m34376D0(events, str, 25) ? this.f40978q : null);
        }
        this.f40976o = null;
        this.f40977p = null;
        this.f40969h = null;
        if (events.m34150a(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED)) {
            this.f40962a.mo34332h(events.m34152c(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo34084K(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC2581a.m34458r(this, eventTime, deviceInfo);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: L */
    public /* synthetic */ void mo34085L(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34462t(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo34086M(AnalyticsListener.EventTime eventTime, Object obj, long j3) {
        AbstractC2581a.m34420W(this, eventTime, obj, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void mo34087N(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34400C(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: O */
    public /* synthetic */ void mo34088O(AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
        AbstractC2581a.m34460s(this, eventTime, i3, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: P */
    public /* synthetic */ void mo34089P(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AbstractC2581a.m34409L(this, eventTime, metadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void mo34090Q(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC2581a.m34456q(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: R */
    public /* synthetic */ void mo34091R(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34429c0(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: S */
    public /* synthetic */ void mo34092S(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC2581a.m34414Q(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: T */
    public /* synthetic */ void mo34093T(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34422Y(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: U */
    public /* synthetic */ void mo34094U(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34449m0(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: V */
    public /* synthetic */ void mo34095V(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC2581a.m34455p0(this, eventTime, format);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: W */
    public /* synthetic */ void mo34096W(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC2581a.m34408K(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: X */
    public /* synthetic */ void mo34097X(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AbstractC2581a.m34424a(this, eventTime, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Y */
    public /* synthetic */ void mo34098Y(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34433e0(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ void mo34099Z(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34434f(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: a */
    public void mo34372a(AnalyticsListener.EventTime eventTime, String str, String str2) {
        ((PlaybackStatsTracker) Assertions.m32644e((PlaybackStatsTracker) this.f40963b.get(str))).m34396p();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a0 */
    public /* synthetic */ void mo34100a0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34416S(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo34101b(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34401D(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b0 */
    public void mo34102b0(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        if (this.f40969h == null) {
            this.f40969h = this.f40962a.mo34325a();
            this.f40970i = positionInfo.f39323i;
        }
        this.f40971j = i3;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo34103c(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34419V(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void mo34104c0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34451n0(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo34105d(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC2581a.m34410M(this, eventTime, z2, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d0 */
    public /* synthetic */ void mo34106d0(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34444k(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo34107e(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC2581a.m34438h(this, eventTime, format);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e0 */
    public /* synthetic */ void mo34108e0(AnalyticsListener.EventTime eventTime, float f3) {
        AbstractC2581a.m34461s0(this, eventTime, f3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo34109f(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34468z(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f0 */
    public void mo34110f0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        this.f40973l = iOException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g */
    public void mo34111g(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        this.f40974m = i3;
        this.f40975n = j3;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void mo34112g0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34442j(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void mo34113h(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34426b(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h0 */
    public /* synthetic */ void mo34114h0(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        AbstractC2581a.m34450n(this, eventTime, i3, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo34115i(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34403F(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i0 */
    public /* synthetic */ void mo34116i0(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC2581a.m34428c(this, eventTime, str, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo34117j(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34430d(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ void mo34118j0(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC2581a.m34446l(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo34119k(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC2581a.m34435f0(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void mo34120k0(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC2581a.m34432e(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l */
    public void mo34121l(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f40973l = exc;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l0 */
    public /* synthetic */ void mo34122l0(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC2581a.m34447l0(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo34123m(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
        AbstractC2581a.m34407J(this, eventTime, mediaItem, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m0 */
    public /* synthetic */ void mo34124m0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34463u(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo34125n(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34436g(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n0 */
    public /* synthetic */ void mo34126n0(AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
        AbstractC2581a.m34459r0(this, eventTime, i3, i4, i5, f3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void mo34127o(AnalyticsListener.EventTime eventTime, int i3, int i4) {
        AbstractC2581a.m34431d0(this, eventTime, i3, i4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o0 */
    public /* synthetic */ void mo34128o0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34465w(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo34129p(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34466x(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p0 */
    public /* synthetic */ void mo34130p0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34404G(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo34131q(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC2581a.m34452o(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q0 */
    public /* synthetic */ void mo34132q0(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC2581a.m34417T(this, eventTime, z2, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo34133r(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34441i0(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r0 */
    public /* synthetic */ void mo34134r0(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC2581a.m34415R(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void mo34135s(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34427b0(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s0 */
    public /* synthetic */ void mo34136s0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34425a0(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void mo34137t(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34412O(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t0 */
    public /* synthetic */ void mo34138t0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34406I(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void mo34139u(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC2581a.m34440i(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u0 */
    public /* synthetic */ void mo34140u0(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34421X(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void mo34141v(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AbstractC2581a.m34411N(this, eventTime, playbackParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v0 */
    public /* synthetic */ void mo34142v0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC2581a.m34454p(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void mo34143w(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC2581a.m34448m(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo34144w0(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34445k0(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x */
    public /* synthetic */ void mo34145x(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34413P(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x0 */
    public /* synthetic */ void mo34146x0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC2581a.m34418U(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: y */
    public /* synthetic */ void mo34147y(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34439h0(this, eventTime, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: y0 */
    public void mo34373y0(AnalyticsListener.EventTime eventTime, String str) {
        this.f40963b.put(str, new PlaybackStatsTracker(this.f40966e, eventTime));
        this.f40964c.put(str, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void mo34148z(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34405H(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ void mo34149z0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34402E(this, eventTime, loadEventInfo, mediaLoadData);
    }
}
