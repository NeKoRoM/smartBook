package androidx.media3.extractor.text.ttml;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class TtmlSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final TtmlNode f45148b;

    /* JADX INFO: renamed from: c */
    private final long[] f45149c;

    /* JADX INFO: renamed from: d */
    private final Map f45150d;

    /* JADX INFO: renamed from: f */
    private final Map f45151f;

    /* JADX INFO: renamed from: g */
    private final Map f45152g;

    public TtmlSubtitle(TtmlNode ttmlNode, Map map, Map map2, Map map3) {
        this.f45148b = ttmlNode;
        this.f45151f = map2;
        this.f45152g = map3;
        this.f45150d = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f45149c = ttmlNode.m38102j();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List getCues(long j3) {
        return this.f45148b.m38101h(j3, this.f45150d, this.f45151f, this.f45152g);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i3) {
        return this.f45149c[i3];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.f45149c.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM32984d = Util.m32984d(this.f45149c, j3, false, false);
        if (iM32984d < this.f45149c.length) {
            return iM32984d;
        }
        return -1;
    }
}
