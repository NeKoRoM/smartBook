package com.google.android.exoplayer2.text.cea;

import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class CeaSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f78945b;

    public CeaSubtitle(List list) {
        this.f78945b = list;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        return j3 >= 0 ? this.f78945b : Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m73582a(i3 == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return j3 < 0 ? 0 : -1;
    }
}
