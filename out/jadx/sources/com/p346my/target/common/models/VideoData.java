package com.p346my.target.common.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.p346my.target.AbstractC17774e5;
import com.p346my.target.AbstractC17864ja;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class VideoData extends AbstractC17774e5 {
    public static final String M3U8 = ".m3u8";
    private int bitrate;
    private final boolean cacheable;

    private VideoData(@NonNull String str, int i3, int i4) {
        super(str);
        this.width = i3;
        this.height = i4;
        this.cacheable = !this.url.endsWith(M3U8);
    }

    @Nullable
    public static VideoData chooseBest(@NonNull List<VideoData> list, int i3) {
        VideoData videoData = null;
        int i4 = 0;
        for (VideoData videoData2 : list) {
            int height = videoData2.getHeight();
            if (videoData == null || ((height <= i3 && i4 > i3) || ((height <= i3 && height > i4) || (height > i3 && height < i4)))) {
                videoData = videoData2;
                i4 = height;
            }
        }
        AbstractC17864ja.m117087a("VideoData: Accepted videoData quality = " + i4 + TtmlNode.TAG_P);
        return videoData;
    }

    @NonNull
    public static VideoData newVideoData(@NonNull String str, int i3, int i4) {
        return new VideoData(str, i3, i4);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public boolean isCacheable() {
        return this.cacheable;
    }

    public void setBitrate(int i3) {
        this.bitrate = i3;
    }
}
