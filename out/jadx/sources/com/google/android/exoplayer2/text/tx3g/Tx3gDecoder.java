package com.google.android.exoplayer2.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f79142o;

    /* JADX INFO: renamed from: p */
    private final boolean f79143p;

    /* JADX INFO: renamed from: q */
    private final int f79144q;

    /* JADX INFO: renamed from: r */
    private final int f79145r;

    /* JADX INFO: renamed from: s */
    private final String f79146s;

    /* JADX INFO: renamed from: t */
    private final float f79147t;

    /* JADX INFO: renamed from: u */
    private final int f79148u;

    public Tx3gDecoder(List list) {
        super("Tx3gDecoder");
        this.f79142o = new ParsableByteArray();
        int size = list.size();
        String str = C16907C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f79144q = 0;
            this.f79145r = -1;
            this.f79146s = C16907C.SANS_SERIF_NAME;
            this.f79143p = false;
            this.f79147t = 0.85f;
            this.f79148u = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f79144q = bArr[24];
        this.f79145r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f79146s = "Serif".equals(Util.m73967F(bArr, 43, bArr.length - 43)) ? C16907C.SERIF_NAME : str;
        int i3 = bArr[25] * Ascii.DC4;
        this.f79148u = i3;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f79143p = z2;
        if (z2) {
            this.f79147t = Util.m74048p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3, 0.0f, 0.95f);
        } else {
            this.f79147t = 0.85f;
        }
    }

    /* JADX INFO: renamed from: A */
    private static void m72497A(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            int i8 = i7 | 33;
            boolean z2 = (i3 & 1) != 0;
            boolean z3 = (i3 & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i5, i6, i8);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i5, i6, i8);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i5, i6, i8);
            }
            boolean z4 = (i3 & 4) != 0;
            if (z4) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i6, i8);
            }
            if (z4 || z2 || z3) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i5, i6, i8);
        }
    }

    /* JADX INFO: renamed from: B */
    private static void m72498B(SpannableStringBuilder spannableStringBuilder, String str, int i3, int i4) {
        if (str != C16907C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i3, i4, 16711713);
        }
    }

    /* JADX INFO: renamed from: C */
    private static String m72499C(ParsableByteArray parsableByteArray) throws SubtitleDecoderException {
        m72501y(parsableByteArray.m73855a() >= 2);
        int iM73846N = parsableByteArray.m73846N();
        if (iM73846N == 0) {
            return "";
        }
        int iM73859f = parsableByteArray.m73859f();
        Charset charsetM73848P = parsableByteArray.m73848P();
        int iM73859f2 = iM73846N - (parsableByteArray.m73859f() - iM73859f);
        if (charsetM73848P == null) {
            charsetM73848P = Charsets.f85968c;
        }
        return parsableByteArray.m73838F(iM73859f2, charsetM73848P);
    }

    /* JADX INFO: renamed from: x */
    private void m72500x(ParsableByteArray parsableByteArray, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m72501y(parsableByteArray.m73855a() >= 12);
        int iM73846N = parsableByteArray.m73846N();
        int iM73846N2 = parsableByteArray.m73846N();
        parsableByteArray.m73854V(2);
        int iM73840H = parsableByteArray.m73840H();
        parsableByteArray.m73854V(1);
        int iM73868q = parsableByteArray.m73868q();
        if (iM73846N2 > spannableStringBuilder.length()) {
            Log.m73742i("Tx3gDecoder", "Truncating styl end (" + iM73846N2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM73846N2 = spannableStringBuilder.length();
        }
        if (iM73846N < iM73846N2) {
            int i3 = iM73846N2;
            m72497A(spannableStringBuilder, iM73840H, this.f79144q, iM73846N, i3, 0);
            m72502z(spannableStringBuilder, iM73868q, this.f79145r, iM73846N, i3, 0);
            return;
        }
        Log.m73742i("Tx3gDecoder", "Ignoring styl with start (" + iM73846N + ") >= end (" + iM73846N2 + ").");
    }

    /* JADX INFO: renamed from: y */
    private static void m72501y(boolean z2) throws SubtitleDecoderException {
        if (!z2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m72502z(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i3 >>> 8) | ((i3 & 255) << 24)), i5, i6, i7 | 33);
        }
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) throws SubtitleDecoderException {
        this.f79142o.m73851S(bArr, i3);
        String strM72499C = m72499C(this.f79142o);
        if (strM72499C.isEmpty()) {
            return Tx3gSubtitle.f79149c;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM72499C);
        m72497A(spannableStringBuilder, this.f79144q, 0, 0, spannableStringBuilder.length(), 16711680);
        m72502z(spannableStringBuilder, this.f79145r, -1, 0, spannableStringBuilder.length(), 16711680);
        m72498B(spannableStringBuilder, this.f79146s, 0, spannableStringBuilder.length());
        float fM74048p = this.f79147t;
        while (this.f79142o.m73855a() >= 8) {
            int iM73859f = this.f79142o.m73859f();
            int iM73868q = this.f79142o.m73868q();
            int iM73868q2 = this.f79142o.m73868q();
            if (iM73868q2 == 1937013100) {
                m72501y(this.f79142o.m73855a() >= 2);
                int iM73846N = this.f79142o.m73846N();
                for (int i4 = 0; i4 < iM73846N; i4++) {
                    m72500x(this.f79142o, spannableStringBuilder);
                }
            } else if (iM73868q2 == 1952608120 && this.f79143p) {
                m72501y(this.f79142o.m73855a() >= 2);
                fM74048p = Util.m74048p(this.f79142o.m73846N() / this.f79148u, 0.0f, 0.95f);
            }
            this.f79142o.m73853U(iM73859f + iM73868q);
        }
        return new Tx3gSubtitle(new Cue.Builder().m72223o(spannableStringBuilder).m72216h(fM74048p, 0).m72217i(0).m72209a());
    }
}
