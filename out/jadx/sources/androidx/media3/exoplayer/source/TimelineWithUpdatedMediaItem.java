package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class TimelineWithUpdatedMediaItem extends ForwardingTimeline {

    /* JADX INFO: renamed from: i */
    private final MediaItem f42893i;

    public TimelineWithUpdatedMediaItem(Timeline timeline, MediaItem mediaItem) {
        super(timeline);
        this.f42893i = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    /* JADX INFO: renamed from: s */
    public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
        super.mo32289s(i3, window, j3);
        MediaItem mediaItem = this.f42893i;
        window.f39505d = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f39027c;
        window.f39504c = localConfiguration != null ? localConfiguration.f39134k : null;
        return window;
    }
}
