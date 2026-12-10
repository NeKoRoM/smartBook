package com.applovin.impl;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.jl */
/* JADX INFO: loaded from: classes8.dex */
public final class C4514jl extends AbstractC4329ek {

    /* JADX INFO: renamed from: q */
    private static final Pattern f55551q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r */
    private static final Pattern f55552r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o */
    private final StringBuilder f55553o;

    /* JADX INFO: renamed from: p */
    private final ArrayList f55554p;

    public C4514jl() {
        super("SubripDecoder");
        this.f55553o = new StringBuilder();
        this.f55554p = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private static long m49088a(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j3 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(i3 + 2))) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(i3 + 3))) * 1000);
        String strGroup2 = matcher.group(i3 + 4);
        if (strGroup2 != null) {
            j3 += Long.parseLong(strGroup2);
        }
        return j3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX INFO: renamed from: a */
    private C4124a5 m49089a(Spanned spanned, String str) {
        byte b3;
        byte b4;
        C4124a5.b bVarM45780a = new C4124a5.b().m45780a(spanned);
        if (str == null) {
            return bVarM45780a.m45781a();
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
            bVarM45780a.m45785b(0);
        } else if (b3 == 3 || b3 == 4 || b3 == 5) {
            bVarM45780a.m45785b(2);
        } else {
            bVarM45780a.m45785b(1);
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
            bVarM45780a.m45777a(2);
        } else if (b4 == 3 || b4 == 4 || b4 == 5) {
            bVarM45780a.m45777a(0);
        } else {
            bVarM45780a.m45777a(1);
        }
        return bVarM45780a.m45783b(m49091b(bVarM45780a.m45790d())).m45776a(m49091b(bVarM45780a.m45787c()), 0).m45781a();
    }

    /* JADX INFO: renamed from: a */
    private String m49090a(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f55552r.matcher(strTrim);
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

    /* JADX INFO: renamed from: b */
    static float m49091b(int i3) {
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

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) {
        String str;
        ArrayList arrayList = new ArrayList();
        C4871qc c4871qc = new C4871qc();
        C4177ah c4177ah = new C4177ah(bArr, i3);
        while (true) {
            String strM46100l = c4177ah.m46100l();
            int i4 = 0;
            if (strM46100l == null) {
                break;
            }
            if (strM46100l.length() != 0) {
                try {
                    Integer.parseInt(strM46100l);
                    String strM46100l2 = c4177ah.m46100l();
                    if (strM46100l2 == null) {
                        AbstractC4791oc.m50452d("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f55551q.matcher(strM46100l2);
                    if (matcher.matches()) {
                        c4871qc.m50835a(m49088a(matcher, 1));
                        c4871qc.m50835a(m49088a(matcher, 6));
                        this.f55553o.setLength(0);
                        this.f55554p.clear();
                        for (String strM46100l3 = c4177ah.m46100l(); !TextUtils.isEmpty(strM46100l3); strM46100l3 = c4177ah.m46100l()) {
                            if (this.f55553o.length() > 0) {
                                this.f55553o.append("<br>");
                            }
                            this.f55553o.append(m49090a(strM46100l3, this.f55554p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f55553o.toString());
                        while (true) {
                            if (i4 >= this.f55554p.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f55554p.get(i4);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i4++;
                        }
                        arrayList.add(m49089a(spannedFromHtml, str));
                        arrayList.add(C4124a5.f52824s);
                    } else {
                        AbstractC4791oc.m50452d("SubripDecoder", "Skipping invalid timing: " + strM46100l2);
                    }
                } catch (NumberFormatException unused) {
                    AbstractC4791oc.m50452d("SubripDecoder", "Skipping invalid index: " + strM46100l);
                }
            }
        }
        return new C4551kl((C4124a5[]) arrayList.toArray(new C4124a5[0]), c4871qc.m50836b());
    }
}
