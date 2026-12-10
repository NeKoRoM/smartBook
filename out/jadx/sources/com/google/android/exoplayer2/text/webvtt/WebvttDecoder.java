package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class WebvttDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f79201o;

    /* JADX INFO: renamed from: p */
    private final WebvttCssParser f79202p;

    public WebvttDecoder() {
        super("WebvttDecoder");
        this.f79201o = new ParsableByteArray();
        this.f79202p = new WebvttCssParser();
    }

    /* JADX INFO: renamed from: x */
    private static int m72584x(ParsableByteArray parsableByteArray) {
        int i3 = -1;
        int iM73859f = 0;
        while (i3 == -1) {
            iM73859f = parsableByteArray.m73859f();
            String strM73870s = parsableByteArray.m73870s();
            if (strM73870s == null) {
                i3 = 0;
            } else if ("STYLE".equals(strM73870s)) {
                i3 = 2;
            } else {
                i3 = strM73870s.startsWith("NOTE") ? 1 : 3;
            }
        }
        parsableByteArray.m73853U(iM73859f);
        return i3;
    }

    /* JADX INFO: renamed from: y */
    private static void m72585y(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m73870s())) {
        }
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) throws SubtitleDecoderException {
        WebvttCueInfo webvttCueInfoM72558m;
        this.f79201o.m73851S(bArr, i3);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.m72590e(this.f79201o);
            while (!TextUtils.isEmpty(this.f79201o.m73870s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM72584x = m72584x(this.f79201o);
                if (iM72584x == 0) {
                    return new WebvttSubtitle(arrayList2);
                }
                if (iM72584x == 1) {
                    m72585y(this.f79201o);
                } else if (iM72584x == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.f79201o.m73870s();
                    arrayList.addAll(this.f79202p.m72517d(this.f79201o));
                } else if (iM72584x == 3 && (webvttCueInfoM72558m = WebvttCueParser.m72558m(this.f79201o, arrayList)) != null) {
                    arrayList2.add(webvttCueInfoM72558m);
                }
            }
        } catch (ParserException e3) {
            throw new SubtitleDecoderException(e3);
        }
    }
}
