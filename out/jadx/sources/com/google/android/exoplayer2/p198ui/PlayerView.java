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

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class PlayerView extends FrameLayout implements AdViewProvider {

    /* JADX INFO: renamed from: A */
    private boolean f79622A;

    /* JADX INFO: renamed from: B */
    private int f79623B;

    /* JADX INFO: renamed from: b */
    private final ComponentListener f79624b;

    /* JADX INFO: renamed from: c */
    private final AspectRatioFrameLayout f79625c;

    /* JADX INFO: renamed from: d */
    private final View f79626d;

    /* JADX INFO: renamed from: f */
    private final View f79627f;

    /* JADX INFO: renamed from: g */
    private final boolean f79628g;

    /* JADX INFO: renamed from: h */
    private final ImageView f79629h;

    /* JADX INFO: renamed from: i */
    private final SubtitleView f79630i;

    /* JADX INFO: renamed from: j */
    private final View f79631j;

    /* JADX INFO: renamed from: k */
    private final TextView f79632k;

    /* JADX INFO: renamed from: l */
    private final PlayerControlView f79633l;

    /* JADX INFO: renamed from: m */
    private final FrameLayout f79634m;

    /* JADX INFO: renamed from: n */
    private final FrameLayout f79635n;

    /* JADX INFO: renamed from: o */
    private Player f79636o;

    /* JADX INFO: renamed from: p */
    private boolean f79637p;

    /* JADX INFO: renamed from: q */
    private PlayerControlView.VisibilityListener f79638q;

    /* JADX INFO: renamed from: r */
    private boolean f79639r;

    /* JADX INFO: renamed from: s */
    private Drawable f79640s;

    /* JADX INFO: renamed from: t */
    private int f79641t;

    /* JADX INFO: renamed from: u */
    private boolean f79642u;

    /* JADX INFO: renamed from: v */
    private ErrorMessageProvider f79643v;

    /* JADX INFO: renamed from: w */
    private CharSequence f79644w;

    /* JADX INFO: renamed from: x */
    private int f79645x;

    /* JADX INFO: renamed from: y */
    private boolean f79646y;

    /* JADX INFO: renamed from: z */
    private boolean f79647z;

    /* JADX INFO: loaded from: classes9.dex */
    private final class ComponentListener implements Player.Listener, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.VisibilityListener {

        /* JADX INFO: renamed from: b */
        private final Timeline.Period f79648b;

        /* JADX INFO: renamed from: c */
        private Object f79649c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ PlayerView f79650d;

        @Override // com.google.android.exoplayer2.ui.PlayerControlView.VisibilityListener
        /* JADX INFO: renamed from: l */
        public void mo72937l(int i3) {
            this.f79650d.m72951F();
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
            this.f79650d.m72948C();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onCues(CueGroup cueGroup) {
            if (this.f79650d.f79630i != null) {
                this.f79650d.f79630i.setCues(cueGroup.f78805b);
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
            PlayerView.m72971o((TextureView) view, this.f79650d.f79623B);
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
            this.f79650d.m72950E();
            this.f79650d.m72952G();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC9986n1.m70429q(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackStateChanged(int i3) {
            this.f79650d.m72950E();
            this.f79650d.m72953H();
            this.f79650d.m72952G();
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
            if (this.f79650d.m72975u() && this.f79650d.f79647z) {
                this.f79650d.m72982s();
            }
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onRenderedFirstFrame() {
            if (this.f79650d.f79626d != null) {
                this.f79650d.f79626d.setVisibility(4);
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
            Player player = (Player) Assertions.m73586e(this.f79650d.f79636o);
            Timeline currentTimeline = player.getCurrentTimeline();
            if (currentTimeline.m68261u()) {
                this.f79649c = null;
            } else if (player.getCurrentTracks().m68299c()) {
                Object obj = this.f79649c;
                if (obj != null) {
                    int iMo67156f = currentTimeline.mo67156f(obj);
                    if (iMo67156f != -1) {
                        if (player.getCurrentMediaItemIndex() == currentTimeline.m68257j(iMo67156f, this.f79648b).f74234d) {
                            return;
                        }
                    }
                    this.f79649c = null;
                }
            } else {
                this.f79649c = currentTimeline.mo67159k(player.getCurrentPeriodIndex(), this.f79648b, true).f74233c;
            }
            this.f79650d.m72954I(false);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onVideoSizeChanged(VideoSize videoSize) {
            this.f79650d.m72949D();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f3) {
            AbstractC9986n1.m70412K(this, f3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShowBuffering {
    }

    /* JADX INFO: renamed from: B */
    private void m72947B(boolean z2) {
        if (m72956K()) {
            this.f79633l.setShowTimeoutMs(z2 ? 0 : this.f79645x);
            this.f79633l.m72926B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m72948C() {
        if (!m72956K() || this.f79636o == null) {
            return;
        }
        if (!this.f79633l.m72930v()) {
            m72976v(true);
        } else if (this.f79622A) {
            this.f79633l.m72929s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m72949D() {
        Player player = this.f79636o;
        VideoSize videoSizeMo67391w = player != null ? player.mo67391w() : VideoSize.f80856g;
        int i3 = videoSizeMo67391w.f80862b;
        int i4 = videoSizeMo67391w.f80863c;
        int i5 = videoSizeMo67391w.f80864d;
        float f3 = (i4 == 0 || i3 == 0) ? 0.0f : (i3 * videoSizeMo67391w.f80865f) / i4;
        View view = this.f79627f;
        if (view instanceof TextureView) {
            if (f3 > 0.0f && (i5 == 90 || i5 == 270)) {
                f3 = 1.0f / f3;
            }
            if (this.f79623B != 0) {
                view.removeOnLayoutChangeListener(this.f79624b);
            }
            this.f79623B = i5;
            if (i5 != 0) {
                this.f79627f.addOnLayoutChangeListener(this.f79624b);
            }
            m72971o((TextureView) this.f79627f, this.f79623B);
        }
        m72983w(this.f79625c, this.f79628g ? 0.0f : f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX INFO: renamed from: E */
    public void m72950E() {
        boolean z2;
        if (this.f79631j != null) {
            Player player = this.f79636o;
            if (player == null || player.getPlaybackState() != 2) {
                z2 = false;
            } else {
                int i3 = this.f79641t;
                z2 = true;
                if (i3 != 2 && (i3 != 1 || !this.f79636o.getPlayWhenReady())) {
                    z2 = false;
                }
            }
            this.f79631j.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m72951F() {
        PlayerControlView playerControlView = this.f79633l;
        if (playerControlView == null || !this.f79637p) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            setContentDescription(this.f79622A ? getResources().getString(R.string.f79670a) : null);
        } else {
            setContentDescription(getResources().getString(R.string.f79673d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m72952G() {
        if (m72975u() && this.f79647z) {
            m72982s();
        } else {
            m72976v(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m72953H() {
        ErrorMessageProvider errorMessageProvider;
        TextView textView = this.f79632k;
        if (textView != null) {
            CharSequence charSequence = this.f79644w;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f79632k.setVisibility(0);
                return;
            }
            Player player = this.f79636o;
            PlaybackException playbackExceptionMo67381c = player != null ? player.mo67381c() : null;
            if (playbackExceptionMo67381c == null || (errorMessageProvider = this.f79643v) == null) {
                this.f79632k.setVisibility(8);
            } else {
                this.f79632k.setText((CharSequence) errorMessageProvider.getErrorMessage(playbackExceptionMo67381c).second);
                this.f79632k.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m72954I(boolean z2) {
        Player player = this.f79636o;
        if (player == null || !player.mo67199k(30) || player.getCurrentTracks().m68299c()) {
            if (this.f79642u) {
                return;
            }
            m72973r();
            m72972p();
            return;
        }
        if (z2 && !this.f79642u) {
            m72972p();
        }
        if (player.getCurrentTracks().m68300d(2)) {
            m72973r();
            return;
        }
        m72972p();
        if (m72955J() && (m72977x(player.mo67393z()) || m72978y(this.f79640s))) {
            return;
        }
        m72973r();
    }

    /* JADX INFO: renamed from: J */
    private boolean m72955J() {
        if (!this.f79639r) {
            return false;
        }
        Assertions.m73590i(this.f79629h);
        return true;
    }

    /* JADX INFO: renamed from: K */
    private boolean m72956K() {
        if (!this.f79637p) {
            return false;
        }
        Assertions.m73590i(this.f79633l);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static void m72971o(TextureView textureView, int i3) {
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

    /* JADX INFO: renamed from: p */
    private void m72972p() {
        View view = this.f79626d;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m72973r() {
        ImageView imageView = this.f79629h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f79629h.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m72974t(int i3) {
        return i3 == 19 || i3 == 270 || i3 == 22 || i3 == 271 || i3 == 20 || i3 == 269 || i3 == 21 || i3 == 268 || i3 == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public boolean m72975u() {
        Player player = this.f79636o;
        return player != null && player.isPlayingAd() && this.f79636o.getPlayWhenReady();
    }

    /* JADX INFO: renamed from: v */
    private void m72976v(boolean z2) {
        if (!(m72975u() && this.f79647z) && m72956K()) {
            boolean z3 = this.f79633l.m72930v() && this.f79633l.getShowTimeoutMs() <= 0;
            boolean zM72979z = m72979z();
            if (z2 || z3 || zM72979z) {
                m72947B(zM72979z);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m72977x(MediaMetadata mediaMetadata) {
        byte[] bArr = mediaMetadata.f73854l;
        if (bArr == null) {
            return false;
        }
        return m72978y(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    /* JADX INFO: renamed from: y */
    private boolean m72978y(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m72983w(this.f79625c, intrinsicWidth / intrinsicHeight);
                this.f79629h.setImageDrawable(drawable);
                this.f79629h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private boolean m72979z() {
        Player player = this.f79636o;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        return this.f79646y && (playbackState == 1 || playbackState == 4 || !this.f79636o.getPlayWhenReady());
    }

    /* JADX INFO: renamed from: A */
    public void m72980A() {
        m72947B(m72979z());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f79636o;
        if (player != null && player.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM72974t = m72974t(keyEvent.getKeyCode());
        if (zM72974t && m72956K() && !this.f79633l.m72930v()) {
            m72976v(true);
            return true;
        }
        if (m72981q(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m72976v(true);
            return true;
        }
        if (zM72974t && m72956K()) {
            m72976v(true);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.p198ui.AdViewProvider
    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f79635n;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f79633l;
        if (playerControlView != null) {
            arrayList.add(new AdOverlayInfo(playerControlView, 1));
        }
        return ImmutableList.m80205u(arrayList);
    }

    @Override // com.google.android.exoplayer2.p198ui.AdViewProvider
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.m73591j(this.f79634m, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f79646y;
    }

    public boolean getControllerHideOnTouch() {
        return this.f79622A;
    }

    public int getControllerShowTimeoutMs() {
        return this.f79645x;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f79640s;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f79635n;
    }

    @Nullable
    public Player getPlayer() {
        return this.f79636o;
    }

    public int getResizeMode() {
        Assertions.m73590i(this.f79625c);
        return this.f79625c.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f79630i;
    }

    public boolean getUseArtwork() {
        return this.f79639r;
    }

    public boolean getUseController() {
        return this.f79637p;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f79627f;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m72956K() || this.f79636o == null) {
            return false;
        }
        m72976v(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        m72948C();
        return super.performClick();
    }

    /* JADX INFO: renamed from: q */
    public boolean m72981q(KeyEvent keyEvent) {
        return m72956K() && this.f79633l.m72928r(keyEvent);
    }

    /* JADX INFO: renamed from: s */
    public void m72982s() {
        PlayerControlView playerControlView = this.f79633l;
        if (playerControlView != null) {
            playerControlView.m72929s();
        }
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.AspectRatioListener aspectRatioListener) {
        Assertions.m73590i(this.f79625c);
        this.f79625c.setAspectRatioListener(aspectRatioListener);
    }

    public void setControllerAutoShow(boolean z2) {
        this.f79646y = z2;
    }

    public void setControllerHideDuringAds(boolean z2) {
        this.f79647z = z2;
    }

    public void setControllerHideOnTouch(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79622A = z2;
        m72951F();
    }

    public void setControllerShowTimeoutMs(int i3) {
        Assertions.m73590i(this.f79633l);
        this.f79645x = i3;
        if (this.f79633l.m72930v()) {
            m72980A();
        }
    }

    public void setControllerVisibilityListener(@Nullable PlayerControlView.VisibilityListener visibilityListener) {
        Assertions.m73590i(this.f79633l);
        PlayerControlView.VisibilityListener visibilityListener2 = this.f79638q;
        if (visibilityListener2 == visibilityListener) {
            return;
        }
        if (visibilityListener2 != null) {
            this.f79633l.m72931w(visibilityListener2);
        }
        this.f79638q = visibilityListener;
        if (visibilityListener != null) {
            this.f79633l.m72927p(visibilityListener);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m73588g(this.f79632k != null);
        this.f79644w = charSequence;
        m72953H();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f79640s != drawable) {
            this.f79640s = drawable;
            m72954I(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super PlaybackException> errorMessageProvider) {
        if (this.f79643v != errorMessageProvider) {
            this.f79643v = errorMessageProvider;
            m72953H();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z2) {
        if (this.f79642u != z2) {
            this.f79642u = z2;
            m72954I(false);
        }
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m73588g(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m73582a(player == null || player.mo67389t() == Looper.getMainLooper());
        Player player2 = this.f79636o;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.mo67382j(this.f79624b);
            if (player2.mo67199k(27)) {
                View view = this.f79627f;
                if (view instanceof TextureView) {
                    player2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    player2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f79630i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f79636o = player;
        if (m72956K()) {
            this.f79633l.setPlayer(player);
        }
        m72950E();
        m72953H();
        m72954I(true);
        if (player == null) {
            m72982s();
            return;
        }
        if (player.mo67199k(27)) {
            View view2 = this.f79627f;
            if (view2 instanceof TextureView) {
                player.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                player.setVideoSurfaceView((SurfaceView) view2);
            }
            m72949D();
        }
        if (this.f79630i != null && player.mo67199k(28)) {
            this.f79630i.setCues(player.mo67388s().f78805b);
        }
        player.mo67392x(this.f79624b);
        m72976v(false);
    }

    public void setRepeatToggleModes(int i3) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setRepeatToggleModes(i3);
    }

    public void setResizeMode(int i3) {
        Assertions.m73590i(this.f79625c);
        this.f79625c.setResizeMode(i3);
    }

    public void setShowBuffering(int i3) {
        if (this.f79641t != i3) {
            this.f79641t = i3;
            m72950E();
        }
    }

    public void setShowFastForwardButton(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowFastForwardButton(z2);
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowMultiWindowTimeBar(z2);
    }

    public void setShowNextButton(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowNextButton(z2);
    }

    public void setShowPreviousButton(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowPreviousButton(z2);
    }

    public void setShowRewindButton(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowRewindButton(z2);
    }

    public void setShowShuffleButton(boolean z2) {
        Assertions.m73590i(this.f79633l);
        this.f79633l.setShowShuffleButton(z2);
    }

    public void setShutterBackgroundColor(int i3) {
        View view = this.f79626d;
        if (view != null) {
            view.setBackgroundColor(i3);
        }
    }

    public void setUseArtwork(boolean z2) {
        Assertions.m73588g((z2 && this.f79629h == null) ? false : true);
        if (this.f79639r != z2) {
            this.f79639r = z2;
            m72954I(false);
        }
    }

    public void setUseController(boolean z2) {
        boolean z3 = true;
        Assertions.m73588g((z2 && this.f79633l == null) ? false : true);
        if (!z2 && !hasOnClickListeners()) {
            z3 = false;
        }
        setClickable(z3);
        if (this.f79637p == z2) {
            return;
        }
        this.f79637p = z2;
        if (m72956K()) {
            this.f79633l.setPlayer(this.f79636o);
        } else {
            PlayerControlView playerControlView = this.f79633l;
            if (playerControlView != null) {
                playerControlView.m72929s();
                this.f79633l.setPlayer(null);
            }
        }
        m72951F();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.f79627f;
        if (view instanceof SurfaceView) {
            view.setVisibility(i3);
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m72983w(AspectRatioFrameLayout aspectRatioFrameLayout, float f3) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f3);
        }
    }
}
