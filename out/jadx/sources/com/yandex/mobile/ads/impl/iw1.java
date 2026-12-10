package com.yandex.mobile.ads.impl;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class iw1 extends as1 {

    /* JADX INFO: renamed from: o */
    private static final Pattern f153943o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: p */
    private static final Pattern f153944p = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: m */
    private final StringBuilder f153945m = new StringBuilder();

    /* JADX INFO: renamed from: n */
    private final ArrayList<String> f153946n = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    private static long m137604a(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j3 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i3 + 2);
        strGroup2.getClass();
        long j4 = (Long.parseLong(strGroup2) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + j3;
        String strGroup3 = matcher.group(i3 + 3);
        strGroup3.getClass();
        long j5 = (Long.parseLong(strGroup3) * 1000) + j4;
        String strGroup4 = matcher.group(i3 + 4);
        if (strGroup4 != null) {
            j5 += Long.parseLong(strGroup4);
        }
        return j5 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) {
        String str;
        byte b3;
        byte b4;
        int i4;
        float f3;
        int i5;
        C22460ss c22460ssM140852a;
        this = this;
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        qo0 qo0Var = new qo0(0);
        ca1 ca1Var = new ca1(i3, bArr);
        while (true) {
            String strM134772j = ca1Var.m134772j();
            if (strM134772j != null) {
                if (strM134772j.length() != 0) {
                    try {
                        Integer.parseInt(strM134772j);
                        String strM134772j2 = ca1Var.m134772j();
                        if (strM134772j2 == null) {
                            oo0.m139506d("SubripDecoder", "Unexpected end");
                        } else {
                            Matcher matcher = f153943o.matcher(strM134772j2);
                            if (matcher.matches()) {
                                qo0Var.m140106a(m137604a(matcher, 1));
                                qo0Var.m140106a(m137604a(matcher, 6));
                                this.f153945m.setLength(i6);
                                this.f153946n.clear();
                                for (String strM134772j3 = ca1Var.m134772j(); !TextUtils.isEmpty(strM134772j3); strM134772j3 = ca1Var.m134772j()) {
                                    if (this.f153945m.length() > 0) {
                                        this.f153945m.append("<br>");
                                    }
                                    StringBuilder sb = this.f153945m;
                                    ArrayList<String> arrayList2 = this.f153946n;
                                    String strTrim = strM134772j3.trim();
                                    StringBuilder sb2 = new StringBuilder(strTrim);
                                    Matcher matcher2 = f153944p.matcher(strTrim);
                                    int i7 = 0;
                                    while (matcher2.find()) {
                                        String strGroup = matcher2.group();
                                        arrayList2.add(strGroup);
                                        int iStart = matcher2.start() - i7;
                                        int length = strGroup.length();
                                        sb2.replace(iStart, iStart + length, "");
                                        i7 += length;
                                    }
                                    sb.append(sb2.toString());
                                }
                                Spanned spannedFromHtml = Html.fromHtml(this.f153945m.toString());
                                int i8 = 0;
                                while (true) {
                                    if (i8 < this.f153946n.size()) {
                                        str = this.f153946n.get(i8);
                                        if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                            i8++;
                                        }
                                    } else {
                                        str = null;
                                    }
                                }
                                C22460ss.a aVarM140851a = new C22460ss.a().m140851a(spannedFromHtml);
                                if (str == null) {
                                    c22460ssM140852a = aVarM140851a.m140852a();
                                } else {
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
                                        aVarM140851a.m140856b(0);
                                    } else if (b3 == 3 || b3 == 4 || b3 == 5) {
                                        aVarM140851a.m140856b(2);
                                    } else {
                                        aVarM140851a.m140856b(1);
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
                                        i4 = 2;
                                        aVarM140851a.m140848a(2);
                                    } else {
                                        if (b4 == 3 || b4 == 4 || b4 == 5) {
                                            aVarM140851a.m140848a(0);
                                        } else {
                                            aVarM140851a.m140848a(1);
                                        }
                                        i4 = 2;
                                    }
                                    int iM140859c = aVarM140851a.m140859c();
                                    float f4 = 0.5f;
                                    if (iM140859c == 0) {
                                        f3 = 0.08f;
                                    } else if (iM140859c == 1) {
                                        f3 = 0.5f;
                                    } else {
                                        if (iM140859c != i4) {
                                            throw new IllegalArgumentException();
                                        }
                                        f3 = 0.92f;
                                    }
                                    C22460ss.a aVarM140855b = aVarM140851a.m140855b(f3);
                                    int iM140854b = aVarM140851a.m140854b();
                                    if (iM140854b != 0) {
                                        if (iM140854b != 1) {
                                            if (iM140854b != 2) {
                                                throw new IllegalArgumentException();
                                            }
                                            i5 = 0;
                                            f4 = 0.92f;
                                        }
                                        c22460ssM140852a = aVarM140855b.m140849a(i5, f4).m140852a();
                                    } else {
                                        f4 = 0.08f;
                                    }
                                    i5 = 0;
                                    c22460ssM140852a = aVarM140855b.m140849a(i5, f4).m140852a();
                                }
                                arrayList.add(c22460ssM140852a);
                                arrayList.add(C22460ss.f158448s);
                                ca1Var = ca1Var;
                                qo0Var = qo0Var;
                            } else {
                                oo0.m139506d("SubripDecoder", "Skipping invalid timing: ".concat(strM134772j2));
                            }
                            i6 = 0;
                        }
                    } catch (NumberFormatException unused) {
                        oo0.m139506d("SubripDecoder", "Skipping invalid index: ".concat(strM134772j));
                    }
                }
            }
        }
        return new jw1((C22460ss[]) arrayList.toArray(new C22460ss[0]), qo0Var.m140107b());
    }
}
