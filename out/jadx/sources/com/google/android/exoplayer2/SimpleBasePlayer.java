package com.google.android.exoplayer2;

import android.graphics.Rect;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Size;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class SimpleBasePlayer extends BasePlayer {

    /* JADX INFO: renamed from: b */
    private final ListenerSet f74090b;

    /* JADX INFO: renamed from: c */
    private final Looper f74091c;

    /* JADX INFO: renamed from: d */
    private final HandlerWrapper f74092d;

    /* JADX INFO: renamed from: e */
    private final HashSet f74093e;

    /* JADX INFO: renamed from: f */
    private final Timeline.Period f74094f;

    /* JADX INFO: renamed from: g */
    private State f74095g;

    /* JADX INFO: renamed from: h */
    private boolean f74096h;

    /* JADX INFO: loaded from: classes12.dex */
    protected static final class MediaItemData {

        /* JADX INFO: renamed from: a */
        public final Object f74097a;

        /* JADX INFO: renamed from: b */
        public final Tracks f74098b;

        /* JADX INFO: renamed from: c */
        public final MediaItem f74099c;

        /* JADX INFO: renamed from: d */
        public final MediaMetadata f74100d;

        /* JADX INFO: renamed from: e */
        public final Object f74101e;

        /* JADX INFO: renamed from: f */
        public final MediaItem.LiveConfiguration f74102f;

        /* JADX INFO: renamed from: g */
        public final long f74103g;

        /* JADX INFO: renamed from: h */
        public final long f74104h;

        /* JADX INFO: renamed from: i */
        public final long f74105i;

        /* JADX INFO: renamed from: j */
        public final boolean f74106j;

        /* JADX INFO: renamed from: k */
        public final boolean f74107k;

        /* JADX INFO: renamed from: l */
        public final long f74108l;

        /* JADX INFO: renamed from: m */
        public final long f74109m;

        /* JADX INFO: renamed from: n */
        public final long f74110n;

        /* JADX INFO: renamed from: o */
        public final boolean f74111o;

        /* JADX INFO: renamed from: p */
        public final ImmutableList f74112p;

        /* JADX INFO: renamed from: q */
        private final long[] f74113q;

        /* JADX INFO: renamed from: r */
        private final MediaMetadata f74114r;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public Timeline.Period m68174e(int i3, int i4, Timeline.Period period) {
            if (this.f74112p.isEmpty()) {
                Object obj = this.f74097a;
                period.m68286x(obj, obj, i3, this.f74110n + this.f74109m, 0L, AdPlaybackState.f77312i, this.f74111o);
            } else {
                PeriodData periodData = (PeriodData) this.f74112p.get(i4);
                Object obj2 = periodData.f74115a;
                period.m68286x(obj2, Pair.create(this.f74097a, obj2), i3, periodData.f74116b, this.f74113q[i4], periodData.f74117c, periodData.f74118d);
            }
            return period;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public Object m68175f(int i3) {
            if (this.f74112p.isEmpty()) {
                return this.f74097a;
            }
            return Pair.create(this.f74097a, ((PeriodData) this.f74112p.get(i3)).f74115a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public Timeline.Window m68176g(int i3, Timeline.Window window) {
            window.m68295i(this.f74097a, this.f74099c, this.f74101e, this.f74103g, this.f74104h, this.f74105i, this.f74106j, this.f74107k, this.f74102f, this.f74108l, this.f74109m, i3, (i3 + (this.f74112p.isEmpty() ? 1 : this.f74112p.size())) - 1, this.f74110n);
            window.f74271n = this.f74111o;
            return window;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemData)) {
                return false;
            }
            MediaItemData mediaItemData = (MediaItemData) obj;
            return this.f74097a.equals(mediaItemData.f74097a) && this.f74098b.equals(mediaItemData.f74098b) && this.f74099c.equals(mediaItemData.f74099c) && Util.m74015c(this.f74100d, mediaItemData.f74100d) && Util.m74015c(this.f74101e, mediaItemData.f74101e) && Util.m74015c(this.f74102f, mediaItemData.f74102f) && this.f74103g == mediaItemData.f74103g && this.f74104h == mediaItemData.f74104h && this.f74105i == mediaItemData.f74105i && this.f74106j == mediaItemData.f74106j && this.f74107k == mediaItemData.f74107k && this.f74108l == mediaItemData.f74108l && this.f74109m == mediaItemData.f74109m && this.f74110n == mediaItemData.f74110n && this.f74111o == mediaItemData.f74111o && this.f74112p.equals(mediaItemData.f74112p);
        }

        public int hashCode() {
            int iHashCode = (((((217 + this.f74097a.hashCode()) * 31) + this.f74098b.hashCode()) * 31) + this.f74099c.hashCode()) * 31;
            MediaMetadata mediaMetadata = this.f74100d;
            int iHashCode2 = (iHashCode + (mediaMetadata == null ? 0 : mediaMetadata.hashCode())) * 31;
            Object obj = this.f74101e;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f74102f;
            int iHashCode4 = (iHashCode3 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j3 = this.f74103g;
            int i3 = (iHashCode4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f74104h;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f74105i;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f74106j ? 1 : 0)) * 31) + (this.f74107k ? 1 : 0)) * 31;
            long j6 = this.f74108l;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f74109m;
            int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.f74110n;
            return ((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f74111o ? 1 : 0)) * 31) + this.f74112p.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class PeriodData {

        /* JADX INFO: renamed from: a */
        public final Object f74115a;

        /* JADX INFO: renamed from: b */
        public final long f74116b;

        /* JADX INFO: renamed from: c */
        public final AdPlaybackState f74117c;

        /* JADX INFO: renamed from: d */
        public final boolean f74118d;

        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PeriodData)) {
                return false;
            }
            PeriodData periodData = (PeriodData) obj;
            return this.f74115a.equals(periodData.f74115a) && this.f74116b == periodData.f74116b && this.f74117c.equals(periodData.f74117c) && this.f74118d == periodData.f74118d;
        }

        public int hashCode() {
            int iHashCode = (217 + this.f74115a.hashCode()) * 31;
            long j3 = this.f74116b;
            return ((((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f74117c.hashCode()) * 31) + (this.f74118d ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class PlaceholderUid {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class PlaylistTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final ImmutableList f74119h;

        /* JADX INFO: renamed from: i */
        private final int[] f74120i;

        /* JADX INFO: renamed from: j */
        private final int[] f74121j;

        /* JADX INFO: renamed from: k */
        private final HashMap f74122k;

        /* JADX WARN: Multi-variable type inference failed */
        public PlaylistTimeline(ImmutableList immutableList) {
            int size = immutableList.size();
            this.f74119h = immutableList;
            this.f74120i = new int[size];
            int iM68177w = 0;
            for (int i3 = 0; i3 < size; i3++) {
                MediaItemData mediaItemData = (MediaItemData) immutableList.get(i3);
                this.f74120i[i3] = iM68177w;
                iM68177w += m68177w(mediaItemData);
            }
            this.f74121j = new int[iM68177w];
            this.f74122k = new HashMap();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                MediaItemData mediaItemData2 = (MediaItemData) immutableList.get(i5);
                for (int i6 = 0; i6 < m68177w(mediaItemData2); i6++) {
                    this.f74122k.put(mediaItemData2.m68175f(i6), Integer.valueOf(i4));
                    this.f74121j[i4] = i5;
                    i4++;
                }
            }
        }

        /* JADX INFO: renamed from: w */
        private static int m68177w(MediaItemData mediaItemData) {
            if (mediaItemData.f74112p.isEmpty()) {
                return 1;
            }
            return mediaItemData.f74112p.size();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: e */
        public int mo67155e(boolean z2) {
            return super.mo67155e(z2);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            Integer num = (Integer) this.f74122k.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: g */
        public int mo67157g(boolean z2) {
            return super.mo67157g(z2);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: i */
        public int mo67158i(int i3, int i4, boolean z2) {
            return super.mo67158i(i3, i4, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            int i4 = this.f74121j[i3];
            return ((MediaItemData) this.f74119h.get(i4)).m68174e(i4, i3 - this.f74120i[i4], period);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: l */
        public Timeline.Period mo67160l(Object obj, Timeline.Period period) {
            return mo67159k(((Integer) Assertions.m73586e((Integer) this.f74122k.get(obj))).intValue(), period, true);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f74121j.length;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: p */
        public int mo67161p(int i3, int i4, boolean z2) {
            return super.mo67161p(i3, i4, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            int i4 = this.f74121j[i3];
            return ((MediaItemData) this.f74119h.get(i4)).m68175f(i3 - this.f74120i[i4]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            return ((MediaItemData) this.f74119h.get(i3)).m68176g(this.f74120i[i3], window);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return this.f74119h.size();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected interface PositionSupplier {

        /* JADX INFO: renamed from: a */
        public static final PositionSupplier f74123a = AbstractC9988n3.m70439a(0);

        long get();
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected static final class State {

        /* JADX INFO: renamed from: A */
        public final MediaMetadata f74124A;

        /* JADX INFO: renamed from: B */
        public final int f74125B;

        /* JADX INFO: renamed from: C */
        public final int f74126C;

        /* JADX INFO: renamed from: D */
        public final int f74127D;

        /* JADX INFO: renamed from: E */
        public final PositionSupplier f74128E;

        /* JADX INFO: renamed from: F */
        public final PositionSupplier f74129F;

        /* JADX INFO: renamed from: G */
        public final PositionSupplier f74130G;

        /* JADX INFO: renamed from: H */
        public final PositionSupplier f74131H;

        /* JADX INFO: renamed from: I */
        public final PositionSupplier f74132I;

        /* JADX INFO: renamed from: J */
        public final boolean f74133J;

        /* JADX INFO: renamed from: K */
        public final int f74134K;

        /* JADX INFO: renamed from: L */
        public final long f74135L;

        /* JADX INFO: renamed from: a */
        public final Player.Commands f74136a;

        /* JADX INFO: renamed from: b */
        public final boolean f74137b;

        /* JADX INFO: renamed from: c */
        public final int f74138c;

        /* JADX INFO: renamed from: d */
        public final int f74139d;

        /* JADX INFO: renamed from: e */
        public final int f74140e;

        /* JADX INFO: renamed from: f */
        public final PlaybackException f74141f;

        /* JADX INFO: renamed from: g */
        public final int f74142g;

        /* JADX INFO: renamed from: h */
        public final boolean f74143h;

        /* JADX INFO: renamed from: i */
        public final boolean f74144i;

        /* JADX INFO: renamed from: j */
        public final long f74145j;

        /* JADX INFO: renamed from: k */
        public final long f74146k;

        /* JADX INFO: renamed from: l */
        public final long f74147l;

        /* JADX INFO: renamed from: m */
        public final PlaybackParameters f74148m;

        /* JADX INFO: renamed from: n */
        public final TrackSelectionParameters f74149n;

        /* JADX INFO: renamed from: o */
        public final AudioAttributes f74150o;

        /* JADX INFO: renamed from: p */
        public final float f74151p;

        /* JADX INFO: renamed from: q */
        public final VideoSize f74152q;

        /* JADX INFO: renamed from: r */
        public final CueGroup f74153r;

        /* JADX INFO: renamed from: s */
        public final DeviceInfo f74154s;

        /* JADX INFO: renamed from: t */
        public final int f74155t;

        /* JADX INFO: renamed from: u */
        public final boolean f74156u;

        /* JADX INFO: renamed from: v */
        public final Size f74157v;

        /* JADX INFO: renamed from: w */
        public final boolean f74158w;

        /* JADX INFO: renamed from: x */
        public final Metadata f74159x;

        /* JADX INFO: renamed from: y */
        public final ImmutableList f74160y;

        /* JADX INFO: renamed from: z */
        public final Timeline f74161z;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: A */
            private MediaMetadata f74162A;

            /* JADX INFO: renamed from: B */
            private int f74163B;

            /* JADX INFO: renamed from: C */
            private int f74164C;

            /* JADX INFO: renamed from: D */
            private int f74165D;

            /* JADX INFO: renamed from: E */
            private Long f74166E;

            /* JADX INFO: renamed from: F */
            private PositionSupplier f74167F;

            /* JADX INFO: renamed from: G */
            private Long f74168G;

            /* JADX INFO: renamed from: H */
            private PositionSupplier f74169H;

            /* JADX INFO: renamed from: I */
            private PositionSupplier f74170I;

            /* JADX INFO: renamed from: J */
            private PositionSupplier f74171J;

            /* JADX INFO: renamed from: K */
            private PositionSupplier f74172K;

            /* JADX INFO: renamed from: L */
            private boolean f74173L;

            /* JADX INFO: renamed from: M */
            private int f74174M;

            /* JADX INFO: renamed from: N */
            private long f74175N;

            /* JADX INFO: renamed from: a */
            private Player.Commands f74176a;

            /* JADX INFO: renamed from: b */
            private boolean f74177b;

            /* JADX INFO: renamed from: c */
            private int f74178c;

            /* JADX INFO: renamed from: d */
            private int f74179d;

            /* JADX INFO: renamed from: e */
            private int f74180e;

            /* JADX INFO: renamed from: f */
            private PlaybackException f74181f;

            /* JADX INFO: renamed from: g */
            private int f74182g;

            /* JADX INFO: renamed from: h */
            private boolean f74183h;

            /* JADX INFO: renamed from: i */
            private boolean f74184i;

            /* JADX INFO: renamed from: j */
            private long f74185j;

            /* JADX INFO: renamed from: k */
            private long f74186k;

            /* JADX INFO: renamed from: l */
            private long f74187l;

            /* JADX INFO: renamed from: m */
            private PlaybackParameters f74188m;

            /* JADX INFO: renamed from: n */
            private TrackSelectionParameters f74189n;

            /* JADX INFO: renamed from: o */
            private AudioAttributes f74190o;

            /* JADX INFO: renamed from: p */
            private float f74191p;

            /* JADX INFO: renamed from: q */
            private VideoSize f74192q;

            /* JADX INFO: renamed from: r */
            private CueGroup f74193r;

            /* JADX INFO: renamed from: s */
            private DeviceInfo f74194s;

            /* JADX INFO: renamed from: t */
            private int f74195t;

            /* JADX INFO: renamed from: u */
            private boolean f74196u;

            /* JADX INFO: renamed from: v */
            private Size f74197v;

            /* JADX INFO: renamed from: w */
            private boolean f74198w;

            /* JADX INFO: renamed from: x */
            private Metadata f74199x;

            /* JADX INFO: renamed from: y */
            private ImmutableList f74200y;

            /* JADX INFO: renamed from: z */
            private Timeline f74201z;

            private Builder(State state) {
                this.f74176a = state.f74136a;
                this.f74177b = state.f74137b;
                this.f74178c = state.f74138c;
                this.f74179d = state.f74139d;
                this.f74180e = state.f74140e;
                this.f74181f = state.f74141f;
                this.f74182g = state.f74142g;
                this.f74183h = state.f74143h;
                this.f74184i = state.f74144i;
                this.f74185j = state.f74145j;
                this.f74186k = state.f74146k;
                this.f74187l = state.f74147l;
                this.f74188m = state.f74148m;
                this.f74189n = state.f74149n;
                this.f74190o = state.f74150o;
                this.f74191p = state.f74151p;
                this.f74192q = state.f74152q;
                this.f74193r = state.f74153r;
                this.f74194s = state.f74154s;
                this.f74195t = state.f74155t;
                this.f74196u = state.f74156u;
                this.f74197v = state.f74157v;
                this.f74198w = state.f74158w;
                this.f74199x = state.f74159x;
                this.f74200y = state.f74160y;
                this.f74201z = state.f74161z;
                this.f74162A = state.f74124A;
                this.f74163B = state.f74125B;
                this.f74164C = state.f74126C;
                this.f74165D = state.f74127D;
                this.f74166E = null;
                this.f74167F = state.f74128E;
                this.f74168G = null;
                this.f74169H = state.f74129F;
                this.f74170I = state.f74130G;
                this.f74171J = state.f74131H;
                this.f74172K = state.f74132I;
                this.f74173L = state.f74133J;
                this.f74174M = state.f74134K;
                this.f74175N = state.f74135L;
            }

            /* JADX INFO: renamed from: O */
            public State m68219O() {
                return new State(this);
            }

            /* JADX INFO: renamed from: P */
            public Builder m68220P() {
                this.f74173L = false;
                return this;
            }

            /* JADX INFO: renamed from: Q */
            public Builder m68221Q(PositionSupplier positionSupplier) {
                this.f74171J = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: R */
            public Builder m68222R(PositionSupplier positionSupplier) {
                this.f74170I = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: S */
            public Builder m68223S(long j3) {
                this.f74166E = Long.valueOf(j3);
                return this;
            }

            /* JADX INFO: renamed from: T */
            public Builder m68224T(int i3, int i4) {
                Assertions.m73582a((i3 == -1) == (i4 == -1));
                this.f74164C = i3;
                this.f74165D = i4;
                return this;
            }

            /* JADX INFO: renamed from: U */
            public Builder m68225U(int i3) {
                this.f74163B = i3;
                return this;
            }

            /* JADX INFO: renamed from: V */
            public Builder m68226V(boolean z2) {
                this.f74184i = z2;
                return this;
            }

            /* JADX INFO: renamed from: W */
            public Builder m68227W(boolean z2) {
                this.f74198w = z2;
                return this;
            }

            /* JADX INFO: renamed from: X */
            public Builder m68228X(boolean z2, int i3) {
                this.f74177b = z2;
                this.f74178c = i3;
                return this;
            }

            /* JADX INFO: renamed from: Y */
            public Builder m68229Y(PlaybackParameters playbackParameters) {
                this.f74188m = playbackParameters;
                return this;
            }

            /* JADX INFO: renamed from: Z */
            public Builder m68230Z(int i3) {
                this.f74179d = i3;
                return this;
            }

            /* JADX INFO: renamed from: a0 */
            public Builder m68231a0(PlaybackException playbackException) {
                this.f74181f = playbackException;
                return this;
            }

            /* JADX INFO: renamed from: b0 */
            public Builder m68232b0(List list) {
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Assertions.m73583b(hashSet.add(((MediaItemData) list.get(i3)).f74097a), "Duplicate MediaItemData UID in playlist");
                }
                this.f74200y = ImmutableList.m80205u(list);
                this.f74201z = new PlaylistTimeline(this.f74200y);
                return this;
            }

            /* JADX INFO: renamed from: c0 */
            public Builder m68233c0(int i3) {
                this.f74182g = i3;
                return this;
            }

            /* JADX INFO: renamed from: d0 */
            public Builder m68234d0(boolean z2) {
                this.f74183h = z2;
                return this;
            }

            /* JADX INFO: renamed from: e0 */
            public Builder m68235e0(Size size) {
                this.f74197v = size;
                return this;
            }

            /* JADX INFO: renamed from: f0 */
            public Builder m68236f0(PositionSupplier positionSupplier) {
                this.f74172K = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: g0 */
            public Builder m68237g0(TrackSelectionParameters trackSelectionParameters) {
                this.f74189n = trackSelectionParameters;
                return this;
            }

            /* JADX INFO: renamed from: h0 */
            public Builder m68238h0(float f3) {
                Assertions.m73582a(f3 >= 0.0f && f3 <= 1.0f);
                this.f74191p = f3;
                return this;
            }
        }

        private State(Builder builder) {
            int i3;
            if (builder.f74201z.m68261u()) {
                Assertions.m73583b(builder.f74179d == 1 || builder.f74179d == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
                Assertions.m73583b(builder.f74164C == -1 && builder.f74165D == -1, "Ads not allowed if playlist is empty");
            } else {
                int i4 = builder.f74163B;
                if (i4 == -1) {
                    i3 = 0;
                } else {
                    Assertions.m73583b(builder.f74163B < builder.f74201z.mo68033t(), "currentMediaItemIndex must be less than playlist.size()");
                    i3 = i4;
                }
                if (builder.f74164C != -1) {
                    Timeline.Period period = new Timeline.Period();
                    builder.f74201z.m68257j(SimpleBasePlayer.m68078R0(builder.f74201z, i3, builder.f74166E != null ? builder.f74166E.longValue() : builder.f74167F.get(), new Timeline.Window(), period), period);
                    Assertions.m73583b(builder.f74164C < period.m68268f(), "PeriodData has less ad groups than adGroupIndex");
                    int iM68266d = period.m68266d(builder.f74164C);
                    if (iM68266d != -1) {
                        Assertions.m73583b(builder.f74165D < iM68266d, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
            }
            if (builder.f74181f != null) {
                Assertions.m73583b(builder.f74179d == 1, "Player error only allowed in STATE_IDLE");
            }
            if (builder.f74179d == 1 || builder.f74179d == 4) {
                Assertions.m73583b(!builder.f74184i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            PositionSupplier positionSupplierM70440b = builder.f74166E != null ? (builder.f74164C == -1 && builder.f74177b && builder.f74179d == 3 && builder.f74180e == 0 && builder.f74166E.longValue() != C16907C.TIME_UNSET) ? AbstractC9988n3.m70440b(builder.f74166E.longValue(), builder.f74188m.f74015b) : AbstractC9988n3.m70439a(builder.f74166E.longValue()) : builder.f74167F;
            PositionSupplier positionSupplierM70440b2 = builder.f74168G != null ? (builder.f74164C != -1 && builder.f74177b && builder.f74179d == 3 && builder.f74180e == 0) ? AbstractC9988n3.m70440b(builder.f74168G.longValue(), 1.0f) : AbstractC9988n3.m70439a(builder.f74168G.longValue()) : builder.f74169H;
            this.f74136a = builder.f74176a;
            this.f74137b = builder.f74177b;
            this.f74138c = builder.f74178c;
            this.f74139d = builder.f74179d;
            this.f74140e = builder.f74180e;
            this.f74141f = builder.f74181f;
            this.f74142g = builder.f74182g;
            this.f74143h = builder.f74183h;
            this.f74144i = builder.f74184i;
            this.f74145j = builder.f74185j;
            this.f74146k = builder.f74186k;
            this.f74147l = builder.f74187l;
            this.f74148m = builder.f74188m;
            this.f74149n = builder.f74189n;
            this.f74150o = builder.f74190o;
            this.f74151p = builder.f74191p;
            this.f74152q = builder.f74192q;
            this.f74153r = builder.f74193r;
            this.f74154s = builder.f74194s;
            this.f74155t = builder.f74195t;
            this.f74156u = builder.f74196u;
            this.f74157v = builder.f74197v;
            this.f74158w = builder.f74198w;
            this.f74159x = builder.f74199x;
            this.f74160y = builder.f74200y;
            this.f74161z = builder.f74201z;
            this.f74124A = builder.f74162A;
            this.f74125B = builder.f74163B;
            this.f74126C = builder.f74164C;
            this.f74127D = builder.f74165D;
            this.f74128E = positionSupplierM70440b;
            this.f74129F = positionSupplierM70440b2;
            this.f74130G = builder.f74170I;
            this.f74131H = builder.f74171J;
            this.f74132I = builder.f74172K;
            this.f74133J = builder.f74173L;
            this.f74134K = builder.f74174M;
            this.f74135L = builder.f74175N;
        }

        /* JADX INFO: renamed from: a */
        public Builder m68178a() {
            return new Builder();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return this.f74137b == state.f74137b && this.f74138c == state.f74138c && this.f74136a.equals(state.f74136a) && this.f74139d == state.f74139d && this.f74140e == state.f74140e && Util.m74015c(this.f74141f, state.f74141f) && this.f74142g == state.f74142g && this.f74143h == state.f74143h && this.f74144i == state.f74144i && this.f74145j == state.f74145j && this.f74146k == state.f74146k && this.f74147l == state.f74147l && this.f74148m.equals(state.f74148m) && this.f74149n.equals(state.f74149n) && this.f74150o.equals(state.f74150o) && this.f74151p == state.f74151p && this.f74152q.equals(state.f74152q) && this.f74153r.equals(state.f74153r) && this.f74154s.equals(state.f74154s) && this.f74155t == state.f74155t && this.f74156u == state.f74156u && this.f74157v.equals(state.f74157v) && this.f74158w == state.f74158w && this.f74159x.equals(state.f74159x) && this.f74160y.equals(state.f74160y) && this.f74124A.equals(state.f74124A) && this.f74125B == state.f74125B && this.f74126C == state.f74126C && this.f74127D == state.f74127D && this.f74128E.equals(state.f74128E) && this.f74129F.equals(state.f74129F) && this.f74130G.equals(state.f74130G) && this.f74131H.equals(state.f74131H) && this.f74132I.equals(state.f74132I) && this.f74133J == state.f74133J && this.f74134K == state.f74134K && this.f74135L == state.f74135L;
        }

        public int hashCode() {
            int iHashCode = (((((((((217 + this.f74136a.hashCode()) * 31) + (this.f74137b ? 1 : 0)) * 31) + this.f74138c) * 31) + this.f74139d) * 31) + this.f74140e) * 31;
            PlaybackException playbackException = this.f74141f;
            int iHashCode2 = (((((((iHashCode + (playbackException == null ? 0 : playbackException.hashCode())) * 31) + this.f74142g) * 31) + (this.f74143h ? 1 : 0)) * 31) + (this.f74144i ? 1 : 0)) * 31;
            long j3 = this.f74145j;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f74146k;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f74147l;
            int iHashCode3 = (((((((((((((((((((((((((((((((((((((((((((((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f74148m.hashCode()) * 31) + this.f74149n.hashCode()) * 31) + this.f74150o.hashCode()) * 31) + Float.floatToRawIntBits(this.f74151p)) * 31) + this.f74152q.hashCode()) * 31) + this.f74153r.hashCode()) * 31) + this.f74154s.hashCode()) * 31) + this.f74155t) * 31) + (this.f74156u ? 1 : 0)) * 31) + this.f74157v.hashCode()) * 31) + (this.f74158w ? 1 : 0)) * 31) + this.f74159x.hashCode()) * 31) + this.f74160y.hashCode()) * 31) + this.f74124A.hashCode()) * 31) + this.f74125B) * 31) + this.f74126C) * 31) + this.f74127D) * 31) + this.f74128E.hashCode()) * 31) + this.f74129F.hashCode()) * 31) + this.f74130G.hashCode()) * 31) + this.f74131H.hashCode()) * 31) + this.f74132I.hashCode()) * 31) + (this.f74133J ? 1 : 0)) * 31) + this.f74134K) * 31;
            long j6 = this.f74135L;
            return iHashCode3 + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public static /* synthetic */ State m68039A1(State state, float f3) {
        return state.m68178a().m68238h0(f3).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public static /* synthetic */ State m68041B1(State state) {
        return state.m68178a().m68230Z(1).m68236f0(PositionSupplier.f74123a).m68222R(AbstractC9988n3.m70439a(m68055J0(state))).m68221Q(state.f74129F).m68226V(false).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public static /* synthetic */ void m68043C1(State state, int i3, Player.Listener listener) {
        listener.onTimelineChanged(state.f74161z, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public static /* synthetic */ void m68045D1(int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i3);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F0 */
    private static State m68048F0(State.Builder builder, State state, long j3, List list, int i3, long j4, boolean z2) {
        long jM68092W0 = m68092W0(j3, state);
        boolean z3 = false;
        if (!list.isEmpty() && (i3 == -1 || i3 >= list.size())) {
            j4 = -9223372036854775807L;
            i3 = 0;
        }
        if (!list.isEmpty() && j4 == C16907C.TIME_UNSET) {
            j4 = Util.m74032h1(((MediaItemData) list.get(i3)).f74108l);
        }
        boolean z4 = state.f74160y.isEmpty() || list.isEmpty();
        if (!z4 && !((MediaItemData) state.f74160y.get(m68057K0(state))).f74097a.equals(((MediaItemData) list.get(i3)).f74097a)) {
            z3 = true;
        }
        if (z4 || z3 || j4 < jM68092W0) {
            builder.m68225U(i3).m68224T(-1, -1).m68223S(j4).m68222R(AbstractC9988n3.m70439a(j4)).m68236f0(PositionSupplier.f74123a);
        } else if (j4 == jM68092W0) {
            builder.m68225U(i3);
            if (state.f74126C == -1 || !z2) {
                builder.m68224T(-1, -1).m68236f0(AbstractC9988n3.m70439a(m68053I0(state) - jM68092W0));
            } else {
                builder.m68236f0(AbstractC9988n3.m70439a(state.f74131H.get() - state.f74129F.get()));
            }
        } else {
            builder.m68225U(i3).m68224T(-1, -1).m68223S(j4).m68222R(AbstractC9988n3.m70439a(Math.max(m68053I0(state), j4))).m68236f0(AbstractC9988n3.m70439a(Math.max(0L, state.f74132I.get() - (j4 - jM68092W0))));
        }
        return builder.m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1 */
    public static /* synthetic */ void m68049F1(State state, Player.Listener listener) {
        listener.onPlayerErrorChanged(state.f74141f);
    }

    /* JADX INFO: renamed from: G0 */
    private void m68050G0(Object obj) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(27)) {
            m68125k2(m68158c1(obj), new Supplier() { // from class: com.google.android.exoplayer2.k3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68134p1(state);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public static /* synthetic */ void m68051G1(State state, Player.Listener listener) {
        listener.onPlayerError((PlaybackException) Util.m74036j(state.f74141f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H1 */
    public static /* synthetic */ void m68052H1(State state, Player.Listener listener) {
        listener.onTrackSelectionParametersChanged(state.f74149n);
    }

    /* JADX INFO: renamed from: I0 */
    private static long m68053I0(State state) {
        return m68092W0(state.f74130G.get(), state);
    }

    /* JADX INFO: renamed from: J0 */
    private static long m68055J0(State state) {
        return m68092W0(state.f74128E.get(), state);
    }

    /* JADX INFO: renamed from: K0 */
    private static int m68057K0(State state) {
        int i3 = state.f74125B;
        if (i3 != -1) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static /* synthetic */ void m68058K1(State state, Player.Listener listener) {
        listener.onLoadingChanged(state.f74144i);
        listener.onIsLoadingChanged(state.f74144i);
    }

    /* JADX INFO: renamed from: L0 */
    private static int m68060L0(State state, Timeline.Window window, Timeline.Period period) {
        int iM68057K0 = m68057K0(state);
        return state.f74161z.m68261u() ? iM68057K0 : m68078R0(state.f74161z, iM68057K0, m68055J0(state), window, period);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public static /* synthetic */ void m68061L1(State state, Player.Listener listener) {
        listener.onPlayerStateChanged(state.f74137b, state.f74139d);
    }

    /* JADX INFO: renamed from: M0 */
    private static long m68063M0(State state, Object obj, Timeline.Period period) {
        return state.f74126C != -1 ? state.f74129F.get() : m68055J0(state) - state.f74161z.mo67160l(obj, period).m68279q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1 */
    public static /* synthetic */ void m68064M1(State state, Player.Listener listener) {
        listener.onPlaybackStateChanged(state.f74139d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N0 */
    private static Tracks m68066N0(State state) {
        return state.f74160y.isEmpty() ? Tracks.f74277c : ((MediaItemData) state.f74160y.get(m68057K0(state))).f74098b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public static /* synthetic */ void m68067N1(State state, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(state.f74137b, state.f74138c);
    }

    /* JADX INFO: renamed from: O0 */
    private static int m68069O0(List list, Timeline timeline, int i3, Timeline.Period period) {
        if (list.isEmpty()) {
            if (i3 < timeline.mo68033t()) {
                return i3;
            }
            return -1;
        }
        Object objM68175f = ((MediaItemData) list.get(i3)).m68175f(0);
        if (timeline.mo67156f(objM68175f) == -1) {
            return -1;
        }
        return timeline.mo67160l(objM68175f, period).f74234d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1 */
    public static /* synthetic */ void m68070O1(State state, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(state.f74140e);
    }

    /* JADX INFO: renamed from: P0 */
    private static int m68072P0(State state, State state2, int i3, boolean z2, Timeline.Window window) {
        Timeline timeline = state.f74161z;
        Timeline timeline2 = state2.f74161z;
        if (timeline2.m68261u() && timeline.m68261u()) {
            return -1;
        }
        if (timeline2.m68261u() != timeline.m68261u()) {
            return 3;
        }
        Object obj = state.f74161z.m68260r(m68057K0(state), window).f74260b;
        Object obj2 = state2.f74161z.m68260r(m68057K0(state2), window).f74260b;
        if ((obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (!obj.equals(obj2)) {
            if (i3 == 0) {
                return 1;
            }
            return i3 == 1 ? 2 : 3;
        }
        if (i3 != 0 || m68055J0(state) <= m68055J0(state2)) {
            return (i3 == 1 && z2) ? 2 : -1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public static /* synthetic */ void m68073P1(State state, Player.Listener listener) {
        listener.onIsPlayingChanged(m68132o1(state));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q0 */
    private static MediaMetadata m68075Q0(State state) {
        return state.f74160y.isEmpty() ? MediaMetadata.f73800K : ((MediaItemData) state.f74160y.get(m68057K0(state))).f74114r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static /* synthetic */ void m68076Q1(State state, Player.Listener listener) {
        listener.onPlaybackParametersChanged(state.f74148m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static int m68078R0(Timeline timeline, int i3, long j3, Timeline.Window window, Timeline.Period period) {
        return timeline.mo67156f(timeline.m68258n(window, period, i3, Util.m73960B0(j3)).first);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R1 */
    public static /* synthetic */ void m68079R1(State state, Player.Listener listener) {
        listener.onRepeatModeChanged(state.f74142g);
    }

    /* JADX INFO: renamed from: S0 */
    private static long m68081S0(State state, Object obj, Timeline.Period period) {
        state.f74161z.mo67160l(obj, period);
        int i3 = state.f74126C;
        return Util.m74032h1(i3 == -1 ? period.f74235f : period.m68267e(i3, state.f74127D));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S1 */
    public static /* synthetic */ void m68082S1(State state, Player.Listener listener) {
        listener.onShuffleModeEnabledChanged(state.f74143h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T1 */
    public static /* synthetic */ void m68084T1(State state, Player.Listener listener) {
        listener.onSeekBackIncrementChanged(state.f74145j);
    }

    /* JADX INFO: renamed from: U0 */
    private static int m68086U0(State state, State state2, boolean z2, Timeline.Window window, Timeline.Period period) {
        if (state2.f74133J) {
            return state2.f74134K;
        }
        if (z2) {
            return 1;
        }
        if (state.f74160y.isEmpty()) {
            return -1;
        }
        if (state2.f74160y.isEmpty()) {
            return 4;
        }
        Object objMo67162q = state.f74161z.mo67162q(m68060L0(state, window, period));
        Object objMo67162q2 = state2.f74161z.mo67162q(m68060L0(state2, window, period));
        if ((objMo67162q instanceof PlaceholderUid) && !(objMo67162q2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (objMo67162q2.equals(objMo67162q) && state.f74126C == state2.f74126C && state.f74127D == state2.f74127D) {
            long jM68063M0 = m68063M0(state, objMo67162q, period);
            if (Math.abs(jM68063M0 - m68063M0(state2, objMo67162q2, period)) < 1000) {
                return -1;
            }
            long jM68081S0 = m68081S0(state, objMo67162q, period);
            return (jM68081S0 == C16907C.TIME_UNSET || jM68063M0 < jM68081S0) ? 5 : 0;
        }
        if (state2.f74161z.mo67156f(objMo67162q) == -1) {
            return 4;
        }
        long jM68063M1 = m68063M0(state, objMo67162q, period);
        long jM68081S1 = m68081S0(state, objMo67162q, period);
        return (jM68081S1 == C16907C.TIME_UNSET || jM68063M1 < jM68081S1) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U1 */
    public static /* synthetic */ void m68087U1(State state, Player.Listener listener) {
        listener.onSeekForwardIncrementChanged(state.f74146k);
    }

    /* JADX INFO: renamed from: V0 */
    private static Player.PositionInfo m68089V0(State state, boolean z2, Timeline.Window window, Timeline.Period period) {
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i3;
        long j3;
        long jM68055J0;
        int iM68057K0 = m68057K0(state);
        if (state.f74161z.m68261u()) {
            obj = null;
            mediaItem = null;
            obj2 = null;
            i3 = -1;
        } else {
            int iM68060L0 = m68060L0(state, window, period);
            Object obj3 = state.f74161z.mo67159k(iM68060L0, period, true).f74233c;
            Object obj4 = state.f74161z.m68260r(iM68057K0, window).f74260b;
            i3 = iM68060L0;
            mediaItem = window.f74262d;
            obj = obj4;
            obj2 = obj3;
        }
        if (z2) {
            j3 = state.f74135L;
            jM68055J0 = state.f74126C == -1 ? j3 : m68055J0(state);
        } else {
            long jM68055J1 = m68055J0(state);
            j3 = state.f74126C != -1 ? state.f74129F.get() : jM68055J1;
            jM68055J0 = jM68055J1;
        }
        return new Player.PositionInfo(obj, iM68057K0, mediaItem, obj2, i3, j3, jM68055J0, state.f74126C, state.f74127D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V1 */
    public static /* synthetic */ void m68090V1(State state, Player.Listener listener) {
        listener.onMaxSeekToPreviousPositionChanged(state.f74147l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W0 */
    private static long m68092W0(long j3, State state) {
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        if (state.f74160y.isEmpty()) {
            return 0L;
        }
        return Util.m74032h1(((MediaItemData) state.f74160y.get(m68057K0(state))).f74108l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W1 */
    public static /* synthetic */ void m68093W1(State state, Player.Listener listener) {
        listener.onAudioAttributesChanged(state.f74150o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public static /* synthetic */ void m68095X1(State state, Player.Listener listener) {
        listener.onVideoSizeChanged(state.f74152q);
    }

    /* JADX INFO: renamed from: Y0 */
    private static State m68097Y0(State state, List list, Timeline.Period period) {
        State.Builder builderM68178a = state.m68178a();
        builderM68178a.m68232b0(list);
        Timeline timeline = builderM68178a.f74201z;
        long j3 = state.f74128E.get();
        int iM68057K0 = m68057K0(state);
        int iM68069O0 = m68069O0(state.f74160y, timeline, iM68057K0, period);
        long j4 = iM68069O0 == -1 ? C16907C.TIME_UNSET : j3;
        for (int i3 = iM68057K0 + 1; iM68069O0 == -1 && i3 < state.f74160y.size(); i3++) {
            iM68069O0 = m68069O0(state.f74160y, timeline, i3, period);
        }
        if (state.f74139d != 1 && iM68069O0 == -1) {
            builderM68178a.m68230Z(4).m68226V(false);
        }
        return m68048F0(builderM68178a, state, j3, list, iM68069O0, j4, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y1 */
    public static /* synthetic */ void m68098Y1(State state, Player.Listener listener) {
        listener.onDeviceInfoChanged(state.f74154s);
    }

    /* JADX INFO: renamed from: Z0 */
    private static State m68100Z0(State state, List list, int i3, long j3) {
        State.Builder builderM68178a = state.m68178a();
        builderM68178a.m68232b0(list);
        if (state.f74139d != 1) {
            if (list.isEmpty() || (i3 != -1 && i3 >= list.size())) {
                builderM68178a.m68230Z(4).m68226V(false);
            } else {
                builderM68178a.m68230Z(2);
            }
        }
        return m68048F0(builderM68178a, state, state.f74128E.get(), list, i3, j3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z1 */
    public static /* synthetic */ void m68101Z1(State state, Player.Listener listener) {
        listener.onPlaylistMetadataChanged(state.f74124A);
    }

    /* JADX INFO: renamed from: a1 */
    private static Size m68103a1(SurfaceHolder surfaceHolder) {
        if (!surfaceHolder.getSurface().isValid()) {
            return Size.f80587d;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        return new Size(surfaceFrame.width(), surfaceFrame.height());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a2 */
    public static /* synthetic */ void m68104a2(State state, Player.Listener listener) {
        listener.onSurfaceSizeChanged(state.f74157v.m73900b(), state.f74157v.m73899a());
    }

    /* JADX INFO: renamed from: b1 */
    private static int m68106b1(List list, List list2) {
        if (list.size() != list2.size()) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= list.size()) {
                return 1;
            }
            Object obj = ((MediaItemData) list.get(i3)).f74097a;
            Object obj2 = ((MediaItemData) list2.get(i3)).f74097a;
            boolean z2 = (obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid);
            if (!obj.equals(obj2) && !z2) {
                return 0;
            }
            i3++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b2 */
    public static /* synthetic */ void m68107b2(State state, Player.Listener listener) {
        listener.onVolumeChanged(state.f74151p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public static /* synthetic */ void m68109c2(State state, Player.Listener listener) {
        listener.onDeviceVolumeChanged(state.f74155t, state.f74156u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d2 */
    public static /* synthetic */ void m68111d2(State state, Player.Listener listener) {
        listener.onCues(state.f74153r.f78805b);
        listener.onCues(state.f74153r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e2 */
    public static /* synthetic */ void m68113e2(State state, Player.Listener listener) {
        listener.onMetadata(state.f74159x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2 */
    public static /* synthetic */ void m68115f2(State state, Player.Listener listener) {
        listener.onAvailableCommandsChanged(state.f74136a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g2 */
    public /* synthetic */ void m68117g2(ListenableFuture listenableFuture) {
        Util.m74036j(this.f74095g);
        this.f74093e.remove(listenableFuture);
        if (!this.f74093e.isEmpty() || this.f74096h) {
            return;
        }
        m68123j2(m68157X0(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h2 */
    public void m68119h2(Runnable runnable) {
        if (this.f74092d.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f74092d.post(runnable);
        }
    }

    /* JADX INFO: renamed from: i2 */
    private boolean m68121i2(int i3) {
        return !this.f74096h && this.f74095g.f74136a.m68007c(i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j2 */
    private void m68123j2(final State state, boolean z2, boolean z3) {
        State state2 = this.f74095g;
        this.f74095g = state;
        if (state.f74133J || state.f74158w) {
            this.f74095g = state.m68178a().m68220P().m68227W(false).m68219O();
        }
        boolean z4 = state2.f74137b != state.f74137b;
        boolean z5 = state2.f74139d != state.f74139d;
        Tracks tracksM68066N0 = m68066N0(state2);
        final Tracks tracksM68066N1 = m68066N0(state);
        MediaMetadata mediaMetadataM68075Q0 = m68075Q0(state2);
        final MediaMetadata mediaMetadataM68075Q1 = m68075Q0(state);
        final int iM68086U0 = m68086U0(state2, state, z2, this.f73324a, this.f74094f);
        boolean zEquals = state2.f74161z.equals(state.f74161z);
        final int iM68072P0 = m68072P0(state2, state, iM68086U0, z3, this.f73324a);
        if (!zEquals) {
            final int iM68106b1 = m68106b1(state2.f74160y, state.f74160y);
            this.f74090b.m73728e(0, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.y1
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68043C1(state, iM68106b1, (Player.Listener) obj);
                }
            });
        }
        if (iM68086U0 != -1) {
            final Player.PositionInfo positionInfoM68089V0 = m68089V0(state2, false, this.f73324a, this.f74094f);
            final Player.PositionInfo positionInfoM68089V1 = m68089V0(state, state.f74133J, this.f73324a, this.f74094f);
            this.f74090b.m73728e(11, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.k2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68045D1(iM68086U0, positionInfoM68089V0, positionInfoM68089V1, (Player.Listener) obj);
                }
            });
        }
        if (iM68072P0 != -1) {
            final MediaItem mediaItem = state.f74161z.m68261u() ? null : ((MediaItemData) state.f74160y.get(m68057K0(state))).f74099c;
            this.f74090b.m73728e(1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.v2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iM68072P0);
                }
            });
        }
        if (!Util.m74015c(state2.f74141f, state.f74141f)) {
            this.f74090b.m73728e(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.x2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68049F1(state, (Player.Listener) obj);
                }
            });
            if (state.f74141f != null) {
                this.f74090b.m73728e(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.y2
                    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        SimpleBasePlayer.m68051G1(state, (Player.Listener) obj);
                    }
                });
            }
        }
        if (!state2.f74149n.equals(state.f74149n)) {
            this.f74090b.m73728e(19, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.a3
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68052H1(state, (Player.Listener) obj);
                }
            });
        }
        if (!tracksM68066N0.equals(tracksM68066N1)) {
            this.f74090b.m73728e(2, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.b3
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTracksChanged(tracksM68066N1);
                }
            });
        }
        if (!mediaMetadataM68075Q0.equals(mediaMetadataM68075Q1)) {
            this.f74090b.m73728e(14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.c3
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadataM68075Q1);
                }
            });
        }
        if (state2.f74144i != state.f74144i) {
            this.f74090b.m73728e(3, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.d3
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68058K1(state, (Player.Listener) obj);
                }
            });
        }
        if (z4 || z5) {
            this.f74090b.m73728e(-1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.e3
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68061L1(state, (Player.Listener) obj);
                }
            });
        }
        if (z5) {
            this.f74090b.m73728e(4, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.z1
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68064M1(state, (Player.Listener) obj);
                }
            });
        }
        if (z4 || state2.f74138c != state.f74138c) {
            this.f74090b.m73728e(5, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.a2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68067N1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74140e != state.f74140e) {
            this.f74090b.m73728e(6, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.b2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68070O1(state, (Player.Listener) obj);
                }
            });
        }
        if (m68132o1(state2) != m68132o1(state)) {
            this.f74090b.m73728e(7, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.c2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68073P1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74148m.equals(state.f74148m)) {
            this.f74090b.m73728e(12, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.e2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68076Q1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74142g != state.f74142g) {
            this.f74090b.m73728e(8, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.f2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68079R1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74143h != state.f74143h) {
            this.f74090b.m73728e(9, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.g2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68082S1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74145j != state.f74145j) {
            this.f74090b.m73728e(16, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.h2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68084T1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74146k != state.f74146k) {
            this.f74090b.m73728e(17, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.i2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68087U1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74147l != state.f74147l) {
            this.f74090b.m73728e(18, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.j2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68090V1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74150o.equals(state.f74150o)) {
            this.f74090b.m73728e(20, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.l2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68093W1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74152q.equals(state.f74152q)) {
            this.f74090b.m73728e(25, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.m2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68095X1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74154s.equals(state.f74154s)) {
            this.f74090b.m73728e(29, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.n2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68098Y1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74124A.equals(state.f74124A)) {
            this.f74090b.m73728e(15, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.p2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68101Z1(state, (Player.Listener) obj);
                }
            });
        }
        if (state.f74158w) {
            this.f74090b.m73728e(26, new C9859e0());
        }
        if (!state2.f74157v.equals(state.f74157v)) {
            this.f74090b.m73728e(24, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.q2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68104a2(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74151p != state.f74151p) {
            this.f74090b.m73728e(22, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.r2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68107b2(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f74155t != state.f74155t || state2.f74156u != state.f74156u) {
            this.f74090b.m73728e(30, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.s2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68109c2(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74153r.equals(state.f74153r)) {
            this.f74090b.m73728e(27, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.t2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68111d2(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74159x.equals(state.f74159x) && state.f74159x.f76545c != C16907C.TIME_UNSET) {
            this.f74090b.m73728e(28, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.u2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68113e2(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f74136a.equals(state.f74136a)) {
            this.f74090b.m73728e(13, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.w2
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m68115f2(state, (Player.Listener) obj);
                }
            });
        }
        this.f74090b.m73727c();
    }

    /* JADX INFO: renamed from: k2 */
    private void m68125k2(ListenableFuture listenableFuture, Supplier supplier) {
        m68127l2(listenableFuture, supplier, false, false);
    }

    /* JADX INFO: renamed from: l2 */
    private void m68127l2(final ListenableFuture listenableFuture, Supplier supplier, boolean z2, boolean z3) {
        if (listenableFuture.isDone() && this.f74093e.isEmpty()) {
            m68123j2(m68157X0(), z2, z3);
            return;
        }
        this.f74093e.add(listenableFuture);
        m68123j2(m68156T0((State) supplier.get()), z2, z3);
        listenableFuture.addListener(new Runnable() { // from class: com.google.android.exoplayer2.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f80642b.m68117g2(listenableFuture);
            }
        }, new Executor() { // from class: com.google.android.exoplayer2.w1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f80985b.m68119h2(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: m2 */
    private void m68129m2() {
        if (Thread.currentThread() != this.f74091c.getThread()) {
            throw new IllegalStateException(Util.m73963D("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f74091c.getThread().getName()));
        }
        if (this.f74095g == null) {
            this.f74095g = m68157X0();
        }
    }

    /* JADX INFO: renamed from: o1 */
    private static boolean m68132o1(State state) {
        return state.f74137b && state.f74139d == 3 && state.f74140e == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static /* synthetic */ State m68134p1(State state) {
        return state.m68178a().m68235e0(Size.f80587d).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ State m68136q1(State state) {
        return state.m68178a().m68231a0(null).m68230Z(state.f74161z.m68261u() ? 4 : 2).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public /* synthetic */ State m68138r1(State state, int i3, int i4) {
        ArrayList arrayList = new ArrayList(state.f74160y);
        Util.m73982M0(arrayList, i3, i4);
        return m68097Y0(state, arrayList, this.f74094f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static /* synthetic */ State m68140s1(State state, int i3, long j3) {
        return m68100Z0(state, state.f74160y, i3, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t1 */
    public static /* synthetic */ State m68142t1(State state, boolean z2) {
        return state.m68178a().m68228X(z2, 1).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u1 */
    public static /* synthetic */ State m68144u1(State state, PlaybackParameters playbackParameters) {
        return state.m68178a().m68229Y(playbackParameters).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v1 */
    public static /* synthetic */ State m68146v1(State state, int i3) {
        return state.m68178a().m68233c0(i3).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public static /* synthetic */ State m68148w1(State state, boolean z2) {
        return state.m68178a().m68234d0(z2).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public static /* synthetic */ State m68150x1(State state, TrackSelectionParameters trackSelectionParameters) {
        return state.m68178a().m68237g0(trackSelectionParameters).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public static /* synthetic */ State m68152y1(State state, SurfaceView surfaceView) {
        return state.m68178a().m68235e0(m68103a1(surfaceView.getHolder())).m68219O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public static /* synthetic */ State m68154z1(State state, Size size) {
        return state.m68178a().m68235e0(size).m68219O();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: A */
    public final long mo67372A() {
        m68129m2();
        return this.f74095g.f74145j;
    }

    @Override // com.google.android.exoplayer2.BasePlayer
    /* JADX INFO: renamed from: F */
    public final void mo67196F(final int i3, final long j3, int i4, boolean z2) {
        m68129m2();
        Assertions.m73582a(i3 >= 0);
        final State state = this.f74095g;
        if (!m68121i2(i4) || isPlayingAd()) {
            return;
        }
        if (state.f74160y.isEmpty() || i3 < state.f74160y.size()) {
            m68127l2(m68161f1(i3, j3, i4), new Supplier() { // from class: com.google.android.exoplayer2.j3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68140s1(state, i3, j3);
                }
            }, true, z2);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m68155H0() {
        m68050G0(null);
    }

    /* JADX INFO: renamed from: T0 */
    protected State m68156T0(State state) {
        return state;
    }

    /* JADX INFO: renamed from: X0 */
    protected abstract State m68157X0();

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: a */
    public final void mo67379a(final int i3, int i4) {
        final int iMin;
        m68129m2();
        Assertions.m73582a(i3 >= 0 && i4 >= i3);
        final State state = this.f74095g;
        int size = state.f74160y.size();
        if (!m68121i2(20) || size == 0 || i3 >= size || i3 == (iMin = Math.min(i4, size))) {
            return;
        }
        m68125k2(m68160e1(i3, iMin), new Supplier() { // from class: com.google.android.exoplayer2.t1
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return this.f78743b.m68138r1(state, i3, iMin);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: b */
    public final void mo67380b(final PlaybackParameters playbackParameters) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(13)) {
            m68125k2(m68163h1(playbackParameters), new Supplier() { // from class: com.google.android.exoplayer2.u1
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68144u1(state, playbackParameters);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: c */
    public final PlaybackException mo67381c() {
        m68129m2();
        return this.f74095g.f74141f;
    }

    /* JADX INFO: renamed from: c1 */
    protected ListenableFuture m68158c1(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @Override // com.google.android.exoplayer2.Player
    public final void clearVideoSurfaceView(SurfaceView surfaceView) {
        m68050G0(surfaceView);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void clearVideoTextureView(TextureView textureView) {
        m68050G0(textureView);
    }

    /* JADX INFO: renamed from: d1 */
    protected ListenableFuture m68159d1() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PREPARE");
    }

    /* JADX INFO: renamed from: e1 */
    protected ListenableFuture m68160e1(int i3, int i4) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    /* JADX INFO: renamed from: f1 */
    protected ListenableFuture m68161f1(int i3, long j3, int i4) {
        throw new IllegalStateException("Missing implementation to handle one of the COMMAND_SEEK_*");
    }

    /* JADX INFO: renamed from: g1 */
    protected ListenableFuture m68162g1(boolean z2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PLAY_PAUSE");
    }

    @Override // com.google.android.exoplayer2.Player
    public final long getContentPosition() {
        m68129m2();
        return m68055J0(this.f74095g);
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getCurrentAdGroupIndex() {
        m68129m2();
        return this.f74095g.f74126C;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getCurrentAdIndexInAdGroup() {
        m68129m2();
        return this.f74095g.f74127D;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getCurrentMediaItemIndex() {
        m68129m2();
        return m68057K0(this.f74095g);
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getCurrentPeriodIndex() {
        m68129m2();
        return m68060L0(this.f74095g, this.f73324a, this.f74094f);
    }

    @Override // com.google.android.exoplayer2.Player
    public final long getCurrentPosition() {
        m68129m2();
        return isPlayingAd() ? this.f74095g.f74129F.get() : getContentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public final Timeline getCurrentTimeline() {
        m68129m2();
        return this.f74095g.f74161z;
    }

    @Override // com.google.android.exoplayer2.Player
    public final Tracks getCurrentTracks() {
        m68129m2();
        return m68066N0(this.f74095g);
    }

    @Override // com.google.android.exoplayer2.Player
    public final long getDuration() {
        m68129m2();
        if (!isPlayingAd()) {
            return mo67197d();
        }
        this.f74095g.f74161z.m68257j(getCurrentPeriodIndex(), this.f74094f);
        Timeline.Period period = this.f74094f;
        State state = this.f74095g;
        return Util.m74032h1(period.m68267e(state.f74126C, state.f74127D));
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean getPlayWhenReady() {
        m68129m2();
        return this.f74095g.f74137b;
    }

    @Override // com.google.android.exoplayer2.Player
    public final PlaybackParameters getPlaybackParameters() {
        m68129m2();
        return this.f74095g.f74148m;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getPlaybackState() {
        m68129m2();
        return this.f74095g.f74139d;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getPlaybackSuppressionReason() {
        m68129m2();
        return this.f74095g.f74140e;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getRepeatMode() {
        m68129m2();
        return this.f74095g.f74142g;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean getShuffleModeEnabled() {
        m68129m2();
        return this.f74095g.f74143h;
    }

    @Override // com.google.android.exoplayer2.Player
    public final long getTotalBufferedDuration() {
        m68129m2();
        return this.f74095g.f74132I.get();
    }

    @Override // com.google.android.exoplayer2.Player
    public final float getVolume() {
        m68129m2();
        return this.f74095g.f74151p;
    }

    /* JADX INFO: renamed from: h1 */
    protected ListenableFuture m68163h1(PlaybackParameters playbackParameters) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SPEED_AND_PITCH");
    }

    /* JADX INFO: renamed from: i1 */
    protected ListenableFuture m68164i1(int i3) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_REPEAT_MODE");
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isPlayingAd() {
        m68129m2();
        return this.f74095g.f74126C != -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: j */
    public final void mo67382j(Player.Listener listener) {
        m68129m2();
        this.f74090b.m73729f(listener);
    }

    /* JADX INFO: renamed from: j1 */
    protected ListenableFuture m68165j1(boolean z2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SHUFFLE_MODE");
    }

    /* JADX INFO: renamed from: k1 */
    protected ListenableFuture m68166k1(TrackSelectionParameters trackSelectionParameters) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_TRACK_SELECTION_PARAMETERS");
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: l */
    public final TrackSelectionParameters mo67383l() {
        m68129m2();
        return this.f74095g.f74149n;
    }

    /* JADX INFO: renamed from: l1 */
    protected ListenableFuture m68167l1(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: m */
    public final long mo67384m() {
        m68129m2();
        return this.f74095g.f74147l;
    }

    /* JADX INFO: renamed from: m1 */
    protected ListenableFuture m68168m1(float f3) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VOLUME");
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: n */
    public final long mo67385n() {
        m68129m2();
        return this.f74095g.f74146k;
    }

    /* JADX INFO: renamed from: n1 */
    protected ListenableFuture m68169n1() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_STOP");
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: o */
    public final void mo67386o(final TrackSelectionParameters trackSelectionParameters) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(29)) {
            m68125k2(m68166k1(trackSelectionParameters), new Supplier() { // from class: com.google.android.exoplayer2.x1
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68150x1(state, trackSelectionParameters);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: p */
    public final long mo67387p() {
        m68129m2();
        return Math.max(m68053I0(this.f74095g), m68055J0(this.f74095g));
    }

    @Override // com.google.android.exoplayer2.Player
    public final void prepare() {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(2)) {
            m68125k2(m68159d1(), new Supplier() { // from class: com.google.android.exoplayer2.i3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68136q1(state);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: s */
    public final CueGroup mo67388s() {
        m68129m2();
        return this.f74095g.f74153r;
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setPlayWhenReady(final boolean z2) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(1)) {
            m68125k2(m68162g1(z2), new Supplier() { // from class: com.google.android.exoplayer2.z2
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68142t1(state, z2);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setRepeatMode(final int i3) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(15)) {
            m68125k2(m68164i1(i3), new Supplier() { // from class: com.google.android.exoplayer2.g3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68146v1(state, i3);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setShuffleModeEnabled(final boolean z2) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(14)) {
            m68125k2(m68165j1(z2), new Supplier() { // from class: com.google.android.exoplayer2.d2
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68148w1(state, z2);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setVideoSurfaceView(final SurfaceView surfaceView) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(27)) {
            if (surfaceView == null) {
                m68155H0();
            } else {
                m68125k2(m68167l1(surfaceView), new Supplier() { // from class: com.google.android.exoplayer2.s1
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return SimpleBasePlayer.m68152y1(state, surfaceView);
                    }
                });
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setVideoTextureView(TextureView textureView) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(27)) {
            if (textureView == null) {
                m68155H0();
            } else {
                final Size size = textureView.isAvailable() ? new Size(textureView.getWidth(), textureView.getHeight()) : Size.f80587d;
                m68125k2(m68167l1(textureView), new Supplier() { // from class: com.google.android.exoplayer2.o2
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return SimpleBasePlayer.m68154z1(state, size);
                    }
                });
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void setVolume(final float f3) {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(24)) {
            m68125k2(m68168m1(f3), new Supplier() { // from class: com.google.android.exoplayer2.f3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68039A1(state, f3);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void stop() {
        m68129m2();
        final State state = this.f74095g;
        if (m68121i2(3)) {
            m68125k2(m68169n1(), new Supplier() { // from class: com.google.android.exoplayer2.h3
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m68041B1(state);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: t */
    public final Looper mo67389t() {
        return this.f74091c;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: v */
    public final Player.Commands mo67390v() {
        m68129m2();
        return this.f74095g.f74136a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: w */
    public final VideoSize mo67391w() {
        m68129m2();
        return this.f74095g.f74152q;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: x */
    public final void mo67392x(Player.Listener listener) {
        this.f74090b.m73726b((Player.Listener) Assertions.m73586e(listener));
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: z */
    public final MediaMetadata mo67393z() {
        m68129m2();
        return m68075Q0(this.f74095g);
    }
}
