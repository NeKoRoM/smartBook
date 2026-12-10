package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class SubripParser implements SubtitleParser {

    /* JADX INFO: renamed from: d */
    private static final Pattern f45079d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: e */
    private static final Pattern f45080e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a */
    private final StringBuilder f45081a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private final ArrayList f45082b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45083c = new ParsableByteArray();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX INFO: renamed from: d */
    private Cue m38082d(Spanned spanned, String str) {
        byte b3;
        byte b4;
        Cue.Builder builderM32631o = new Cue.Builder().m32631o(spanned);
        if (str == null) {
            return builderM32631o.m32617a();
        }
        switch (str) {
            case "{\an1}":
                b3 = 0;
                break;
            case "{\an2}":
                b3 = 6;
                break;
            case "{\an3}":
                b3 = 3;
                break;
            case "{\an4}":
                b3 = 1;
                break;
            case "{\an5}":
                b3 = 7;
                break;
            case "{\an6}":
                b3 = 4;
                break;
            case "{\an7}":
                b3 = 2;
                break;
            case "{\an8}":
                b3 = 8;
                break;
            case "{\an9}":
                b3 = 5;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0 || b3 == 1 || b3 == 2) {
            builderM32631o.m32628l(0);
        } else if (b3 == 3 || b3 == 4 || b3 == 5) {
            builderM32631o.m32628l(2);
        } else {
            builderM32631o.m32628l(1);
        }
        switch (str) {
            case "{\an1}":
                b4 = 0;
                break;
            case "{\an2}":
                b4 = 1;
                break;
            case "{\an3}":
                b4 = 2;
                break;
            case "{\an4}":
                b4 = 6;
                break;
            case "{\an5}":
                b4 = 7;
                break;
            case "{\an6}":
                b4 = 8;
                break;
            case "{\an7}":
                b4 = 3;
                break;
            case "{\an8}":
                b4 = 4;
                break;
            case "{\an9}":
                b4 = 5;
                break;
            default:
                b4 = -1;
                break;
        }
        if (b4 == 0 || b4 == 1 || b4 == 2) {
            builderM32631o.m32625i(2);
        } else if (b4 == 3 || b4 == 4 || b4 == 5) {
            builderM32631o.m32625i(0);
        } else {
            builderM32631o.m32625i(1);
        }
        return builderM32631o.m32627k(m38084f(builderM32631o.m32620d())).m32624h(m38084f(builderM32631o.m32619c()), 0).m32617a();
    }

    /* JADX INFO: renamed from: e */
    private Charset m38083e(ParsableByteArray parsableByteArray) {
        Charset charsetM32847P = parsableByteArray.m32847P();
        return charsetM32847P != null ? charsetM32847P : Charsets.f85968c;
    }

    /* JADX INFO: renamed from: f */
    public static float m38084f(int i3) {
        if (i3 == 0) {
            return 0.08f;
        }
        if (i3 == 1) {
            return 0.5f;
        }
        if (i3 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: g */
    private static long m38085g(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j3 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.m32644e(matcher.group(i3 + 2))) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (Long.parseLong((String) Assertions.m32644e(matcher.group(i3 + 3))) * 1000);
        String strGroup2 = matcher.group(i3 + 4);
        if (strGroup2 != null) {
            j3 += Long.parseLong(strGroup2);
        }
        return j3 * 1000;
    }

    /* JADX INFO: renamed from: h */
    private String m38086h(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f45080e.matcher(strTrim);
        int i3 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i3;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i3 += length;
        }
        return sb.toString();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        String str;
        String str2;
        Consumer consumer2;
        Consumer consumer3 = consumer;
        String str3 = "SubripParser";
        this.f45083c.m32850S(bArr, i3 + i4);
        this.f45083c.m32852U(i3);
        Charset charsetM38083e = m38083e(this.f45083c);
        ArrayList arrayList = (outputOptions.f44851a == C16907C.TIME_UNSET || !outputOptions.f44852b) ? null : new ArrayList();
        while (true) {
            String strM32870t = this.f45083c.m32870t(charsetM38083e);
            if (strM32870t == null) {
                break;
            }
            if (strM32870t.length() != 0) {
                try {
                    Integer.parseInt(strM32870t);
                    String strM32870t2 = this.f45083c.m32870t(charsetM38083e);
                    if (strM32870t2 == null) {
                        Log.m32767i(str3, "Unexpected end");
                        break;
                    }
                    Matcher matcher = f45079d.matcher(strM32870t2);
                    if (matcher.matches()) {
                        long jM38085g = m38085g(matcher, 1);
                        long jM38085g2 = m38085g(matcher, 6);
                        int i5 = 0;
                        this.f45081a.setLength(0);
                        this.f45082b.clear();
                        String strM32870t3 = this.f45083c.m32870t(charsetM38083e);
                        while (!TextUtils.isEmpty(strM32870t3)) {
                            if (this.f45081a.length() > 0) {
                                this.f45081a.append("<br>");
                            }
                            this.f45081a.append(m38086h(strM32870t3, this.f45082b));
                            strM32870t3 = this.f45083c.m32870t(charsetM38083e);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f45081a.toString());
                        while (true) {
                            if (i5 >= this.f45082b.size()) {
                                str2 = null;
                                break;
                            }
                            str2 = (String) this.f45082b.get(i5);
                            if (str2.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        long j3 = outputOptions.f44851a;
                        if (j3 == C16907C.TIME_UNSET || jM38085g >= j3) {
                            consumer2 = consumer;
                            consumer2.accept(new CuesWithTiming(ImmutableList.m80194A(m38082d(spannedFromHtml, str2)), jM38085g, jM38085g2 - jM38085g));
                        } else {
                            if (arrayList != null) {
                                arrayList.add(new CuesWithTiming(ImmutableList.m80194A(m38082d(spannedFromHtml, str2)), jM38085g, jM38085g2 - jM38085g));
                            }
                            consumer2 = consumer;
                        }
                        consumer3 = consumer2;
                        str3 = str3;
                    } else {
                        str = str3;
                        Log.m32767i(str, "Skipping invalid timing: " + strM32870t2);
                        consumer3 = consumer3;
                        str3 = str;
                    }
                } catch (NumberFormatException unused) {
                    str = str3;
                    Log.m32767i(str, "Skipping invalid index: " + strM32870t);
                }
            }
        }
        Consumer consumer4 = consumer3;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                consumer4.accept((CuesWithTiming) it.next());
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
