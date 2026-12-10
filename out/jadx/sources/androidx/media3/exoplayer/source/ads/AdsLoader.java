package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface AdsLoader {

    @UnstableApi
    public interface EventListener {
        /* JADX INFO: renamed from: a */
        void mo36228a(AdPlaybackState adPlaybackState);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface Provider {
        /* JADX INFO: renamed from: a */
        AdsLoader m36229a(MediaItem.AdsConfiguration adsConfiguration);
    }

    void handlePrepareComplete(AdsMediaSource adsMediaSource, int i3, int i4);

    void handlePrepareError(AdsMediaSource adsMediaSource, int i3, int i4, IOException iOException);

    void setSupportedContentTypes(int... iArr);

    void start(AdsMediaSource adsMediaSource, DataSpec dataSpec, Object obj, AdViewProvider adViewProvider, EventListener eventListener);

    void stop(AdsMediaSource adsMediaSource, EventListener eventListener);
}
