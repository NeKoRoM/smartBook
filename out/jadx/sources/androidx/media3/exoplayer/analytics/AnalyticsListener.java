package androidx.media3.exoplayer.analytics;

import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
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
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Objects;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public interface AnalyticsListener {

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @UnstableApi
    public @interface EventFlags {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @UnstableApi
    public static final class EventTime {

        /* JADX INFO: renamed from: a */
        public final long f40839a;

        /* JADX INFO: renamed from: b */
        public final Timeline f40840b;

        /* JADX INFO: renamed from: c */
        public final int f40841c;

        /* JADX INFO: renamed from: d */
        public final MediaSource.MediaPeriodId f40842d;

        /* JADX INFO: renamed from: e */
        public final long f40843e;

        /* JADX INFO: renamed from: f */
        public final Timeline f40844f;

        /* JADX INFO: renamed from: g */
        public final int f40845g;

        /* JADX INFO: renamed from: h */
        public final MediaSource.MediaPeriodId f40846h;

        /* JADX INFO: renamed from: i */
        public final long f40847i;

        /* JADX INFO: renamed from: j */
        public final long f40848j;

        public EventTime(long j3, Timeline timeline, int i3, MediaSource.MediaPeriodId mediaPeriodId, long j4, Timeline timeline2, int i4, MediaSource.MediaPeriodId mediaPeriodId2, long j5, long j6) {
            this.f40839a = j3;
            this.f40840b = timeline;
            this.f40841c = i3;
            this.f40842d = mediaPeriodId;
            this.f40843e = j4;
            this.f40844f = timeline2;
            this.f40845g = i4;
            this.f40846h = mediaPeriodId2;
            this.f40847i = j5;
            this.f40848j = j6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTime.class != obj.getClass()) {
                return false;
            }
            EventTime eventTime = (EventTime) obj;
            return this.f40839a == eventTime.f40839a && this.f40841c == eventTime.f40841c && this.f40843e == eventTime.f40843e && this.f40845g == eventTime.f40845g && this.f40847i == eventTime.f40847i && this.f40848j == eventTime.f40848j && Objects.m79272a(this.f40840b, eventTime.f40840b) && Objects.m79272a(this.f40842d, eventTime.f40842d) && Objects.m79272a(this.f40844f, eventTime.f40844f) && Objects.m79272a(this.f40846h, eventTime.f40846h);
        }

        public int hashCode() {
            return Objects.m79273b(Long.valueOf(this.f40839a), this.f40840b, Integer.valueOf(this.f40841c), this.f40842d, Long.valueOf(this.f40843e), this.f40844f, Integer.valueOf(this.f40845g), this.f40846h, Long.valueOf(this.f40847i), Long.valueOf(this.f40848j));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @UnstableApi
    public static final class Events {

        /* JADX INFO: renamed from: a */
        private final FlagSet f40849a;

        /* JADX INFO: renamed from: b */
        private final SparseArray f40850b;

        public Events(FlagSet flagSet, SparseArray sparseArray) {
            this.f40849a = flagSet;
            SparseArray sparseArray2 = new SparseArray(flagSet.m31832c());
            for (int i3 = 0; i3 < flagSet.m31832c(); i3++) {
                int iM31831b = flagSet.m31831b(i3);
                sparseArray2.append(iM31831b, (EventTime) Assertions.m32644e((EventTime) sparseArray.get(iM31831b)));
            }
            this.f40850b = sparseArray2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m34150a(int i3) {
            return this.f40849a.m31830a(i3);
        }

        /* JADX INFO: renamed from: b */
        public int m34151b(int i3) {
            return this.f40849a.m31831b(i3);
        }

        /* JADX INFO: renamed from: c */
        public EventTime m34152c(int i3) {
            return (EventTime) Assertions.m32644e((EventTime) this.f40850b.get(i3));
        }

        /* JADX INFO: renamed from: d */
        public int m34153d() {
            return this.f40849a.m31832c();
        }
    }

    /* JADX INFO: renamed from: A */
    void mo34074A(EventTime eventTime, int i3, long j3);

    /* JADX INFO: renamed from: B */
    void mo34075B(EventTime eventTime, String str, long j3);

    /* JADX INFO: renamed from: B0 */
    void mo34076B0(EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: C */
    void mo34077C(EventTime eventTime);

    /* JADX INFO: renamed from: D */
    void mo34078D(EventTime eventTime, Tracks tracks);

    /* JADX INFO: renamed from: F */
    void mo34079F(EventTime eventTime, VideoSize videoSize);

    /* JADX INFO: renamed from: G */
    void mo34080G(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: H */
    void mo34081H(EventTime eventTime, long j3, int i3);

    /* JADX INFO: renamed from: I */
    void mo34082I(EventTime eventTime, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: J */
    void mo34083J(Player player, Events events);

    /* JADX INFO: renamed from: K */
    void mo34084K(EventTime eventTime, DeviceInfo deviceInfo);

    /* JADX INFO: renamed from: L */
    void mo34085L(EventTime eventTime);

    /* JADX INFO: renamed from: M */
    void mo34086M(EventTime eventTime, Object obj, long j3);

    /* JADX INFO: renamed from: N */
    void mo34087N(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: O */
    void mo34088O(EventTime eventTime, int i3, boolean z2);

    /* JADX INFO: renamed from: P */
    void mo34089P(EventTime eventTime, Metadata metadata);

    /* JADX INFO: renamed from: Q */
    void mo34090Q(EventTime eventTime, List list);

    /* JADX INFO: renamed from: R */
    void mo34091R(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: S */
    void mo34092S(EventTime eventTime, PlaybackException playbackException);

    /* JADX INFO: renamed from: T */
    void mo34093T(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: U */
    void mo34094U(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: V */
    void mo34095V(EventTime eventTime, Format format);

    /* JADX INFO: renamed from: W */
    void mo34096W(EventTime eventTime, MediaMetadata mediaMetadata);

    /* JADX INFO: renamed from: X */
    void mo34097X(EventTime eventTime, AudioAttributes audioAttributes);

    /* JADX INFO: renamed from: Y */
    void mo34098Y(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: Z */
    void mo34099Z(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: a0 */
    void mo34100a0(EventTime eventTime);

    /* JADX INFO: renamed from: b */
    void mo34101b(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: b0 */
    void mo34102b0(EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3);

    /* JADX INFO: renamed from: c */
    void mo34103c(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: c0 */
    void mo34104c0(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: d */
    void mo34105d(EventTime eventTime, boolean z2, int i3);

    /* JADX INFO: renamed from: d0 */
    void mo34106d0(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: e */
    void mo34107e(EventTime eventTime, Format format);

    /* JADX INFO: renamed from: e0 */
    void mo34108e0(EventTime eventTime, float f3);

    /* JADX INFO: renamed from: f */
    void mo34109f(EventTime eventTime);

    /* JADX INFO: renamed from: f0 */
    void mo34110f0(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: g */
    void mo34111g(EventTime eventTime, int i3, long j3, long j4);

    /* JADX INFO: renamed from: g0 */
    void mo34112g0(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: h */
    void mo34113h(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: h0 */
    void mo34114h0(EventTime eventTime, int i3, long j3, long j4);

    /* JADX INFO: renamed from: i */
    void mo34115i(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: i0 */
    void mo34116i0(EventTime eventTime, String str, long j3);

    /* JADX INFO: renamed from: j */
    void mo34117j(EventTime eventTime, String str, long j3, long j4);

    /* JADX INFO: renamed from: j0 */
    void mo34118j0(EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: k */
    void mo34119k(EventTime eventTime, TrackSelectionParameters trackSelectionParameters);

    /* JADX INFO: renamed from: k0 */
    void mo34120k0(EventTime eventTime, String str);

    /* JADX INFO: renamed from: l */
    void mo34121l(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: l0 */
    void mo34122l0(EventTime eventTime, String str);

    /* JADX INFO: renamed from: m */
    void mo34123m(EventTime eventTime, MediaItem mediaItem, int i3);

    /* JADX INFO: renamed from: m0 */
    void mo34124m0(EventTime eventTime);

    /* JADX INFO: renamed from: n */
    void mo34125n(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: n0 */
    void mo34126n0(EventTime eventTime, int i3, int i4, int i5, float f3);

    /* JADX INFO: renamed from: o */
    void mo34127o(EventTime eventTime, int i3, int i4);

    /* JADX INFO: renamed from: o0 */
    void mo34128o0(EventTime eventTime);

    /* JADX INFO: renamed from: p */
    void mo34129p(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: p0 */
    void mo34130p0(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: q */
    void mo34131q(EventTime eventTime, Player.Commands commands);

    /* JADX INFO: renamed from: q0 */
    void mo34132q0(EventTime eventTime, boolean z2, int i3);

    /* JADX INFO: renamed from: r */
    void mo34133r(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: r0 */
    void mo34134r0(EventTime eventTime, PlaybackException playbackException);

    /* JADX INFO: renamed from: s */
    void mo34135s(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: s0 */
    void mo34136s0(EventTime eventTime);

    /* JADX INFO: renamed from: t */
    void mo34137t(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: t0 */
    void mo34138t0(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: u */
    void mo34139u(EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: u0 */
    void mo34140u0(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: v */
    void mo34141v(EventTime eventTime, PlaybackParameters playbackParameters);

    /* JADX INFO: renamed from: v0 */
    void mo34142v0(EventTime eventTime, CueGroup cueGroup);

    /* JADX INFO: renamed from: w */
    void mo34143w(EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: w0 */
    void mo34144w0(EventTime eventTime, String str, long j3, long j4);

    /* JADX INFO: renamed from: x */
    void mo34145x(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: x0 */
    void mo34146x0(EventTime eventTime, MediaMetadata mediaMetadata);

    /* JADX INFO: renamed from: y */
    void mo34147y(EventTime eventTime, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: z */
    void mo34148z(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: z0 */
    void mo34149z0(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);
}
