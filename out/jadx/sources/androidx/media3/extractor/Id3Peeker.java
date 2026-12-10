package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import java.io.EOFException;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class Id3Peeker {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44065a = new ParsableByteArray(10);

    /* JADX INFO: renamed from: a */
    public Metadata m37296a(ExtractorInput extractorInput, Id3Decoder.FramePredicate framePredicate) {
        Metadata metadataM37525e = null;
        int i3 = 0;
        while (true) {
            try {
                extractorInput.peekFully(this.f44065a.m32857e(), 0, 10);
                this.f44065a.m32852U(0);
                if (this.f44065a.m32842K() != 4801587) {
                    break;
                }
                this.f44065a.m32853V(3);
                int iM32838G = this.f44065a.m32838G();
                int i4 = iM32838G + 10;
                if (metadataM37525e == null) {
                    byte[] bArr = new byte[i4];
                    System.arraycopy(this.f44065a.m32857e(), 0, bArr, 0, 10);
                    extractorInput.peekFully(bArr, 10, iM32838G);
                    metadataM37525e = new Id3Decoder(framePredicate).m37525e(bArr, i4);
                } else {
                    extractorInput.advancePeekPosition(iM32838G);
                }
                i3 += i4;
            } catch (EOFException unused) {
            }
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        return metadataM37525e;
    }
}
