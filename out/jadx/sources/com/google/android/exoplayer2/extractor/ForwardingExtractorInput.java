package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public class ForwardingExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: a */
    private final ExtractorInput f75306a;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.f75306a = extractorInput;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* JADX INFO: renamed from: a */
    public int mo69317a(byte[] bArr, int i3, int i4) {
        return this.f75306a.mo69317a(bArr, i3, i4);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int i3) {
        this.f75306a.advancePeekPosition(i3);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int i3, boolean z2) {
        return this.f75306a.advancePeekPosition(i3, z2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.f75306a.getLength();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.f75306a.getPeekPosition();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.f75306a.getPosition();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i3, int i4) {
        this.f75306a.peekFully(bArr, i3, i4);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) {
        return this.f75306a.peekFully(bArr, i3, i4, z2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return this.f75306a.read(bArr, i3, i4);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i3, int i4) {
        this.f75306a.readFully(bArr, i3, i4);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i3, int i4, boolean z2) {
        return this.f75306a.readFully(bArr, i3, i4, z2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.f75306a.resetPeekPosition();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int skip(int i3) {
        return this.f75306a.skip(i3);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void skipFully(int i3) {
        this.f75306a.skipFully(i3);
    }
}
