package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.p198ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface AdsLoader {

    public interface EventListener {
        /* JADX INFO: renamed from: a */
        void mo71077a(AdPlaybackState adPlaybackState);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Provider {
        /* JADX INFO: renamed from: a */
        AdsLoader m71078a(MediaItem.AdsConfiguration adsConfiguration);
    }

    void handlePrepareComplete(AdsMediaSource adsMediaSource, int i3, int i4);

    void handlePrepareError(AdsMediaSource adsMediaSource, int i3, int i4, IOException iOException);

    void setSupportedContentTypes(int... iArr);

    void start(AdsMediaSource adsMediaSource, DataSpec dataSpec, Object obj, AdViewProvider adViewProvider, EventListener eventListener);

    void stop(AdsMediaSource adsMediaSource, EventListener eventListener);
}
