package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface SampleStream {

    /* JADX INFO: loaded from: classes14.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadDataResult {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadFlags {
    }

    /* JADX INFO: renamed from: a */
    int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3);

    boolean isReady();

    void maybeThrowError();

    int skipData(long j3);
}
