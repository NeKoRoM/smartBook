package androidx.media3.extractor.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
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
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class SsaParser implements SubtitleParser {

    /* JADX INFO: renamed from: g */
    private static final Pattern f45045g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a */
    private final boolean f45046a;

    /* JADX INFO: renamed from: b */
    private final SsaDialogueFormat f45047b;

    /* JADX INFO: renamed from: d */
    private Map f45049d;

    /* JADX INFO: renamed from: e */
    private float f45050e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    private float f45051f = -3.4028235E38f;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45048c = new ParsableByteArray();

    public SsaParser(List list) {
        if (list == null || list.isEmpty()) {
            this.f45046a = false;
            this.f45047b = null;
            return;
        }
        this.f45046a = true;
        String strM32929D = Util.m32929D((byte[]) list.get(0));
        Assertions.m32640a(strM32929D.startsWith("Format:"));
        this.f45047b = (SsaDialogueFormat) Assertions.m32644e(SsaDialogueFormat.m38054a(strM32929D));
        m38061j(new ParsableByteArray((byte[]) list.get(1)), Charsets.f85968c);
    }

    /* JADX INFO: renamed from: d */
    private static int m38055d(long j3, List list, List list2) {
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

    /* JADX INFO: renamed from: e */
    private static float m38056e(int i3) {
        if (i3 == 0) {
            return 0.05f;
        }
        if (i3 != 1) {
            return i3 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: f */
    private static Cue m38057f(String str, SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f3, float f4) {
        SpannableString spannableString = new SpannableString(str);
        Cue.Builder builderM32631o = new Cue.Builder().m32631o(spannableString);
        if (ssaStyle != null) {
            if (ssaStyle.f45054c != null) {
                spannableString.setSpan(new ForegroundColorSpan(ssaStyle.f45054c.intValue()), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f45061j == 3 && ssaStyle.f45055d != null) {
                spannableString.setSpan(new BackgroundColorSpan(ssaStyle.f45055d.intValue()), 0, spannableString.length(), 33);
            }
            float f5 = ssaStyle.f45056e;
            if (f5 != -3.4028235E38f && f4 != -3.4028235E38f) {
                builderM32631o.m32633q(f5 / f4, 1);
            }
            boolean z2 = ssaStyle.f45057f;
            if (z2 && ssaStyle.f45058g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z2) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f45058g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f45059h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f45060i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i3 = overrides.f45077a;
        if (i3 == -1) {
            i3 = ssaStyle != null ? ssaStyle.f45053b : -1;
        }
        builderM32631o.m32632p(m38067p(i3)).m32628l(m38066o(i3)).m32625i(m38065n(i3));
        PointF pointF = overrides.f45078b;
        if (pointF == null || f4 == -3.4028235E38f || f3 == -3.4028235E38f) {
            builderM32631o.m32627k(m38056e(builderM32631o.m32620d()));
            builderM32631o.m32624h(m38056e(builderM32631o.m32619c()), 0);
        } else {
            builderM32631o.m32627k(pointF.x / f3);
            builderM32631o.m32624h(overrides.f45078b.y / f4, 0);
        }
        return builderM32631o.m32617a();
    }

    /* JADX INFO: renamed from: g */
    private Charset m38058g(ParsableByteArray parsableByteArray) {
        Charset charsetM32847P = parsableByteArray.m32847P();
        return charsetM32847P != null ? charsetM32847P : Charsets.f85968c;
    }

    /* JADX INFO: renamed from: h */
    private void m38059h(String str, SsaDialogueFormat ssaDialogueFormat, List list, List list2) {
        int i3;
        Assertions.m32640a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(StringUtils.COMMA, ssaDialogueFormat.f45044e);
        if (strArrSplit.length != ssaDialogueFormat.f45044e) {
            Log.m32767i("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM38064m = m38064m(strArrSplit[ssaDialogueFormat.f45040a]);
        if (jM38064m == C16907C.TIME_UNSET) {
            Log.m32767i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM38064m2 = m38064m(strArrSplit[ssaDialogueFormat.f45041b]);
        if (jM38064m2 == C16907C.TIME_UNSET) {
            Log.m32767i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f45049d;
        SsaStyle ssaStyle = (map == null || (i3 = ssaDialogueFormat.f45042c) == -1) ? null : (SsaStyle) map.get(strArrSplit[i3].trim());
        String str2 = strArrSplit[ssaDialogueFormat.f45043d];
        Cue cueM38057f = m38057f(SsaStyle.Overrides.m38081d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.m38079b(str2), this.f45050e, this.f45051f);
        int iM38055d = m38055d(jM38064m2, list2, list);
        for (int iM38055d2 = m38055d(jM38064m, list2, list); iM38055d2 < iM38055d; iM38055d2++) {
            ((List) list.get(iM38055d2)).add(cueM38057f);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m38060i(ParsableByteArray parsableByteArray, List list, List list2, Charset charset) {
        SsaDialogueFormat ssaDialogueFormatM38054a = this.f45046a ? this.f45047b : null;
        while (true) {
            String strM32870t = parsableByteArray.m32870t(charset);
            if (strM32870t == null) {
                return;
            }
            if (strM32870t.startsWith("Format:")) {
                ssaDialogueFormatM38054a = SsaDialogueFormat.m38054a(strM32870t);
            } else if (strM32870t.startsWith("Dialogue:")) {
                if (ssaDialogueFormatM38054a == null) {
                    Log.m32767i("SsaParser", "Skipping dialogue line before complete format: " + strM32870t);
                } else {
                    m38059h(strM32870t, ssaDialogueFormatM38054a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m38061j(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM32870t = parsableByteArray.m32870t(charset);
            if (strM32870t == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM32870t)) {
                m38062k(parsableByteArray, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM32870t)) {
                this.f45049d = m38063l(parsableByteArray, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM32870t)) {
                Log.m32764f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM32870t)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m38062k(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM32870t = parsableByteArray.m32870t(charset);
            if (strM32870t == null) {
                return;
            }
            if (parsableByteArray.m32854a() != 0 && parsableByteArray.m32860h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strM32870t.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length == 2) {
                String strM79169e = Ascii.m79169e(strArrSplit[0].trim());
                strM79169e.hashCode();
                if (strM79169e.equals("playresx")) {
                    this.f45050e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM79169e.equals("playresy")) {
                    try {
                        this.f45051f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private static Map m38063l(ParsableByteArray parsableByteArray, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatM38077a = null;
        while (true) {
            String strM32870t = parsableByteArray.m32870t(charset);
            if (strM32870t == null || (parsableByteArray.m32854a() != 0 && parsableByteArray.m32860h(charset) == '[')) {
                break;
            }
            if (strM32870t.startsWith("Format:")) {
                formatM38077a = SsaStyle.Format.m38077a(strM32870t);
            } else if (strM32870t.startsWith("Style:")) {
                if (formatM38077a == null) {
                    Log.m32767i("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strM32870t);
                } else {
                    SsaStyle ssaStyleM38069b = SsaStyle.m38069b(strM32870t, formatM38077a);
                    if (ssaStyleM38069b != null) {
                        linkedHashMap.put(ssaStyleM38069b.f45052a, ssaStyleM38069b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    private static long m38064m(String str) {
        Matcher matcher = f45045g.matcher(str.trim());
        return !matcher.matches() ? C16907C.TIME_UNSET : (Long.parseLong((String) Util.m32999i(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.m32999i(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.m32999i(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.m32999i(matcher.group(4))) * 10000);
    }

    /* JADX INFO: renamed from: n */
    private static int m38065n(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                Log.m32767i("SsaParser", "Unknown alignment: " + i3);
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

    /* JADX INFO: renamed from: o */
    private static int m38066o(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                Log.m32767i("SsaParser", "Unknown alignment: " + i3);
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

    /* JADX INFO: renamed from: p */
    private static Layout.Alignment m38067p(int i3) {
        switch (i3) {
            case -1:
                return null;
            case 0:
            default:
                Log.m32767i("SsaParser", "Unknown alignment: " + i3);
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

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.f45048c.m32850S(bArr, i3 + i4);
        this.f45048c.m32852U(i3);
        Charset charsetM38058g = m38058g(this.f45048c);
        if (!this.f45046a) {
            m38061j(this.f45048c, charsetM38058g);
        }
        m38060i(this.f45048c, arrayList3, arrayList4, charsetM38058g);
        ArrayList arrayList5 = (outputOptions.f44851a == C16907C.TIME_UNSET || !outputOptions.f44852b) ? null : new ArrayList();
        int i5 = 0;
        while (i5 < arrayList3.size()) {
            List list = (List) arrayList3.get(i5);
            if (list.isEmpty() && i5 != 0) {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
            } else {
                if (i5 == arrayList3.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList4.get(i5)).longValue();
                long jLongValue2 = ((Long) arrayList4.get(i5 + 1)).longValue() - ((Long) arrayList4.get(i5)).longValue();
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                long j3 = outputOptions.f44851a;
                if (j3 == C16907C.TIME_UNSET || jLongValue >= j3) {
                    consumer.accept(new CuesWithTiming(list, jLongValue, jLongValue2));
                } else if (arrayList5 != null) {
                    arrayList5.add(new CuesWithTiming(list, jLongValue, jLongValue2));
                }
            }
            i5++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        }
        if (arrayList5 != null) {
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                consumer.accept((CuesWithTiming) it.next());
            }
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
