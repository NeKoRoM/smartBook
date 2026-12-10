package com.google.android.exoplayer2.source.hls;

import android.media.MediaParser;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
@Deprecated
public final class MediaParserHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* JADX INFO: renamed from: i */
    public static final HlsExtractorFactory f77992i = new HlsExtractorFactory() { // from class: com.google.android.exoplayer2.source.hls.d
        @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
        /* JADX INFO: renamed from: a */
        public final HlsMediaChunkExtractor mo71513a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
            return MediaParserHlsMediaChunkExtractor.m71653i(uri, format, list, timestampAdjuster, map, extractorInput, playerId);
        }
    };

    /* JADX INFO: renamed from: a */
    private final OutputConsumerAdapterV30 f77993a;

    /* JADX INFO: renamed from: b */
    private final InputReaderAdapterV30 f77994b = new InputReaderAdapterV30();

    /* JADX INFO: renamed from: c */
    private final MediaParser f77995c;

    /* JADX INFO: renamed from: d */
    private final Format f77996d;

    /* JADX INFO: renamed from: e */
    private final boolean f77997e;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f77998f;

    /* JADX INFO: renamed from: g */
    private final PlayerId f77999g;

    /* JADX INFO: renamed from: h */
    private int f78000h;

    private static final class PeekingInputReader implements MediaParser.SeekableInputReader {

        /* JADX INFO: renamed from: a */
        private final ExtractorInput f78001a;

        /* JADX INFO: renamed from: b */
        private int f78002b;

        private PeekingInputReader(ExtractorInput extractorInput) {
            this.f78001a = extractorInput;
        }

        @Override // android.media.MediaParser.InputReader
        public long getLength() {
            return this.f78001a.getLength();
        }

        @Override // android.media.MediaParser.InputReader
        public long getPosition() {
            return this.f78001a.getPeekPosition();
        }

        @Override // android.media.MediaParser.InputReader
        public int read(byte[] bArr, int i3, int i4) {
            int iMo69317a = this.f78001a.mo69317a(bArr, i3, i4);
            this.f78002b += iMo69317a;
            return iMo69317a;
        }

        @Override // android.media.MediaParser.SeekableInputReader
        public void seekToPosition(long j3) {
            throw new UnsupportedOperationException();
        }
    }

    public MediaParserHlsMediaChunkExtractor(MediaParser mediaParser, OutputConsumerAdapterV30 outputConsumerAdapterV30, Format format, boolean z2, ImmutableList immutableList, int i3, PlayerId playerId) {
        this.f77995c = mediaParser;
        this.f77993a = outputConsumerAdapterV30;
        this.f77997e = z2;
        this.f77998f = immutableList;
        this.f77996d = format;
        this.f77999g = playerId;
        this.f78000h = i3;
    }

    /* JADX INFO: renamed from: h */
    private static MediaParser m71652h(MediaParser.OutputConsumer outputConsumer, Format format, boolean z2, ImmutableList immutableList, PlayerId playerId, String... strArr) {
        MediaParser mediaParserCreateByName = strArr.length == 1 ? MediaParser.createByName(strArr[0], outputConsumer) : MediaParser.create(outputConsumer, strArr);
        mediaParserCreateByName.setParameter("android.media.mediaParser.exposeCaptionFormats", immutableList);
        mediaParserCreateByName.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", Boolean.valueOf(z2));
        Boolean bool = Boolean.TRUE;
        mediaParserCreateByName.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ignoreTimestampOffset", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreSpliceInfoStream", bool);
        mediaParserCreateByName.setParameter("android.media.mediaparser.ts.mode", "hls");
        String str = format.f73594k;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.AUDIO_AAC.equals(com.google.android.exoplayer2.util.MimeTypes.m73766c(str))) {
                mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreAacStream", bool);
            }
            if (!"video/avc".equals(com.google.android.exoplayer2.util.MimeTypes.m73777n(str))) {
                mediaParserCreateByName.setParameter("android.media.mediaparser.ts.ignoreAvcStream", bool);
            }
        }
        if (Util.f80617a >= 31) {
            MediaParserUtil.m71778a(mediaParserCreateByName, playerId);
        }
        return mediaParserCreateByName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ HlsMediaChunkExtractor m71653i(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) throws IOException {
        if (FileTypes.m73674a(format.f73597n) == 13) {
            return new BundledHlsMediaChunkExtractor(new WebvttExtractor(format.f73588d, timestampAdjuster), format, timestampAdjuster);
        }
        boolean z2 = list != null;
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                builderM80202o.mo80186a(MediaParserUtil.m71779b((Format) list.get(i3)));
            }
        } else {
            builderM80202o.mo80186a(MediaParserUtil.m71779b(new Format.Builder().m67634g0(MimeTypes.APPLICATION_CEA608).m67608G()));
        }
        ImmutableList immutableListM80218m = builderM80202o.m80218m();
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        if (list == null) {
            list = ImmutableList.m80208z();
        }
        outputConsumerAdapterV30.m71798n(list);
        outputConsumerAdapterV30.m71801q(timestampAdjuster);
        MediaParser mediaParserM71652h = m71652h(outputConsumerAdapterV30, format, z2, immutableListM80218m, playerId, "android.media.mediaparser.FragmentedMp4Parser", "android.media.mediaparser.Ac3Parser", "android.media.mediaparser.Ac4Parser", "android.media.mediaparser.AdtsParser", "android.media.mediaparser.Mp3Parser", "android.media.mediaparser.TsParser");
        PeekingInputReader peekingInputReader = new PeekingInputReader(extractorInput);
        mediaParserM71652h.advance(peekingInputReader);
        outputConsumerAdapterV30.m71800p(mediaParserM71652h.getParserName());
        return new MediaParserHlsMediaChunkExtractor(mediaParserM71652h, outputConsumerAdapterV30, format, z2, immutableListM80218m, peekingInputReader.f78002b, playerId);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo71500a(ExtractorInput extractorInput) {
        extractorInput.skipFully(this.f78000h);
        this.f78000h = 0;
        this.f77994b.m71777c(extractorInput, extractorInput.getLength());
        return this.f77995c.advance(this.f77994b);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo71501b() {
        this.f77995c.seek(MediaParser.SeekPoint.START);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: c */
    public void mo71502c(ExtractorOutput extractorOutput) {
        this.f77993a.m71797m(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: d */
    public boolean mo71503d() {
        String parserName = this.f77995c.getParserName();
        return "android.media.mediaparser.FragmentedMp4Parser".equals(parserName) || "android.media.mediaparser.TsParser".equals(parserName);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: f */
    public boolean mo71504f() {
        String parserName = this.f77995c.getParserName();
        return "android.media.mediaparser.Ac3Parser".equals(parserName) || "android.media.mediaparser.Ac4Parser".equals(parserName) || "android.media.mediaparser.AdtsParser".equals(parserName) || "android.media.mediaparser.Mp3Parser".equals(parserName);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: g */
    public HlsMediaChunkExtractor mo71505g() {
        Assertions.m73588g(!mo71503d());
        return new MediaParserHlsMediaChunkExtractor(m71652h(this.f77993a, this.f77996d, this.f77997e, this.f77998f, this.f77999g, this.f77995c.getParserName()), this.f77993a, this.f77996d, this.f77997e, this.f77998f, 0, this.f77999g);
    }
}
