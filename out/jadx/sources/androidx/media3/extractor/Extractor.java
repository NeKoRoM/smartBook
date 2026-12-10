package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface Extractor {

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadResult {
    }

    /* JADX INFO: renamed from: b */
    Extractor mo35242b();

    /* JADX INFO: renamed from: c */
    int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder);

    /* JADX INFO: renamed from: d */
    boolean mo35244d(ExtractorInput extractorInput);

    /* JADX INFO: renamed from: e */
    void mo35245e(ExtractorOutput extractorOutput);

    void release();

    void seek(long j3, long j4);
}
