package androidx.media3.extractor.heif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class HeifExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44250a = new ParsableByteArray(4);

    /* JADX INFO: renamed from: b */
    private final SingleSampleExtractor f44251b = new SingleSampleExtractor(-1, -1, "image/heif");

    /* JADX INFO: renamed from: a */
    private boolean m37447a(ExtractorInput extractorInput, int i3) {
        this.f44250a.m32848Q(4);
        extractorInput.peekFully(this.f44250a.m32857e(), 0, 4);
        return this.f44250a.m32841J() == ((long) i3);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        return this.f44251b.mo35243c(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        extractorInput.advancePeekPosition(4);
        return m37447a(extractorInput, 1718909296) && m37447a(extractorInput, 1751476579);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44251b.mo35245e(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44251b.seek(j3, j4);
    }
}
