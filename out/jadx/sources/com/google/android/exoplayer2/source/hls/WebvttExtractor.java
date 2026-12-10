package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.text.webvtt.WebvttParserUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class WebvttExtractor implements Extractor {

    /* JADX INFO: renamed from: g */
    private static final Pattern f78010g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h */
    private static final Pattern f78011h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a */
    private final String f78012a;

    /* JADX INFO: renamed from: b */
    private final TimestampAdjuster f78013b;

    /* JADX INFO: renamed from: d */
    private ExtractorOutput f78015d;

    /* JADX INFO: renamed from: f */
    private int f78017f;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f78014c = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private byte[] f78016e = new byte[1024];

    public WebvttExtractor(String str, TimestampAdjuster timestampAdjuster) {
        this.f78012a = str;
        this.f78013b = timestampAdjuster;
    }

    /* JADX INFO: renamed from: a */
    private TrackOutput m71657a(long j3) {
        TrackOutput trackOutputTrack = this.f78015d.track(0, 3);
        trackOutputTrack.mo69332d(new Format.Builder().m67634g0(MimeTypes.TEXT_VTT).m67625X(this.f78012a).m67638k0(j3).m67608G());
        this.f78015d.endTracks();
        return trackOutputTrack;
    }

    /* JADX INFO: renamed from: b */
    private void m71658b() throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f78016e);
        WebvttParserUtil.m72590e(parsableByteArray);
        long jM73937g = 0;
        long jM72589d = 0;
        for (String strM73870s = parsableByteArray.m73870s(); !TextUtils.isEmpty(strM73870s); strM73870s = parsableByteArray.m73870s()) {
            if (strM73870s.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f78010g.matcher(strM73870s);
                if (!matcher.find()) {
                    throw ParserException.m67974a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strM73870s, null);
                }
                Matcher matcher2 = f78011h.matcher(strM73870s);
                if (!matcher2.find()) {
                    throw ParserException.m67974a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strM73870s, null);
                }
                jM72589d = WebvttParserUtil.m72589d((String) Assertions.m73586e(matcher.group(1)));
                jM73937g = TimestampAdjuster.m73937g(Long.parseLong((String) Assertions.m73586e(matcher2.group(1))));
            }
        }
        Matcher matcherM72586a = WebvttParserUtil.m72586a(parsableByteArray);
        if (matcherM72586a == null) {
            m71657a(0L);
            return;
        }
        long jM72589d2 = WebvttParserUtil.m72589d((String) Assertions.m73586e(matcherM72586a.group(1)));
        long jM73941b = this.f78013b.m73941b(TimestampAdjuster.m73939k((jM73937g + jM72589d2) - jM72589d));
        TrackOutput trackOutputM71657a = m71657a(jM73941b - jM72589d2);
        this.f78014c.m73851S(this.f78016e, this.f78017f);
        trackOutputM71657a.mo69331c(this.f78014c, this.f78017f);
        trackOutputM71657a.mo69333e(jM73941b, 1, this.f78017f, 0, null);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f78015d = extractorOutput;
        extractorOutput.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f78016e, 0, 6, false);
        this.f78014c.m73851S(this.f78016e, 6);
        if (WebvttParserUtil.m72587b(this.f78014c)) {
            return true;
        }
        extractorInput.peekFully(this.f78016e, 6, 3, false);
        this.f78014c.m73851S(this.f78016e, 9);
        return WebvttParserUtil.m72587b(this.f78014c);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m73586e(this.f78015d);
        int length = (int) extractorInput.getLength();
        int i3 = this.f78017f;
        byte[] bArr = this.f78016e;
        if (i3 == bArr.length) {
            this.f78016e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f78016e;
        int i4 = this.f78017f;
        int i5 = extractorInput.read(bArr2, i4, bArr2.length - i4);
        if (i5 != -1) {
            int i6 = this.f78017f + i5;
            this.f78017f = i6;
            if (length == -1 || i6 != length) {
                return 0;
            }
        }
        m71658b();
        return -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        throw new IllegalStateException();
    }
}
