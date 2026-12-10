package com.google.android.exoplayer2.text.dvb;

import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class DvbSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f79004b;

    public DvbSubtitle(List list) {
        this.f79004b = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        return this.f79004b;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return -1;
    }
}
