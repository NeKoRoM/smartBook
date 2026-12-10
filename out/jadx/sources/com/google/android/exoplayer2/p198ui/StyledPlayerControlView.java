package com.google.android.exoplayer2.p198ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC9986n1;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverride;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class StyledPlayerControlView extends FrameLayout {

    /* JADX INFO: renamed from: v0 */
    private static final float[] f79714v0;

    /* JADX INFO: renamed from: A */
    private final ImageView f79715A;

    /* JADX INFO: renamed from: B */
    private final View f79716B;

    /* JADX INFO: renamed from: C */
    private final View f79717C;

    /* JADX INFO: renamed from: D */
    private final View f79718D;

    /* JADX INFO: renamed from: E */
    private final TextView f79719E;

    /* JADX INFO: renamed from: F */
    private final TextView f79720F;

    /* JADX INFO: renamed from: G */
    private final TimeBar f79721G;

    /* JADX INFO: renamed from: H */
    private final StringBuilder f79722H;

    /* JADX INFO: renamed from: I */
    private final Formatter f79723I;

    /* JADX INFO: renamed from: J */
    private final Timeline.Period f79724J;

    /* JADX INFO: renamed from: K */
    private final Timeline.Window f79725K;

    /* JADX INFO: renamed from: L */
    private final Runnable f79726L;

    /* JADX INFO: renamed from: M */
    private final Drawable f79727M;

    /* JADX INFO: renamed from: N */
    private final Drawable f79728N;

    /* JADX INFO: renamed from: O */
    private final Drawable f79729O;

    /* JADX INFO: renamed from: P */
    private final String f79730P;

    /* JADX INFO: renamed from: Q */
    private final String f79731Q;

    /* JADX INFO: renamed from: R */
    private final String f79732R;

    /* JADX INFO: renamed from: S */
    private final Drawable f79733S;

    /* JADX INFO: renamed from: T */
    private final Drawable f79734T;

    /* JADX INFO: renamed from: U */
    private final float f79735U;

    /* JADX INFO: renamed from: V */
    private final float f79736V;

    /* JADX INFO: renamed from: W */
    private final String f79737W;

    /* JADX INFO: renamed from: a0 */
    private final String f79738a0;

    /* JADX INFO: renamed from: b */
    private final StyledPlayerControlViewLayoutManager f79739b;

    /* JADX INFO: renamed from: b0 */
    private final Drawable f79740b0;

    /* JADX INFO: renamed from: c */
    private final Resources f79741c;

    /* JADX INFO: renamed from: c0 */
    private final Drawable f79742c0;

    /* JADX INFO: renamed from: d */
    private final ComponentListener f79743d;

    /* JADX INFO: renamed from: d0 */
    private final String f79744d0;

    /* JADX INFO: renamed from: e0 */
    private final String f79745e0;

    /* JADX INFO: renamed from: f */
    private final CopyOnWriteArrayList f79746f;

    /* JADX INFO: renamed from: f0 */
    private Player f79747f0;

    /* JADX INFO: renamed from: g */
    private final RecyclerView f79748g;

    /* JADX INFO: renamed from: g0 */
    private ProgressUpdateListener f79749g0;

    /* JADX INFO: renamed from: h */
    private final SettingsAdapter f79750h;

    /* JADX INFO: renamed from: h0 */
    private OnFullScreenModeChangedListener f79751h0;

    /* JADX INFO: renamed from: i */
    private final PlaybackSpeedAdapter f79752i;

    /* JADX INFO: renamed from: i0 */
    private boolean f79753i0;

    /* JADX INFO: renamed from: j */
    private final TextTrackSelectionAdapter f79754j;

    /* JADX INFO: renamed from: j0 */
    private boolean f79755j0;

    /* JADX INFO: renamed from: k */
    private final AudioTrackSelectionAdapter f79756k;

    /* JADX INFO: renamed from: k0 */
    private boolean f79757k0;

    /* JADX INFO: renamed from: l */
    private final TrackNameProvider f79758l;

    /* JADX INFO: renamed from: l0 */
    private boolean f79759l0;

    /* JADX INFO: renamed from: m */
    private final PopupWindow f79760m;

    /* JADX INFO: renamed from: m0 */
    private int f79761m0;

    /* JADX INFO: renamed from: n */
    private final int f79762n;

    /* JADX INFO: renamed from: n0 */
    private int f79763n0;

    /* JADX INFO: renamed from: o */
    private final View f79764o;

    /* JADX INFO: renamed from: o0 */
    private int f79765o0;

    /* JADX INFO: renamed from: p */
    private final View f79766p;

    /* JADX INFO: renamed from: p0 */
    private long[] f79767p0;

    /* JADX INFO: renamed from: q */
    private final View f79768q;

    /* JADX INFO: renamed from: q0 */
    private boolean[] f79769q0;

    /* JADX INFO: renamed from: r */
    private final View f79770r;

    /* JADX INFO: renamed from: r0 */
    private long[] f79771r0;

    /* JADX INFO: renamed from: s */
    private final View f79772s;

    /* JADX INFO: renamed from: s0 */
    private boolean[] f79773s0;

    /* JADX INFO: renamed from: t */
    private final TextView f79774t;

    /* JADX INFO: renamed from: t0 */
    private long f79775t0;

    /* JADX INFO: renamed from: u */
    private final TextView f79776u;

    /* JADX INFO: renamed from: u0 */
    private boolean f79777u0;

    /* JADX INFO: renamed from: v */
    private final ImageView f79778v;

    /* JADX INFO: renamed from: w */
    private final ImageView f79779w;

    /* JADX INFO: renamed from: x */
    private final View f79780x;

    /* JADX INFO: renamed from: y */
    private final ImageView f79781y;

    /* JADX INFO: renamed from: z */
    private final ImageView f79782z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    final class AudioTrackSelectionAdapter extends TrackSelectionAdapter {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ StyledPlayerControlView f79783l;

        /* JADX INFO: renamed from: p */
        private boolean m73065p(TrackSelectionParameters trackSelectionParameters) {
            for (int i3 = 0; i3 < this.f79803j.size(); i3++) {
                if (trackSelectionParameters.f79416A.containsKey(((TrackInformation) this.f79803j.get(i3)).f79800a.m68305b())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m73066r(View view) {
            if (this.f79783l.f79747f0 == null || !this.f79783l.f79747f0.mo67199k(29)) {
                return;
            }
            ((Player) Util.m74036j(this.f79783l.f79747f0)).mo67386o(this.f79783l.f79747f0.mo67383l().mo72690A().mo72716B(1).mo72719I(1, false).mo72715A());
            this.f79783l.f79750h.m73086k(1, this.f79783l.getResources().getString(R.string.f79682m));
            this.f79783l.f79760m.dismiss();
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.TrackSelectionAdapter
        /* JADX INFO: renamed from: l */
        public void mo73067l(SubSettingViewHolder subSettingViewHolder) {
            subSettingViewHolder.f79797l.setText(R.string.f79682m);
            subSettingViewHolder.f79798m.setVisibility(m73065p(((Player) Assertions.m73586e(this.f79783l.f79747f0)).mo67383l()) ? 4 : 0);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f79942b.m73066r(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.TrackSelectionAdapter
        /* JADX INFO: renamed from: n */
        public void mo73068n(String str) {
            this.f79783l.f79750h.m73086k(1, str);
        }

        /* JADX INFO: renamed from: q */
        public void m73069q(List list) {
            this.f79803j = list;
            TrackSelectionParameters trackSelectionParametersMo67383l = ((Player) Assertions.m73586e(this.f79783l.f79747f0)).mo67383l();
            if (list.isEmpty()) {
                this.f79783l.f79750h.m73086k(1, this.f79783l.getResources().getString(R.string.f79683n));
                return;
            }
            if (!m73065p(trackSelectionParametersMo67383l)) {
                this.f79783l.f79750h.m73086k(1, this.f79783l.getResources().getString(R.string.f79682m));
                return;
            }
            for (int i3 = 0; i3 < list.size(); i3++) {
                TrackInformation trackInformation = (TrackInformation) list.get(i3);
                if (trackInformation.m73091a()) {
                    this.f79783l.f79750h.m73086k(1, trackInformation.f79802c);
                    return;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private final class ComponentListener implements Player.Listener, TimeBar.OnScrubListener, View.OnClickListener, PopupWindow.OnDismissListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StyledPlayerControlView f79784b;

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        /* JADX INFO: renamed from: l */
        public void mo72933l(TimeBar timeBar, long j3, boolean z2) {
            this.f79784b.f79759l0 = false;
            if (!z2 && this.f79784b.f79747f0 != null) {
                StyledPlayerControlView styledPlayerControlView = this.f79784b;
                styledPlayerControlView.m73012U(styledPlayerControlView.f79747f0, j3);
            }
            this.f79784b.f79739b.m73123w();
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
            Player player = this.f79784b.f79747f0;
            if (player == null) {
                return;
            }
            this.f79784b.f79739b.m73123w();
            if (this.f79784b.f79766p == view) {
                if (player.mo67199k(9)) {
                    player.mo67202u();
                    return;
                }
                return;
            }
            if (this.f79784b.f79764o == view) {
                if (player.mo67199k(7)) {
                    player.mo67201r();
                    return;
                }
                return;
            }
            if (this.f79784b.f79770r == view) {
                if (player.getPlaybackState() == 4 || !player.mo67199k(12)) {
                    return;
                }
                player.mo67200q();
                return;
            }
            if (this.f79784b.f79772s == view) {
                if (player.mo67199k(11)) {
                    player.mo67203y();
                    return;
                }
                return;
            }
            if (this.f79784b.f79768q == view) {
                Util.m74041l0(player);
                return;
            }
            if (this.f79784b.f79778v == view) {
                if (player.mo67199k(15)) {
                    player.setRepeatMode(RepeatModeUtil.m73894a(player.getRepeatMode(), this.f79784b.f79765o0));
                    return;
                }
                return;
            }
            if (this.f79784b.f79779w == view) {
                if (player.mo67199k(14)) {
                    player.setShuffleModeEnabled(!player.getShuffleModeEnabled());
                    return;
                }
                return;
            }
            if (this.f79784b.f79716B == view) {
                this.f79784b.f79739b.m73122v();
                StyledPlayerControlView styledPlayerControlView = this.f79784b;
                styledPlayerControlView.m73007J(styledPlayerControlView.f79750h, this.f79784b.f79716B);
                return;
            }
            if (this.f79784b.f79717C == view) {
                this.f79784b.f79739b.m73122v();
                StyledPlayerControlView styledPlayerControlView2 = this.f79784b;
                styledPlayerControlView2.m73007J(styledPlayerControlView2.f79752i, this.f79784b.f79717C);
            } else if (this.f79784b.f79718D == view) {
                this.f79784b.f79739b.m73122v();
                StyledPlayerControlView styledPlayerControlView3 = this.f79784b;
                styledPlayerControlView3.m73007J(styledPlayerControlView3.f79756k, this.f79784b.f79718D);
            } else if (this.f79784b.f79781y == view) {
                this.f79784b.f79739b.m73122v();
                StyledPlayerControlView styledPlayerControlView4 = this.f79784b;
                styledPlayerControlView4.m73007J(styledPlayerControlView4.f79754j, this.f79784b.f79781y);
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

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (this.f79784b.f79777u0) {
                this.f79784b.f79739b.m73123w();
            }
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
            if (this.f79784b.f79720F != null) {
                this.f79784b.f79720F.setText(Util.m74019d0(this.f79784b.f79722H, this.f79784b.f79723I, j3));
            }
        }

        @Override // com.google.android.exoplayer2.ui.TimeBar.OnScrubListener
        /* JADX INFO: renamed from: s */
        public void mo72935s(TimeBar timeBar, long j3) {
            this.f79784b.f79759l0 = true;
            if (this.f79784b.f79720F != null) {
                this.f79784b.f79720F.setText(Util.m74019d0(this.f79784b.f79722H, this.f79784b.f79723I, j3));
            }
            this.f79784b.f79739b.m73122v();
        }
    }

    @Deprecated
    public interface OnFullScreenModeChangedListener {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class PlaybackSpeedAdapter extends RecyclerView.Adapter<SubSettingViewHolder> {

        /* JADX INFO: renamed from: j */
        private final String[] f79785j;

        /* JADX INFO: renamed from: k */
        private final float[] f79786k;

        /* JADX INFO: renamed from: l */
        private int f79787l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ StyledPlayerControlView f79788m;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m73071j(int i3, View view) {
            if (i3 != this.f79787l) {
                this.f79788m.setPlaybackSpeed(this.f79786k[i3]);
            }
            this.f79788m.f79760m.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f79785j.length;
        }

        /* JADX INFO: renamed from: i */
        public String m73072i() {
            return this.f79785j[this.f79787l];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, final int i3) {
            String[] strArr = this.f79785j;
            if (i3 < strArr.length) {
                subSettingViewHolder.f79797l.setText(strArr[i3]);
            }
            if (i3 == this.f79787l) {
                subSettingViewHolder.itemView.setSelected(true);
                subSettingViewHolder.f79798m.setVisibility(0);
            } else {
                subSettingViewHolder.itemView.setSelected(false);
                subSettingViewHolder.f79798m.setVisibility(4);
            }
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f79943b.m73071j(i3, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public SubSettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
            return new SubSettingViewHolder(LayoutInflater.from(this.f79788m.getContext()).inflate(R.layout.f79667c, viewGroup, false));
        }

        /* JADX INFO: renamed from: m */
        public void m73075m(float f3) {
            int i3 = 0;
            int i4 = 0;
            float f4 = Float.MAX_VALUE;
            while (true) {
                float[] fArr = this.f79786k;
                if (i3 >= fArr.length) {
                    this.f79787l = i4;
                    return;
                }
                float fAbs = Math.abs(f3 - fArr[i3]);
                if (fAbs < f4) {
                    i4 = i3;
                    f4 = fAbs;
                }
                i3++;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface ProgressUpdateListener {
        /* JADX INFO: renamed from: a */
        void m73076a(long j3, long j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    final class SettingViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        private final TextView f79789l;

        /* JADX INFO: renamed from: m */
        private final TextView f79790m;

        /* JADX INFO: renamed from: n */
        private final ImageView f79791n;

        public SettingViewHolder(View view) {
            super(view);
            if (Util.f80617a < 26) {
                view.setFocusable(true);
            }
            this.f79789l = (TextView) view.findViewById(R.id.f79658f);
            this.f79790m = (TextView) view.findViewById(R.id.f79663k);
            this.f79791n = (ImageView) view.findViewById(R.id.f79657e);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f79945b.m73081j(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m73081j(View view) {
            StyledPlayerControlView.this.m73011R(getAdapterPosition());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class SettingsAdapter extends RecyclerView.Adapter<SettingViewHolder> {

        /* JADX INFO: renamed from: j */
        private final String[] f79793j;

        /* JADX INFO: renamed from: k */
        private final String[] f79794k;

        /* JADX INFO: renamed from: l */
        private final Drawable[] f79795l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ StyledPlayerControlView f79796m;

        /* JADX INFO: renamed from: l */
        private boolean m73082l(int i3) {
            if (this.f79796m.f79747f0 == null) {
                return false;
            }
            if (i3 == 0) {
                return this.f79796m.f79747f0.mo67199k(13);
            }
            if (i3 != 1) {
                return true;
            }
            return this.f79796m.f79747f0.mo67199k(30) && this.f79796m.f79747f0.mo67199k(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f79793j.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: h */
        public boolean m73083h() {
            return m73082l(1) || m73082l(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(SettingViewHolder settingViewHolder, int i3) {
            if (m73082l(i3)) {
                settingViewHolder.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                settingViewHolder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
            }
            settingViewHolder.f79789l.setText(this.f79793j[i3]);
            if (this.f79794k[i3] == null) {
                settingViewHolder.f79790m.setVisibility(8);
            } else {
                settingViewHolder.f79790m.setText(this.f79794k[i3]);
            }
            if (this.f79795l[i3] == null) {
                settingViewHolder.f79791n.setVisibility(8);
            } else {
                settingViewHolder.f79791n.setImageDrawable(this.f79795l[i3]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public SettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
            return this.f79796m.new SettingViewHolder(LayoutInflater.from(this.f79796m.getContext()).inflate(R.layout.f79666b, viewGroup, false));
        }

        /* JADX INFO: renamed from: k */
        public void m73086k(int i3, String str) {
            this.f79794k[i3] = str;
        }
    }

    private static class SubSettingViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        public final TextView f79797l;

        /* JADX INFO: renamed from: m */
        public final View f79798m;

        public SubSettingViewHolder(View view) {
            super(view);
            if (Util.f80617a < 26) {
                view.setFocusable(true);
            }
            this.f79797l = (TextView) view.findViewById(R.id.f79664l);
            this.f79798m = view.findViewById(R.id.f79654b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    final class TextTrackSelectionAdapter extends TrackSelectionAdapter {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ StyledPlayerControlView f79799l;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void m73088q(View view) {
            if (this.f79799l.f79747f0 == null || !this.f79799l.f79747f0.mo67199k(29)) {
                return;
            }
            this.f79799l.f79747f0.mo67386o(this.f79799l.f79747f0.mo67383l().mo72690A().mo72716B(3).mo72717G(-3).mo72715A());
            this.f79799l.f79760m.dismiss();
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.TrackSelectionAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, int i3) {
            super.onBindViewHolder(subSettingViewHolder, i3);
            if (i3 > 0) {
                subSettingViewHolder.f79798m.setVisibility(((TrackInformation) this.f79803j.get(i3 + (-1))).m73091a() ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.TrackSelectionAdapter
        /* JADX INFO: renamed from: l */
        public void mo73067l(SubSettingViewHolder subSettingViewHolder) {
            boolean z2;
            subSettingViewHolder.f79797l.setText(R.string.f79683n);
            int i3 = 0;
            while (true) {
                if (i3 >= this.f79803j.size()) {
                    z2 = true;
                    break;
                } else {
                    if (((TrackInformation) this.f79803j.get(i3)).m73091a()) {
                        z2 = false;
                        break;
                    }
                    i3++;
                }
            }
            subSettingViewHolder.f79798m.setVisibility(z2 ? 0 : 4);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f79946b.m73088q(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.TrackSelectionAdapter
        /* JADX INFO: renamed from: n */
        public void mo73068n(String str) {
        }

        /* JADX INFO: renamed from: p */
        public void m73090p(List list) {
            boolean z2 = false;
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((TrackInformation) list.get(i3)).m73091a()) {
                    z2 = true;
                    break;
                }
            }
            if (this.f79799l.f79781y != null) {
                ImageView imageView = this.f79799l.f79781y;
                StyledPlayerControlView styledPlayerControlView = this.f79799l;
                imageView.setImageDrawable(z2 ? styledPlayerControlView.f79740b0 : styledPlayerControlView.f79742c0);
                this.f79799l.f79781y.setContentDescription(z2 ? this.f79799l.f79744d0 : this.f79799l.f79745e0);
            }
            this.f79803j = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class TrackInformation {

        /* JADX INFO: renamed from: a */
        public final Tracks.Group f79800a;

        /* JADX INFO: renamed from: b */
        public final int f79801b;

        /* JADX INFO: renamed from: c */
        public final String f79802c;

        /* JADX WARN: Multi-variable type inference failed */
        public TrackInformation(Tracks tracks, int i3, int i4, String str) {
            this.f79800a = (Tracks.Group) tracks.m68298b().get(i3);
            this.f79801b = i4;
            this.f79802c = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m73091a() {
            return this.f79800a.m68312i(this.f79801b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    abstract class TrackSelectionAdapter extends RecyclerView.Adapter<SubSettingViewHolder> {

        /* JADX INFO: renamed from: j */
        protected List f79803j;

        /* JADX INFO: renamed from: k */
        final /* synthetic */ StyledPlayerControlView f79804k;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m73093j(Player player, TrackGroup trackGroup, TrackInformation trackInformation, View view) {
            if (player.mo67199k(29)) {
                player.mo67386o(player.mo67383l().mo72690A().mo72718H(new TrackSelectionOverride(trackGroup, ImmutableList.m80194A(Integer.valueOf(trackInformation.f79801b)))).mo72719I(trackInformation.f79800a.m68308e(), false).mo72715A());
                mo73068n(trackInformation.f79802c);
                this.f79804k.f79760m.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f79803j.isEmpty()) {
                return 0;
            }
            return this.f79803j.size() + 1;
        }

        /* JADX INFO: renamed from: i */
        protected void m73094i() {
            this.f79803j = Collections.emptyList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: k */
        public void onBindViewHolder(SubSettingViewHolder subSettingViewHolder, int i3) {
            final Player player = this.f79804k.f79747f0;
            if (player == null) {
                return;
            }
            if (i3 == 0) {
                mo73067l(subSettingViewHolder);
                return;
            }
            final TrackInformation trackInformation = (TrackInformation) this.f79803j.get(i3 - 1);
            final TrackGroup trackGroupM68305b = trackInformation.f79800a.m68305b();
            boolean z2 = player.mo67383l().f79416A.get(trackGroupM68305b) != null && trackInformation.m73091a();
            subSettingViewHolder.f79797l.setText(trackInformation.f79802c);
            subSettingViewHolder.f79798m.setVisibility(z2 ? 0 : 4);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f79947b.m73093j(player, trackGroupM68305b, trackInformation, view);
                }
            });
        }

        /* JADX INFO: renamed from: l */
        protected abstract void mo73067l(SubSettingViewHolder subSettingViewHolder);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public SubSettingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
            return new SubSettingViewHolder(LayoutInflater.from(this.f79804k.getContext()).inflate(R.layout.f79667c, viewGroup, false));
        }

        /* JADX INFO: renamed from: n */
        protected abstract void mo73068n(String str);
    }

    @Deprecated
    public interface VisibilityListener {
        /* JADX INFO: renamed from: l */
        void mo73096l(int i3);
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.ui");
        f79714v0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX INFO: renamed from: H */
    private static boolean m73006H(Player player, Timeline.Window window) {
        Timeline currentTimeline;
        int iMo68033t;
        if (!player.mo67199k(17) || (iMo68033t = (currentTimeline = player.getCurrentTimeline()).mo68033t()) <= 1 || iMo68033t > 100) {
            return false;
        }
        for (int i3 = 0; i3 < iMo68033t; i3++) {
            if (currentTimeline.m68260r(i3, window).f74273p == C16907C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m73007J(RecyclerView.Adapter adapter, View view) {
        this.f79748g.setAdapter(adapter);
        m73033i0();
        this.f79777u0 = false;
        this.f79760m.dismiss();
        this.f79777u0 = true;
        this.f79760m.showAsDropDown(view, (getWidth() - this.f79760m.getWidth()) - this.f79762n, (-this.f79760m.getHeight()) - this.f79762n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private ImmutableList m73008K(Tracks tracks, int i3) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList immutableListM68298b = tracks.m68298b();
        for (int i4 = 0; i4 < immutableListM68298b.size(); i4++) {
            Tracks.Group group = (Tracks.Group) immutableListM68298b.get(i4);
            if (group.m68308e() == i3) {
                for (int i5 = 0; i5 < group.f74286b; i5++) {
                    if (group.m68313j(i5)) {
                        Format formatM68306c = group.m68306c(i5);
                        if ((formatM68306c.f73589f & 2) == 0) {
                            builder.mo80186a(new TrackInformation(tracks, i4, i5, this.f79758l.mo72892a(formatM68306c)));
                        }
                    }
                }
            }
        }
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: M */
    private void m73009M() {
        this.f79754j.m73094i();
        this.f79756k.m73094i();
        Player player = this.f79747f0;
        if (player != null && player.mo67199k(30) && this.f79747f0.mo67199k(29)) {
            Tracks currentTracks = this.f79747f0.getCurrentTracks();
            this.f79756k.m73069q(m73008K(currentTracks, 1));
            if (this.f79739b.m73116l(this.f79781y)) {
                this.f79754j.m73090p(m73008K(currentTracks, 3));
            } else {
                this.f79754j.m73090p(ImmutableList.m80208z());
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private static boolean m73010O(int i3) {
        return i3 == 90 || i3 == 89 || i3 == 85 || i3 == 79 || i3 == 126 || i3 == 127 || i3 == 87 || i3 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m73011R(int i3) {
        if (i3 == 0) {
            m73007J(this.f79752i, (View) Assertions.m73586e(this.f79716B));
        } else if (i3 == 1) {
            m73007J(this.f79756k, (View) Assertions.m73586e(this.f79716B));
        } else {
            this.f79760m.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m73012U(Player player, long j3) {
        if (this.f79757k0) {
            if (player.mo67199k(17) && player.mo67199k(10)) {
                Timeline currentTimeline = player.getCurrentTimeline();
                int iMo68033t = currentTimeline.mo68033t();
                int i3 = 0;
                while (true) {
                    long jM68292f = currentTimeline.m68260r(i3, this.f79725K).m68292f();
                    if (j3 < jM68292f) {
                        break;
                    }
                    if (i3 == iMo68033t - 1) {
                        j3 = jM68292f;
                        break;
                    } else {
                        j3 -= jM68292f;
                        i3++;
                    }
                }
                player.seekTo(i3, j3);
            }
        } else if (player.mo67199k(5)) {
            player.seekTo(j3);
        }
        m73025e0();
    }

    /* JADX INFO: renamed from: V */
    private boolean m73013V() {
        Player player = this.f79747f0;
        return (player == null || !player.mo67199k(1) || (this.f79747f0.mo67199k(17) && this.f79747f0.getCurrentTimeline().m68261u())) ? false : true;
    }

    /* JADX INFO: renamed from: Y */
    private void m73014Y(boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.f79735U : this.f79736V);
    }

    /* JADX INFO: renamed from: Z */
    private void m73015Z() {
        Player player = this.f79747f0;
        int iMo67385n = (int) ((player != null ? player.mo67385n() : 15000L) / 1000);
        TextView textView = this.f79774t;
        if (textView != null) {
            textView.setText(String.valueOf(iMo67385n));
        }
        View view = this.f79770r;
        if (view != null) {
            view.setContentDescription(this.f79741c.getQuantityString(R.plurals.f79668a, iMo67385n, Integer.valueOf(iMo67385n)));
        }
    }

    /* JADX INFO: renamed from: a0 */
    private static void m73017a0(View view, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m73019b0() {
        boolean zMo67199k;
        boolean zMo67199k2;
        boolean zMo67199k3;
        boolean zMo67199k4;
        boolean zMo67199k5;
        if (m73058P() && this.f79753i0) {
            Player player = this.f79747f0;
            if (player != null) {
                zMo67199k = (this.f79755j0 && m73006H(player, this.f79725K)) ? player.mo67199k(10) : player.mo67199k(5);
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
            if (zMo67199k4) {
                m73029g0();
            }
            if (zMo67199k5) {
                m73015Z();
            }
            m73014Y(zMo67199k3, this.f79764o);
            m73014Y(zMo67199k4, this.f79772s);
            m73014Y(zMo67199k5, this.f79770r);
            m73014Y(zMo67199k2, this.f79766p);
            TimeBar timeBar = this.f79721G;
            if (timeBar != null) {
                timeBar.setEnabled(zMo67199k);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m73021c0() {
        if (m73058P() && this.f79753i0 && this.f79768q != null) {
            boolean zM73992R0 = Util.m73992R0(this.f79747f0);
            int i3 = zM73992R0 ? R.drawable.f79652b : R.drawable.f79651a;
            int i4 = zM73992R0 ? R.string.f79672c : R.string.f79671b;
            ((ImageView) this.f79768q).setImageDrawable(Util.m73987P(getContext(), this.f79741c, i3));
            this.f79768q.setContentDescription(this.f79741c.getString(i4));
            m73014Y(m73013V(), this.f79768q);
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m73023d0() {
        Player player = this.f79747f0;
        if (player == null) {
            return;
        }
        this.f79752i.m73075m(player.getPlaybackParameters().f74015b);
        this.f79750h.m73086k(0, this.f79752i.m73072i());
        m73031h0();
    }

    /* JADX INFO: renamed from: e0 */
    private void m73025e0() {
        long contentPosition;
        long jMo67387p;
        if (m73058P() && this.f79753i0) {
            Player player = this.f79747f0;
            if (player == null || !player.mo67199k(16)) {
                contentPosition = 0;
                jMo67387p = 0;
            } else {
                contentPosition = this.f79775t0 + player.getContentPosition();
                jMo67387p = this.f79775t0 + player.mo67387p();
            }
            TextView textView = this.f79720F;
            if (textView != null && !this.f79759l0) {
                textView.setText(Util.m74019d0(this.f79722H, this.f79723I, contentPosition));
            }
            TimeBar timeBar = this.f79721G;
            if (timeBar != null) {
                timeBar.setPosition(contentPosition);
                this.f79721G.setBufferedPosition(jMo67387p);
            }
            ProgressUpdateListener progressUpdateListener = this.f79749g0;
            if (progressUpdateListener != null) {
                progressUpdateListener.m73076a(contentPosition, jMo67387p);
            }
            removeCallbacks(this.f79726L);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            if (player == null || !player.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f79726L, 1000L);
                return;
            }
            TimeBar timeBar2 = this.f79721G;
            long jMin = Math.min(timeBar2 != null ? timeBar2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f3 = player.getPlaybackParameters().f74015b;
            postDelayed(this.f79726L, Util.m74052r(f3 > 0.0f ? (long) (jMin / f3) : 1000L, this.f79763n0, 1000L));
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m73027f0() {
        ImageView imageView;
        if (m73058P() && this.f79753i0 && (imageView = this.f79778v) != null) {
            if (this.f79765o0 == 0) {
                m73014Y(false, imageView);
                return;
            }
            Player player = this.f79747f0;
            if (player == null || !player.mo67199k(15)) {
                m73014Y(false, this.f79778v);
                this.f79778v.setImageDrawable(this.f79727M);
                this.f79778v.setContentDescription(this.f79730P);
                return;
            }
            m73014Y(true, this.f79778v);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                this.f79778v.setImageDrawable(this.f79727M);
                this.f79778v.setContentDescription(this.f79730P);
            } else if (repeatMode == 1) {
                this.f79778v.setImageDrawable(this.f79728N);
                this.f79778v.setContentDescription(this.f79731Q);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.f79778v.setImageDrawable(this.f79729O);
                this.f79778v.setContentDescription(this.f79732R);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m73029g0() {
        Player player = this.f79747f0;
        int iMo67372A = (int) ((player != null ? player.mo67372A() : DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) / 1000);
        TextView textView = this.f79776u;
        if (textView != null) {
            textView.setText(String.valueOf(iMo67372A));
        }
        View view = this.f79772s;
        if (view != null) {
            view.setContentDescription(this.f79741c.getQuantityString(R.plurals.f79669b, iMo67372A, Integer.valueOf(iMo67372A)));
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m73031h0() {
        m73014Y(this.f79750h.m73083h(), this.f79716B);
    }

    /* JADX INFO: renamed from: i0 */
    private void m73033i0() {
        this.f79748g.measure(0, 0);
        this.f79760m.setWidth(Math.min(this.f79748g.getMeasuredWidth(), getWidth() - (this.f79762n * 2)));
        this.f79760m.setHeight(Math.min(getHeight() - (this.f79762n * 2), this.f79748g.getMeasuredHeight()));
    }

    /* JADX INFO: renamed from: j0 */
    private void m73035j0() {
        ImageView imageView;
        if (m73058P() && this.f79753i0 && (imageView = this.f79779w) != null) {
            Player player = this.f79747f0;
            if (!this.f79739b.m73116l(imageView)) {
                m73014Y(false, this.f79779w);
                return;
            }
            if (player == null || !player.mo67199k(14)) {
                m73014Y(false, this.f79779w);
                this.f79779w.setImageDrawable(this.f79734T);
                this.f79779w.setContentDescription(this.f79738a0);
            } else {
                m73014Y(true, this.f79779w);
                this.f79779w.setImageDrawable(player.getShuffleModeEnabled() ? this.f79733S : this.f79734T);
                this.f79779w.setContentDescription(player.getShuffleModeEnabled() ? this.f79737W : this.f79738a0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd A[SYNTHETIC] */
    /* JADX INFO: renamed from: k0 */
    private void m73037k0() {
        long jM73960B0;
        int i3;
        Timeline.Window window;
        long jM68280r;
        long[] jArr;
        int length;
        Player player = this.f79747f0;
        if (player == null) {
            return;
        }
        boolean z2 = true;
        this.f79757k0 = this.f79755j0 && m73006H(player, this.f79725K);
        this.f79775t0 = 0L;
        Timeline currentTimeline = player.mo67199k(17) ? player.getCurrentTimeline() : Timeline.f74221b;
        if (currentTimeline.m68261u()) {
            if (player.mo67199k(16)) {
                long jMo67197d = player.mo67197d();
                if (jMo67197d != C16907C.TIME_UNSET) {
                    jM73960B0 = Util.m73960B0(jMo67197d);
                } else {
                    jM73960B0 = 0;
                }
            } else {
                jM73960B0 = 0;
            }
            i3 = 0;
        } else {
            int currentMediaItemIndex = player.getCurrentMediaItemIndex();
            boolean z3 = this.f79757k0;
            int i4 = z3 ? 0 : currentMediaItemIndex;
            int iMo68033t = z3 ? currentTimeline.mo68033t() - 1 : currentMediaItemIndex;
            long j3 = 0;
            i3 = 0;
            while (i4 <= iMo68033t) {
                if (i4 == currentMediaItemIndex) {
                    this.f79775t0 = Util.m74032h1(j3);
                }
                currentTimeline.m68260r(i4, this.f79725K);
                Timeline.Window window2 = this.f79725K;
                if (window2.f74273p == C16907C.TIME_UNSET) {
                    Assertions.m73588g(this.f79757k0 ^ z2);
                    break;
                }
                int i5 = window2.f74274q;
                while (true) {
                    window = this.f79725K;
                    if (i5 <= window.f74275r) {
                        currentTimeline.m68257j(i5, this.f79724J);
                        int iM68268f = this.f79724J.m68268f();
                        for (int iM68281s = this.f79724J.m68281s(); iM68281s < iM68268f; iM68281s++) {
                            long jM68271i = this.f79724J.m68271i(iM68281s);
                            if (jM68271i == Long.MIN_VALUE) {
                                long j4 = this.f79724J.f74235f;
                                if (j4 != C16907C.TIME_UNSET) {
                                    jM68271i = j4;
                                    jM68280r = jM68271i + this.f79724J.m68280r();
                                    if (jM68280r >= 0) {
                                        jArr = this.f79767p0;
                                        if (i3 == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.f79767p0 = Arrays.copyOf(jArr, length);
                                            this.f79769q0 = Arrays.copyOf(this.f79769q0, length);
                                        }
                                        this.f79767p0[i3] = Util.m74032h1(j3 + jM68280r);
                                        this.f79769q0[i3] = this.f79724J.m68282t(iM68281s);
                                        i3++;
                                    }
                                }
                            } else {
                                jM68280r = jM68271i + this.f79724J.m68280r();
                                if (jM68280r >= 0) {
                                    jArr = this.f79767p0;
                                    if (i3 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.f79767p0 = Arrays.copyOf(jArr, length);
                                        this.f79769q0 = Arrays.copyOf(this.f79769q0, length);
                                    }
                                    this.f79767p0[i3] = Util.m74032h1(j3 + jM68280r);
                                    this.f79769q0[i3] = this.f79724J.m68282t(iM68281s);
                                    i3++;
                                }
                            }
                        }
                        i5++;
                    }
                }
                j3 += window.f74273p;
                i4++;
                z2 = true;
            }
            jM73960B0 = j3;
        }
        long jM74032h1 = Util.m74032h1(jM73960B0);
        TextView textView = this.f79719E;
        if (textView != null) {
            textView.setText(Util.m74019d0(this.f79722H, this.f79723I, jM74032h1));
        }
        TimeBar timeBar = this.f79721G;
        if (timeBar != null) {
            timeBar.setDuration(jM74032h1);
            int length2 = this.f79771r0.length;
            int i6 = i3 + length2;
            long[] jArr2 = this.f79767p0;
            if (i6 > jArr2.length) {
                this.f79767p0 = Arrays.copyOf(jArr2, i6);
                this.f79769q0 = Arrays.copyOf(this.f79769q0, i6);
            }
            System.arraycopy(this.f79771r0, 0, this.f79767p0, i3, length2);
            System.arraycopy(this.f79773s0, 0, this.f79769q0, i3, length2);
            this.f79721G.mo72880a(this.f79767p0, this.f79769q0, i6);
        }
        m73025e0();
    }

    /* JADX INFO: renamed from: l0 */
    private void m73039l0() {
        m73009M();
        m73014Y(this.f79754j.getItemCount() > 0, this.f79781y);
        m73031h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f3) {
        Player player = this.f79747f0;
        if (player == null || !player.mo67199k(13)) {
            return;
        }
        Player player2 = this.f79747f0;
        player2.mo67380b(player2.getPlaybackParameters().m68003d(f3));
    }

    /* JADX INFO: renamed from: G */
    public void m73054G(VisibilityListener visibilityListener) {
        Assertions.m73586e(visibilityListener);
        this.f79746f.add(visibilityListener);
    }

    /* JADX INFO: renamed from: I */
    public boolean m73055I(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f79747f0;
        if (player == null || !m73010O(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4 || !player.mo67199k(12)) {
                return true;
            }
            player.mo67200q();
            return true;
        }
        if (keyCode == 89 && player.mo67199k(11)) {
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
            if (!player.mo67199k(9)) {
                return true;
            }
            player.mo67202u();
            return true;
        }
        if (keyCode == 88) {
            if (!player.mo67199k(7)) {
                return true;
            }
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

    /* JADX INFO: renamed from: L */
    public void m73056L() {
        this.f79739b.m73117m();
    }

    /* JADX INFO: renamed from: N */
    public boolean m73057N() {
        return this.f79739b.m73118q();
    }

    /* JADX INFO: renamed from: P */
    public boolean m73058P() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Q */
    void m73059Q() {
        Iterator it = this.f79746f.iterator();
        while (it.hasNext()) {
            ((VisibilityListener) it.next()).mo73096l(getVisibility());
        }
    }

    /* JADX INFO: renamed from: S */
    public void m73060S(VisibilityListener visibilityListener) {
        this.f79746f.remove(visibilityListener);
    }

    /* JADX INFO: renamed from: T */
    void m73061T() {
        View view = this.f79768q;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m73062W() {
        this.f79739b.m73115B();
    }

    /* JADX INFO: renamed from: X */
    void m73063X() {
        m73021c0();
        m73019b0();
        m73027f0();
        m73035j0();
        m73039l0();
        m73023d0();
        m73037k0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m73055I(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Nullable
    public Player getPlayer() {
        return this.f79747f0;
    }

    public int getRepeatToggleModes() {
        return this.f79765o0;
    }

    public boolean getShowShuffleButton() {
        return this.f79739b.m73116l(this.f79779w);
    }

    public boolean getShowSubtitleButton() {
        return this.f79739b.m73116l(this.f79781y);
    }

    public int getShowTimeoutMs() {
        return this.f79761m0;
    }

    public boolean getShowVrButton() {
        return this.f79739b.m73116l(this.f79780x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f79739b.m73119r();
        this.f79753i0 = true;
        if (m73057N()) {
            this.f79739b.m73123w();
        }
        m73063X();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f79739b.m73120s();
        this.f79753i0 = false;
        removeCallbacks(this.f79726L);
        this.f79739b.m73122v();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        this.f79739b.m73121t(z2, i3, i4, i5, i6);
    }

    public void setAnimationEnabled(boolean z2) {
        this.f79739b.m73124x(z2);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable OnFullScreenModeChangedListener onFullScreenModeChangedListener) {
        this.f79751h0 = onFullScreenModeChangedListener;
        m73017a0(this.f79782z, onFullScreenModeChangedListener != null);
        m73017a0(this.f79715A, onFullScreenModeChangedListener != null);
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m73588g(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m73582a(player == null || player.mo67389t() == Looper.getMainLooper());
        Player player2 = this.f79747f0;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.mo67382j(this.f79743d);
        }
        this.f79747f0 = player;
        if (player != null) {
            player.mo67392x(this.f79743d);
        }
        m73063X();
    }

    public void setProgressUpdateListener(@Nullable ProgressUpdateListener progressUpdateListener) {
        this.f79749g0 = progressUpdateListener;
    }

    public void setRepeatToggleModes(int i3) {
        this.f79765o0 = i3;
        Player player = this.f79747f0;
        if (player != null && player.mo67199k(15)) {
            int repeatMode = this.f79747f0.getRepeatMode();
            if (i3 == 0 && repeatMode != 0) {
                this.f79747f0.setRepeatMode(0);
            } else if (i3 == 1 && repeatMode == 2) {
                this.f79747f0.setRepeatMode(1);
            } else if (i3 == 2 && repeatMode == 1) {
                this.f79747f0.setRepeatMode(2);
            }
        }
        this.f79739b.m73125y(this.f79778v, i3 != 0);
        m73027f0();
    }

    public void setShowFastForwardButton(boolean z2) {
        this.f79739b.m73125y(this.f79770r, z2);
        m73019b0();
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        this.f79755j0 = z2;
        m73037k0();
    }

    public void setShowNextButton(boolean z2) {
        this.f79739b.m73125y(this.f79766p, z2);
        m73019b0();
    }

    public void setShowPreviousButton(boolean z2) {
        this.f79739b.m73125y(this.f79764o, z2);
        m73019b0();
    }

    public void setShowRewindButton(boolean z2) {
        this.f79739b.m73125y(this.f79772s, z2);
        m73019b0();
    }

    public void setShowShuffleButton(boolean z2) {
        this.f79739b.m73125y(this.f79779w, z2);
        m73035j0();
    }

    public void setShowSubtitleButton(boolean z2) {
        this.f79739b.m73125y(this.f79781y, z2);
    }

    public void setShowTimeoutMs(int i3) {
        this.f79761m0 = i3;
        if (m73057N()) {
            this.f79739b.m73123w();
        }
    }

    public void setShowVrButton(boolean z2) {
        this.f79739b.m73125y(this.f79780x, z2);
    }

    public void setTimeBarMinUpdateInterval(int i3) {
        this.f79763n0 = Util.m74050q(i3, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f79780x;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m73014Y(onClickListener != null, this.f79780x);
        }
    }
}
