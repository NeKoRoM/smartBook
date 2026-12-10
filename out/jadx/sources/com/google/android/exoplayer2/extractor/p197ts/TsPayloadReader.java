package com.google.android.exoplayer2.extractor.p197ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface TsPayloadReader {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class DvbSubtitleInfo {

        /* JADX INFO: renamed from: a */
        public final String f76264a;

        /* JADX INFO: renamed from: b */
        public final int f76265b;

        /* JADX INFO: renamed from: c */
        public final byte[] f76266c;

        public DvbSubtitleInfo(String str, int i3, byte[] bArr) {
            this.f76264a = str;
            this.f76265b = i3;
            this.f76266c = bArr;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class EsInfo {

        /* JADX INFO: renamed from: a */
        public final int f76267a;

        /* JADX INFO: renamed from: b */
        public final String f76268b;

        /* JADX INFO: renamed from: c */
        public final List f76269c;

        /* JADX INFO: renamed from: d */
        public final byte[] f76270d;

        public EsInfo(int i3, String str, List list, byte[] bArr) {
            this.f76267a = i3;
            this.f76268b = str;
            this.f76269c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f76270d = bArr;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        TsPayloadReader mo69865a(int i3, EsInfo esInfo);

        SparseArray createInitialPayloadReaders();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class TrackIdGenerator {

        /* JADX INFO: renamed from: a */
        private final String f76271a;

        /* JADX INFO: renamed from: b */
        private final int f76272b;

        /* JADX INFO: renamed from: c */
        private final int f76273c;

        /* JADX INFO: renamed from: d */
        private int f76274d;

        /* JADX INFO: renamed from: e */
        private String f76275e;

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
            this.f76271a = str;
            this.f76272b = i4;
            this.f76273c = i5;
            this.f76274d = Integer.MIN_VALUE;
            this.f76275e = "";
        }

        /* JADX INFO: renamed from: d */
        private void m69996d() {
            if (this.f76274d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m69997a() {
            int i3 = this.f76274d;
            this.f76274d = i3 == Integer.MIN_VALUE ? this.f76272b : i3 + this.f76273c;
            this.f76275e = this.f76271a + this.f76274d;
        }

        /* JADX INFO: renamed from: b */
        public String m69998b() {
            m69996d();
            return this.f76275e;
        }

        /* JADX INFO: renamed from: c */
        public int m69999c() {
            m69996d();
            return this.f76274d;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo69935a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TrackIdGenerator trackIdGenerator);

    /* JADX INFO: renamed from: b */
    void mo69936b(ParsableByteArray parsableByteArray, int i3);

    void seek();
}
