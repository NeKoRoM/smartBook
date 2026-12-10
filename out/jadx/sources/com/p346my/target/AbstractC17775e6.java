package com.p346my.target;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.hls.DefaultHlsDataSourceFactory;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;

/* JADX INFO: renamed from: com.my.target.e6 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17775e6 {
    /* JADX INFO: renamed from: a */
    public static MediaSource m116721a(Uri uri, Context context) {
        DefaultDataSource.Factory factory = new DefaultDataSource.Factory(context, new DefaultHttpDataSource.Factory().m33162b(Util.m33015n0(context, "myTarget")));
        return Util.m33021p0(uri) == 2 ? new HlsMediaSource.Factory(new DefaultHlsDataSourceFactory(factory)).mo35154d(MediaItem.m31926d(uri)) : new ProgressiveMediaSource.Factory(factory).mo35154d(MediaItem.m31926d(uri));
    }
}
