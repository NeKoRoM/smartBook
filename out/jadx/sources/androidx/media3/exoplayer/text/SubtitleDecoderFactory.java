package androidx.media3.exoplayer.text;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.cea.Cea608Decoder;
import androidx.media3.extractor.text.cea.Cea708Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface SubtitleDecoderFactory {

    /* JADX INFO: renamed from: a */
    public static final SubtitleDecoderFactory f43141a = new SubtitleDecoderFactory() { // from class: androidx.media3.exoplayer.text.SubtitleDecoderFactory.1

        /* JADX INFO: renamed from: b */
        private final DefaultSubtitleParserFactory f43142b = new DefaultSubtitleParserFactory();

        @Override // androidx.media3.exoplayer.text.SubtitleDecoderFactory
        /* JADX INFO: renamed from: a */
        public boolean mo36430a(Format format) {
            String str = format.f38947n;
            return this.f43142b.mo37894a(format) || Objects.equals(str, MimeTypes.APPLICATION_CEA608) || Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(str, MimeTypes.APPLICATION_CEA708);
        }

        @Override // androidx.media3.exoplayer.text.SubtitleDecoderFactory
        /* JADX INFO: renamed from: b */
        public SubtitleDecoder mo36431b(Format format) {
            if (this.f43142b.mo37894a(format)) {
                SubtitleParser subtitleParserMo37896c = this.f43142b.mo37896c(format);
                return new DelegatingSubtitleDecoder(subtitleParserMo37896c.getClass().getSimpleName() + "Decoder", subtitleParserMo37896c);
            }
            String str = format.f38947n;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new Cea608Decoder(str, format.f38930F, 16000L);
                    case "application/cea-708":
                        return new Cea708Decoder(format.f38930F, format.f38949p);
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    };

    /* JADX INFO: renamed from: a */
    boolean mo36430a(Format format);

    /* JADX INFO: renamed from: b */
    SubtitleDecoder mo36431b(Format format);
}
