package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Id3Peeker {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75310a = new ParsableByteArray(10);

    /* JADX INFO: renamed from: a */
    public Metadata m69378a(ExtractorInput extractorInput, Id3Decoder.FramePredicate framePredicate) {
        Metadata metadataM70345e = null;
        int i3 = 0;
        while (true) {
            try {
                extractorInput.peekFully(this.f75310a.m73858e(), 0, 10);
                this.f75310a.m73853U(0);
                if (this.f75310a.m73843K() != 4801587) {
                    break;
                }
                this.f75310a.m73854V(3);
                int iM73839G = this.f75310a.m73839G();
                int i4 = iM73839G + 10;
                if (metadataM70345e == null) {
                    byte[] bArr = new byte[i4];
                    System.arraycopy(this.f75310a.m73858e(), 0, bArr, 0, 10);
                    extractorInput.peekFully(bArr, 10, iM73839G);
                    metadataM70345e = new Id3Decoder(framePredicate).m70345e(bArr, i4);
                } else {
                    extractorInput.advancePeekPosition(iM73839G);
                }
                i3 += i4;
            } catch (EOFException unused) {
            }
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        return metadataM70345e;
    }
}
