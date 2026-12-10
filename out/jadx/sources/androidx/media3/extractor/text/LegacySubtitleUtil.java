package androidx.media3.extractor.text;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class LegacySubtitleUtil {
    /* JADX INFO: renamed from: a */
    private static int m37897a(Subtitle subtitle, SubtitleParser.OutputOptions outputOptions) {
        long j3 = outputOptions.f44851a;
        if (j3 == C16907C.TIME_UNSET) {
            return 0;
        }
        int nextEventTimeIndex = subtitle.getNextEventTimeIndex(j3);
        if (nextEventTimeIndex == -1) {
            return subtitle.getEventTimeCount();
        }
        return (nextEventTimeIndex <= 0 || subtitle.getEventTime(nextEventTimeIndex + (-1)) != outputOptions.f44851a) ? nextEventTimeIndex : nextEventTimeIndex - 1;
    }

    /* JADX INFO: renamed from: b */
    private static void m37898b(Subtitle subtitle, int i3, Consumer consumer) {
        long eventTime = subtitle.getEventTime(i3);
        List cues = subtitle.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i3 == subtitle.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        consumer.accept(new CuesWithTiming(cues, eventTime, subtitle.getEventTime(i3 + 1) - subtitle.getEventTime(i3)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX INFO: renamed from: c */
    public static void m37899c(Subtitle subtitle, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        boolean z2;
        int iM37897a = m37897a(subtitle, outputOptions);
        long j3 = outputOptions.f44851a;
        if (j3 != C16907C.TIME_UNSET) {
            List cues = subtitle.getCues(j3);
            long eventTime = subtitle.getEventTime(iM37897a);
            if (cues.isEmpty() || iM37897a >= subtitle.getEventTimeCount()) {
                z2 = false;
            } else {
                long j4 = outputOptions.f44851a;
                if (j4 < eventTime) {
                    consumer.accept(new CuesWithTiming(cues, j4, eventTime - j4));
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        for (int i3 = iM37897a; i3 < subtitle.getEventTimeCount(); i3++) {
            m37898b(subtitle, i3, consumer);
        }
        if (outputOptions.f44852b) {
            if (z2) {
                iM37897a--;
            }
            for (int i4 = 0; i4 < iM37897a; i4++) {
                m37898b(subtitle, i4, consumer);
            }
            if (z2) {
                consumer.accept(new CuesWithTiming(subtitle.getCues(outputOptions.f44851a), subtitle.getEventTime(iM37897a), outputOptions.f44851a - subtitle.getEventTime(iM37897a)));
            }
        }
    }
}
