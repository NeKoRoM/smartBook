package androidx.media3.exoplayer.text;

import androidx.media3.extractor.text.CuesWithTiming;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes14.dex */
interface CuesResolver {
    /* JADX INFO: renamed from: a */
    ImmutableList mo36419a(long j3);

    /* JADX INFO: renamed from: b */
    long mo36420b(long j3);

    /* JADX INFO: renamed from: c */
    void mo36421c(long j3);

    void clear();

    /* JADX INFO: renamed from: d */
    boolean mo36422d(CuesWithTiming cuesWithTiming, long j3);

    /* JADX INFO: renamed from: e */
    long mo36423e(long j3);
}
