package com.google.android.exoplayer2.text;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface Subtitle {
    List getCues(long j3);

    long getEventTime(int i3);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j3);
}
