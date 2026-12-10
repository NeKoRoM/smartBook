package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface TrackOutput {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class CryptoData {

        /* JADX INFO: renamed from: a */
        public final int f44101a;

        /* JADX INFO: renamed from: b */
        public final byte[] f44102b;

        /* JADX INFO: renamed from: c */
        public final int f44103c;

        /* JADX INFO: renamed from: d */
        public final int f44104d;

        public CryptoData(int i3, byte[] bArr, int i4, int i5) {
            this.f44101a = i3;
            this.f44102b = bArr;
            this.f44103c = i4;
            this.f44104d = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || CryptoData.class != obj.getClass()) {
                return false;
            }
            CryptoData cryptoData = (CryptoData) obj;
            return this.f44101a == cryptoData.f44101a && this.f44103c == cryptoData.f44103c && this.f44104d == cryptoData.f44104d && Arrays.equals(this.f44102b, cryptoData.f44102b);
        }

        public int hashCode() {
            return (((((this.f44101a * 31) + Arrays.hashCode(this.f44102b)) * 31) + this.f44103c) * 31) + this.f44104d;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SampleDataPart {
    }

    /* JADX INFO: renamed from: a */
    void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4);

    /* JADX INFO: renamed from: b */
    void mo35221b(ParsableByteArray parsableByteArray, int i3);

    /* JADX INFO: renamed from: c */
    int mo35222c(DataReader dataReader, int i3, boolean z2, int i4);

    /* JADX INFO: renamed from: d */
    void mo35223d(Format format);

    /* JADX INFO: renamed from: e */
    int mo35224e(DataReader dataReader, int i3, boolean z2);

    /* JADX INFO: renamed from: f */
    void mo35225f(long j3, int i3, int i4, int i5, CryptoData cryptoData);
}
