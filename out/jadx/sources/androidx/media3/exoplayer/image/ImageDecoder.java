package androidx.media3.exoplayer.image;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderInputBuffer;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface ImageDecoder extends Decoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> {

    /* JADX INFO: loaded from: classes.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        int mo35374a(Format format);

        /* JADX INFO: renamed from: b */
        ImageDecoder mo35375b();
    }

    /* JADX INFO: renamed from: b */
    void m35377b(DecoderInputBuffer decoderInputBuffer);

    @Override // androidx.media3.decoder.Decoder
    ImageOutputBuffer dequeueOutputBuffer();
}
