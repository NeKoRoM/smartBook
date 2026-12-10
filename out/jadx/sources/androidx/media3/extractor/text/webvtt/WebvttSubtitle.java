package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class WebvttSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f45212b;

    /* JADX INFO: renamed from: c */
    private final long[] f45213c;

    /* JADX INFO: renamed from: d */
    private final long[] f45214d;

    public WebvttSubtitle(List list) {
        this.f45212b = Collections.unmodifiableList(new ArrayList(list));
        this.f45213c = new long[list.size() * 2];
        for (int i3 = 0; i3 < list.size(); i3++) {
            WebvttCueInfo webvttCueInfo = (WebvttCueInfo) list.get(i3);
            int i4 = i3 * 2;
            long[] jArr = this.f45213c;
            jArr[i4] = webvttCueInfo.f45183b;
            jArr[i4 + 1] = webvttCueInfo.f45184c;
        }
        long[] jArr2 = this.f45213c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f45214d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m38257b(WebvttCueInfo webvttCueInfo, WebvttCueInfo webvttCueInfo2) {
        return Long.compare(webvttCueInfo.f45183b, webvttCueInfo2.f45183b);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List getCues(long j3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < this.f45212b.size(); i3++) {
            long[] jArr = this.f45213c;
            int i4 = i3 * 2;
            if (jArr[i4] <= j3 && j3 < jArr[i4 + 1]) {
                WebvttCueInfo webvttCueInfo = (WebvttCueInfo) this.f45212b.get(i3);
                Cue cue = webvttCueInfo.f45182a;
                if (cue.f39792g == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(cue);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: androidx.media3.extractor.text.webvtt.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttSubtitle.m38257b((WebvttCueInfo) obj, (WebvttCueInfo) obj2);
            }
        });
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList.add(((WebvttCueInfo) arrayList2.get(i5)).f45182a.m32616b().m32624h((-1) - i5, 1).m32617a());
        }
        return arrayList;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m32640a(i3 >= 0);
        Assertions.m32640a(i3 < this.f45214d.length);
        return this.f45214d[i3];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.f45214d.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM32984d = Util.m32984d(this.f45214d, j3, false, false);
        if (iM32984d < this.f45214d.length) {
            return iM32984d;
        }
        return -1;
    }
}
