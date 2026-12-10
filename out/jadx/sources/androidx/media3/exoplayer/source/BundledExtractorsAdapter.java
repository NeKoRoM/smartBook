package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: a */
    private final ExtractorsFactory f42483a;

    /* JADX INFO: renamed from: b */
    private Extractor f42484b;

    /* JADX INFO: renamed from: c */
    private ExtractorInput f42485c;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.f42483a = extractorsFactory;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: a */
    public long mo35873a() {
        ExtractorInput extractorInput = this.f42485c;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: b */
    public void mo35874b() {
        Extractor extractor = this.f42484b;
        if (extractor == null) {
            return;
        }
        Extractor extractorMo35242b = extractor.mo35242b();
        if (extractorMo35242b instanceof Mp3Extractor) {
            ((Mp3Extractor) extractorMo35242b).m37668j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: c */
    public void mo35875c(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput) throws UnrecognizedInputFormatException {
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataReader, j3, j4);
        this.f42485c = defaultExtractorInput;
        if (this.f42484b != null) {
            return;
        }
        Extractor[] extractorArrMo36365a = this.f42483a.mo36365a(uri, map);
        if (extractorArrMo36365a.length == 1) {
            this.f42484b = extractorArrMo36365a[0];
        } else {
            for (Extractor extractor : extractorArrMo36365a) {
                try {
                    if (extractor.mo35244d(defaultExtractorInput)) {
                        this.f42484b = extractor;
                        Assertions.m32646g(true);
                        defaultExtractorInput.resetPeekPosition();
                        break;
                    } else {
                        boolean z2 = this.f42484b != null || defaultExtractorInput.getPosition() == j3;
                        Assertions.m32646g(z2);
                        defaultExtractorInput.resetPeekPosition();
                    }
                } catch (EOFException unused) {
                    if (this.f42484b != null || defaultExtractorInput.getPosition() == j3) {
                    }
                } catch (Throwable th) {
                    Assertions.m32646g(this.f42484b != null || defaultExtractorInput.getPosition() == j3);
                    defaultExtractorInput.resetPeekPosition();
                    throw th;
                }
                Assertions.m32646g(z2);
                defaultExtractorInput.resetPeekPosition();
            }
            if (this.f42484b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + Util.m32949N(extractorArrMo36365a) + ") could read the stream.", (Uri) Assertions.m32644e(uri));
            }
        }
        this.f42484b.mo35245e(extractorOutput);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: d */
    public int mo35876d(PositionHolder positionHolder) {
        return ((Extractor) Assertions.m32644e(this.f42484b)).mo35243c((ExtractorInput) Assertions.m32644e(this.f42485c), positionHolder);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public void release() {
        Extractor extractor = this.f42484b;
        if (extractor != null) {
            extractor.release();
            this.f42484b = null;
        }
        this.f42485c = null;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public void seek(long j3, long j4) {
        ((Extractor) Assertions.m32644e(this.f42484b)).seek(j3, j4);
    }
}
