package androidx.media3.extractor.webp;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class WebpExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45622a = new ParsableByteArray(4);

    /* JADX INFO: renamed from: b */
    private final SingleSampleExtractor f45623b = new SingleSampleExtractor(-1, -1, "image/webp");

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        return this.f45623b.mo35243c(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        this.f45622a.m32848Q(4);
        extractorInput.peekFully(this.f45622a.m32857e(), 0, 4);
        if (this.f45622a.m32841J() != 1380533830) {
            return false;
        }
        extractorInput.advancePeekPosition(4);
        this.f45622a.m32848Q(4);
        extractorInput.peekFully(this.f45622a.m32857e(), 0, 4);
        return this.f45622a.m32841J() == 1464156752;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45623b.mo35245e(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f45623b.seek(j3, j4);
    }
}
