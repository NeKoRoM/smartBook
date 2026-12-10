package com.applovin.impl;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.lp */
/* JADX INFO: loaded from: classes6.dex */
public final class C4592lp extends AbstractC4329ek {

    /* JADX INFO: renamed from: o */
    private final C4177ah f56137o;

    /* JADX INFO: renamed from: p */
    private final boolean f56138p;

    /* JADX INFO: renamed from: q */
    private final int f56139q;

    /* JADX INFO: renamed from: r */
    private final int f56140r;

    /* JADX INFO: renamed from: s */
    private final String f56141s;

    /* JADX INFO: renamed from: t */
    private final float f56142t;

    /* JADX INFO: renamed from: u */
    private final int f56143u;

    public C4592lp(List list) {
        super("Tx3gDecoder");
        this.f56137o = new C4177ah();
        int size = list.size();
        String str = C16907C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f56139q = 0;
            this.f56140r = -1;
            this.f56141s = C16907C.SANS_SERIF_NAME;
            this.f56138p = false;
            this.f56142t = 0.85f;
            this.f56143u = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f56139q = bArr[24];
        this.f56140r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f56141s = "Serif".equals(AbstractC5288xp.m53938a(bArr, 43, bArr.length - 43)) ? C16907C.SERIF_NAME : str;
        int i3 = bArr[25] * Ascii.DC4;
        this.f56143u = i3;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f56138p = z2;
        if (z2) {
            this.f56142t = AbstractC5288xp.m53910a(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3, 0.0f, 0.95f);
        } else {
            this.f56142t = 0.85f;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m49600a(C4177ah c4177ah) throws C4837pl {
        char cM46092f;
        m49604a(c4177ah.m46076a() >= 2);
        int iM46074C = c4177ah.m46074C();
        if (iM46074C == 0) {
            return "";
        }
        return (c4177ah.m46076a() < 2 || !((cM46092f = c4177ah.m46092f()) == 65279 || cM46092f == 65534)) ? c4177ah.m46078a(iM46074C, Charsets.UTF_8) : c4177ah.m46078a(iM46074C, Charsets.UTF_16);
    }

    /* JADX INFO: renamed from: a */
    private static void m49601a(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i3 >>> 8) | ((i3 & 255) << 24)), i5, i6, i7 | 33);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m49602a(SpannableStringBuilder spannableStringBuilder, String str, int i3, int i4) {
        if (str != C16907C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i3, i4, 16711713);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49603a(C4177ah c4177ah, SpannableStringBuilder spannableStringBuilder) throws C4837pl {
        m49604a(c4177ah.m46076a() >= 12);
        int iM46074C = c4177ah.m46074C();
        int iM46074C2 = c4177ah.m46074C();
        c4177ah.m46095g(2);
        int iM46111w = c4177ah.m46111w();
        c4177ah.m46095g(1);
        int iM46098j = c4177ah.m46098j();
        if (iM46074C2 > spannableStringBuilder.length()) {
            AbstractC4791oc.m50452d("Tx3gDecoder", "Truncating styl end (" + iM46074C2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM46074C2 = spannableStringBuilder.length();
        }
        if (iM46074C < iM46074C2) {
            int i3 = iM46074C2;
            m49605b(spannableStringBuilder, iM46111w, this.f56139q, iM46074C, i3, 0);
            m49601a(spannableStringBuilder, iM46098j, this.f56140r, iM46074C, i3, 0);
            return;
        }
        AbstractC4791oc.m50452d("Tx3gDecoder", "Ignoring styl with start (" + iM46074C + ") >= end (" + iM46074C2 + ").");
    }

    /* JADX INFO: renamed from: a */
    private static void m49604a(boolean z2) throws C4837pl {
        if (!z2) {
            throw new C4837pl("Unexpected subtitle format.");
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m49605b(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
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

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) throws C4837pl {
        this.f56137o.m46082a(bArr, i3);
        String strM49600a = m49600a(this.f56137o);
        if (strM49600a.isEmpty()) {
            return C4730mp.f56810b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM49600a);
        m49605b(spannableStringBuilder, this.f56139q, 0, 0, spannableStringBuilder.length(), 16711680);
        m49601a(spannableStringBuilder, this.f56140r, -1, 0, spannableStringBuilder.length(), 16711680);
        m49602a(spannableStringBuilder, this.f56141s, 0, spannableStringBuilder.length());
        float fM53910a = this.f56142t;
        while (this.f56137o.m46076a() >= 8) {
            int iM46088d = this.f56137o.m46088d();
            int iM46098j = this.f56137o.m46098j();
            int iM46098j2 = this.f56137o.m46098j();
            if (iM46098j2 == 1937013100) {
                m49604a(this.f56137o.m46076a() >= 2);
                int iM46074C = this.f56137o.m46074C();
                for (int i4 = 0; i4 < iM46074C; i4++) {
                    m49603a(this.f56137o, spannableStringBuilder);
                }
            } else if (iM46098j2 == 1952608120 && this.f56138p) {
                m49604a(this.f56137o.m46076a() >= 2);
                fM53910a = AbstractC5288xp.m53910a(this.f56137o.m46074C() / this.f56143u, 0.0f, 0.95f);
            }
            this.f56137o.m46093f(iM46088d + iM46098j);
        }
        return new C4730mp(new C4124a5.b().m45780a(spannableStringBuilder).m45776a(fM53910a, 0).m45777a(0).m45781a());
    }
}
