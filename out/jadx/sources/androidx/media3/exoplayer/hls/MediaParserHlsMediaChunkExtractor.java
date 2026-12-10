package androidx.media3.exoplayer.hls;

import android.media.MediaParser;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.media3.common.FileTypes;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.MediaParserUtil;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@UnstableApi
public final class MediaParserHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* JADX INFO: renamed from: i */
    public static final HlsExtractorFactory f41894i = new HlsExtractorFactory() { // from class: androidx.media3.exoplayer.hls.k
        @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
        /* JADX INFO: renamed from: a */
        public final HlsMediaChunkExtractor mo35065a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
            return MediaParserHlsMediaChunkExtractor.m35236i(uri, format, list, timestampAdjuster, map, extractorInput, playerId);
        }
    };

    /* JADX INFO: renamed from: a */
    private final OutputConsumerAdapterV30 f41895a;

    /* JADX INFO: renamed from: b */
    private final InputReaderAdapterV30 f41896b = new InputReaderAdapterV30();

    /* JADX INFO: renamed from: c */
    private final MediaParser f41897c;

    /* JADX INFO: renamed from: d */
    private final Format f41898d;

    /* JADX INFO: renamed from: e */
    private final boolean f41899e;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f41900f;

    /* JADX INFO: renamed from: g */
    private final PlayerId f41901g;

    /* JADX INFO: renamed from: h */
    private int f41902h;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class PeekingInputReader implements MediaParser.SeekableInputReader {

        /* JADX INFO: renamed from: a */
        private final ExtractorInput f41903a;

        /* JADX INFO: renamed from: b */
        private int f41904b;

        private PeekingInputReader(ExtractorInput extractorInput) {
            this.f41903a = extractorInput;
        }

        @Override // android.media.MediaParser.InputReader
        public long getLength() {
            return this.f41903a.getLength();
        }

        @Override // android.media.MediaParser.InputReader
        public long getPosition() {
            return this.f41903a.getPeekPosition();
        }

        @Override // android.media.MediaParser.InputReader
        public int read(byte[] bArr, int i3, int i4) {
            int iMo37236a = this.f41903a.mo37236a(bArr, i3, i4);
            this.f41904b += iMo37236a;
            return iMo37236a;
        }

        @Override // android.media.MediaParser.SeekableInputReader
        public void seekToPosition(long j3) {
            throw new UnsupportedOperationException();
        }
    }

    public MediaParserHlsMediaChunkExtractor(MediaParser mediaParser, OutputConsumerAdapterV30 outputConsumerAdapterV30, Format format, boolean z2, ImmutableList immutableList, int i3, PlayerId playerId) {
        this.f41897c = mediaParser;
        this.f41895a = outputConsumerAdapterV30;
        this.f41899e = z2;
        this.f41900f = immutableList;
        this.f41898d = format;
        this.f41901g = playerId;
        this.f41902h = i3;
    }

    /* JADX INFO: renamed from: h */
    private static MediaParser m35235h(MediaParser.OutputConsumer outputConsumer, Format format, boolean z2, ImmutableList immutableList, PlayerId playerId, String... strArr) {
        MediaParser mediaParserCreateByName = strArr.length == 1 ? MediaParser.createByName(strArr[0], outputConsumer) : MediaParser.create(outputConsumer, strArr);
        mediaParserCreateByName.setParameter("android.media.mediaParser.exposeCaptionFormats", immutableList);
        mediaParserCreateByName.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", Boolean.valueOf(z2));
        Boolean bool = Boolean.TRUE;
        mediaParserCreateByName.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ignoreTimestampOffset", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreSpliceInfoStream", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ts.mode", "hls");
        String str = format.f38944k;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.AUDIO_AAC.equals(androidx.media3.common.MimeTypes.m32115c(str))) {
                mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreAacStream", bool);
            }
            if (!"video/avc".equals(androidx.media3.common.MimeTypes.m32126n(str))) {
                mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreAvcStream", bool);
            }
        }
        if (Util.f39943a >= 31) {
            MediaParserUtil.m36372a(mediaParserCreateByName, playerId);
        }
        return mediaParserCreateByName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ HlsMediaChunkExtractor m35236i(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) throws IOException {
        if (FileTypes.m31827a(format.f38947n) == 13) {
            return new BundledHlsMediaChunkExtractor(new WebvttExtractor(format.f38938d, timestampAdjuster), format, timestampAdjuster);
        }
        boolean z2 = list != null;
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                builderM80202o.mo80186a(MediaParserUtil.m36373b((Format) list.get(i3)));
            }
        } else {
            builderM80202o.mo80186a(MediaParserUtil.m36373b(new Format.Builder().m31909i0(MimeTypes.APPLICATION_CEA608).m31882H()));
        }
        ImmutableList immutableListM80218m = builderM80202o.m80218m();
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        if (list == null) {
            list = ImmutableList.m80208z();
        }
        outputConsumerAdapterV30.m36391m(list);
        outputConsumerAdapterV30.m36394p(timestampAdjuster);
        MediaParser mediaParserM35235h = m35235h(outputConsumerAdapterV30, format, z2, immutableListM80218m, playerId, "android.media.mediaparser.FragmentedMp4Parser", "android.media.mediaparser.Ac3Parser", "android.media.mediaparser.Ac4Parser", "android.media.mediaparser.AdtsParser", "android.media.mediaparser.Mp3Parser", "android.media.mediaparser.TsParser");
        PeekingInputReader peekingInputReader = new PeekingInputReader(extractorInput);
        mediaParserM35235h.advance(peekingInputReader);
        outputConsumerAdapterV30.m36393o(mediaParserM35235h.getParserName());
        return new MediaParserHlsMediaChunkExtractor(mediaParserM35235h, outputConsumerAdapterV30, format, z2, immutableListM80218m, peekingInputReader.f41904b, playerId);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo35052a(ExtractorInput extractorInput) {
        extractorInput.skipFully(this.f41902h);
        this.f41902h = 0;
        this.f41896b.m36371c(extractorInput, extractorInput.getLength());
        return this.f41897c.advance(this.f41896b);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo35053b() {
        this.f41897c.seek(MediaParser.SeekPoint.START);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: d */
    public boolean mo35054d() {
        String parserName = this.f41897c.getParserName();
        return "android.media.mediaparser.FragmentedMp4Parser".equals(parserName) || "android.media.mediaparser.TsParser".equals(parserName);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: e */
    public void mo35055e(ExtractorOutput extractorOutput) {
        this.f41895a.m36390l(extractorOutput);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: f */
    public boolean mo35056f() {
        String parserName = this.f41897c.getParserName();
        return "android.media.mediaparser.Ac3Parser".equals(parserName) || "android.media.mediaparser.Ac4Parser".equals(parserName) || "android.media.mediaparser.AdtsParser".equals(parserName) || "android.media.mediaparser.Mp3Parser".equals(parserName);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: g */
    public HlsMediaChunkExtractor mo35057g() {
        Assertions.m32646g(!mo35054d());
        return new MediaParserHlsMediaChunkExtractor(m35235h(this.f41895a, this.f41898d, this.f41899e, this.f41900f, this.f41901g, this.f41897c.getParserName()), this.f41895a, this.f41898d, this.f41899e, this.f41900f, 0, this.f41901g);
    }
}
