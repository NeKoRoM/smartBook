package com.google.android.exoplayer2.p198ui;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.AbstractC9986n1;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class PlayerControlView extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private final String f79555A;

    /* JADX INFO: renamed from: B */
    private final String f79556B;

    /* JADX INFO: renamed from: C */
    private final Drawable f79557C;

    /* JADX INFO: renamed from: D */
    private final Drawable f79558D;

    /* JADX INFO: renamed from: E */
    private final float f79559E;

    /* JADX INFO: renamed from: F */
    private final float f79560F;

    /* JADX INFO: renamed from: G */
    private final String f79561G;

    /* JADX INFO: renamed from: H */
    private final String f79562H;

    /* JADX INFO: renamed from: I */
    private Player f79563I;

    /* JADX INFO: renamed from: J */
    private ProgressUpdateListener f79564J;

    /* JADX INFO: renamed from: K */
    private boolean f79565K;

    /* JADX INFO: renamed from: L */
    private boolean f79566L;

    /* JADX INFO: renamed from: M */
    private boolean f79567M;

    /* JADX INFO: renamed from: N */
    private boolean f79568N;

    /* JADX INFO: renamed from: O */
    private int f79569O;

    /* JADX INFO: renamed from: P */
    private int f79570P;

    /* JADX INFO: renamed from: Q */
    private int f79571Q;

    /* JADX INFO: renamed from: R */
    private boolean f79572R;

    /* JADX INFO: renamed from: S */
    private boolean f79573S;

    /* JADX INFO: renamed from: T */
    private boolean f79574T;

    /* JADX INFO: renamed from: U */
    private boolean f79575U;

    /* JADX INFO: renamed from: V */
    private boolean f79576V;

    /* JADX INFO: renamed from: W */
    private long f79577W;

    /* JADX INFO: renamed from: a0 */
    private long[] f79578a0;

    /* JADX INFO: renamed from: b */
    private final ComponentListener f79579b;

    /* JADX INFO: renamed from: b0 */
    private boolean[] f79580b0;

    /* JADX INFO: renamed from: c */
    private final CopyOnWriteArrayList f79581c;

    /* JADX INFO: renamed from: c0 */
    private long[] f79582c0;

    /* JADX INFO: renamed from: d */
    private final View f79583d;

    /* JADX INFO: renamed from: d0 */
    private boolean[] f79584d0;

    /* JADX INFO: renamed from: e0 */
    private long f79585e0;

    /* JADX INFO: renamed from: f */
    private final View f79586f;

    /* JADX INFO: renamed from: f0 */
    private long f79587f0;

    /* JADX INFO: renamed from: g */
    private final View f79588g;

    /* JADX INFO: renamed from: g0 */
    private long f79589g0;

    /* JADX INFO: renamed from: h */
    private final View f79590h;

    /* JADX INFO: renamed from: i */
    private final View f79591i;

    /* JADX INFO: renamed from: j */
    private final View f79592j;

    /* JADX INFO: renamed from: k */
    private final ImageView f79593k;

    /* JADX INFO: renamed from: l */
    private final ImageView f79594l;

    /* JADX INFO: renamed from: m */
    private final View f79595m;

    /* JADX INFO: renamed from: n */
    private final TextView f79596n;

    /* JADX INFO: renamed from: o */
    private final TextView f79597o;

    /* JADX INFO: renamed from: p */
    private final TimeBar f79598p;

    /* JADX INFO: renamed from: q */
    private final StringBuilder f79599q;

    /* JADX INFO: renamed from: r */
    private final Formatter f79600r;

    /* JADX INFO: renamed from: s */
    private final Timeline.Period f79601s;

    /* JADX INFO: renamed from: t */
    private final Timeline.Window f79602t;

    /* JADX INFO: renamed from: u */
    private final Runnable f79603u;

    /* JADX INFO: renamed from: v */
    private final Runnable f79604v;

    /* JADX INFO: renamed from: w */
    private final Drawable f79605w;

    /* JADX INFO: renamed from: x */
    private final Drawable f79606x;

    /* JADX INFO: renamed from: y */
    private final Drawable f79607y;

    /* JADX INFO: renamed from: z */
    private final String f79608z;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class Api21 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m72932a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private final class ComponentListener implements Player.Listener, TimeBar.OnScrubListener, View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PlayerControlView f79609b;

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        /* JADX INFO: renamed from: l */
        public void mo72933l(TimeBar timeBar, long j3, boolean z2) {
            this.f79609b.f79568N = false;
            if (z2 || this.f79609b.f79563I == null) {
                return;
            }
            PlayerControlView playerControlView = this.f79609b;
            playerControlView.m72896A(playerControlView.f79563I, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            AbstractC9986n1.m70413a(this, audioAttributes);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            AbstractC9986n1.m70415c(this, commands);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Player player = this.f79609b.f79563I;
            if (player == null) {
                return;
            }
            if (this.f79609b.f79586f == view) {
                player.mo67202u();
                return;
            }
            if (this.f79609b.f79583d == view) {
                player.mo67201r();
                return;
            }
            if (this.f79609b.f79591i == view) {
                if (player.getPlaybackState() != 4) {
                    player.mo67200q();
                    return;
                }
                return;
            }
            if (this.f79609b.f79592j == view) {
                player.mo67203y();
                return;
            }
            if (this.f79609b.f79588g == view) {
                Util.m74039k0(player);
                return;
            }
            if (this.f79609b.f79590h == view) {
                Util.m74037j0(player);
            } else if (this.f79609b.f79593k == view) {
                player.setRepeatMode(RepeatModeUtil.m73894a(player.getRepeatMode(), this.f79609b.f79571Q));
            } else if (this.f79609b.f79594l == view) {
                player.setShuffleModeEnabled(!player.getShuffleModeEnabled());
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onCues(CueGroup cueGroup) {
            AbstractC9986n1.m70416d(this, cueGroup);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onCues(List list) {
            AbstractC9986n1.m70417e(this, list);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            AbstractC9986n1.m70418f(this, deviceInfo);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceVolumeChanged(int i3, boolean z2) {
            AbstractC9986n1.m70419g(this, i3, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onIsLoadingChanged(boolean z2) {
            AbstractC9986n1.m70421i(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onIsPlayingChanged(boolean z2) {
            AbstractC9986n1.m70422j(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onLoadingChanged(boolean z2) {
            AbstractC9986n1.m70423k(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j3) {
            AbstractC9986n1.m70424l(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i3) {
            AbstractC9986n1.m70425m(this, mediaItem, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC9986n1.m70426n(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMetadata(Metadata metadata) {
            AbstractC9986n1.m70427o(this, metadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z2, int i3) {
            AbstractC9986n1.m70428p(this, z2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC9986n1.m70429q(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackStateChanged(int i3) {
            AbstractC9986n1.m70430r(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
            AbstractC9986n1.m70431s(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            AbstractC9986n1.m70432t(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            AbstractC9986n1.m70433u(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
            AbstractC9986n1.m70434v(this, z2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC9986n1.m70435w(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPositionDiscontinuity(int i3) {
            AbstractC9986n1.m70436x(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
            AbstractC9986n1.m70437y(this, positionInfo, positionInfo2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onRenderedFirstFrame() {
            AbstractC9986n1.m70438z(this);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onRepeatModeChanged(int i3) {
            AbstractC9986n1.m70402A(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSeekBackIncrementChanged(long j3) {
            AbstractC9986n1.m70403B(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j3) {
            AbstractC9986n1.m70404C(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
            AbstractC9986n1.m70405D(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            AbstractC9986n1.m70406E(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
            AbstractC9986n1.m70407F(this, i3, i4);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i3) {
            AbstractC9986n1.m70408G(this, timeline, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            AbstractC9986n1.m70409H(this, trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            AbstractC9986n1.m70410I(this, tracks);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC9986n1.m70411J(this, videoSize);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f3) {
            AbstractC9986n1.m70412K(this, f3);
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        /* JADX INFO: renamed from: r */
        public void mo72934r(TimeBar timeBar, long j3) {
            if (this.f79609b.f79597o != null) {
                this.f79609b.f79597o.setText(Util.m74019d0(this.f79609b.f79599q, this.f79609b.f79600r, j3));
            }
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        /* JADX INFO: renamed from: s */
        public void mo72935s(TimeBar timeBar, long j3) {
            this.f79609b.f79568N = true;
            if (this.f79609b.f79597o != null) {
                this.f79609b.f79597o.setText(Util.m74019d0(this.f79609b.f79599q, this.f79609b.f79600r, j3));
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface ProgressUpdateListener {
        /* JADX INFO: renamed from: a */
        void m72936a(long j3, long j4);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface VisibilityListener {
        /* JADX INFO: renamed from: l */
        void mo72937l(int i3);
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.ui");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m72896A(Player player, long j3) {
        int currentMediaItemIndex;
        Timeline currentTimeline = player.getCurrentTimeline();
        if (this.f79567M && !currentTimeline.m68261u()) {
            int iMo68033t = currentTimeline.mo68033t();
            currentMediaItemIndex = 0;
            while (true) {
                long jM68292f = currentTimeline.m68260r(currentMediaItemIndex, this.f79602t).m68292f();
                if (j3 < jM68292f) {
                    break;
                }
                if (currentMediaItemIndex == iMo68033t - 1) {
                    j3 = jM68292f;
                    break;
                } else {
                    j3 -= jM68292f;
                    currentMediaItemIndex++;
                }
            }
        } else {
            currentMediaItemIndex = player.getCurrentMediaItemIndex();
        }
        m72925z(player, currentMediaItemIndex, j3);
        m72901G();
    }

    /* JADX INFO: renamed from: C */
    private void m72897C() {
        m72900F();
        m72899E();
        m72902H();
        m72903I();
        m72904J();
    }

    /* JADX INFO: renamed from: D */
    private void m72898D(boolean z2, boolean z3, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z3);
        view.setAlpha(z3 ? this.f79559E : this.f79560F);
        view.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: E */
    private void m72899E() {
        boolean zMo67199k;
        boolean zMo67199k2;
        boolean zMo67199k3;
        boolean zMo67199k4;
        boolean zMo67199k5;
        if (m72930v() && this.f79565K) {
            Player player = this.f79563I;
            if (player != null) {
                zMo67199k = player.mo67199k(5);
                zMo67199k3 = player.mo67199k(7);
                zMo67199k4 = player.mo67199k(11);
                zMo67199k5 = player.mo67199k(12);
                zMo67199k2 = player.mo67199k(9);
            } else {
                zMo67199k = false;
                zMo67199k2 = false;
                zMo67199k3 = false;
                zMo67199k4 = false;
                zMo67199k5 = false;
            }
            m72898D(this.f79574T, zMo67199k3, this.f79583d);
            m72898D(this.f79572R, zMo67199k4, this.f79592j);
            m72898D(this.f79573S, zMo67199k5, this.f79591i);
            m72898D(this.f79575U, zMo67199k2, this.f79586f);
            TimeBar timeBar = this.f79598p;
            if (timeBar != null) {
                timeBar.setEnabled(zMo67199k);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private void m72900F() {
        boolean z2;
        boolean z3;
        if (m72930v() && this.f79565K) {
            boolean zM73992R0 = Util.m73992R0(this.f79563I);
            View view = this.f79588g;
            boolean z4 = true;
            if (view != null) {
                z2 = !zM73992R0 && view.isFocused();
                if (Util.f80617a < 21) {
                    z3 = z2;
                } else {
                    z3 = !zM73992R0 && Api21.m72932a(this.f79588g);
                }
                this.f79588g.setVisibility(zM73992R0 ? 0 : 8);
            } else {
                z2 = false;
                z3 = false;
            }
            View view2 = this.f79590h;
            if (view2 != null) {
                z2 |= zM73992R0 && view2.isFocused();
                if (Util.f80617a < 21) {
                    z4 = z2;
                } else if (!zM73992R0 || !Api21.m72932a(this.f79590h)) {
                    z4 = false;
                }
                z3 |= z4;
                this.f79590h.setVisibility(zM73992R0 ? 8 : 0);
            }
            if (z2) {
                m72924y();
            }
            if (z3) {
                m72923x();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m72901G() {
        long contentPosition;
        long jMo67387p;
        if (m72930v() && this.f79565K) {
            Player player = this.f79563I;
            if (player != null) {
                contentPosition = this.f79585e0 + player.getContentPosition();
                jMo67387p = this.f79585e0 + player.mo67387p();
            } else {
                contentPosition = 0;
                jMo67387p = 0;
            }
            boolean z2 = contentPosition != this.f79587f0;
            boolean z3 = jMo67387p != this.f79589g0;
            this.f79587f0 = contentPosition;
            this.f79589g0 = jMo67387p;
            TextView textView = this.f79597o;
            if (textView != null && !this.f79568N && z2) {
                textView.setText(Util.m74019d0(this.f79599q, this.f79600r, contentPosition));
            }
            TimeBar timeBar = this.f79598p;
            if (timeBar != null) {
                timeBar.setPosition(contentPosition);
                this.f79598p.setBufferedPosition(jMo67387p);
            }
            ProgressUpdateListener progressUpdateListener = this.f79564J;
            if (progressUpdateListener != null && (z2 || z3)) {
                progressUpdateListener.m72936a(contentPosition, jMo67387p);
            }
            removeCallbacks(this.f79603u);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            if (player == null || !player.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f79603u, 1000L);
                return;
            }
            TimeBar timeBar2 = this.f79598p;
            long jMin = Math.min(timeBar2 != null ? timeBar2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f3 = player.getPlaybackParameters().f74015b;
            postDelayed(this.f79603u, Util.m74052r(f3 > 0.0f ? (long) (jMin / f3) : 1000L, this.f79570P, 1000L));
        }
    }

    /* JADX INFO: renamed from: H */
    private void m72902H() {
        ImageView imageView;
        if (m72930v() && this.f79565K && (imageView = this.f79593k) != null) {
            if (this.f79571Q == 0) {
                m72898D(false, false, imageView);
                return;
            }
            Player player = this.f79563I;
            if (player == null) {
                m72898D(true, false, imageView);
                this.f79593k.setImageDrawable(this.f79605w);
                this.f79593k.setContentDescription(this.f79608z);
                return;
            }
            m72898D(true, true, imageView);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                this.f79593k.setImageDrawable(this.f79605w);
                this.f79593k.setContentDescription(this.f79608z);
            } else if (repeatMode == 1) {
                this.f79593k.setImageDrawable(this.f79606x);
                this.f79593k.setContentDescription(this.f79555A);
            } else if (repeatMode == 2) {
                this.f79593k.setImageDrawable(this.f79607y);
                this.f79593k.setContentDescription(this.f79556B);
            }
            this.f79593k.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m72903I() {
        ImageView imageView;
        if (m72930v() && this.f79565K && (imageView = this.f79594l) != null) {
            Player player = this.f79563I;
            if (!this.f79576V) {
                m72898D(false, false, imageView);
                return;
            }
            if (player == null) {
                m72898D(true, false, imageView);
                this.f79594l.setImageDrawable(this.f79558D);
                this.f79594l.setContentDescription(this.f79562H);
            } else {
                m72898D(true, true, imageView);
                this.f79594l.setImageDrawable(player.getShuffleModeEnabled() ? this.f79557C : this.f79558D);
                this.f79594l.setContentDescription(player.getShuffleModeEnabled() ? this.f79561G : this.f79562H);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: J */
    private void m72904J() {
        int i3;
        Timeline.Window window;
        long jM68280r;
        long[] jArr;
        int length;
        Player player = this.f79563I;
        if (player == null) {
            return;
        }
        boolean z2 = true;
        this.f79567M = this.f79566L && m72920q(player.getCurrentTimeline(), this.f79602t);
        long j3 = 0;
        this.f79585e0 = 0L;
        Timeline currentTimeline = player.getCurrentTimeline();
        if (currentTimeline.m68261u()) {
            i3 = 0;
        } else {
            int currentMediaItemIndex = player.getCurrentMediaItemIndex();
            boolean z3 = this.f79567M;
            int i4 = z3 ? 0 : currentMediaItemIndex;
            int iMo68033t = z3 ? currentTimeline.mo68033t() - 1 : currentMediaItemIndex;
            long j4 = 0;
            i3 = 0;
            while (i4 <= iMo68033t) {
                if (i4 == currentMediaItemIndex) {
                    this.f79585e0 = Util.m74032h1(j4);
                }
                currentTimeline.m68260r(i4, this.f79602t);
                Timeline.Window window2 = this.f79602t;
                if (window2.f74273p == C16907C.TIME_UNSET) {
                    Assertions.m73588g(this.f79567M ^ z2);
                    break;
                }
                int i5 = window2.f74274q;
                while (true) {
                    window = this.f79602t;
                    if (i5 <= window.f74275r) {
                        currentTimeline.m68257j(i5, this.f79601s);
                        int iM68268f = this.f79601s.m68268f();
                        for (int iM68281s = this.f79601s.m68281s(); iM68281s < iM68268f; iM68281s++) {
                            long jM68271i = this.f79601s.m68271i(iM68281s);
                            if (jM68271i == Long.MIN_VALUE) {
                                long j5 = this.f79601s.f74235f;
                                if (j5 != C16907C.TIME_UNSET) {
                                    jM68271i = j5;
                                    jM68280r = jM68271i + this.f79601s.m68280r();
                                    if (jM68280r >= 0) {
                                        jArr = this.f79578a0;
                                        if (i3 == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.f79578a0 = Arrays.copyOf(jArr, length);
                                            this.f79580b0 = Arrays.copyOf(this.f79580b0, length);
                                        }
                                        this.f79578a0[i3] = Util.m74032h1(j4 + jM68280r);
                                        this.f79580b0[i3] = this.f79601s.m68282t(iM68281s);
                                        i3++;
                                    }
                                }
                            } else {
                                jM68280r = jM68271i + this.f79601s.m68280r();
                                if (jM68280r >= 0) {
                                    jArr = this.f79578a0;
                                    if (i3 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.f79578a0 = Arrays.copyOf(jArr, length);
                                        this.f79580b0 = Arrays.copyOf(this.f79580b0, length);
                                    }
                                    this.f79578a0[i3] = Util.m74032h1(j4 + jM68280r);
                                    this.f79580b0[i3] = this.f79601s.m68282t(iM68281s);
                                    i3++;
                                }
                            }
                        }
                        i5++;
                    }
                }
                j4 += window.f74273p;
                i4++;
                z2 = true;
            }
            j3 = j4;
        }
        long jM74032h1 = Util.m74032h1(j3);
        TextView textView = this.f79596n;
        if (textView != null) {
            textView.setText(Util.m74019d0(this.f79599q, this.f79600r, jM74032h1));
        }
        TimeBar timeBar = this.f79598p;
        if (timeBar != null) {
            timeBar.setDuration(jM74032h1);
            int length2 = this.f79582c0.length;
            int i6 = i3 + length2;
            long[] jArr2 = this.f79578a0;
            if (i6 > jArr2.length) {
                this.f79578a0 = Arrays.copyOf(jArr2, i6);
                this.f79580b0 = Arrays.copyOf(this.f79580b0, i6);
            }
            System.arraycopy(this.f79582c0, 0, this.f79578a0, i3, length2);
            System.arraycopy(this.f79584d0, 0, this.f79580b0, i3, length2);
            this.f79598p.mo72880a(this.f79578a0, this.f79580b0, i6);
        }
        m72901G();
    }

    /* JADX INFO: renamed from: q */
    private static boolean m72920q(Timeline timeline, Timeline.Window window) {
        if (timeline.mo68033t() > 100) {
            return false;
        }
        int iMo68033t = timeline.mo68033t();
        for (int i3 = 0; i3 < iMo68033t; i3++) {
            if (timeline.m68260r(i3, window).f74273p == C16907C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m72921t() {
        removeCallbacks(this.f79604v);
        if (this.f79569O <= 0) {
            this.f79577W = C16907C.TIME_UNSET;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i3 = this.f79569O;
        this.f79577W = jUptimeMillis + ((long) i3);
        if (this.f79565K) {
            postDelayed(this.f79604v, i3);
        }
    }

    /* JADX INFO: renamed from: u */
    private static boolean m72922u(int i3) {
        return i3 == 90 || i3 == 89 || i3 == 85 || i3 == 79 || i3 == 126 || i3 == 127 || i3 == 87 || i3 == 88;
    }

    /* JADX INFO: renamed from: x */
    private void m72923x() {
        View view;
        View view2;
        boolean zM73992R0 = Util.m73992R0(this.f79563I);
        if (zM73992R0 && (view2 = this.f79588g) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (zM73992R0 || (view = this.f79590h) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m72924y() {
        View view;
        View view2;
        boolean zM73992R0 = Util.m73992R0(this.f79563I);
        if (zM73992R0 && (view2 = this.f79588g) != null) {
            view2.requestFocus();
        } else {
            if (zM73992R0 || (view = this.f79590h) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m72925z(Player player, int i3, long j3) {
        player.seekTo(i3, j3);
    }

    /* JADX INFO: renamed from: B */
    public void m72926B() {
        if (!m72930v()) {
            setVisibility(0);
            Iterator it = this.f79581c.iterator();
            while (it.hasNext()) {
                ((VisibilityListener) it.next()).mo72937l(getVisibility());
            }
            m72897C();
            m72924y();
            m72923x();
        }
        m72921t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m72928r(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f79604v);
        } else if (motionEvent.getAction() == 1) {
            m72921t();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public Player getPlayer() {
        return this.f79563I;
    }

    public int getRepeatToggleModes() {
        return this.f79571Q;
    }

    public boolean getShowShuffleButton() {
        return this.f79576V;
    }

    public int getShowTimeoutMs() {
        return this.f79569O;
    }

    public boolean getShowVrButton() {
        View view = this.f79595m;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f79565K = true;
        long j3 = this.f79577W;
        if (j3 != C16907C.TIME_UNSET) {
            long jUptimeMillis = j3 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                m72929s();
            } else {
                postDelayed(this.f79604v, jUptimeMillis);
            }
        } else if (m72930v()) {
            m72921t();
        }
        m72897C();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f79565K = false;
        removeCallbacks(this.f79603u);
        removeCallbacks(this.f79604v);
    }

    /* JADX INFO: renamed from: p */
    public void m72927p(VisibilityListener visibilityListener) {
        Assertions.m73586e(visibilityListener);
        this.f79581c.add(visibilityListener);
    }

    /* JADX INFO: renamed from: r */
    public boolean m72928r(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f79563I;
        if (player == null || !m72922u(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4) {
                return true;
            }
            player.mo67200q();
            return true;
        }
        if (keyCode == 89) {
            player.mo67203y();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            Util.m74041l0(player);
            return true;
        }
        if (keyCode == 87) {
            player.mo67202u();
            return true;
        }
        if (keyCode == 88) {
            player.mo67201r();
            return true;
        }
        if (keyCode == 126) {
            Util.m74039k0(player);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        Util.m74037j0(player);
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m72929s() {
        if (m72930v()) {
            setVisibility(8);
            Iterator it = this.f79581c.iterator();
            while (it.hasNext()) {
                ((VisibilityListener) it.next()).mo72937l(getVisibility());
            }
            removeCallbacks(this.f79603u);
            removeCallbacks(this.f79604v);
            this.f79577W = C16907C.TIME_UNSET;
        }
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m73588g(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m73582a(player == null || player.mo67389t() == Looper.getMainLooper());
        Player player2 = this.f79563I;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.mo67382j(this.f79579b);
        }
        this.f79563I = player;
        if (player != null) {
            player.mo67392x(this.f79579b);
        }
        m72897C();
    }

    public void setProgressUpdateListener(@Nullable ProgressUpdateListener progressUpdateListener) {
        this.f79564J = progressUpdateListener;
    }

    public void setRepeatToggleModes(int i3) {
        this.f79571Q = i3;
        Player player = this.f79563I;
        if (player != null) {
            int repeatMode = player.getRepeatMode();
            if (i3 == 0 && repeatMode != 0) {
                this.f79563I.setRepeatMode(0);
            } else if (i3 == 1 && repeatMode == 2) {
                this.f79563I.setRepeatMode(1);
            } else if (i3 == 2 && repeatMode == 1) {
                this.f79563I.setRepeatMode(2);
            }
        }
        m72902H();
    }

    public void setShowFastForwardButton(boolean z2) {
        this.f79573S = z2;
        m72899E();
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        this.f79566L = z2;
        m72904J();
    }

    public void setShowNextButton(boolean z2) {
        this.f79575U = z2;
        m72899E();
    }

    public void setShowPreviousButton(boolean z2) {
        this.f79574T = z2;
        m72899E();
    }

    public void setShowRewindButton(boolean z2) {
        this.f79572R = z2;
        m72899E();
    }

    public void setShowShuffleButton(boolean z2) {
        this.f79576V = z2;
        m72903I();
    }

    public void setShowTimeoutMs(int i3) {
        this.f79569O = i3;
        if (m72930v()) {
            m72921t();
        }
    }

    public void setShowVrButton(boolean z2) {
        View view = this.f79595m;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i3) {
        this.f79570P = Util.m74050q(i3, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f79595m;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m72898D(getShowVrButton(), onClickListener != null, this.f79595m);
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m72930v() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: w */
    public void m72931w(VisibilityListener visibilityListener) {
        this.f79581c.remove(visibilityListener);
    }
}
