package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.LegacySubtitleUtil;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class WebvttParser implements SubtitleParser {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45209a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final WebvttCssParser f45210b = new WebvttCssParser();

    /* JADX INFO: renamed from: d */
    private static int m38249d(ParsableByteArray parsableByteArray) {
        int i3 = -1;
        int iM32858f = 0;
        while (i3 == -1) {
            iM32858f = parsableByteArray.m32858f();
            String strM32869s = parsableByteArray.m32869s();
            if (strM32869s == null) {
                i3 = 0;
            } else if ("STYLE".equals(strM32869s)) {
                i3 = 2;
            } else {
                i3 = strM32869s.startsWith("NOTE") ? 1 : 3;
            }
        }
        parsableByteArray.m32852U(iM32858f);
        return i3;
    }

    /* JADX INFO: renamed from: e */
    private static void m38250e(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m32869s())) {
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        WebvttCueInfo webvttCueInfoM38223m;
        this.f45209a.m32850S(bArr, i4 + i3);
        this.f45209a.m32852U(i3);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.m38255e(this.f45209a);
            while (!TextUtils.isEmpty(this.f45209a.m32869s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM38249d = m38249d(this.f45209a);
                if (iM38249d == 0) {
                    LegacySubtitleUtil.m37899c(new WebvttSubtitle(arrayList2), outputOptions, consumer);
                    return;
                }
                if (iM38249d == 1) {
                    m38250e(this.f45209a);
                } else if (iM38249d == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f45209a.m32869s();
                    arrayList.addAll(this.f45210b.m38182d(this.f45209a));
                } else if (iM38249d == 3 && (webvttCueInfoM38223m = WebvttCueParser.m38223m(this.f45209a, arrayList)) != null) {
                    arrayList2.add(webvttCueInfoM38223m);
                }
            }
        } catch (ParserException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo37917b(byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        AbstractC3139d.m38022a(this, bArr, outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Subtitle mo37918c(byte[] bArr, int i3, int i4) {
        return AbstractC3139d.m38023b(this, bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        AbstractC3139d.m38024c(this);
    }
}
