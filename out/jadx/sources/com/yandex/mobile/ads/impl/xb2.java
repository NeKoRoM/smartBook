package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class xb2 {

    /* JADX INFO: renamed from: c */
    private static final Pattern f160834c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f160835d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    private final ca1 f160836a = new ca1();

    /* JADX INFO: renamed from: b */
    private final StringBuilder f160837b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    private static String m142701a(ca1 ca1Var, StringBuilder sb) {
        boolean z2 = false;
        sb.setLength(0);
        int iM134763d = ca1Var.m134763d();
        int iM134765e = ca1Var.m134765e();
        while (iM134763d < iM134765e && !z2) {
            char c3 = (char) ca1Var.m134762c()[iM134763d];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z2 = true;
            } else {
                iM134763d++;
                sb.append(c3);
            }
        }
        ca1Var.m134768f(iM134763d - ca1Var.m134763d());
        return sb.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    static String m142702b(ca1 ca1Var, StringBuilder sb) {
        m142703b(ca1Var);
        if (ca1Var.m134753a() == 0) {
            return null;
        }
        String strM142701a = m142701a(ca1Var, sb);
        if (!"".equals(strM142701a)) {
            return strM142701a;
        }
        return "" + ((char) ca1Var.m134782t());
    }

    /* JADX INFO: renamed from: b */
    static void m142703b(ca1 ca1Var) {
        while (true) {
            for (boolean z2 = true; ca1Var.m134753a() > 0 && z2; z2 = false) {
                char c3 = (char) ca1Var.m134762c()[ca1Var.m134763d()];
                if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
                    ca1Var.m134768f(1);
                } else {
                    int iM134763d = ca1Var.m134763d();
                    int iM134765e = ca1Var.m134765e();
                    byte[] bArrM134762c = ca1Var.m134762c();
                    int i3 = iM134763d + 2;
                    if (i3 <= iM134765e) {
                        int i4 = iM134763d + 1;
                        if (bArrM134762c[iM134763d] == 47 && bArrM134762c[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= iM134765e) {
                                    break;
                                }
                                if (((char) bArrM134762c[i3]) == '*' && ((char) bArrM134762c[i5]) == '/') {
                                    i3 += 2;
                                    iM134765e = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            ca1Var.m134768f(iM134765e - ca1Var.m134763d());
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x0203  */
    /* JADX WARN: Code duplicated, block: B:110:0x020b  */
    /* JADX WARN: Code duplicated, block: B:116:0x021e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0224  */
    /* JADX WARN: Code duplicated, block: B:120:0x022c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:123:0x0239  */
    /* JADX WARN: Code duplicated, block: B:125:0x0241  */
    /* JADX WARN: Code duplicated, block: B:126:0x0246  */
    /* JADX WARN: Code duplicated, block: B:128:0x024e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0256  */
    /* JADX WARN: Code duplicated, block: B:131:0x025b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0263  */
    /* JADX WARN: Code duplicated, block: B:135:0x026b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x0278  */
    /* JADX WARN: Code duplicated, block: B:140:0x0288  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:147:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x02be  */
    /* JADX WARN: Code duplicated, block: B:151:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x015b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d7  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x0288, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final ArrayList m142704a(ca1 ca1Var) {
        String strSubstring;
        String string;
        Matcher matcher;
        String strGroup;
        boolean z2;
        int i3 = -1;
        int i4 = 0;
        this.f160837b.setLength(0);
        int iM134763d = ca1Var.m134763d();
        while (!TextUtils.isEmpty(ca1Var.m134772j())) {
        }
        this.f160836a.m134756a(ca1Var.m134763d(), ca1Var.m134762c());
        this.f160836a.m134766e(iM134763d);
        ArrayList arrayList = new ArrayList();
        while (true) {
            ca1 ca1Var2 = this.f160836a;
            StringBuilder sb = this.f160837b;
            m142703b(ca1Var2);
            if (ca1Var2.m134753a() >= 5 && "::cue".equals(ca1Var2.m134754a(5, C21557em.f152019c))) {
                int iM134763d2 = ca1Var2.m134763d();
                String strM142702b = m142702b(ca1Var2, sb);
                if (strM142702b == null) {
                    strSubstring = null;
                } else if ("{".equals(strM142702b)) {
                    ca1Var2.m134766e(iM134763d2);
                    strSubstring = "";
                } else {
                    if ("(".equals(strM142702b)) {
                        int iM134763d3 = ca1Var2.m134763d();
                        int iM134765e = ca1Var2.m134765e();
                        while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iM134763d3 < iM134765e && !z3) {
                                    int i5 = iM134763d3 + 1;
                                    if (((char) ca1Var2.m134762c()[iM134763d3]) == ')') {
                                        iM134763d3 = i5;
                                        z3 = true;
                                    } else {
                                        iM134763d3 = i5;
                                    }
                                }
                            }
                        }
                        strSubstring = ca1Var2.m134754a((iM134763d3 + i3) - ca1Var2.m134763d(), C21557em.f152019c).trim();
                    } else {
                        strSubstring = null;
                    }
                    if (!")".equals(m142702b(ca1Var2, sb))) {
                        strSubstring = null;
                    }
                }
            } else {
                strSubstring = null;
            }
            if (strSubstring == null || !"{".equals(m142702b(this.f160836a, this.f160837b))) {
                return arrayList;
            }
            yb2 yb2Var = new yb2();
            if (!"".equals(strSubstring)) {
                int iIndexOf = strSubstring.indexOf(91);
                if (iIndexOf != i3) {
                    Matcher matcher2 = f160834c.matcher(strSubstring.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        yb2Var.m143161d(strGroup2);
                    }
                    strSubstring = strSubstring.substring(i4, iIndexOf);
                }
                int i6 = u12.f159069a;
                String[] strArrSplit = strSubstring.split("\\.", i3);
                String str = strArrSplit[i4];
                int iIndexOf2 = str.indexOf(35);
                if (iIndexOf2 != i3) {
                    yb2Var.m143158c(str.substring(i4, iIndexOf2));
                    yb2Var.m143154b(str.substring(iIndexOf2 + 1));
                } else {
                    yb2Var.m143158c(str);
                }
                if (strArrSplit.length > 1) {
                    yb2Var.m143152a((String[]) u12.m141304a(strArrSplit, strArrSplit.length));
                }
            }
            boolean z4 = false;
            String strM142702b2 = null;
            while (!z4) {
                int iM134763d4 = this.f160836a.m134763d();
                strM142702b2 = m142702b(this.f160836a, this.f160837b);
                boolean z5 = strM142702b2 == null || "}".equals(strM142702b2);
                if (!z5) {
                    this.f160836a.m134766e(iM134763d4);
                    ca1 ca1Var3 = this.f160836a;
                    StringBuilder sb2 = this.f160837b;
                    m142703b(ca1Var3);
                    String strM142701a = m142701a(ca1Var3, sb2);
                    if (!"".equals(strM142701a) && StringUtils.PROCESS_POSTFIX_DELIMITER.equals(m142702b(ca1Var3, sb2))) {
                        m142703b(ca1Var3);
                        StringBuilder sb3 = new StringBuilder();
                        boolean z6 = false;
                        while (true) {
                            if (z6) {
                                string = sb3.toString();
                            } else {
                                int iM134763d5 = ca1Var3.m134763d();
                                String strM142702b3 = m142702b(ca1Var3, sb2);
                                if (strM142702b3 == null) {
                                    string = null;
                                } else if ("}".equals(strM142702b3) || Word.TAGS_SPLITTER.equals(strM142702b3)) {
                                    ca1Var3.m134766e(iM134763d5);
                                    z6 = true;
                                } else {
                                    sb3.append(strM142702b3);
                                }
                            }
                        }
                        if (string != null && !"".equals(string)) {
                            int iM134763d6 = ca1Var3.m134763d();
                            String strM142702b4 = m142702b(ca1Var3, sb2);
                            if (Word.TAGS_SPLITTER.equals(strM142702b4)) {
                                if ("color".equals(strM142701a)) {
                                    yb2Var.m143153b(C21806io.m137555a(string));
                                } else if ("background-color".equals(strM142701a)) {
                                    yb2Var.m143149a(C21806io.m137555a(string));
                                } else if ("ruby-position".equals(strM142701a)) {
                                    if ("over".equals(string)) {
                                        yb2Var.m143160d(1);
                                    } else if ("under".equals(string)) {
                                        yb2Var.m143160d(2);
                                    }
                                } else if ("text-combine-upright".equals(strM142701a)) {
                                    if ("all".equals(string)) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    yb2Var.m143151a(z2);
                                } else if ("text-decoration".equals(strM142701a)) {
                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                        yb2Var.m143172o();
                                    }
                                } else if ("font-family".equals(strM142701a)) {
                                    yb2Var.m143150a(string);
                                } else if ("font-weight".equals(strM142701a)) {
                                    if (TtmlNode.BOLD.equals(string)) {
                                        yb2Var.m143170m();
                                    }
                                } else if ("font-style".equals(strM142701a)) {
                                    if (TtmlNode.ITALIC.equals(string)) {
                                        yb2Var.m143171n();
                                    }
                                } else if ("font-size".equals(strM142701a)) {
                                    matcher = f160835d.matcher(C21863je.m137755b(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        switch (strGroup) {
                                            case "%":
                                                yb2Var.m143157c(3);
                                                break;
                                            case "em":
                                                yb2Var.m143157c(2);
                                                break;
                                            case "px":
                                                yb2Var.m143157c(1);
                                                break;
                                            default:
                                                throw new IllegalStateException();
                                        }
                                        String strGroup3 = matcher.group(1);
                                        strGroup3.getClass();
                                        yb2Var.m143148a(Float.parseFloat(strGroup3));
                                    } else {
                                        oo0.m139506d("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    }
                                }
                            } else if ("}".equals(strM142702b4)) {
                                ca1Var3.m134766e(iM134763d6);
                                if ("color".equals(strM142701a)) {
                                    yb2Var.m143153b(C21806io.m137555a(string));
                                } else if ("background-color".equals(strM142701a)) {
                                    yb2Var.m143149a(C21806io.m137555a(string));
                                } else if ("ruby-position".equals(strM142701a)) {
                                    if ("over".equals(string)) {
                                        yb2Var.m143160d(1);
                                    } else if ("under".equals(string)) {
                                        yb2Var.m143160d(2);
                                    }
                                } else if ("text-combine-upright".equals(strM142701a)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    yb2Var.m143151a(z2);
                                } else if ("text-decoration".equals(strM142701a)) {
                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                        yb2Var.m143172o();
                                    }
                                } else if ("font-family".equals(strM142701a)) {
                                    yb2Var.m143150a(string);
                                } else if ("font-weight".equals(strM142701a)) {
                                    if (TtmlNode.BOLD.equals(string)) {
                                        yb2Var.m143170m();
                                    }
                                } else if ("font-style".equals(strM142701a)) {
                                    if (TtmlNode.ITALIC.equals(string)) {
                                        yb2Var.m143171n();
                                    }
                                } else if ("font-size".equals(strM142701a)) {
                                    matcher = f160835d.matcher(C21863je.m137755b(string));
                                    if (matcher.matches()) {
                                        oo0.m139506d("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        switch (strGroup) {
                                            case 37:
                                                if (strGroup.equals("%")) {
                                                }
                                                break;
                                            case 3240:
                                                if (strGroup.equals("em")) {
                                                }
                                                break;
                                            case 3592:
                                                if (strGroup.equals("px")) {
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 808
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.xb2.m142704a(com.yandex.mobile.ads.impl.ca1):java.util.ArrayList");
                                    }
                                }
