package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class SsaSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f79062b;

    /* JADX INFO: renamed from: c */
    private final List f79063c;

    public SsaSubtitle(List list, List list2) {
        this.f79062b = list;
        this.f79063c = list2;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        int iM74027g = Util.m74027g(this.f79063c, Long.valueOf(j3), true, false);
        return iM74027g == -1 ? Collections.emptyList() : (List) this.f79062b.get(iM74027g);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m73582a(i3 >= 0);
        Assertions.m73582a(i3 < this.f79063c.size());
        return ((Long) this.f79063c.get(i3)).longValue();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f79063c.size();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM74018d = Util.m74018d(this.f79063c, Long.valueOf(j3), false, false);
        if (iM74018d < this.f79063c.size()) {
            return iM74018d;
        }
        return -1;
    }
}
