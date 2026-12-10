package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface LoadErrorHandlingPolicy {

    /* JADX INFO: loaded from: classes5.dex */
    public static final class FallbackOptions {

        /* JADX INFO: renamed from: a */
        public final int f80138a;

        /* JADX INFO: renamed from: b */
        public final int f80139b;

        /* JADX INFO: renamed from: c */
        public final int f80140c;

        /* JADX INFO: renamed from: d */
        public final int f80141d;

        public FallbackOptions(int i3, int i4, int i5, int i6) {
            this.f80138a = i3;
            this.f80139b = i4;
            this.f80140c = i5;
            this.f80141d = i6;
        }

        /* JADX INFO: renamed from: a */
        public boolean m73357a(int i3) {
            if (i3 == 1) {
                if (this.f80138a - this.f80139b <= 1) {
                    return false;
                }
            } else if (this.f80140c - this.f80141d <= 1) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class FallbackSelection {

        /* JADX INFO: renamed from: a */
        public final int f80142a;

        /* JADX INFO: renamed from: b */
        public final long f80143b;

        public FallbackSelection(int i3, long j3) {
            Assertions.m73582a(j3 >= 0);
            this.f80142a = i3;
            this.f80143b = j3;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FallbackType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class LoadErrorInfo {

        /* JADX INFO: renamed from: a */
        public final LoadEventInfo f80144a;

        /* JADX INFO: renamed from: b */
        public final MediaLoadData f80145b;

        /* JADX INFO: renamed from: c */
        public final IOException f80146c;

        /* JADX INFO: renamed from: d */
        public final int f80147d;

        public LoadErrorInfo(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, int i3) {
            this.f80144a = loadEventInfo;
            this.f80145b = mediaLoadData;
            this.f80146c = iOException;
            this.f80147d = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo73340a(long j3);

    /* JADX INFO: renamed from: b */
    int mo73341b(int i3);

    /* JADX INFO: renamed from: c */
    long mo73342c(LoadErrorInfo loadErrorInfo);

    /* JADX INFO: renamed from: d */
    FallbackSelection mo73343d(FallbackOptions fallbackOptions, LoadErrorInfo loadErrorInfo);
}
