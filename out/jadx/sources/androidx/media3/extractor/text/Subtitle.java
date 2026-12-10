package androidx.media3.extractor.text;

import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface Subtitle {
    List getCues(long j3);

    long getEventTime(int i3);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j3);
}
