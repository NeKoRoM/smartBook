package androidx.media3.exoplayer.text;

import androidx.annotation.VisibleForTesting;
import androidx.media3.extractor.text.SimpleSubtitleDecoder;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class DelegatingSubtitleDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: p */
    private final SubtitleParser f43137p;

    public DelegatingSubtitleDecoder(String str, SubtitleParser subtitleParser) {
        super(str);
        this.f43137p = subtitleParser;
    }

    @Override // androidx.media3.extractor.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: x */
    protected Subtitle mo36424x(byte[] bArr, int i3, boolean z2) {
        if (z2) {
            this.f43137p.reset();
        }
        return this.f43137p.mo37918c(bArr, 0, i3);
    }
}
