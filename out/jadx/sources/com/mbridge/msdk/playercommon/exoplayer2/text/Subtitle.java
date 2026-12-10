package com.mbridge.msdk.playercommon.exoplayer2.text;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface Subtitle {
    List<Cue> getCues(long j3);

    long getEventTime(int i3);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j3);
}
