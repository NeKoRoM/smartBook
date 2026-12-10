package com.google.android.exoplayer2.p198ui;

import android.R;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AbstractC9986n1;
import com.google.android.exoplayer2.DeviceInfo;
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
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public class StyledPlayerView extends FrameLayout implements AdViewProvider {

    /* JADX INFO: renamed from: A */
    private boolean f79839A;

    /* JADX INFO: renamed from: B */
    private boolean f79840B;

    /* JADX INFO: renamed from: C */
    private boolean f79841C;

    /* JADX INFO: renamed from: D */
    private int f79842D;

    /* JADX INFO: renamed from: b */
    private final ComponentListener f79843b;

    /* JADX INFO: renamed from: c */
    private final AspectRatioFrameLayout f79844c;

    /* JADX INFO: renamed from: d */
    private final View f79845d;

    /* JADX INFO: renamed from: f */
    private final View f79846f;

    /* JADX INFO: renamed from: g */
    private final boolean f79847g;

    /* JADX INFO: renamed from: h */
    private final ImageView f79848h;

    /* JADX INFO: renamed from: i */
    private final SubtitleView f79849i;

    /* JADX INFO: renamed from: j */
    private final View f79850j;

    /* JADX INFO: renamed from: k */
    private final TextView f79851k;

    /* JADX INFO: renamed from: l */
    private final StyledPlayerControlView f79852l;

    /* JADX INFO: renamed from: m */
    private final FrameLayout f79853m;

    /* JADX INFO: renamed from: n */
    private final FrameLayout f79854n;

    /* JADX INFO: renamed from: o */
    private Player f79855o;

    /* JADX INFO: renamed from: p */
    private boolean f79856p;

    /* JADX INFO: renamed from: q */
    private ControllerVisibilityListener f79857q;

    /* JADX INFO: renamed from: r */
    private StyledPlayerControlView.VisibilityListener f79858r;

    /* JADX INFO: renamed from: s */
    private FullscreenButtonClickListener f79859s;

    /* JADX INFO: renamed from: t */
    private int f79860t;

    /* JADX INFO: renamed from: u */
    private Drawable f79861u;

    /* JADX INFO: renamed from: v */
    private int f79862v;

    /* JADX INFO: renamed from: w */
    private boolean f79863w;

    /* JADX INFO: renamed from: x */
    private ErrorMessageProvider f79864x;

    /* JADX INFO: renamed from: y */
    private CharSequence f79865y;

    /* JADX INFO: renamed from: z */
    private int f79866z;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ArtworkDisplayMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    private final class ComponentListener implements Player.Listener, View.OnLayoutChangeListener, View.OnClickListener, StyledPlayerControlView.VisibilityListener, StyledPlayerControlView.OnFullScreenModeChangedListener {

        /* JADX INFO: renamed from: b */
        private final Timeline.Period f79867b;

        /* JADX INFO: renamed from: c */
        private Object f79868c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ StyledPlayerView f79869d;

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.VisibilityListener
        /* JADX INFO: renamed from: l */
        public void mo73096l(int i3) {
            this.f79869d.m73131G();
            if (this.f79869d.f79857q != null) {
                this.f79869d.f79857q.m73164a(i3);
            }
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
            this.f79869d.m73128D();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onCues(CueGroup cueGroup) {
            if (this.f79869d.f79849i != null) {
                this.f79869d.f79849i.setCues(cueGroup.f78805b);
            }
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

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            StyledPlayerView.m73152p((TextureView) view, this.f79869d.f79842D);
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
        public void onPlayWhenReadyChanged(boolean z2, int i3) {
            this.f79869d.m73130F();
            this.f79869d.m73132H();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC9986n1.m70429q(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackStateChanged(int i3) {
            this.f79869d.m73130F();
            this.f79869d.m73133I();
            this.f79869d.m73132H();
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
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
            if (this.f79869d.m73156v() && this.f79869d.f79840B) {
                this.f79869d.m73162t();
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onRenderedFirstFrame() {
            if (this.f79869d.f79845d != null) {
                this.f79869d.f79845d.setVisibility(4);
            }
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
        public void onTracksChanged(Tracks tracks) {
            Player player = (Player) Assertions.m73586e(this.f79869d.f79855o);
            Timeline currentTimeline = player.mo67199k(17) ? player.getCurrentTimeline() : Timeline.f74221b;
            if (currentTimeline.m68261u()) {
                this.f79868c = null;
            } else if (!player.mo67199k(30) || player.getCurrentTracks().m68299c()) {
                Object obj = this.f79868c;
                if (obj != null) {
                    int iMo67156f = currentTimeline.mo67156f(obj);
                    if (iMo67156f != -1) {
                        if (player.getCurrentMediaItemIndex() == currentTimeline.m68257j(iMo67156f, this.f79867b).f74234d) {
                            return;
                        }
                    }
                    this.f79868c = null;
                }
            } else {
                this.f79868c = currentTimeline.mo67159k(player.getCurrentPeriodIndex(), this.f79867b, true).f74233c;
            }
            this.f79869d.m73134J(false);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onVideoSizeChanged(VideoSize videoSize) {
            if (videoSize.equals(VideoSize.f80856g) || this.f79869d.f79855o == null || this.f79869d.f79855o.getPlaybackState() == 1) {
                return;
            }
            this.f79869d.m73129E();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f3) {
            AbstractC9986n1.m70412K(this, f3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface ControllerVisibilityListener {
        /* JADX INFO: renamed from: a */
        void m73164a(int i3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface FullscreenButtonClickListener {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShowBuffering {
    }

    /* JADX INFO: renamed from: A */
    private boolean m73126A() {
        Player player = this.f79855o;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        return this.f79839A && !(this.f79855o.mo67199k(17) && this.f79855o.getCurrentTimeline().m68261u()) && (playbackState == 1 || playbackState == 4 || !((Player) Assertions.m73586e(this.f79855o)).getPlayWhenReady());
    }

    /* JADX INFO: renamed from: C */
    private void m73127C(boolean z2) {
        if (m73136L()) {
            this.f79852l.setShowTimeoutMs(z2 ? 0 : this.f79866z);
            this.f79852l.m73062W();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m73128D() {
        if (!m73136L() || this.f79855o == null) {
            return;
        }
        if (!this.f79852l.m73057N()) {
            m73157w(true);
        } else if (this.f79841C) {
            this.f79852l.m73056L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m73129E() {
        Player player = this.f79855o;
        VideoSize videoSizeMo67391w = player != null ? player.mo67391w() : VideoSize.f80856g;
        int i3 = videoSizeMo67391w.f80862b;
        int i4 = videoSizeMo67391w.f80863c;
        int i5 = videoSizeMo67391w.f80864d;
        float f3 = (i4 == 0 || i3 == 0) ? 0.0f : (i3 * videoSizeMo67391w.f80865f) / i4;
        View view = this.f79846f;
        if (view instanceof TextureView) {
            if (f3 > 0.0f && (i5 == 90 || i5 == 270)) {
                f3 = 1.0f / f3;
            }
            if (this.f79842D != 0) {
                view.removeOnLayoutChangeListener(this.f79843b);
            }
            this.f79842D = i5;
            if (i5 != 0) {
                this.f79846f.addOnLayoutChangeListener(this.f79843b);
            }
            m73152p((TextureView) this.f79846f, this.f79842D);
        }
        m73163x(this.f79844c, this.f79847g ? 0.0f : f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX INFO: renamed from: F */
    public void m73130F() {
        boolean z2;
        if (this.f79850j != null) {
            Player player = this.f79855o;
            if (player == null || player.getPlaybackState() != 2) {
                z2 = false;
            } else {
                int i3 = this.f79862v;
                z2 = true;
                if (i3 != 2 && (i3 != 1 || !this.f79855o.getPlayWhenReady())) {
                    z2 = false;
                }
            }
            this.f79850j.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m73131G() {
        StyledPlayerControlView styledPlayerControlView = this.f79852l;
        if (styledPlayerControlView == null || !this.f79856p) {
            setContentDescription(null);
        } else if (styledPlayerControlView.m73057N()) {
            setContentDescription(this.f79841C ? getResources().getString(R.string.f79670a) : null);
        } else {
            setContentDescription(getResources().getString(R.string.f79673d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m73132H() {
        if (m73156v() && this.f79840B) {
            m73162t();
        } else {
            m73157w(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m73133I() {
        ErrorMessageProvider errorMessageProvider;
        TextView textView = this.f79851k;
        if (textView != null) {
            CharSequence charSequence = this.f79865y;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f79851k.setVisibility(0);
                return;
            }
            Player player = this.f79855o;
            PlaybackException playbackExceptionMo67381c = player != null ? player.mo67381c() : null;
            if (playbackExceptionMo67381c == null || (errorMessageProvider = this.f79864x) == null) {
                this.f79851k.setVisibility(8);
            } else {
                this.f79851k.setText((CharSequence) errorMessageProvider.getErrorMessage(playbackExceptionMo67381c).second);
                this.f79851k.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m73134J(boolean z2) {
        Player player = this.f79855o;
        if (player == null || !player.mo67199k(30) || player.getCurrentTracks().m68299c()) {
            if (this.f79863w) {
                return;
            }
            m73154s();
            m73153q();
            return;
        }
        if (z2 && !this.f79863w) {
            m73153q();
        }
        if (player.getCurrentTracks().m68300d(2)) {
            m73154s();
            return;
        }
        m73153q();
        if (m73135K() && (m73158y(player) || m73159z(this.f79861u))) {
            return;
        }
        m73154s();
    }

    /* JADX INFO: renamed from: K */
    private boolean m73135K() {
        if (this.f79860t == 0) {
            return false;
        }
        Assertions.m73590i(this.f79848h);
        return true;
    }

    /* JADX INFO: renamed from: L */
    private boolean m73136L() {
        if (!this.f79856p) {
            return false;
        }
        Assertions.m73590i(this.f79852l);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static void m73152p(TextureView textureView, int i3) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i3 != 0) {
            float f3 = width / 2.0f;
            float f4 = height / 2.0f;
            matrix.postRotate(i3, f3, f4);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f3, f4);
        }
        textureView.setTransform(matrix);
    }

    /* JADX INFO: renamed from: q */
    private void m73153q() {
        View view = this.f79845d;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m73154s() {
        ImageView imageView = this.f79848h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f79848h.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m73155u(int i3) {
        return i3 == 19 || i3 == 270 || i3 == 22 || i3 == 271 || i3 == 20 || i3 == 269 || i3 == 21 || i3 == 268 || i3 == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public boolean m73156v() {
        Player player = this.f79855o;
        return player != null && player.mo67199k(16) && this.f79855o.isPlayingAd() && this.f79855o.getPlayWhenReady();
    }

    /* JADX INFO: renamed from: w */
    private void m73157w(boolean z2) {
        if (!(m73156v() && this.f79840B) && m73136L()) {
            boolean z3 = this.f79852l.m73057N() && this.f79852l.getShowTimeoutMs() <= 0;
            boolean zM73126A = m73126A();
            if (z2 || z3 || zM73126A) {
                m73127C(zM73126A);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m73158y(Player player) {
        byte[] bArr;
        if (player.mo67199k(18) && (bArr = player.mo67393z().f73854l) != null) {
            return m73159z(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private boolean m73159z(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f79860t == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                m73163x(this.f79844c, width);
                this.f79848h.setScaleType(scaleType);
                this.f79848h.setImageDrawable(drawable);
                this.f79848h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public void m73160B() {
        m73127C(m73126A());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f79855o;
        if (player != null && player.mo67199k(16) && this.f79855o.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM73155u = m73155u(keyEvent.getKeyCode());
        if (zM73155u && m73136L() && !this.f79852l.m73057N()) {
            m73157w(true);
            return true;
        }
        if (m73161r(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m73157w(true);
            return true;
        }
        if (zM73155u && m73136L()) {
            m73157w(true);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.p198ui.AdViewProvider
    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f79854n;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f79852l;
        if (styledPlayerControlView != null) {
            arrayList.add(new AdOverlayInfo(styledPlayerControlView, 1));
        }
        return ImmutableList.m80205u(arrayList);
    }

    @Override // com.google.android.exoplayer2.p198ui.AdViewProvider
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.m73591j(this.f79853m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f79860t;
    }

    public boolean getControllerAutoShow() {
        return this.f79839A;
    }

    public boolean getControllerHideOnTouch() {
        return this.f79841C;
    }

    public int getControllerShowTimeoutMs() {
        return this.f79866z;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f79861u;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f79854n;
    }

    @Nullable
    public Player getPlayer() {
        return this.f79855o;
    }

    public int getResizeMode() {
        Assertions.m73590i(this.f79844c);
        return this.f79844c.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f79849i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f79860t != 0;
    }

    public boolean getUseController() {
        return this.f79856p;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f79846f;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m73136L() || this.f79855o == null) {
            return false;
        }
        m73157w(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        m73128D();
        return super.performClick();
    }

    /* JADX INFO: renamed from: r */
    public boolean m73161r(KeyEvent keyEvent) {
        return m73136L() && this.f79852l.m73055I(keyEvent);
    }

    public void setArtworkDisplayMode(int i3) {
        Assertions.m73588g(i3 == 0 || this.f79848h != null);
        if (this.f79860t != i3) {
            this.f79860t = i3;
            m73134J(false);
        }
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.AspectRatioListener aspectRatioListener) {
        Assertions.m73590i(this.f79844c);
        this.f79844c.setAspectRatioListener(aspectRatioListener);
    }

    public void setControllerAutoShow(boolean z2) {
        this.f79839A = z2;
    }

    public void setControllerHideDuringAds(boolean z2) {
        this.f79840B = z2;
    }

    public void setControllerHideOnTouch(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79841C = z2;
        m73131G();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable StyledPlayerControlView.OnFullScreenModeChangedListener onFullScreenModeChangedListener) {
        Assertions.m73590i(this.f79852l);
        this.f79859s = null;
        this.f79852l.setOnFullScreenModeChangedListener(onFullScreenModeChangedListener);
    }

    public void setControllerShowTimeoutMs(int i3) {
        Assertions.m73590i(this.f79852l);
        this.f79866z = i3;
        if (this.f79852l.m73057N()) {
            m73160B();
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable StyledPlayerControlView.VisibilityListener visibilityListener) {
        Assertions.m73590i(this.f79852l);
        StyledPlayerControlView.VisibilityListener visibilityListener2 = this.f79858r;
        if (visibilityListener2 == visibilityListener) {
            return;
        }
        if (visibilityListener2 != null) {
            this.f79852l.m73060S(visibilityListener2);
        }
        this.f79858r = visibilityListener;
        if (visibilityListener != null) {
            this.f79852l.m73054G(visibilityListener);
            setControllerVisibilityListener((ControllerVisibilityListener) null);
        }
    }

    public void setControllerVisibilityListener(@Nullable ControllerVisibilityListener controllerVisibilityListener) {
        this.f79857q = controllerVisibilityListener;
        if (controllerVisibilityListener != null) {
            setControllerVisibilityListener((StyledPlayerControlView.VisibilityListener) null);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m73588g(this.f79851k != null);
        this.f79865y = charSequence;
        m73133I();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f79861u != drawable) {
            this.f79861u = drawable;
            m73134J(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super PlaybackException> errorMessageProvider) {
        if (this.f79864x != errorMessageProvider) {
            this.f79864x = errorMessageProvider;
            m73133I();
        }
    }

    public void setFullscreenButtonClickListener(@Nullable FullscreenButtonClickListener fullscreenButtonClickListener) {
        Assertions.m73590i(this.f79852l);
        this.f79859s = fullscreenButtonClickListener;
        this.f79852l.setOnFullScreenModeChangedListener(this.f79843b);
    }

    public void setKeepContentOnPlayerReset(boolean z2) {
        if (this.f79863w != z2) {
            this.f79863w = z2;
            m73134J(false);
        }
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m73588g(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m73582a(player == null || player.mo67389t() == Looper.getMainLooper());
        Player player2 = this.f79855o;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.mo67382j(this.f79843b);
            if (player2.mo67199k(27)) {
                View view = this.f79846f;
                if (view instanceof TextureView) {
                    player2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    player2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f79849i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f79855o = player;
        if (m73136L()) {
            this.f79852l.setPlayer(player);
        }
        m73130F();
        m73133I();
        m73134J(true);
        if (player == null) {
            m73162t();
            return;
        }
        if (player.mo67199k(27)) {
            View view2 = this.f79846f;
            if (view2 instanceof TextureView) {
                player.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                player.setVideoSurfaceView((SurfaceView) view2);
            }
            if (!player.mo67199k(30) || player.getCurrentTracks().m68301e(2)) {
                m73129E();
            }
        }
        if (this.f79849i != null && player.mo67199k(28)) {
            this.f79849i.setCues(player.mo67388s().f78805b);
        }
        player.mo67392x(this.f79843b);
        m73157w(false);
    }

    public void setRepeatToggleModes(int i3) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setRepeatToggleModes(i3);
    }

    public void setResizeMode(int i3) {
        Assertions.m73590i(this.f79844c);
        this.f79844c.setResizeMode(i3);
    }

    public void setShowBuffering(int i3) {
        if (this.f79862v != i3) {
            this.f79862v = i3;
            m73130F();
        }
    }

    public void setShowFastForwardButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowFastForwardButton(z2);
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowMultiWindowTimeBar(z2);
    }

    public void setShowNextButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowNextButton(z2);
    }

    public void setShowPreviousButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowPreviousButton(z2);
    }

    public void setShowRewindButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowRewindButton(z2);
    }

    public void setShowShuffleButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowShuffleButton(z2);
    }

    public void setShowSubtitleButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowSubtitleButton(z2);
    }

    public void setShowVrButton(boolean z2) {
        Assertions.m73590i(this.f79852l);
        this.f79852l.setShowVrButton(z2);
    }

    public void setShutterBackgroundColor(@ColorInt int i3) {
        View view = this.f79845d;
        if (view != null) {
            view.setBackgroundColor(i3);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z2) {
        setArtworkDisplayMode(!z2 ? 1 : 0);
    }

    public void setUseController(boolean z2) {
        boolean z3 = true;
        Assertions.m73588g((z2 && this.f79852l == null) ? false : true);
        if (!z2 && !hasOnClickListeners()) {
            z3 = false;
        }
        setClickable(z3);
        if (this.f79856p == z2) {
            return;
        }
        this.f79856p = z2;
        if (m73136L()) {
            this.f79852l.setPlayer(this.f79855o);
        } else {
            StyledPlayerControlView styledPlayerControlView = this.f79852l;
            if (styledPlayerControlView != null) {
                styledPlayerControlView.m73056L();
                this.f79852l.setPlayer(null);
            }
        }
        m73131G();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.f79846f;
        if (view instanceof SurfaceView) {
            view.setVisibility(i3);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m73162t() {
        StyledPlayerControlView styledPlayerControlView = this.f79852l;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.m73056L();
        }
    }

    /* JADX INFO: renamed from: x */
    protected void m73163x(AspectRatioFrameLayout aspectRatioFrameLayout, float f3) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f3);
        }
    }
}
