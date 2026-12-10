package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public class ForwardingExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: a */
    private final ExtractorInput f44049a;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.f44049a = extractorInput;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: a */
    public int mo37236a(byte[] bArr, int i3, int i4) {
        return this.f44049a.mo37236a(bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i3) {
        this.f44049a.advancePeekPosition(i3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int i3, boolean z2) {
        return this.f44049a.advancePeekPosition(i3, z2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.f44049a.getLength();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.f44049a.getPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.f44049a.getPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i3, int i4) {
        this.f44049a.peekFully(bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) {
        return this.f44049a.peekFully(bArr, i3, i4, z2);
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return this.f44049a.read(bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i3, int i4) {
        this.f44049a.readFully(bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i3, int i4, boolean z2) {
        return this.f44049a.readFully(bArr, i3, i4, z2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.f44049a.resetPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int i3) {
        return this.f44049a.skip(i3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i3) {
        this.f44049a.skipFully(i3);
    }
}
