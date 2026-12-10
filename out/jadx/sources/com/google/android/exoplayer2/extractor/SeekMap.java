package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface SeekMap {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SeekPoints {

        /* JADX INFO: renamed from: a */
        public final SeekPoint f75316a;

        /* JADX INFO: renamed from: b */
        public final SeekPoint f75317b;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            this.f75316a = (SeekPoint) Assertions.m73586e(seekPoint);
            this.f75317b = (SeekPoint) Assertions.m73586e(seekPoint2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SeekPoints.class != obj.getClass()) {
                return false;
            }
            SeekPoints seekPoints = (SeekPoints) obj;
            return this.f75316a.equals(seekPoints.f75316a) && this.f75317b.equals(seekPoints.f75317b);
        }

        public int hashCode() {
            return (this.f75316a.hashCode() * 31) + this.f75317b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(C14170v8.i.f104246d);
            sb.append(this.f75316a);
            if (this.f75316a.equals(this.f75317b)) {
                str = "";
            } else {
                str = ", " + this.f75317b;
            }
            sb.append(str);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Unseekable implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final long f75318a;

        /* JADX INFO: renamed from: b */
        private final SeekPoints f75319b;

        public Unseekable(long j3) {
            this(j3, 0L);
        }

        public Unseekable(long j3, long j4) {
            this.f75318a = j3;
            this.f75319b = new SeekPoints(j4 == 0 ? SeekPoint.f75320c : new SeekPoint(0L, j4));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return this.f75318a;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekPoints getSeekPoints(long j3) {
            return this.f75319b;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return false;
        }
    }

    long getDurationUs();

    SeekPoints getSeekPoints(long j3);

    boolean isSeekable();
}
