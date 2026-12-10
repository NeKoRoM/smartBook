package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface SampleStream {

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadDataResult {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadFlags {
    }

    /* JADX INFO: renamed from: a */
    int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3);

    boolean isReady();

    void maybeThrowError();

    int skipData(long j3);
}
