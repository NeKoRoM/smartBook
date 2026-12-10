package com.google.android.exoplayer2.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class MediaParserUtil {

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m71780a(MediaParser mediaParser, PlayerId playerId) {
            LogSessionId logSessionIdM68574a = playerId.m68574a();
            if (logSessionIdM68574a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionIdM68574a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71778a(MediaParser mediaParser, PlayerId playerId) {
        Api31.m71780a(mediaParser, playerId);
    }

    /* JADX INFO: renamed from: b */
    public static MediaFormat m71779b(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f73597n);
        int i3 = format.f73581F;
        if (i3 != -1) {
            mediaFormat.setInteger("caption-service-number", i3);
        }
        return mediaFormat;
    }
}
