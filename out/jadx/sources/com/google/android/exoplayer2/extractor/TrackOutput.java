package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface TrackOutput {

    /* JADX INFO: loaded from: classes12.dex */
    public static final class CryptoData {

        /* JADX INFO: renamed from: a */
        public final int f75323a;

        /* JADX INFO: renamed from: b */
        public final byte[] f75324b;

        /* JADX INFO: renamed from: c */
        public final int f75325c;

        /* JADX INFO: renamed from: d */
        public final int f75326d;

        public CryptoData(int i3, byte[] bArr, int i4, int i5) {
            this.f75323a = i3;
            this.f75324b = bArr;
            this.f75325c = i4;
            this.f75326d = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || CryptoData.class != obj.getClass()) {
                return false;
            }
            CryptoData cryptoData = (CryptoData) obj;
            return this.f75323a == cryptoData.f75323a && this.f75325c == cryptoData.f75325c && this.f75326d == cryptoData.f75326d && Arrays.equals(this.f75324b, cryptoData.f75324b);
        }

        public int hashCode() {
            return (((((this.f75323a * 31) + Arrays.hashCode(this.f75324b)) * 31) + this.f75325c) * 31) + this.f75326d;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SampleDataPart {
    }

    /* JADX INFO: renamed from: a */
    int mo69329a(DataReader dataReader, int i3, boolean z2, int i4);

    /* JADX INFO: renamed from: b */
    int mo69330b(DataReader dataReader, int i3, boolean z2);

    /* JADX INFO: renamed from: c */
    void mo69331c(ParsableByteArray parsableByteArray, int i3);

    /* JADX INFO: renamed from: d */
    void mo69332d(Format format);

    /* JADX INFO: renamed from: e */
    void mo69333e(long j3, int i3, int i4, int i5, CryptoData cryptoData);

    /* JADX INFO: renamed from: f */
    void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4);
}
