package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public interface Player {

    /* JADX INFO: loaded from: classes6.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Command {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Commands implements Bundleable {

        /* JADX INFO: renamed from: c */
        public static final Commands f74018c = new Builder().m68011d();

        /* JADX INFO: renamed from: d */
        private static final String f74019d = Util.m74051q0(0);

        /* JADX INFO: renamed from: f */
        public static final Bundleable.Creator f74020f = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.m1
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Player.Commands.m68006d(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        private final FlagSet f74021b;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: b */
            private static final int[] f74022b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a */
            private final FlagSet.Builder f74023a = new FlagSet.Builder();

            /* JADX INFO: renamed from: a */
            public Builder m68008a(int i3) {
                this.f74023a.m73680a(i3);
                return this;
            }

            /* JADX INFO: renamed from: b */
            public Builder m68009b(Commands commands) {
                this.f74023a.m73681b(commands.f74021b);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public Builder m68010c(int i3, boolean z2) {
                this.f74023a.m73682c(i3, z2);
                return this;
            }

            /* JADX INFO: renamed from: d */
            public Commands m68011d() {
                return new Commands(this.f74023a.m73683d());
            }
        }

        private Commands(FlagSet flagSet) {
            this.f74021b = flagSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Commands m68006d(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f74019d);
            if (integerArrayList == null) {
                return f74018c;
            }
            Builder builder = new Builder();
            for (int i3 = 0; i3 < integerArrayList.size(); i3++) {
                builder.m68008a(integerArrayList.get(i3).intValue());
            }
            return builder.m68011d();
        }

        /* JADX INFO: renamed from: c */
        public boolean m68007c(int i3) {
            return this.f74021b.m73677a(i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Commands) {
                return this.f74021b.equals(((Commands) obj).f74021b);
            }
            return false;
        }

        public int hashCode() {
            return this.f74021b.hashCode();
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i3 = 0; i3 < this.f74021b.m73679c(); i3++) {
                arrayList.add(Integer.valueOf(this.f74021b.m73678b(i3)));
            }
            bundle.putIntegerArrayList(f74019d, arrayList);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DiscontinuityReason {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Event {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Events {

        /* JADX INFO: renamed from: a */
        private final FlagSet f74024a;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Events) {
                return this.f74024a.equals(((Events) obj).f74024a);
            }
            return false;
        }

        public int hashCode() {
            return this.f74024a.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface Listener {
        void onAudioAttributesChanged(AudioAttributes audioAttributes);

        void onAvailableCommandsChanged(Commands commands);

        void onCues(CueGroup cueGroup);

        void onCues(List list);

        void onDeviceInfoChanged(DeviceInfo deviceInfo);

        void onDeviceVolumeChanged(int i3, boolean z2);

        void onIsLoadingChanged(boolean z2);

        void onIsPlayingChanged(boolean z2);

        void onLoadingChanged(boolean z2);

        void onMaxSeekToPreviousPositionChanged(long j3);

        void onMediaItemTransition(MediaItem mediaItem, int i3);

        void onMediaMetadataChanged(MediaMetadata mediaMetadata);

        void onMetadata(Metadata metadata);

        void onPlayWhenReadyChanged(boolean z2, int i3);

        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);

        void onPlaybackStateChanged(int i3);

        void onPlaybackSuppressionReasonChanged(int i3);

        void onPlayerError(PlaybackException playbackException);

        void onPlayerErrorChanged(PlaybackException playbackException);

        void onPlayerStateChanged(boolean z2, int i3);

        void onPlaylistMetadataChanged(MediaMetadata mediaMetadata);

        void onPositionDiscontinuity(int i3);

        void onPositionDiscontinuity(PositionInfo positionInfo, PositionInfo positionInfo2, int i3);

        void onRenderedFirstFrame();

        void onRepeatModeChanged(int i3);

        void onSeekBackIncrementChanged(long j3);

        void onSeekForwardIncrementChanged(long j3);

        void onShuffleModeEnabledChanged(boolean z2);

        void onSkipSilenceEnabledChanged(boolean z2);

        void onSurfaceSizeChanged(int i3, int i4);

        void onTimelineChanged(Timeline timeline, int i3);

        void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters);

        void onTracksChanged(Tracks tracks);

        void onVideoSizeChanged(VideoSize videoSize);

        void onVolumeChanged(float f3);
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaItemTransitionReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayWhenReadyChangeReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackSuppressionReason {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class PositionInfo implements Bundleable {

        /* JADX INFO: renamed from: m */
        private static final String f74025m = Util.m74051q0(0);

        /* JADX INFO: renamed from: n */
        private static final String f74026n = Util.m74051q0(1);

        /* JADX INFO: renamed from: o */
        private static final String f74027o = Util.m74051q0(2);

        /* JADX INFO: renamed from: p */
        private static final String f74028p = Util.m74051q0(3);

        /* JADX INFO: renamed from: q */
        private static final String f74029q = Util.m74051q0(4);

        /* JADX INFO: renamed from: r */
        private static final String f74030r = Util.m74051q0(5);

        /* JADX INFO: renamed from: s */
        private static final String f74031s = Util.m74051q0(6);

        /* JADX INFO: renamed from: t */
        public static final Bundleable.Creator f74032t = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.o1
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Player.PositionInfo.m68013b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Object f74033b;

        /* JADX INFO: renamed from: c */
        public final int f74034c;

        /* JADX INFO: renamed from: d */
        public final int f74035d;

        /* JADX INFO: renamed from: f */
        public final MediaItem f74036f;

        /* JADX INFO: renamed from: g */
        public final Object f74037g;

        /* JADX INFO: renamed from: h */
        public final int f74038h;

        /* JADX INFO: renamed from: i */
        public final long f74039i;

        /* JADX INFO: renamed from: j */
        public final long f74040j;

        /* JADX INFO: renamed from: k */
        public final int f74041k;

        /* JADX INFO: renamed from: l */
        public final int f74042l;

        public PositionInfo(Object obj, int i3, MediaItem mediaItem, Object obj2, int i4, long j3, long j4, int i5, int i6) {
            this.f74033b = obj;
            this.f74034c = i3;
            this.f74035d = i3;
            this.f74036f = mediaItem;
            this.f74037g = obj2;
            this.f74038h = i4;
            this.f74039i = j3;
            this.f74040j = j4;
            this.f74041k = i5;
            this.f74042l = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static PositionInfo m68013b(Bundle bundle) {
            int i3 = bundle.getInt(f74025m, 0);
            Bundle bundle2 = bundle.getBundle(f74026n);
            return new PositionInfo(null, i3, bundle2 == null ? null : (MediaItem) MediaItem.f73659r.fromBundle(bundle2), null, bundle.getInt(f74027o, 0), bundle.getLong(f74028p, 0L), bundle.getLong(f74029q, 0L), bundle.getInt(f74030r, -1), bundle.getInt(f74031s, -1));
        }

        /* JADX INFO: renamed from: c */
        public Bundle m68014c(boolean z2, boolean z3) {
            Bundle bundle = new Bundle();
            bundle.putInt(f74025m, z3 ? this.f74035d : 0);
            MediaItem mediaItem = this.f74036f;
            if (mediaItem != null && z2) {
                bundle.putBundle(f74026n, mediaItem.toBundle());
            }
            bundle.putInt(f74027o, z3 ? this.f74038h : 0);
            bundle.putLong(f74028p, z2 ? this.f74039i : 0L);
            bundle.putLong(f74029q, z2 ? this.f74040j : 0L);
            bundle.putInt(f74030r, z2 ? this.f74041k : -1);
            bundle.putInt(f74031s, z2 ? this.f74042l : -1);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || PositionInfo.class != obj.getClass()) {
                return false;
            }
            PositionInfo positionInfo = (PositionInfo) obj;
            return this.f74035d == positionInfo.f74035d && this.f74038h == positionInfo.f74038h && this.f74039i == positionInfo.f74039i && this.f74040j == positionInfo.f74040j && this.f74041k == positionInfo.f74041k && this.f74042l == positionInfo.f74042l && Objects.m79272a(this.f74033b, positionInfo.f74033b) && Objects.m79272a(this.f74037g, positionInfo.f74037g) && Objects.m79272a(this.f74036f, positionInfo.f74036f);
        }

        public int hashCode() {
            return Objects.m79273b(this.f74033b, Integer.valueOf(this.f74035d), this.f74036f, this.f74037g, Integer.valueOf(this.f74038h), Long.valueOf(this.f74039i), Long.valueOf(this.f74040j), Integer.valueOf(this.f74041k), Integer.valueOf(this.f74042l));
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            return m68014c(true, true);
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimelineChangeReason {
    }

    /* JADX INFO: renamed from: A */
    long mo67372A();

    /* JADX INFO: renamed from: a */
    void mo67379a(int i3, int i4);

    /* JADX INFO: renamed from: b */
    void mo67380b(PlaybackParameters playbackParameters);

    /* JADX INFO: renamed from: c */
    PlaybackException mo67381c();

    void clearVideoSurfaceView(SurfaceView surfaceView);

    void clearVideoTextureView(TextureView textureView);

    /* JADX INFO: renamed from: d */
    long mo67197d();

    /* JADX INFO: renamed from: g */
    void mo67198g();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    Timeline getCurrentTimeline();

    Tracks getCurrentTracks();

    long getDuration();

    boolean getPlayWhenReady();

    PlaybackParameters getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    float getVolume();

    boolean hasNextMediaItem();

    boolean hasPreviousMediaItem();

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    boolean isPlaying();

    boolean isPlayingAd();

    /* JADX INFO: renamed from: j */
    void mo67382j(Listener listener);

    /* JADX INFO: renamed from: k */
    boolean mo67199k(int i3);

    /* JADX INFO: renamed from: l */
    TrackSelectionParameters mo67383l();

    /* JADX INFO: renamed from: m */
    long mo67384m();

    /* JADX INFO: renamed from: n */
    long mo67385n();

    /* JADX INFO: renamed from: o */
    void mo67386o(TrackSelectionParameters trackSelectionParameters);

    /* JADX INFO: renamed from: p */
    long mo67387p();

    void pause();

    void play();

    void prepare();

    /* JADX INFO: renamed from: q */
    void mo67200q();

    /* JADX INFO: renamed from: r */
    void mo67201r();

    /* JADX INFO: renamed from: s */
    CueGroup mo67388s();

    void seekTo(int i3, long j3);

    void seekTo(long j3);

    void seekToDefaultPosition();

    void setPlayWhenReady(boolean z2);

    void setRepeatMode(int i3);

    void setShuffleModeEnabled(boolean z2);

    void setVideoSurfaceView(SurfaceView surfaceView);

    void setVideoTextureView(TextureView textureView);

    void setVolume(float f3);

    void stop();

    /* JADX INFO: renamed from: t */
    Looper mo67389t();

    /* JADX INFO: renamed from: u */
    void mo67202u();

    /* JADX INFO: renamed from: v */
    Commands mo67390v();

    /* JADX INFO: renamed from: w */
    VideoSize mo67391w();

    /* JADX INFO: renamed from: x */
    void mo67392x(Listener listener);

    /* JADX INFO: renamed from: y */
    void mo67203y();

    /* JADX INFO: renamed from: z */
    MediaMetadata mo67393z();
}
