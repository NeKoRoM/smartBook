package androidx.media3.extractor.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class Tx3gParser implements SubtitleParser {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45153a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final boolean f45154b;

    /* JADX INFO: renamed from: c */
    private final int f45155c;

    /* JADX INFO: renamed from: d */
    private final int f45156d;

    /* JADX INFO: renamed from: e */
    private final String f45157e;

    /* JADX INFO: renamed from: f */
    private final float f45158f;

    /* JADX INFO: renamed from: g */
    private final int f45159g;

    public Tx3gParser(List list) {
        int size = list.size();
        String str = C16907C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f45155c = 0;
            this.f45156d = -1;
            this.f45157e = C16907C.SANS_SERIF_NAME;
            this.f45154b = false;
            this.f45158f = 0.85f;
            this.f45159g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f45155c = bArr[24];
        this.f45156d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f45157e = "Serif".equals(Util.m32931E(bArr, 43, bArr.length - 43)) ? C16907C.SERIF_NAME : str;
        int i3 = bArr[25] * Ascii.DC4;
        this.f45159g = i3;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f45154b = z2;
        if (z2) {
            this.f45158f = Util.m33017o(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3, 0.0f, 0.95f);
        } else {
            this.f45158f = 0.85f;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m38163d(ParsableByteArray parsableByteArray, SpannableStringBuilder spannableStringBuilder) {
        Assertions.m32640a(parsableByteArray.m32854a() >= 12);
        int iM32845N = parsableByteArray.m32845N();
        int iM32845N2 = parsableByteArray.m32845N();
        parsableByteArray.m32853V(2);
        int iM32839H = parsableByteArray.m32839H();
        parsableByteArray.m32853V(1);
        int iM32867q = parsableByteArray.m32867q();
        if (iM32845N2 > spannableStringBuilder.length()) {
            Log.m32767i("Tx3gParser", "Truncating styl end (" + iM32845N2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM32845N2 = spannableStringBuilder.length();
        }
        if (iM32845N < iM32845N2) {
            int i3 = iM32845N2;
            m38165f(spannableStringBuilder, iM32839H, this.f45155c, iM32845N, i3, 0);
            m38164e(spannableStringBuilder, iM32867q, this.f45156d, iM32845N, i3, 0);
            return;
        }
        Log.m32767i("Tx3gParser", "Ignoring styl with start (" + iM32845N + ") >= end (" + iM32845N2 + ").");
    }

    /* JADX INFO: renamed from: e */
    private static void m38164e(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i3 >>> 8) | ((i3 & 255) << 24)), i5, i6, i7 | 33);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m38165f(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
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

    /* JADX INFO: renamed from: g */
    private static void m38166g(SpannableStringBuilder spannableStringBuilder, String str, int i3, int i4) {
        if (str != C16907C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i3, i4, 16711713);
        }
    }

    /* JADX INFO: renamed from: h */
    private static String m38167h(ParsableByteArray parsableByteArray) {
        Assertions.m32640a(parsableByteArray.m32854a() >= 2);
        int iM32845N = parsableByteArray.m32845N();
        if (iM32845N == 0) {
            return "";
        }
        int iM32858f = parsableByteArray.m32858f();
        Charset charsetM32847P = parsableByteArray.m32847P();
        int iM32858f2 = iM32845N - (parsableByteArray.m32858f() - iM32858f);
        if (charsetM32847P == null) {
            charsetM32847P = Charsets.f85968c;
        }
        return parsableByteArray.m32837F(iM32858f2, charsetM32847P);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f45153a.m32850S(bArr, i3 + i4);
        this.f45153a.m32852U(i3);
        String strM38167h = m38167h(this.f45153a);
        if (strM38167h.isEmpty()) {
            consumer.accept(new CuesWithTiming(ImmutableList.m80208z(), C16907C.TIME_UNSET, C16907C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM38167h);
        m38165f(spannableStringBuilder, this.f45155c, 0, 0, spannableStringBuilder.length(), 16711680);
        m38164e(spannableStringBuilder, this.f45156d, -1, 0, spannableStringBuilder.length(), 16711680);
        m38166g(spannableStringBuilder, this.f45157e, 0, spannableStringBuilder.length());
        float fM33017o = this.f45158f;
        while (this.f45153a.m32854a() >= 8) {
            int iM32858f = this.f45153a.m32858f();
            int iM32867q = this.f45153a.m32867q();
            int iM32867q2 = this.f45153a.m32867q();
            if (iM32867q2 == 1937013100) {
                Assertions.m32640a(this.f45153a.m32854a() >= 2);
                int iM32845N = this.f45153a.m32845N();
                for (int i5 = 0; i5 < iM32845N; i5++) {
                    m38163d(this.f45153a, spannableStringBuilder);
                }
            } else if (iM32867q2 == 1952608120 && this.f45154b) {
                Assertions.m32640a(this.f45153a.m32854a() >= 2);
                fM33017o = Util.m33017o(this.f45153a.m32845N() / this.f45159g, 0.0f, 0.95f);
            }
            this.f45153a.m32852U(iM32858f + iM32867q);
        }
        consumer.accept(new CuesWithTiming(ImmutableList.m80194A(new Cue.Builder().m32631o(spannableStringBuilder).m32624h(fM33017o, 0).m32625i(0).m32617a()), C16907C.TIME_UNSET, C16907C.TIME_UNSET));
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
