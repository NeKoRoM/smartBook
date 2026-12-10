package com.google.android.exoplayer2.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class SubripDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: q */
    private static final Pattern f79064q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r */
    private static final Pattern f79065r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o */
    private final StringBuilder f79066o;

    /* JADX INFO: renamed from: p */
    private final ArrayList f79067p;

    public SubripDecoder() {
        super("SubripDecoder");
        this.f79066o = new StringBuilder();
        this.f79067p = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    private static long m72416A(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j3 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.m73586e(matcher.group(i3 + 2))) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (Long.parseLong((String) Assertions.m73586e(matcher.group(i3 + 3))) * 1000);
        String strGroup2 = matcher.group(i3 + 4);
        if (strGroup2 != null) {
            j3 += Long.parseLong(strGroup2);
        }
        return j3 * 1000;
    }

    /* JADX INFO: renamed from: B */
    private String m72417B(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f79065r.matcher(strTrim);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX INFO: renamed from: x */
    private Cue m72418x(Spanned spanned, String str) {
        byte b3;
        byte b4;
        Cue.Builder builderM72223o = new Cue.Builder().m72223o(spanned);
        if (str == null) {
            return builderM72223o.m72209a();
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
            builderM72223o.m72220l(0);
        } else if (b3 == 3 || b3 == 4 || b3 == 5) {
            builderM72223o.m72220l(2);
        } else {
            builderM72223o.m72220l(1);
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
            builderM72223o.m72217i(2);
        } else if (b4 == 3 || b4 == 4 || b4 == 5) {
            builderM72223o.m72217i(0);
        } else {
            builderM72223o.m72217i(1);
        }
        return builderM72223o.m72219k(m72420z(builderM72223o.m72212d())).m72216h(m72420z(builderM72223o.m72211c()), 0).m72209a();
    }

    /* JADX INFO: renamed from: y */
    private Charset m72419y(ParsableByteArray parsableByteArray) {
        Charset charsetM73848P = parsableByteArray.m73848P();
        return charsetM73848P != null ? charsetM73848P : Charsets.f85968c;
    }

    /* JADX INFO: renamed from: z */
    static float m72420z(int i3) {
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

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) {
        String str;
        ArrayList arrayList = new ArrayList();
        LongArray longArray = new LongArray();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i3);
        Charset charsetM72419y = m72419y(parsableByteArray);
        while (true) {
            String strM73871t = parsableByteArray.m73871t(charsetM72419y);
            int i4 = 0;
            if (strM73871t == null) {
                break;
            }
            if (strM73871t.length() != 0) {
                try {
                    Integer.parseInt(strM73871t);
                    String strM73871t2 = parsableByteArray.m73871t(charsetM72419y);
                    if (strM73871t2 == null) {
                        Log.m73742i("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f79064q.matcher(strM73871t2);
                    if (matcher.matches()) {
                        longArray.m73748a(m72416A(matcher, 1));
                        longArray.m73748a(m72416A(matcher, 6));
                        this.f79066o.setLength(0);
                        this.f79067p.clear();
                        for (String strM73871t3 = parsableByteArray.m73871t(charsetM72419y); !TextUtils.isEmpty(strM73871t3); strM73871t3 = parsableByteArray.m73871t(charsetM72419y)) {
                            if (this.f79066o.length() > 0) {
                                this.f79066o.append("<br>");
                            }
                            this.f79066o.append(m72417B(strM73871t3, this.f79067p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f79066o.toString());
                        while (true) {
                            if (i4 >= this.f79067p.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f79067p.get(i4);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i4++;
                        }
                        arrayList.add(m72418x(spannedFromHtml, str));
                        arrayList.add(Cue.f78760t);
                    } else {
                        Log.m73742i("SubripDecoder", "Skipping invalid timing: " + strM73871t2);
                    }
                } catch (NumberFormatException unused) {
                    Log.m73742i("SubripDecoder", "Skipping invalid index: " + strM73871t);
                }
            }
        }
        return new SubripSubtitle((Cue[]) arrayList.toArray(new Cue[0]), longArray.m73751d());
    }
}
