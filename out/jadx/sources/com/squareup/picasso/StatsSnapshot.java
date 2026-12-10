package com.squareup.picasso;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes8.dex */
public class StatsSnapshot {

    /* JADX INFO: renamed from: a */
    public final int f131153a;

    /* JADX INFO: renamed from: b */
    public final int f131154b;

    /* JADX INFO: renamed from: c */
    public final long f131155c;

    /* JADX INFO: renamed from: d */
    public final long f131156d;

    /* JADX INFO: renamed from: e */
    public final long f131157e;

    /* JADX INFO: renamed from: f */
    public final long f131158f;

    /* JADX INFO: renamed from: g */
    public final long f131159g;

    /* JADX INFO: renamed from: h */
    public final long f131160h;

    /* JADX INFO: renamed from: i */
    public final long f131161i;

    /* JADX INFO: renamed from: j */
    public final long f131162j;

    /* JADX INFO: renamed from: k */
    public final int f131163k;

    /* JADX INFO: renamed from: l */
    public final int f131164l;

    /* JADX INFO: renamed from: m */
    public final int f131165m;

    /* JADX INFO: renamed from: n */
    public final long f131166n;

    public StatsSnapshot(int i3, int i4, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, int i5, int i6, int i7, long j11) {
        this.f131153a = i3;
        this.f131154b = i4;
        this.f131155c = j3;
        this.f131156d = j4;
        this.f131157e = j5;
        this.f131158f = j6;
        this.f131159g = j7;
        this.f131160h = j8;
        this.f131161i = j9;
        this.f131162j = j10;
        this.f131163k = i5;
        this.f131164l = i6;
        this.f131165m = i7;
        this.f131166n = j11;
    }

    /* JADX INFO: renamed from: a */
    public void m119663a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f131153a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f131154b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f131154b / this.f131153a) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f131155c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f131156d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f131163k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f131157e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f131160h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f131164l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f131158f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f131165m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f131159g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f131161i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f131162j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f131153a + ", size=" + this.f131154b + ", cacheHits=" + this.f131155c + ", cacheMisses=" + this.f131156d + ", downloadCount=" + this.f131163k + ", totalDownloadSize=" + this.f131157e + ", averageDownloadSize=" + this.f131160h + ", totalOriginalBitmapSize=" + this.f131158f + ", totalTransformedBitmapSize=" + this.f131159g + ", averageOriginalBitmapSize=" + this.f131161i + ", averageTransformedBitmapSize=" + this.f131162j + ", originalBitmapCount=" + this.f131164l + ", transformedBitmapCount=" + this.f131165m + ", timeStamp=" + this.f131166n + '}';
    }
}
