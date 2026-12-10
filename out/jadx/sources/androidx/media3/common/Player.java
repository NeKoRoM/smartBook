package androidx.media3.common;

import android.os.Bundle;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface Player {

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Command {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Commands implements Bundleable {

        /* JADX INFO: renamed from: c */
        public static final Commands f39302c = new Builder().m32157e();

        /* JADX INFO: renamed from: d */
        private static final String f39303d = Util.m33029t0(0);

        /* JADX INFO: renamed from: f */
        public static final Bundleable.Creator f39304f = new Bundleable.Creator() { // from class: androidx.media3.common.b0
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Player.Commands.m32151d(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        private final FlagSet f39305b;

        /* JADX INFO: loaded from: classes.dex */
        @UnstableApi
        public static final class Builder {

            /* JADX INFO: renamed from: b */
            private static final int[] f39306b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a */
            private final FlagSet.Builder f39307a = new FlagSet.Builder();

            /* JADX INFO: renamed from: a */
            public Builder m32153a(int i3) {
                this.f39307a.m31833a(i3);
                return this;
            }

            /* JADX INFO: renamed from: b */
            public Builder m32154b(Commands commands) {
                this.f39307a.m31834b(commands.f39305b);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public Builder m32155c(int... iArr) {
                this.f39307a.m31835c(iArr);
                return this;
            }

            /* JADX INFO: renamed from: d */
            public Builder m32156d(int i3, boolean z2) {
                this.f39307a.m31836d(i3, z2);
                return this;
            }

            /* JADX INFO: renamed from: e */
            public Commands m32157e() {
                return new Commands(this.f39307a.m31837e());
            }
        }

        private Commands(FlagSet flagSet) {
            this.f39305b = flagSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Commands m32151d(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f39303d);
            if (integerArrayList == null) {
                return f39302c;
            }
            Builder builder = new Builder();
            for (int i3 = 0; i3 < integerArrayList.size(); i3++) {
                builder.m32153a(integerArrayList.get(i3).intValue());
            }
            return builder.m32157e();
        }

        /* JADX INFO: renamed from: c */
        public boolean m32152c(int i3) {
            return this.f39305b.m31830a(i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Commands) {
                return this.f39305b.equals(((Commands) obj).f39305b);
            }
            return false;
        }

        public int hashCode() {
            return this.f39305b.hashCode();
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i3 = 0; i3 < this.f39305b.m31832c(); i3++) {
                arrayList.add(Integer.valueOf(this.f39305b.m31831b(i3)));
            }
            bundle.putIntegerArrayList(f39303d, arrayList);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DiscontinuityReason {
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Event {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Events {

        /* JADX INFO: renamed from: a */
        private final FlagSet f39308a;

        public Events(FlagSet flagSet) {
            this.f39308a = flagSet;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Events) {
                return this.f39308a.equals(((Events) obj).f39308a);
            }
            return false;
        }

        public int hashCode() {
            return this.f39308a.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface Listener {
        void onAudioAttributesChanged(AudioAttributes audioAttributes);

        void onAvailableCommandsChanged(Commands commands);

        void onCues(CueGroup cueGroup);

        void onCues(List list);

        void onDeviceInfoChanged(DeviceInfo deviceInfo);

        void onDeviceVolumeChanged(int i3, boolean z2);

        void onEvents(Player player, Events events);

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

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaItemTransitionReason {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayWhenReadyChangeReason {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackSuppressionReason {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class PositionInfo implements Bundleable {

        /* JADX INFO: renamed from: m */
        static final String f39309m = Util.m33029t0(0);

        /* JADX INFO: renamed from: n */
        private static final String f39310n = Util.m33029t0(1);

        /* JADX INFO: renamed from: o */
        static final String f39311o = Util.m33029t0(2);

        /* JADX INFO: renamed from: p */
        static final String f39312p = Util.m33029t0(3);

        /* JADX INFO: renamed from: q */
        static final String f39313q = Util.m33029t0(4);

        /* JADX INFO: renamed from: r */
        private static final String f39314r = Util.m33029t0(5);

        /* JADX INFO: renamed from: s */
        private static final String f39315s = Util.m33029t0(6);

        /* JADX INFO: renamed from: t */
        public static final Bundleable.Creator f39316t = new Bundleable.Creator() { // from class: androidx.media3.common.d0
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Player.PositionInfo.m32159c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Object f39317b;

        /* JADX INFO: renamed from: c */
        public final int f39318c;

        /* JADX INFO: renamed from: d */
        public final int f39319d;

        /* JADX INFO: renamed from: f */
        public final MediaItem f39320f;

        /* JADX INFO: renamed from: g */
        public final Object f39321g;

        /* JADX INFO: renamed from: h */
        public final int f39322h;

        /* JADX INFO: renamed from: i */
        public final long f39323i;

        /* JADX INFO: renamed from: j */
        public final long f39324j;

        /* JADX INFO: renamed from: k */
        public final int f39325k;

        /* JADX INFO: renamed from: l */
        public final int f39326l;

        public PositionInfo(Object obj, int i3, MediaItem mediaItem, Object obj2, int i4, long j3, long j4, int i5, int i6) {
            this.f39317b = obj;
            this.f39318c = i3;
            this.f39319d = i3;
            this.f39320f = mediaItem;
            this.f39321g = obj2;
            this.f39322h = i4;
            this.f39323i = j3;
            this.f39324j = j4;
            this.f39325k = i5;
            this.f39326l = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static PositionInfo m32159c(Bundle bundle) {
            int i3 = bundle.getInt(f39309m, 0);
            Bundle bundle2 = bundle.getBundle(f39310n);
            return new PositionInfo(null, i3, bundle2 == null ? null : (MediaItem) MediaItem.f39025r.fromBundle(bundle2), null, bundle.getInt(f39311o, 0), bundle.getLong(f39312p, 0L), bundle.getLong(f39313q, 0L), bundle.getInt(f39314r, -1), bundle.getInt(f39315s, -1));
        }

        /* JADX INFO: renamed from: b */
        public boolean m32160b(PositionInfo positionInfo) {
            return this.f39319d == positionInfo.f39319d && this.f39322h == positionInfo.f39322h && this.f39323i == positionInfo.f39323i && this.f39324j == positionInfo.f39324j && this.f39325k == positionInfo.f39325k && this.f39326l == positionInfo.f39326l && Objects.m79272a(this.f39320f, positionInfo.f39320f);
        }

        /* JADX INFO: renamed from: d */
        public Bundle m32161d(int i3) {
            Bundle bundle = new Bundle();
            if (i3 < 3 || this.f39319d != 0) {
                bundle.putInt(f39309m, this.f39319d);
            }
            MediaItem mediaItem = this.f39320f;
            if (mediaItem != null) {
                bundle.putBundle(f39310n, mediaItem.toBundle());
            }
            if (i3 < 3 || this.f39322h != 0) {
                bundle.putInt(f39311o, this.f39322h);
            }
            if (i3 < 3 || this.f39323i != 0) {
                bundle.putLong(f39312p, this.f39323i);
            }
            if (i3 < 3 || this.f39324j != 0) {
                bundle.putLong(f39313q, this.f39324j);
            }
            int i4 = this.f39325k;
            if (i4 != -1) {
                bundle.putInt(f39314r, i4);
            }
            int i5 = this.f39326l;
            if (i5 != -1) {
                bundle.putInt(f39315s, i5);
            }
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
            return m32160b(positionInfo) && Objects.m79272a(this.f39317b, positionInfo.f39317b) && Objects.m79272a(this.f39321g, positionInfo.f39321g);
        }

        public int hashCode() {
            return Objects.m79273b(this.f39317b, Integer.valueOf(this.f39319d), this.f39320f, this.f39321g, Integer.valueOf(this.f39322h), Long.valueOf(this.f39323i), Long.valueOf(this.f39324j), Integer.valueOf(this.f39325k), Integer.valueOf(this.f39326l));
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            return m32161d(Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimelineChangeReason {
    }

    /* JADX INFO: renamed from: a */
    void mo32148a(int i3, int i4);

    /* JADX INFO: renamed from: c */
    PlaybackException mo31917c();

    /* JADX INFO: renamed from: d */
    long mo31776d();

    /* JADX INFO: renamed from: g */
    void mo31777g();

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

    /* JADX INFO: renamed from: k */
    void mo31918k(Listener listener);

    /* JADX INFO: renamed from: l */
    void mo31919l(Listener listener);

    void prepare();

    void release();

    void seekTo(long j3);

    void setPlayWhenReady(boolean z2);

    void setVideoSurfaceView(SurfaceView surfaceView);

    void setVideoTextureView(TextureView textureView);

    void setVolume(float f3);

    void stop();
}
