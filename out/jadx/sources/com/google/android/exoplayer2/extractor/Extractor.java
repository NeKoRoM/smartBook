package com.google.android.exoplayer2.extractor;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface Extractor {

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadResult {
    }

    /* JADX INFO: renamed from: c */
    void mo69335c(ExtractorOutput extractorOutput);

    /* JADX INFO: renamed from: d */
    boolean mo69336d(ExtractorInput extractorInput);

    /* JADX INFO: renamed from: e */
    int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder);

    void release();

    void seek(long j3, long j4);
}
