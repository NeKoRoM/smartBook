package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface SeekMap {

    /* JADX INFO: loaded from: classes3.dex */
    public static final class SeekPoints {

        /* JADX INFO: renamed from: a */
        public final SeekPoint f44085a;

        /* JADX INFO: renamed from: b */
        public final SeekPoint f44086b;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            this.f44085a = (SeekPoint) Assertions.m32644e(seekPoint);
            this.f44086b = (SeekPoint) Assertions.m32644e(seekPoint2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SeekPoints.class != obj.getClass()) {
                return false;
            }
            SeekPoints seekPoints = (SeekPoints) obj;
            return this.f44085a.equals(seekPoints.f44085a) && this.f44086b.equals(seekPoints.f44086b);
        }

        public int hashCode() {
            return (this.f44085a.hashCode() * 31) + this.f44086b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(C14170v8.i.f104246d);
            sb.append(this.f44085a);
            if (this.f44085a.equals(this.f44086b)) {
                str = "";
            } else {
                str = ", " + this.f44086b;
            }
            sb.append(str);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class Unseekable implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final long f44087a;

        /* JADX INFO: renamed from: b */
        private final SeekPoints f44088b;

        public Unseekable(long j3) {
            this(j3, 0L);
        }

        public Unseekable(long j3, long j4) {
            this.f44087a = j3;
            this.f44088b = new SeekPoints(j4 == 0 ? SeekPoint.f44089c : new SeekPoint(0L, j4));
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            return this.f44087a;
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekPoints getSeekPoints(long j3) {
            return this.f44088b;
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return false;
        }
    }

    long getDurationUs();

    SeekPoints getSeekPoints(long j3);

    boolean isSeekable();
}
