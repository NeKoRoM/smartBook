package com.yandex.mobile.ads.impl;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class o02 extends as1 {

    /* JADX INFO: renamed from: m */
    private final ca1 f156119m = new ca1();

    /* JADX INFO: renamed from: n */
    private final boolean f156120n;

    /* JADX INFO: renamed from: o */
    private final int f156121o;

    /* JADX INFO: renamed from: p */
    private final int f156122p;

    /* JADX INFO: renamed from: q */
    private final String f156123q;

    /* JADX INFO: renamed from: r */
    private final float f156124r;

    /* JADX INFO: renamed from: s */
    private final int f156125s;

    public o02(List<byte[]> list) {
        int size = list.size();
        String str = C16907C.SANS_SERIF_NAME;
        if (size != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f156121o = 0;
            this.f156122p = -1;
            this.f156123q = C16907C.SANS_SERIF_NAME;
            this.f156120n = false;
            this.f156124r = 0.85f;
            this.f156125s = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f156121o = bArr[24];
        this.f156122p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f156123q = "Serif".equals(u12.m141294a(bArr, 43, bArr.length - 43)) ? C16907C.SERIF_NAME : str;
        int i3 = bArr[25] * Ascii.DC4;
        this.f156125s = i3;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f156120n = z2;
        if (z2) {
            this.f156124r = u12.m141274a(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3);
        } else {
            this.f156124r = 0.85f;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m139327a(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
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

    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1 {
        char cM134767f;
        int i4 = 1;
        this.f156119m.m134756a(i3, bArr);
        ca1 ca1Var = this.f156119m;
        int i5 = 2;
        if (ca1Var.m134753a() < 2) {
            throw new mw1("Unexpected subtitle format.");
        }
        int iM134788z = ca1Var.m134788z();
        String strM134754a = iM134788z == 0 ? "" : (ca1Var.m134753a() < 2 || !((cM134767f = ca1Var.m134767f()) == 65279 || cM134767f == 65534)) ? ca1Var.m134754a(iM134788z, C21557em.f152019c) : ca1Var.m134754a(iM134788z, C21557em.f152021e);
        if (strM134754a.isEmpty()) {
            return p02.f156550c;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM134754a);
        m139327a(spannableStringBuilder, this.f156121o, 0, 0, spannableStringBuilder.length(), 16711680);
        int i6 = this.f156122p;
        int length = spannableStringBuilder.length();
        if (i6 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i6 >>> 8) | ((i6 & 255) << 24)), 0, length, 16711713);
        }
        String str = this.f156123q;
        int length2 = spannableStringBuilder.length();
        if (str != C16907C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
        }
        float fMax = this.f156124r;
        for (int i7 = 8; this.f156119m.m134753a() >= i7; i7 = 8) {
            int iM134763d = this.f156119m.m134763d();
            int iM134770h = this.f156119m.m134770h();
            int iM134770h2 = this.f156119m.m134770h();
            if (iM134770h2 == 1937013100) {
                if (this.f156119m.m134753a() < i5) {
                    throw new mw1("Unexpected subtitle format.");
                }
                int iM134788z2 = this.f156119m.m134788z();
                int i8 = 0;
                while (i8 < iM134788z2) {
                    ca1 ca1Var2 = this.f156119m;
                    if (ca1Var2.m134753a() < 12) {
                        throw new mw1("Unexpected subtitle format.");
                    }
                    int iM134788z3 = ca1Var2.m134788z();
                    int iM134788z4 = ca1Var2.m134788z();
                    ca1Var2.m134768f(i5);
                    int iM134782t = ca1Var2.m134782t();
                    ca1Var2.m134768f(i4);
                    int iM134770h3 = ca1Var2.m134770h();
                    if (iM134788z4 > spannableStringBuilder.length()) {
                        oo0.m139506d("Tx3gDecoder", "Truncating styl end (" + iM134788z4 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        iM134788z4 = spannableStringBuilder.length();
                    }
                    int i9 = iM134788z4;
                    if (iM134788z3 >= i9) {
                        oo0.m139506d("Tx3gDecoder", "Ignoring styl with start (" + iM134788z3 + ") >= end (" + i9 + ").");
                        i4 = 1;
                    } else {
                        m139327a(spannableStringBuilder, iM134782t, this.f156121o, iM134788z3, i9, 0);
                        if (iM134770h3 != this.f156122p) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(((iM134770h3 & 255) << 24) | (iM134770h3 >>> 8)), iM134788z3, i9, 33);
                        }
                        i4 = 1;
                    }
                    i8++;
                    iM134788z2 = iM134788z2;
                    i5 = 2;
                }
            } else if (iM134770h2 == 1952608120 && this.f156120n) {
                i5 = 2;
                if (this.f156119m.m134753a() < 2) {
                    throw new mw1("Unexpected subtitle format.");
                }
                float fM134788z = this.f156119m.m134788z() / this.f156125s;
                int i10 = u12.f159069a;
                fMax = Math.max(0.0f, Math.min(fM134788z, 0.95f));
            } else {
                i5 = 2;
            }
            this.f156119m.m134766e(iM134763d + iM134770h);
        }
        return new p02(new C22460ss.a().m140851a(spannableStringBuilder).m140849a(0, fMax).m140848a(0).m140852a());
    }
}
