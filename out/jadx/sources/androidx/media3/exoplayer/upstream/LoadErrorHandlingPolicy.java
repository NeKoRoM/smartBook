package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public interface LoadErrorHandlingPolicy {

    /* JADX INFO: loaded from: classes13.dex */
    public static final class FallbackOptions {

        /* JADX INFO: renamed from: a */
        public final int f43473a;

        /* JADX INFO: renamed from: b */
        public final int f43474b;

        /* JADX INFO: renamed from: c */
        public final int f43475c;

        /* JADX INFO: renamed from: d */
        public final int f43476d;

        public FallbackOptions(int i3, int i4, int i5, int i6) {
            this.f43473a = i3;
            this.f43474b = i4;
            this.f43475c = i5;
            this.f43476d = i6;
        }

        /* JADX INFO: renamed from: a */
        public boolean m36774a(int i3) {
            if (i3 == 1) {
                if (this.f43473a - this.f43474b <= 1) {
                    return false;
                }
            } else if (this.f43475c - this.f43476d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class FallbackSelection {

        /* JADX INFO: renamed from: a */
        public final int f43477a;

        /* JADX INFO: renamed from: b */
        public final long f43478b;

        public FallbackSelection(int i3, long j3) {
            Assertions.m32640a(j3 >= 0);
            this.f43477a = i3;
            this.f43478b = j3;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FallbackType {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class LoadErrorInfo {

        /* JADX INFO: renamed from: a */
        public final LoadEventInfo f43479a;

        /* JADX INFO: renamed from: b */
        public final MediaLoadData f43480b;

        /* JADX INFO: renamed from: c */
        public final IOException f43481c;

        /* JADX INFO: renamed from: d */
        public final int f43482d;

        public LoadErrorInfo(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, int i3) {
            this.f43479a = loadEventInfo;
            this.f43480b = mediaLoadData;
            this.f43481c = iOException;
            this.f43482d = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo36769a(long j3);

    /* JADX INFO: renamed from: b */
    int mo36770b(int i3);

    /* JADX INFO: renamed from: c */
    FallbackSelection mo36771c(FallbackOptions fallbackOptions, LoadErrorInfo loadErrorInfo);

    /* JADX INFO: renamed from: d */
    long mo36772d(LoadErrorInfo loadErrorInfo);
}
