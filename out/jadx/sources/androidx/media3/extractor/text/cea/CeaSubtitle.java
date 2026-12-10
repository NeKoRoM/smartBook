package androidx.media3.extractor.text.cea;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class CeaSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f44966b;

    public CeaSubtitle(List list) {
        this.f44966b = list;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List getCues(long j3) {
        return j3 >= 0 ? this.f44966b : Collections.emptyList();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m32640a(i3 == 0);
        return 0L;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return j3 < 0 ? 0 : -1;
    }
}
