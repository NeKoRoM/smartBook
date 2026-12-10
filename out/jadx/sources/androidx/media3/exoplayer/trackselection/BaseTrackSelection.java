package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.chunk.Chunk;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public abstract class BaseTrackSelection implements ExoTrackSelection {

    /* JADX INFO: renamed from: a */
    protected final TrackGroup f43189a;

    /* JADX INFO: renamed from: b */
    protected final int f43190b;

    /* JADX INFO: renamed from: c */
    protected final int[] f43191c;

    /* JADX INFO: renamed from: d */
    private final int f43192d;

    /* JADX INFO: renamed from: e */
    private final Format[] f43193e;

    /* JADX INFO: renamed from: f */
    private final long[] f43194f;

    /* JADX INFO: renamed from: g */
    private int f43195g;

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    public BaseTrackSelection(TrackGroup trackGroup, int[] iArr, int i3) {
        int i4 = 0;
        Assertions.m32646g(iArr.length > 0);
        this.f43192d = i3;
        this.f43189a = (TrackGroup) Assertions.m32644e(trackGroup);
        int length = iArr.length;
        this.f43190b = length;
        this.f43193e = new Format[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.f43193e[i5] = trackGroup.m32404c(iArr[i5]);
        }
        Arrays.sort(this.f43193e, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseTrackSelection.m36464k((Format) obj, (Format) obj2);
            }
        });
        this.f43191c = new int[this.f43190b];
        while (true) {
            int i6 = this.f43190b;
            if (i4 >= i6) {
                this.f43194f = new long[i6];
                return;
            } else {
                this.f43191c[i4] = trackGroup.m32405d(this.f43193e[i4]);
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m36464k(Format format, Format format2) {
        return format2.f38943j - format.f38943j;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: a */
    public /* synthetic */ long mo36044a() {
        return AbstractC3015v.m36657a(this);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: b */
    public boolean mo36045b(int i3, long j3) {
        return this.f43194f[i3] > j3;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: c */
    public boolean mo36046c(int i3, long j3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zMo36045b = mo36045b(i3, jElapsedRealtime);
        int i4 = 0;
        while (i4 < this.f43190b && !zMo36045b) {
            zMo36045b = (i4 == i3 || mo36045b(i4, jElapsedRealtime)) ? false : true;
            i4++;
        }
        if (!zMo36045b) {
            return false;
        }
        long[] jArr = this.f43194f;
        jArr[i3] = Math.max(jArr[i3], Util.m32978b(jElapsedRealtime, j3, Long.MAX_VALUE));
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo36047d() {
        AbstractC3015v.m36658b(this);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void disable() {
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo36048e() {
        AbstractC3015v.m36660d(this);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void enable() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection baseTrackSelection = (BaseTrackSelection) obj;
        return this.f43189a.equals(baseTrackSelection.f43189a) && Arrays.equals(this.f43191c, baseTrackSelection.f43191c);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j3, List list) {
        return list.size();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo36049f(boolean z2) {
        AbstractC3015v.m36659c(this, z2);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: g */
    public /* synthetic */ boolean mo36050g(long j3, Chunk chunk, List list) {
        return AbstractC3015v.m36661e(this, j3, chunk, list);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final Format getFormat(int i3) {
        return this.f43193e[i3];
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int getIndexInTrackGroup(int i3) {
        return this.f43191c[i3];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final Format getSelectedFormat() {
        return this.f43193e[getSelectedIndex()];
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int getSelectedIndexInTrackGroup() {
        return this.f43191c[getSelectedIndex()];
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final TrackGroup getTrackGroup() {
        return this.f43189a;
    }

    public int hashCode() {
        if (this.f43195g == 0) {
            this.f43195g = (System.identityHashCode(this.f43189a) * 31) + Arrays.hashCode(this.f43191c);
        }
        return this.f43195g;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int indexOf(int i3) {
        for (int i4 = 0; i4 < this.f43190b; i4++) {
            if (this.f43191c[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m36465j(Format format) {
        for (int i3 = 0; i3 < this.f43190b; i3++) {
            if (this.f43193e[i3] == format) {
                return i3;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelection
    public final int length() {
        return this.f43191c.length;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void onPlaybackSpeed(float f3) {
    }
}
