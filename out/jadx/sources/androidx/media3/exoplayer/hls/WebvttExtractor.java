package androidx.media3.exoplayer.hls;

import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.webvtt.WebvttParserUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class WebvttExtractor implements Extractor {

    /* JADX INFO: renamed from: g */
    private static final Pattern f41912g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h */
    private static final Pattern f41913h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a */
    private final String f41914a;

    /* JADX INFO: renamed from: b */
    private final TimestampAdjuster f41915b;

    /* JADX INFO: renamed from: d */
    private ExtractorOutput f41917d;

    /* JADX INFO: renamed from: f */
    private int f41919f;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f41916c = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private byte[] f41918e = new byte[1024];

    public WebvttExtractor(String str, TimestampAdjuster timestampAdjuster) {
        this.f41914a = str;
        this.f41915b = timestampAdjuster;
    }

    /* JADX INFO: renamed from: a */
    private TrackOutput m35240a(long j3) {
        TrackOutput trackOutputTrack = this.f41917d.track(0, 3);
        trackOutputTrack.mo35223d(new Format.Builder().m31909i0(MimeTypes.TEXT_VTT).m31900Z(this.f41914a).m31913m0(j3).m31882H());
        this.f41917d.endTracks();
        return trackOutputTrack;
    }

    /* JADX INFO: renamed from: f */
    private void m35241f() throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f41918e);
        WebvttParserUtil.m38255e(parsableByteArray);
        long jM32902h = 0;
        long jM38254d = 0;
        for (String strM32869s = parsableByteArray.m32869s(); !TextUtils.isEmpty(strM32869s); strM32869s = parsableByteArray.m32869s()) {
            if (strM32869s.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f41912g.matcher(strM32869s);
                if (!matcher.find()) {
                    throw ParserException.m32133a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strM32869s, null);
                }
                Matcher matcher2 = f41913h.matcher(strM32869s);
                if (!matcher2.find()) {
                    throw ParserException.m32133a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strM32869s, null);
                }
                jM38254d = WebvttParserUtil.m38254d((String) Assertions.m32644e(matcher.group(1)));
                jM32902h = TimestampAdjuster.m32902h(Long.parseLong((String) Assertions.m32644e(matcher2.group(1))));
            }
        }
        Matcher matcherM38251a = WebvttParserUtil.m38251a(parsableByteArray);
        if (matcherM38251a == null) {
            m35240a(0L);
            return;
        }
        long jM38254d2 = WebvttParserUtil.m38254d((String) Assertions.m32644e(matcherM38251a.group(1)));
        long jM32906b = this.f41915b.m32906b(TimestampAdjuster.m32904l((jM32902h + jM38254d2) - jM38254d));
        TrackOutput trackOutputM35240a = m35240a(jM32906b - jM38254d2);
        this.f41916c.m32850S(this.f41918e, this.f41919f);
        trackOutputM35240a.mo35221b(this.f41916c, this.f41919f);
        trackOutputM35240a.mo35225f(jM32906b, 1, this.f41919f, 0, null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m32644e(this.f41917d);
        int length = (int) extractorInput.getLength();
        int i3 = this.f41919f;
        byte[] bArr = this.f41918e;
        if (i3 == bArr.length) {
            this.f41918e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f41918e;
        int i4 = this.f41919f;
        int i5 = extractorInput.read(bArr2, i4, bArr2.length - i4);
        if (i5 != -1) {
            int i6 = this.f41919f + i5;
            this.f41919f = i6;
            if (length == -1 || i6 != length) {
                return 0;
            }
        }
        m35241f();
        return -1;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f41918e, 0, 6, false);
        this.f41916c.m32850S(this.f41918e, 6);
        if (WebvttParserUtil.m38252b(this.f41916c)) {
            return true;
        }
        extractorInput.peekFully(this.f41918e, 6, 3, false);
        this.f41916c.m32850S(this.f41918e, 9);
        return WebvttParserUtil.m38252b(this.f41916c);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f41917d = extractorOutput;
        extractorOutput.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        throw new IllegalStateException();
    }
}
