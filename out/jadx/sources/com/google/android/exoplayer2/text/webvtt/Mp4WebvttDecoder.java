package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f79151o;

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
        this.f79151o = new ParsableByteArray();
    }

    /* JADX INFO: renamed from: x */
    private static Cue m72503x(ParsableByteArray parsableByteArray, int i3) throws SubtitleDecoderException {
        CharSequence charSequenceM72562q = null;
        Cue.Builder builderM72560o = null;
        while (i3 > 0) {
            if (i3 < 8) {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
            int iM73868q = parsableByteArray.m73868q();
            int iM73868q2 = parsableByteArray.m73868q();
            int i4 = iM73868q - 8;
            String strM73967F = Util.m73967F(parsableByteArray.m73858e(), parsableByteArray.m73859f(), i4);
            parsableByteArray.m73854V(i4);
            i3 = (i3 - 8) - i4;
            if (iM73868q2 == 1937011815) {
                builderM72560o = WebvttCueParser.m72560o(strM73967F);
            } else if (iM73868q2 == 1885436268) {
                charSequenceM72562q = WebvttCueParser.m72562q(null, strM73967F.trim(), Collections.emptyList());
            }
        }
        if (charSequenceM72562q == null) {
            charSequenceM72562q = "";
        }
        return builderM72560o != null ? builderM72560o.m72223o(charSequenceM72562q).m72209a() : WebvttCueParser.m72557l(charSequenceM72562q);
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) throws SubtitleDecoderException {
        this.f79151o.m73851S(bArr, i3);
        ArrayList arrayList = new ArrayList();
        while (this.f79151o.m73855a() > 0) {
            if (this.f79151o.m73855a() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM73868q = this.f79151o.m73868q();
            if (this.f79151o.m73868q() == 1987343459) {
                arrayList.add(m72503x(this.f79151o, iM73868q - 8));
            } else {
                this.f79151o.m73854V(iM73868q - 8);
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }
}
