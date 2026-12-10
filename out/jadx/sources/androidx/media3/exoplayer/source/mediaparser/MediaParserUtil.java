package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class MediaParserUtil {

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m36374a(MediaParser mediaParser, PlayerId playerId) {
            LogSessionId logSessionIdM34397a = playerId.m34397a();
            if (logSessionIdM34397a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionIdM34397a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m36372a(MediaParser mediaParser, PlayerId playerId) {
        Api31.m36374a(mediaParser, playerId);
    }

    /* JADX INFO: renamed from: b */
    public static MediaFormat m36373b(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f38947n);
        int i3 = format.f38930F;
        if (i3 != -1) {
            mediaFormat.setInteger("caption-service-number", i3);
        }
        return mediaFormat;
    }
}
