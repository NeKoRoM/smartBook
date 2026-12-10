package com.google.android.exoplayer2.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SsaDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: t */
    private static final Pattern f79024t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o */
    private final boolean f79025o;

    /* JADX INFO: renamed from: p */
    private final SsaDialogueFormat f79026p;

    /* JADX INFO: renamed from: q */
    private Map f79027q;

    /* JADX INFO: renamed from: r */
    private float f79028r;

    /* JADX INFO: renamed from: s */
    private float f79029s;

    public SsaDecoder(List list) {
        super("SsaDecoder");
        this.f79028r = -3.4028235E38f;
        this.f79029s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f79025o = false;
            this.f79026p = null;
            return;
        }
        this.f79025o = true;
        String strM73965E = Util.m73965E((byte[]) list.get(0));
        Assertions.m73582a(strM73965E.startsWith("Format:"));
        this.f79026p = (SsaDialogueFormat) Assertions.m73586e(SsaDialogueFormat.m72401a(strM73965E));
        m72391D(new ParsableByteArray((byte[]) list.get(1)), Charsets.f85968c);
    }

    /* JADX INFO: renamed from: A */
    private Charset m72388A(ParsableByteArray parsableByteArray) {
        Charset charsetM73848P = parsableByteArray.m73848P();
        return charsetM73848P != null ? charsetM73848P : Charsets.f85968c;
    }

    /* JADX INFO: renamed from: B */
    private void m72389B(String str, SsaDialogueFormat ssaDialogueFormat, List list, List list2) {
        int i3;
        Assertions.m73582a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(StringUtils.COMMA, ssaDialogueFormat.f79034e);
        if (strArrSplit.length != ssaDialogueFormat.f79034e) {
            Log.m73742i("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM72394G = m72394G(strArrSplit[ssaDialogueFormat.f79030a]);
        if (jM72394G == C16907C.TIME_UNSET) {
            Log.m73742i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long jM72394G2 = m72394G(strArrSplit[ssaDialogueFormat.f79031b]);
        if (jM72394G2 == C16907C.TIME_UNSET) {
            Log.m73742i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f79027q;
        SsaStyle ssaStyle = (map == null || (i3 = ssaDialogueFormat.f79032c) == -1) ? null : (SsaStyle) map.get(strArrSplit[i3].trim());
        String str2 = strArrSplit[ssaDialogueFormat.f79033d];
        Cue cueM72400z = m72400z(SsaStyle.Overrides.m72415d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.m72413b(str2), this.f79028r, this.f79029s);
        int iM72398x = m72398x(jM72394G2, list2, list);
        for (int iM72398x2 = m72398x(jM72394G, list2, list); iM72398x2 < iM72398x; iM72398x2++) {
            ((List) list.get(iM72398x2)).add(cueM72400z);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m72390C(ParsableByteArray parsableByteArray, List list, List list2, Charset charset) {
        SsaDialogueFormat ssaDialogueFormatM72401a = this.f79025o ? this.f79026p : null;
        while (true) {
            String strM73871t = parsableByteArray.m73871t(charset);
            if (strM73871t == null) {
                return;
            }
            if (strM73871t.startsWith("Format:")) {
                ssaDialogueFormatM72401a = SsaDialogueFormat.m72401a(strM73871t);
            } else if (strM73871t.startsWith("Dialogue:")) {
                if (ssaDialogueFormatM72401a == null) {
                    Log.m73742i("SsaDecoder", "Skipping dialogue line before complete format: " + strM73871t);
                } else {
                    m72389B(strM73871t, ssaDialogueFormatM72401a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private void m72391D(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM73871t = parsableByteArray.m73871t(charset);
            if (strM73871t == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM73871t)) {
                m72392E(parsableByteArray, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM73871t)) {
                this.f79027q = m72393F(parsableByteArray, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM73871t)) {
                Log.m73739f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM73871t)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m72392E(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM73871t = parsableByteArray.m73871t(charset);
            if (strM73871t == null) {
                return;
            }
            if (parsableByteArray.m73855a() != 0 && parsableByteArray.m73861h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strM73871t.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length == 2) {
                String strM79169e = Ascii.m79169e(strArrSplit[0].trim());
                strM79169e.hashCode();
                if (strM79169e.equals("playresx")) {
                    this.f79028r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM79169e.equals("playresy")) {
                    try {
                        this.f79029s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private static Map m72393F(ParsableByteArray parsableByteArray, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatM72411a = null;
        while (true) {
            String strM73871t = parsableByteArray.m73871t(charset);
            if (strM73871t == null || (parsableByteArray.m73855a() != 0 && parsableByteArray.m73861h(charset) == '[')) {
                break;
            }
            if (strM73871t.startsWith("Format:")) {
                formatM72411a = SsaStyle.Format.m72411a(strM73871t);
            } else if (strM73871t.startsWith("Style:")) {
                if (formatM72411a == null) {
                    Log.m73742i("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strM73871t);
                } else {
                    SsaStyle ssaStyleM72403b = SsaStyle.m72403b(strM73871t, formatM72411a);
                    if (ssaStyleM72403b != null) {
                        linkedHashMap.put(ssaStyleM72403b.f79035a, ssaStyleM72403b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: G */
    private static long m72394G(String str) {
        Matcher matcher = f79024t.matcher(str.trim());
        return !matcher.matches() ? C16907C.TIME_UNSET : (Long.parseLong((String) Util.m74036j(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.m74036j(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.m74036j(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.m74036j(matcher.group(4))) * 10000);
    }

    /* JADX INFO: renamed from: H */
    private static int m72395H(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                Log.m73742i("SsaDecoder", "Unknown alignment: " + i3);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* JADX INFO: renamed from: I */
    private static int m72396I(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                Log.m73742i("SsaDecoder", "Unknown alignment: " + i3);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    /* JADX INFO: renamed from: J */
    private static Layout.Alignment m72397J(int i3) {
        switch (i3) {
            case -1:
                return null;
            case 0:
            default:
                Log.m73742i("SsaDecoder", "Unknown alignment: " + i3);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    /* JADX INFO: renamed from: x */
    private static int m72398x(long j3, List list, List list2) {
        int i3;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i3 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j3) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j3) {
                i3 = size + 1;
                break;
            }
            size--;
        }
        list.add(i3, Long.valueOf(j3));
        list2.add(i3, i3 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i3 - 1)));
        return i3;
    }

    /* JADX INFO: renamed from: y */
    private static float m72399y(int i3) {
        if (i3 == 0) {
            return 0.05f;
        }
        if (i3 != 1) {
            return i3 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: z */
    private static Cue m72400z(String str, SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f3, float f4) {
        SpannableString spannableString = new SpannableString(str);
        Cue.Builder builderM72223o = new Cue.Builder().m72223o(spannableString);
        if (ssaStyle != null) {
            if (ssaStyle.f79037c != null) {
                spannableString.setSpan(new ForegroundColorSpan(ssaStyle.f79037c.intValue()), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f79044j == 3 && ssaStyle.f79038d != null) {
                spannableString.setSpan(new BackgroundColorSpan(ssaStyle.f79038d.intValue()), 0, spannableString.length(), 33);
            }
            float f5 = ssaStyle.f79039e;
            if (f5 != -3.4028235E38f && f4 != -3.4028235E38f) {
                builderM72223o.m72225q(f5 / f4, 1);
            }
            boolean z2 = ssaStyle.f79040f;
            if (z2 && ssaStyle.f79041g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z2) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f79041g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f79042h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f79043i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i3 = overrides.f79060a;
        if (i3 == -1) {
            i3 = ssaStyle != null ? ssaStyle.f79036b : -1;
        }
        builderM72223o.m72224p(m72397J(i3)).m72220l(m72396I(i3)).m72217i(m72395H(i3));
        PointF pointF = overrides.f79061b;
        if (pointF == null || f4 == -3.4028235E38f || f3 == -3.4028235E38f) {
            builderM72223o.m72219k(m72399y(builderM72223o.m72212d()));
            builderM72223o.m72216h(m72399y(builderM72223o.m72211c()), 0);
        } else {
            builderM72223o.m72219k(pointF.x / f3);
            builderM72223o.m72216h(overrides.f79061b.y / f4, 0);
        }
        return builderM72223o.m72209a();
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i3);
        Charset charsetM72388A = m72388A(parsableByteArray);
        if (!this.f79025o) {
            m72391D(parsableByteArray, charsetM72388A);
        }
        m72390C(parsableByteArray, arrayList, arrayList2, charsetM72388A);
        return new SsaSubtitle(arrayList, arrayList2);
    }
}
