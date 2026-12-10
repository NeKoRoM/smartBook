package androidx.media3.extractor.p008ts;

import android.util.SparseArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface TsPayloadReader {

    public static final class DvbSubtitleInfo {

        /* JADX INFO: renamed from: a */
        public final String f45564a;

        /* JADX INFO: renamed from: b */
        public final int f45565b;

        /* JADX INFO: renamed from: c */
        public final byte[] f45566c;

        public DvbSubtitleInfo(String str, int i3, byte[] bArr) {
            this.f45564a = str;
            this.f45565b = i3;
            this.f45566c = bArr;
        }
    }

    public static final class EsInfo {

        /* JADX INFO: renamed from: a */
        public final int f45567a;

        /* JADX INFO: renamed from: b */
        public final String f45568b;

        /* JADX INFO: renamed from: c */
        public final List f45569c;

        /* JADX INFO: renamed from: d */
        public final byte[] f45570d;

        public EsInfo(int i3, String str, List list, byte[] bArr) {
            this.f45567a = i3;
            this.f45568b = str;
            this.f45569c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f45570d = bArr;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        TsPayloadReader mo38301a(int i3, EsInfo esInfo);

        SparseArray createInitialPayloadReaders();
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class TrackIdGenerator {

        /* JADX INFO: renamed from: a */
        private final String f45571a;

        /* JADX INFO: renamed from: b */
        private final int f45572b;

        /* JADX INFO: renamed from: c */
        private final int f45573c;

        /* JADX INFO: renamed from: d */
        private int f45574d;

        /* JADX INFO: renamed from: e */
        private String f45575e;

        public TrackIdGenerator(int i3, int i4) {
            this(Integer.MIN_VALUE, i3, i4);
        }

        public TrackIdGenerator(int i3, int i4, int i5) {
            String str;
            if (i3 != Integer.MIN_VALUE) {
                str = i3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            } else {
                str = "";
            }
            this.f45571a = str;
            this.f45572b = i4;
            this.f45573c = i5;
            this.f45574d = Integer.MIN_VALUE;
            this.f45575e = "";
        }

        /* JADX INFO: renamed from: d */
        private void m38434d() {
            if (this.f45574d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m38435a() {
            int i3 = this.f45574d;
            this.f45574d = i3 == Integer.MIN_VALUE ? this.f45572b : i3 + this.f45573c;
            this.f45575e = this.f45571a + this.f45574d;
        }

        /* JADX INFO: renamed from: b */
        public String m38436b() {
            m38434d();
            return this.f45575e;
        }

        /* JADX INFO: renamed from: c */
        public int m38437c() {
            m38434d();
            return this.f45574d;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo38373a(ParsableByteArray parsableByteArray, int i3);

    /* JADX INFO: renamed from: b */
    void mo38374b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TrackIdGenerator trackIdGenerator);

    void seek();
}
