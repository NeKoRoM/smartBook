package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.SimpleDecoder;
import androidx.media3.exoplayer.AbstractC2909r1;
import com.google.common.collect.ImmutableSet;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class BitmapFactoryImageDecoder extends SimpleDecoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> implements ImageDecoder {

    /* JADX INFO: renamed from: o */
    private final BitmapDecoder f42083o;

    @VisibleForTesting
    public interface BitmapDecoder {
        /* JADX INFO: renamed from: a */
        Bitmap m35372a(byte[] bArr, int i3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements ImageDecoder.Factory {

        /* JADX INFO: renamed from: b */
        private static final ImmutableSet f42085b = m35373d();

        /* JADX INFO: renamed from: a */
        private final BitmapDecoder f42086a;

        /* JADX INFO: renamed from: d */
        private static ImmutableSet m35373d() {
            ImmutableSet.Builder builderM80307o = ImmutableSet.m80307o();
            builderM80307o.mo80316j("image/png", "image/jpeg", "image/bmp", "image/webp");
            if (Util.f39943a >= 26) {
                builderM80307o.mo80186a("image/heif");
            }
            return builderM80307o.mo80319n();
        }

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        /* JADX INFO: renamed from: a */
        public int mo35374a(Format format) {
            if (!MimeTypes.m32128p(format.f38946m)) {
                return AbstractC2909r1.m35802c(0);
            }
            if (format.f38932H == 1 && format.f38933I == 1) {
                return f42085b.contains(format.f38946m) ? AbstractC2909r1.m35802c(4) : AbstractC2909r1.m35802c(1);
            }
            return AbstractC2909r1.m35802c(3);
        }

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BitmapFactoryImageDecoder mo35375b() {
            return new BitmapFactoryImageDecoder(this.f42086a);
        }
    }

    private BitmapFactoryImageDecoder(BitmapDecoder bitmapDecoder) {
        super(new DecoderInputBuffer[1], new ImageOutputBuffer[1]);
        this.f42083o = bitmapDecoder;
    }

    @Override // androidx.media3.decoder.SimpleDecoder, androidx.media3.decoder.Decoder
    public /* bridge */ /* synthetic */ ImageOutputBuffer dequeueOutputBuffer() {
        return (ImageOutputBuffer) super.dequeueOutputBuffer();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: e */
    protected DecoderInputBuffer mo33383e() {
        return new DecoderInputBuffer(1);
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ImageOutputBuffer mo33384f() {
        return new ImageOutputBuffer() { // from class: androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.1
            @Override // androidx.media3.decoder.DecoderOutputBuffer
            /* JADX INFO: renamed from: m */
            public void mo33372m() {
                BitmapFactoryImageDecoder.this.m33390p(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException mo33385g(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException mo33386h(DecoderInputBuffer decoderInputBuffer, ImageOutputBuffer imageOutputBuffer, boolean z2) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(decoderInputBuffer.f40325f);
            Assertions.m32646g(byteBuffer.hasArray());
            Assertions.m32640a(byteBuffer.arrayOffset() == 0);
            imageOutputBuffer.f42087g = this.f42083o.m35372a(byteBuffer.array(), byteBuffer.remaining());
            imageOutputBuffer.f40333c = decoderInputBuffer.f40327h;
            return null;
        } catch (ImageDecoderException e3) {
            return e3;
        }
    }
}
