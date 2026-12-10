package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes11.dex */
public final class zzali implements zzaki {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzalg zzh = new zzalg(30.0f, 1, 1);

    public zzali() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    private static long zzc(String str, zzalg zzalgVar) throws zzake {
        double d3;
        double d4;
        Matcher matcher = zzc.matcher(str);
        byte b3 = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j3 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j4 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d5 = j3 + j4;
            double d6 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d7 = 0.0d;
            double d8 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d9 = d5 + d6;
            String strGroup5 = matcher.group(5);
            double d10 = strGroup5 != null ? Long.parseLong(strGroup5) / zzalgVar.zza : 0.0d;
            double d11 = d9 + d8;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d7 = (Long.parseLong(strGroup6) / ((double) zzalgVar.zzb)) / ((double) zzalgVar.zza);
            }
            return (long) ((d11 + d10 + d7) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            throw new zzake("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d12 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            if (iHashCode == 116 && strGroup8.equals("t")) {
                                b3 = 5;
                            } else {
                                b3 = -1;
                            }
                        } else if (!strGroup8.equals("s")) {
                            b3 = -1;
                        }
                    } else if (strGroup8.equals("ms")) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                } else if (strGroup8.equals("m")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (strGroup8.equals("h")) {
                b3 = 0;
            } else {
                b3 = -1;
            }
        } else if (strGroup8.equals("f")) {
            b3 = 4;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            if (b3 != 1) {
                if (b3 == 3) {
                    d4 = 1000.0d;
                } else if (b3 == 4) {
                    d4 = zzalgVar.zza;
                } else if (b3 == 5) {
                    d4 = zzalgVar.zzc;
                }
                d12 /= d4;
            } else {
                d3 = 60.0d;
            }
            return (long) (d12 * 1000000.0d);
        }
        d3 = 3600.0d;
        d12 *= d3;
        return (long) (d12 * 1000000.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Nullable
    private static Layout.Alignment zzd(String str) {
        byte b3;
        switch (zzfwa.zza(str)) {
            case "center":
                b3 = 4;
                break;
            case "end":
                b3 = 3;
                break;
            case "left":
                b3 = 0;
                break;
            case "right":
                b3 = 2;
                break;
            case "start":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0 || b3 == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (b3 == 2 || b3 == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (b3 != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private static zzall zze(@Nullable zzall zzallVar) {
        return zzallVar == null ? new zzall() : zzallVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static zzall zzf(XmlPullParser xmlPullParser, zzall zzallVar) {
        byte b3;
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z2 = false;
        zzall zzallVarZze = zzallVar;
        int i3 = 0;
        while (i3 < attributeCount) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            byte b4 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case -1224696685:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case -1065511464:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case -879295043:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case -734428249:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 3355:
                    if (!attributeName.equals("id")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 3511770:
                    if (!attributeName.equals("ruby")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case 94842723:
                    if (!attributeName.equals("color")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 109403361:
                    if (!attributeName.equals("shear")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 110138194:
                    if (!attributeName.equals("textCombine")) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case 365601008:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 921125321:
                    if (!attributeName.equals("textEmphasis")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 1115953443:
                    if (!attributeName.equals("rubyPosition")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 1287124693:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 1754920356:
                    if (!attributeName.equals("multiRowAlign")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzs(attributeValue);
                    }
                    break;
                case 1:
                    zzallVarZze = zze(zzallVarZze);
                    try {
                        zzallVarZze.zzm(zzde.zzb(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        zzdt.zzf("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 2:
                    zzallVarZze = zze(zzallVarZze);
                    try {
                        zzallVarZze.zzo(zzde.zzb(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        zzdt.zzf("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 3:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzp(attributeValue);
                    break;
                case 4:
                    try {
                        zzallVarZze = zze(zzallVarZze);
                        int i4 = zzen.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                throw new zzake("Invalid number of entries for fontSize: " + length + ".");
                            }
                            matcher = zze.matcher(strArrSplit[1]);
                            zzdt.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            throw new zzake("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                        String strGroup = matcher.group(3);
                        if (strGroup == null) {
                            throw null;
                        }
                        int iHashCode = strGroup.hashCode();
                        if (iHashCode != 37) {
                            if (iHashCode != 3240) {
                                if (iHashCode == 3592 && strGroup.equals("px")) {
                                    b4 = 0;
                                }
                            } else if (strGroup.equals("em")) {
                                b4 = 1;
                            }
                        } else if (strGroup.equals("%")) {
                            b4 = 2;
                        }
                        if (b4 == 0) {
                            zzallVarZze.zzr(1);
                        } else if (b4 == 1) {
                            zzallVarZze.zzr(2);
                        } else {
                            if (b4 != 2) {
                                throw new zzake("Invalid unit for fontSize: '" + strGroup + "'.");
                            }
                            zzallVarZze.zzr(3);
                        }
                        String strGroup2 = matcher.group(1);
                        if (strGroup2 == null) {
                            throw null;
                        }
                        zzallVarZze.zzq(Float.parseFloat(strGroup2));
                    } catch (zzake unused3) {
                        zzdt.zzf("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 5:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzn(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzt(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzz(zzd(attributeValue));
                    break;
                case 8:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzv(zzd(attributeValue));
                    break;
                case 9:
                    String strZza = zzfwa.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals("none")) {
                            b4 = 0;
                        }
                    } else if (strZza.equals("all")) {
                        b4 = 1;
                    }
                    if (b4 == 0) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzA(z2);
                    } else if (b4 == 1) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzA(true);
                    }
                    break;
                case 10:
                    String strZza2 = zzfwa.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                b4 = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                b4 = 0;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                b4 = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                b4 = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                b4 = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals("text")) {
                                b4 = 3;
                            }
                            break;
                    }
                    if (b4 == 0) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzx(1);
                    } else if (b4 == 1 || b4 == 2) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzx(2);
                    } else if (b4 == 3 || b4 == 4) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzx(3);
                    } else if (b4 == 5) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzx(4);
                    }
                    break;
                case 11:
                    String strZza3 = zzfwa.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            b4 = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        b4 = 0;
                    }
                    if (b4 == 0) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzw(1);
                    } else if (b4 == 1) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzw(2);
                    }
                    break;
                case 12:
                    String strZza4 = zzfwa.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals(TtmlNode.NO_UNDERLINE)) {
                                b4 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals(TtmlNode.UNDERLINE)) {
                                b4 = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals(TtmlNode.NO_LINETHROUGH)) {
                                b4 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals(TtmlNode.LINETHROUGH)) {
                                b4 = 0;
                            }
                            break;
                    }
                    if (b4 == 0) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzu(true);
                    } else if (b4 == 1) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzu(z2);
                    } else if (b4 == 2) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzC(true);
                    } else if (b4 == 3) {
                        zzallVarZze = zze(zzallVarZze);
                        zzallVarZze.zzC(z2);
                    }
                    break;
                case 13:
                    zzallVarZze = zze(zzallVarZze);
                    zzallVarZze.zzB(zzale.zza(attributeValue));
                    break;
                case 14:
                    zzall zzallVarZze2 = zze(zzallVarZze);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e3) {
                            zzdt.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e3);
                        }
                    } else {
                        zzdt.zzf("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    }
                    zzallVarZze2.zzy(fMin);
                    zzallVarZze = zzallVarZze2;
                    break;
            }
            i3++;
            z2 = false;
        }
        return zzallVarZze;
    }

    private static String[] zzg(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        int i3 = zzen.zza;
        return strTrim.split("\\s+", -1);
    }

    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        zzakc.zza(zzb(bArr, i3, i4), zzakhVar, zzdgVar);
    }

    /* JADX WARN: Code duplicated, block: B:222:0x04a6 A[Catch: IOException -> 0x00a1, XmlPullParserException -> 0x00a5, TRY_LEAVE, TryCatch #19 {IOException -> 0x00a1, XmlPullParserException -> 0x00a5, blocks: (B:3:0x0010, B:5:0x006f, B:7:0x0079, B:10:0x0084, B:13:0x0092, B:15:0x009a, B:22:0x00ac, B:25:0x00b8, B:29:0x00ca, B:31:0x00e6, B:33:0x00f4, B:35:0x00fb, B:37:0x0107, B:39:0x0112, B:73:0x01ab, B:93:0x020c, B:96:0x021a, B:98:0x0220, B:100:0x0228, B:102:0x0230, B:104:0x0238, B:106:0x0240, B:108:0x0248, B:110:0x024e, B:112:0x0256, B:114:0x025e, B:116:0x0264, B:118:0x026a, B:120:0x0270, B:122:0x0278, B:125:0x0281, B:430:0x0801, B:127:0x02b3, B:129:0x02b9, B:131:0x02c2, B:133:0x02d1, B:135:0x02db, B:137:0x02ef, B:139:0x02f5, B:292:0x05b8, B:141:0x030e, B:143:0x0316, B:145:0x031c, B:147:0x0325, B:149:0x032d, B:152:0x033e, B:156:0x035f, B:290:0x05ae, B:160:0x037e, B:162:0x0386, B:166:0x03a3, B:168:0x03a9, B:170:0x03b6, B:192:0x0423, B:194:0x0429, B:197:0x0438, B:199:0x043e, B:201:0x044b, B:220:0x049e, B:222:0x04a6, B:242:0x04eb, B:244:0x04f3, B:270:0x0539, B:204:0x045c, B:206:0x045e, B:207:0x045f, B:208:0x0467, B:211:0x0471, B:214:0x047b, B:216:0x0481, B:218:0x048c, B:273:0x0547, B:275:0x0549, B:276:0x054a, B:277:0x0553, B:278:0x055e, B:173:0x03cc, B:175:0x03ce, B:176:0x03cf, B:177:0x03dd, B:180:0x03e9, B:184:0x0400, B:186:0x0406, B:188:0x040d, B:190:0x0413, B:282:0x056d, B:286:0x0577, B:285:0x0576, B:287:0x0580, B:288:0x0593, B:297:0x05f4, B:300:0x0615, B:334:0x067e, B:336:0x0686, B:355:0x06d0, B:343:0x069d, B:346:0x06a7, B:350:0x06b5, B:403:0x0776, B:353:0x06c0, B:354:0x06c8, B:360:0x06e1, B:390:0x074d, B:392:0x075b, B:394:0x0760, B:381:0x0731, B:76:0x01b4, B:78:0x01c0, B:81:0x01cb, B:83:0x01d1, B:85:0x01dc, B:87:0x01e9, B:89:0x01eb, B:90:0x01ec, B:43:0x012c, B:46:0x013a, B:49:0x0143, B:51:0x0149, B:53:0x0150, B:55:0x0156, B:62:0x016a, B:64:0x0171, B:72:0x01a2, B:68:0x0196, B:71:0x01a1, B:407:0x079c, B:411:0x07af, B:414:0x07b3, B:416:0x07bd, B:418:0x07c7, B:422:0x07d7, B:420:0x07d2, B:425:0x07f1, B:428:0x07fc, B:434:0x0822), top: B:471:0x0010, inners: #2, #8, #15, #18 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:233:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:234:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:236:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:238:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:239:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:240:0x04df  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f3 A[Catch: IOException -> 0x00a1, XmlPullParserException -> 0x00a5, TRY_LEAVE, TryCatch #19 {IOException -> 0x00a1, XmlPullParserException -> 0x00a5, blocks: (B:3:0x0010, B:5:0x006f, B:7:0x0079, B:10:0x0084, B:13:0x0092, B:15:0x009a, B:22:0x00ac, B:25:0x00b8, B:29:0x00ca, B:31:0x00e6, B:33:0x00f4, B:35:0x00fb, B:37:0x0107, B:39:0x0112, B:73:0x01ab, B:93:0x020c, B:96:0x021a, B:98:0x0220, B:100:0x0228, B:102:0x0230, B:104:0x0238, B:106:0x0240, B:108:0x0248, B:110:0x024e, B:112:0x0256, B:114:0x025e, B:116:0x0264, B:118:0x026a, B:120:0x0270, B:122:0x0278, B:125:0x0281, B:430:0x0801, B:127:0x02b3, B:129:0x02b9, B:131:0x02c2, B:133:0x02d1, B:135:0x02db, B:137:0x02ef, B:139:0x02f5, B:292:0x05b8, B:141:0x030e, B:143:0x0316, B:145:0x031c, B:147:0x0325, B:149:0x032d, B:152:0x033e, B:156:0x035f, B:290:0x05ae, B:160:0x037e, B:162:0x0386, B:166:0x03a3, B:168:0x03a9, B:170:0x03b6, B:192:0x0423, B:194:0x0429, B:197:0x0438, B:199:0x043e, B:201:0x044b, B:220:0x049e, B:222:0x04a6, B:242:0x04eb, B:244:0x04f3, B:270:0x0539, B:204:0x045c, B:206:0x045e, B:207:0x045f, B:208:0x0467, B:211:0x0471, B:214:0x047b, B:216:0x0481, B:218:0x048c, B:273:0x0547, B:275:0x0549, B:276:0x054a, B:277:0x0553, B:278:0x055e, B:173:0x03cc, B:175:0x03ce, B:176:0x03cf, B:177:0x03dd, B:180:0x03e9, B:184:0x0400, B:186:0x0406, B:188:0x040d, B:190:0x0413, B:282:0x056d, B:286:0x0577, B:285:0x0576, B:287:0x0580, B:288:0x0593, B:297:0x05f4, B:300:0x0615, B:334:0x067e, B:336:0x0686, B:355:0x06d0, B:343:0x069d, B:346:0x06a7, B:350:0x06b5, B:403:0x0776, B:353:0x06c0, B:354:0x06c8, B:360:0x06e1, B:390:0x074d, B:392:0x075b, B:394:0x0760, B:381:0x0731, B:76:0x01b4, B:78:0x01c0, B:81:0x01cb, B:83:0x01d1, B:85:0x01dc, B:87:0x01e9, B:89:0x01eb, B:90:0x01ec, B:43:0x012c, B:46:0x013a, B:49:0x0143, B:51:0x0149, B:53:0x0150, B:55:0x0156, B:62:0x016a, B:64:0x0171, B:72:0x01a2, B:68:0x0196, B:71:0x01a1, B:407:0x079c, B:411:0x07af, B:414:0x07b3, B:416:0x07bd, B:418:0x07c7, B:422:0x07d7, B:420:0x07d2, B:425:0x07f1, B:428:0x07fc, B:434:0x0822), top: B:471:0x0010, inners: #2, #8, #15, #18 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:249:0x0504  */
    /* JADX WARN: Code duplicated, block: B:255:0x0514  */
    /* JADX WARN: Code duplicated, block: B:257:0x051c  */
    /* JADX WARN: Code duplicated, block: B:258:0x051e  */
    /* JADX WARN: Code duplicated, block: B:260:0x0526  */
    /* JADX WARN: Code duplicated, block: B:261:0x0528  */
    /* JADX WARN: Code duplicated, block: B:267:0x0531  */
    /* JADX WARN: Code duplicated, block: B:269:0x0537  */
    /* JADX WARN: Code duplicated, block: B:290:0x05ae A[Catch: IOException -> 0x00a1, XmlPullParserException -> 0x00a5, TryCatch #19 {IOException -> 0x00a1, XmlPullParserException -> 0x00a5, blocks: (B:3:0x0010, B:5:0x006f, B:7:0x0079, B:10:0x0084, B:13:0x0092, B:15:0x009a, B:22:0x00ac, B:25:0x00b8, B:29:0x00ca, B:31:0x00e6, B:33:0x00f4, B:35:0x00fb, B:37:0x0107, B:39:0x0112, B:73:0x01ab, B:93:0x020c, B:96:0x021a, B:98:0x0220, B:100:0x0228, B:102:0x0230, B:104:0x0238, B:106:0x0240, B:108:0x0248, B:110:0x024e, B:112:0x0256, B:114:0x025e, B:116:0x0264, B:118:0x026a, B:120:0x0270, B:122:0x0278, B:125:0x0281, B:430:0x0801, B:127:0x02b3, B:129:0x02b9, B:131:0x02c2, B:133:0x02d1, B:135:0x02db, B:137:0x02ef, B:139:0x02f5, B:292:0x05b8, B:141:0x030e, B:143:0x0316, B:145:0x031c, B:147:0x0325, B:149:0x032d, B:152:0x033e, B:156:0x035f, B:290:0x05ae, B:160:0x037e, B:162:0x0386, B:166:0x03a3, B:168:0x03a9, B:170:0x03b6, B:192:0x0423, B:194:0x0429, B:197:0x0438, B:199:0x043e, B:201:0x044b, B:220:0x049e, B:222:0x04a6, B:242:0x04eb, B:244:0x04f3, B:270:0x0539, B:204:0x045c, B:206:0x045e, B:207:0x045f, B:208:0x0467, B:211:0x0471, B:214:0x047b, B:216:0x0481, B:218:0x048c, B:273:0x0547, B:275:0x0549, B:276:0x054a, B:277:0x0553, B:278:0x055e, B:173:0x03cc, B:175:0x03ce, B:176:0x03cf, B:177:0x03dd, B:180:0x03e9, B:184:0x0400, B:186:0x0406, B:188:0x040d, B:190:0x0413, B:282:0x056d, B:286:0x0577, B:285:0x0576, B:287:0x0580, B:288:0x0593, B:297:0x05f4, B:300:0x0615, B:334:0x067e, B:336:0x0686, B:355:0x06d0, B:343:0x069d, B:346:0x06a7, B:350:0x06b5, B:403:0x0776, B:353:0x06c0, B:354:0x06c8, B:360:0x06e1, B:390:0x074d, B:392:0x075b, B:394:0x0760, B:381:0x0731, B:76:0x01b4, B:78:0x01c0, B:81:0x01cb, B:83:0x01d1, B:85:0x01dc, B:87:0x01e9, B:89:0x01eb, B:90:0x01ec, B:43:0x012c, B:46:0x013a, B:49:0x0143, B:51:0x0149, B:53:0x0150, B:55:0x0156, B:62:0x016a, B:64:0x0171, B:72:0x01a2, B:68:0x0196, B:71:0x01a1, B:407:0x079c, B:411:0x07af, B:414:0x07b3, B:416:0x07bd, B:418:0x07c7, B:422:0x07d7, B:420:0x07d2, B:425:0x07f1, B:428:0x07fc, B:434:0x0822), top: B:471:0x0010, inners: #2, #8, #15, #18 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:295:0x05c8 A[LOOP:1: B:129:0x02b9->B:295:0x05c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x071e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0722  */
    /* JADX WARN: Code duplicated, block: B:379:0x072b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:380:0x072d  */
    /* JADX WARN: Code duplicated, block: B:384:0x0737  */
    /* JADX WARN: Code duplicated, block: B:388:0x0742  */
    /* JADX WARN: Code duplicated, block: B:389:0x0747  */
    /* JADX WARN: Code duplicated, block: B:394:0x0760 A[Catch: IOException -> 0x00a1, XmlPullParserException -> 0x00a5, zzake -> 0x0764, TRY_LEAVE, TryCatch #1 {zzake -> 0x0764, blocks: (B:392:0x075b, B:394:0x0760), top: B:445:0x075b }] */
    /* JADX WARN: Code duplicated, block: B:490:0x05be A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final zzakd zzb(byte[] bArr, int i3, int i4) {
        String str;
        String str2;
        HashMap map;
        HashMap map2;
        ArrayDeque arrayDeque;
        HashMap map3;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r31;
        String str3;
        HashMap map4;
        HashMap map5;
        HashMap map6;
        zzalh zzalhVar;
        zzake zzakeVar;
        zzalf zzalfVar;
        long j3;
        zzalf zzalfVar2;
        long j4;
        long j5;
        zzalf zzalfVarZzb;
        long j6;
        Object obj;
        byte b3;
        ?? r10;
        String str4;
        ?? r11;
        String str5;
        zzalj zzaljVar;
        float f3;
        float f4;
        float f5;
        float f6;
        ?? r12;
        String strZza;
        float f7;
        int i5;
        String strZza2;
        int i6;
        String strZza3;
        int iHashCode;
        byte b4;
        String strZza4;
        int iHashCode2;
        byte b5;
        ?? r13;
        HashMap map7;
        String str6;
        ?? r14;
        float f8;
        boolean z2;
        String str7 = "Ignoring region with malformed extent: ";
        String str8 = "Ignoring region with missing tts:extent: ";
        String str9 = "Ignoring region with malformed origin: ";
        String str10 = "id";
        String str11 = "image";
        String str12 = "http://www.w3.org/ns/ttml#parameter";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.zzi.newPullParser();
            HashMap map8 = new HashMap();
            HashMap map9 = new HashMap();
            HashMap map10 = new HashMap();
            map9.put("", new zzalj("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i3, i4), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzalg zzalgVar = zzh;
            zzalm zzalmVar = null;
            zzalh zzalhVar2 = null;
            int i7 = 1;
            int i8 = 0;
            int i9 = 15;
            ?? r3 = str7;
            while (eventType != i7) {
                zzalf zzalfVar3 = (zzalf) arrayDeque2.peek();
                zzalg zzalgVar2 = zzalgVar;
                if (i8 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str12, "frameRate");
                            int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            map4 = map9;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str12, "frameRateMultiplier");
                            ?? r32 = r3;
                            if (attributeValue2 != null) {
                                int i11 = zzen.zza;
                                String[] strArrSplit = attributeValue2.split(" ", -1);
                                zzdb.zze(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f8 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                            } else {
                                f8 = 1.0f;
                            }
                            zzalg zzalgVar3 = zzh;
                            int i12 = zzalgVar3.zzb;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str12, "subFrameRate");
                            int i13 = attributeValue3 != null ? Integer.parseInt(attributeValue3) : i12;
                            int i14 = zzalgVar3.zzc;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str12, "tickRate");
                            zzalg zzalgVar4 = new zzalg(i10 * f8, i13, attributeValue4 != null ? Integer.parseInt(attributeValue4) : i14);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str12, "cellResolution");
                            if (attributeValue5 == null) {
                                zzalgVar2 = zzalgVar4;
                                str3 = str10;
                                str12 = str12;
                                i9 = 15;
                            } else {
                                Matcher matcher = zzg.matcher(attributeValue5);
                                if (matcher.matches()) {
                                    try {
                                        String strGroup = matcher.group(1);
                                        if (strGroup == null) {
                                            throw null;
                                        }
                                        int i15 = Integer.parseInt(strGroup);
                                        zzalgVar2 = zzalgVar4;
                                        try {
                                            String strGroup2 = matcher.group(2);
                                            if (strGroup2 == null) {
                                                throw null;
                                            }
                                            int i16 = Integer.parseInt(strGroup2);
                                            try {
                                                try {
                                                    if (i15 != 0) {
                                                        if (i16 != 0) {
                                                            str12 = str12;
                                                            z2 = true;
                                                        } else {
                                                            i16 = 0;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        str3 = str10;
                                                        sb.append("Invalid cell resolution ");
                                                        sb.append(i15);
                                                        sb.append(" ");
                                                        sb.append(i16);
                                                        zzdb.zze(z2, sb.toString());
                                                        i9 = i16;
                                                    }
                                                    sb.append("Invalid cell resolution ");
                                                    sb.append(i15);
                                                    sb.append(" ");
                                                    sb.append(i16);
                                                    zzdb.zze(z2, sb.toString());
                                                    i9 = i16;
                                                } catch (NumberFormatException unused) {
                                                    zzdt.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                    i9 = 15;
                                                }
                                                StringBuilder sb2 = new StringBuilder();
                                                str3 = str10;
                                            } catch (NumberFormatException unused2) {
                                                str3 = str10;
                                            }
                                            z2 = false;
                                        } catch (NumberFormatException unused3) {
                                            str3 = str10;
                                            str12 = str12;
                                        }
                                    } catch (NumberFormatException unused4) {
                                        zzalgVar2 = zzalgVar4;
                                    }
                                    str3 = str10;
                                    str12 = str12;
                                    zzdt.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    i9 = 15;
                                } else {
                                    zzdt.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    zzalgVar2 = zzalgVar4;
                                    str3 = str10;
                                    str12 = str12;
                                    i9 = 15;
                                }
                            }
                            String strZza5 = zzeo.zza(xmlPullParserNewPullParser, TtmlNode.ATTR_TTS_EXTENT);
                            if (strZza5 == null) {
                                zzalhVar2 = null;
                                r31 = r32;
                            } else {
                                Matcher matcher2 = zzf.matcher(strZza5);
                                if (matcher2.matches()) {
                                    try {
                                        String strGroup3 = matcher2.group(1);
                                        if (strGroup3 == null) {
                                            throw null;
                                        }
                                        int i17 = Integer.parseInt(strGroup3);
                                        String strGroup4 = matcher2.group(2);
                                        if (strGroup4 == null) {
                                            throw null;
                                        }
                                        zzalhVar2 = new zzalh(i17, Integer.parseInt(strGroup4));
                                        r31 = r32;
                                    } catch (NumberFormatException unused5) {
                                        zzdt.zzf("TtmlParser", "Ignoring malformed tts extent: ".concat(strZza5));
                                        zzalhVar2 = null;
                                        r31 = r32;
                                    }
                                } else {
                                    zzdt.zzf("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZza5));
                                }
                                zzalhVar2 = null;
                                r31 = r32;
                            }
                        } else {
                            map10 = map10;
                            r31 = r3;
                            str8 = str8;
                            str9 = str9;
                            str3 = str10;
                            str12 = str12;
                            map4 = map9;
                        }
                        zzalg zzalgVar5 = zzalgVar2;
                        zzalh zzalhVar3 = zzalhVar2;
                        i9 = i9;
                        boolean zEquals = name.equals(TtmlNode.TAG_TT);
                        String str13 = TtmlNode.TAG_METADATA;
                        String strGroup5 = TtmlNode.TAG_REGION;
                        if (zEquals || name.equals(TtmlNode.TAG_HEAD) || name.equals("body") || name.equals(TtmlNode.TAG_DIV) || name.equals(TtmlNode.TAG_P) || name.equals(TtmlNode.TAG_SPAN) || name.equals(TtmlNode.TAG_BR) || name.equals(TtmlNode.TAG_STYLE) || name.equals(TtmlNode.TAG_STYLING) || name.equals(TtmlNode.TAG_LAYOUT) || name.equals(TtmlNode.TAG_REGION) || name.equals(TtmlNode.TAG_METADATA) || name.equals(str11) || name.equals("data") || name.equals("information")) {
                            ?? r33 = r31;
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (zzeo.zzc(xmlPullParserNewPullParser, TtmlNode.TAG_STYLE)) {
                                        String strZza6 = zzeo.zza(xmlPullParserNewPullParser, TtmlNode.TAG_STYLE);
                                        zzall zzallVarZzf = zzf(xmlPullParserNewPullParser, new zzall());
                                        if (strZza6 != null) {
                                            String[] strArrZzg = zzg(strZza6);
                                            int i18 = 0;
                                            for (int length = strArrZzg.length; i18 < length; length = length) {
                                                zzallVarZzf.zzl((zzall) map8.get(strArrZzg[i18]));
                                                i18++;
                                            }
                                        }
                                        String strZzE = zzallVarZzf.zzE();
                                        if (strZzE != null) {
                                            map8.put(strZzE, zzallVarZzf);
                                        }
                                    } else {
                                        zzalgVar5 = zzalgVar5;
                                        if (zzeo.zzc(xmlPullParserNewPullParser, strGroup5)) {
                                            HashMap map11 = map10;
                                            String str14 = str3;
                                            String strZza7 = zzeo.zza(xmlPullParserNewPullParser, str14);
                                            if (strZza7 == null) {
                                                str = str14;
                                                str4 = str13;
                                                str2 = str11;
                                                map5 = map8;
                                                str5 = str9;
                                            } else {
                                                String strZza8 = zzeo.zza(xmlPullParserNewPullParser, "origin");
                                                if (strZza8 != null) {
                                                    Pattern pattern = zzb;
                                                    str = str14;
                                                    Matcher matcher3 = pattern.matcher(strZza8);
                                                    str4 = str13;
                                                    Pattern pattern2 = zzf;
                                                    str2 = str11;
                                                    ?? Matcher = pattern2.matcher(strZza8);
                                                    if (matcher3.matches()) {
                                                        map5 = map8;
                                                        try {
                                                            String strGroup6 = matcher3.group(1);
                                                            if (strGroup6 == null) {
                                                                throw null;
                                                            }
                                                            float f9 = Float.parseFloat(strGroup6) / 100.0f;
                                                            String strGroup7 = matcher3.group(2);
                                                            if (strGroup7 == null) {
                                                                throw null;
                                                            }
                                                            strGroup5 = strGroup5;
                                                            f4 = f9;
                                                            str8 = str8;
                                                            f3 = Float.parseFloat(strGroup7) / 100.0f;
                                                            map6 = map11;
                                                            str5 = str9;
                                                        } catch (NumberFormatException unused6) {
                                                            str5 = str9;
                                                            zzdt.zzf("TtmlParser", str5.concat(strZza8));
                                                            zzaljVar = null;
                                                            map6 = map11;
                                                            r13 = r33;
                                                        }
                                                    } else {
                                                        map5 = map8;
                                                        str5 = str9;
                                                        if (!Matcher.matches()) {
                                                            strGroup5 = strGroup5;
                                                            r11 = r33;
                                                            str8 = str8;
                                                            map6 = map11;
                                                            zzdt.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza8));
                                                        } else if (zzalhVar3 == null) {
                                                            str8 = str8;
                                                            zzdt.zzf("TtmlParser", str8.concat(strZza8));
                                                            strGroup5 = strGroup5;
                                                            map6 = map11;
                                                            r11 = r33;
                                                        } else {
                                                            str8 = str8;
                                                            map6 = map11;
                                                            try {
                                                                strGroup5 = Matcher.group(1);
                                                                try {
                                                                    if (strGroup5 == null) {
                                                                        throw null;
                                                                    }
                                                                    int i19 = Integer.parseInt(strGroup5);
                                                                    strGroup5 = strGroup5;
                                                                    try {
                                                                        String strGroup8 = Matcher.group(2);
                                                                        if (strGroup8 == null) {
                                                                            throw null;
                                                                        }
                                                                        int i20 = Integer.parseInt(strGroup8);
                                                                        float f10 = i19 / zzalhVar3.zza;
                                                                        f3 = i20 / zzalhVar3.zzb;
                                                                        f4 = f10;
                                                                    } catch (NumberFormatException unused7) {
                                                                        Matcher = r33;
                                                                        zzdt.zzf("TtmlParser", str5.concat(strZza8));
                                                                        r11 = Matcher;
                                                                    }
                                                                } catch (NumberFormatException unused8) {
                                                                    zzdt.zzf("TtmlParser", str5.concat(strZza8));
                                                                    r11 = Matcher;
                                                                }
                                                            } catch (NumberFormatException unused9) {
                                                                strGroup5 = strGroup5;
                                                            }
                                                            Matcher = r33;
                                                            zzdt.zzf("TtmlParser", str5.concat(strZza8));
                                                            r11 = Matcher;
                                                        }
                                                    }
                                                    String strZza9 = zzeo.zza(xmlPullParserNewPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                                    if (strZza9 != null) {
                                                        Matcher matcher4 = pattern.matcher(strZza9);
                                                        Matcher matcher5 = pattern2.matcher(strZza9);
                                                        if (matcher4.matches()) {
                                                            try {
                                                                String strGroup9 = matcher4.group(1);
                                                                if (strGroup9 == null) {
                                                                    throw null;
                                                                }
                                                                float f11 = Float.parseFloat(strGroup9) / 100.0f;
                                                                String strGroup10 = matcher4.group(2);
                                                                if (strGroup10 == null) {
                                                                    throw null;
                                                                }
                                                                f5 = Float.parseFloat(strGroup10) / 100.0f;
                                                                f6 = f11;
                                                                r12 = r33;
                                                                strZza = zzeo.zza(xmlPullParserNewPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                                                if (strZza != null) {
                                                                    strZza4 = zzfwa.zza(strZza);
                                                                    iHashCode2 = strZza4.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940 && strZza4.equals("after")) {
                                                                            b5 = 1;
                                                                        } else {
                                                                            b5 = -1;
                                                                        }
                                                                    } else if (strZza4.equals(TtmlNode.CENTER)) {
                                                                        b5 = 0;
                                                                    } else {
                                                                        b5 = -1;
                                                                    }
                                                                    if (b5 != 0) {
                                                                        f7 = f3 + (f5 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b5 != 1) {
                                                                        f7 = f3;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f7 = f3 + f5;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f7 = f3;
                                                                    i5 = 0;
                                                                }
                                                                float f12 = 1.0f / i9;
                                                                strZza2 = zzeo.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza2 != null) {
                                                                    strZza3 = zzfwa.zza(strZza2);
                                                                    iHashCode = strZza3.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576 && strZza3.equals("tbrl")) {
                                                                                b4 = 2;
                                                                            } else {
                                                                                b4 = -1;
                                                                            }
                                                                        } else if (strZza3.equals("tblr")) {
                                                                            b4 = 1;
                                                                        } else {
                                                                            b4 = -1;
                                                                        }
                                                                    } else if (strZza3.equals("tb")) {
                                                                        b4 = 0;
                                                                    } else {
                                                                        b4 = -1;
                                                                    }
                                                                    if (b4 != 0 || b4 == 1) {
                                                                        i6 = 2;
                                                                    } else if (b4 != 2) {
                                                                        i6 = Integer.MIN_VALUE;
                                                                    } else {
                                                                        i6 = 1;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzaljVar = new zzalj(strZza7, f4, f7, 0, i5, f6, f5, 1, f12, i6);
                                                                r13 = r12;
                                                            } catch (NumberFormatException unused10) {
                                                                ?? r15 = r33;
                                                                zzdt.zzf("TtmlParser", r15.concat(strZza8));
                                                                r11 = r15;
                                                                zzaljVar = null;
                                                                r13 = r11;
                                                            }
                                                        } else {
                                                            ?? r16 = r33;
                                                            if (!matcher5.matches()) {
                                                                zzdt.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(strZza8));
                                                                r11 = r16;
                                                            } else if (zzalhVar3 == null) {
                                                                zzdt.zzf("TtmlParser", str8.concat(strZza8));
                                                                r11 = r16;
                                                            } else {
                                                                try {
                                                                    String strGroup11 = matcher5.group(1);
                                                                    if (strGroup11 == null) {
                                                                        throw null;
                                                                    }
                                                                    int i21 = Integer.parseInt(strGroup11);
                                                                    String strGroup12 = matcher5.group(2);
                                                                    if (strGroup12 == null) {
                                                                        throw null;
                                                                    }
                                                                    int i22 = Integer.parseInt(strGroup12);
                                                                    float f13 = i21 / zzalhVar3.zza;
                                                                    f5 = i22 / zzalhVar3.zzb;
                                                                    f6 = f13;
                                                                    r12 = r16;
                                                                    strZza = zzeo.zza(xmlPullParserNewPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                                                    if (strZza != null) {
                                                                        strZza4 = zzfwa.zza(strZza);
                                                                        iHashCode2 = strZza4.hashCode();
                                                                        if (iHashCode2 != -1364013995) {
                                                                            if (iHashCode2 != 92734940) {
                                                                                b5 = -1;
                                                                            } else {
                                                                                b5 = 1;
                                                                            }
                                                                        } else if (strZza4.equals(TtmlNode.CENTER)) {
                                                                            b5 = 0;
                                                                        } else {
                                                                            b5 = -1;
                                                                        }
                                                                        if (b5 != 0) {
                                                                            f7 = f3 + (f5 / 2.0f);
                                                                            i5 = 1;
                                                                        } else if (b5 != 1) {
                                                                            f7 = f3;
                                                                            i5 = 0;
                                                                        } else {
                                                                            f7 = f3 + f5;
                                                                            i5 = 2;
                                                                        }
                                                                    } else {
                                                                        f7 = f3;
                                                                        i5 = 0;
                                                                    }
                                                                    float f14 = 1.0f / i9;
                                                                    strZza2 = zzeo.zza(xmlPullParserNewPullParser, "writingMode");
                                                                    if (strZza2 != null) {
                                                                        strZza3 = zzfwa.zza(strZza2);
                                                                        iHashCode = strZza3.hashCode();
                                                                        if (iHashCode != 3694) {
                                                                            if (iHashCode != 3553396) {
                                                                                if (iHashCode != 3553576) {
                                                                                    b4 = -1;
                                                                                } else {
                                                                                    b4 = 2;
                                                                                }
                                                                            } else if (strZza3.equals("tblr")) {
                                                                                b4 = 1;
                                                                            } else {
                                                                                b4 = -1;
                                                                            }
                                                                        } else if (strZza3.equals("tb")) {
                                                                            b4 = 0;
                                                                        } else {
                                                                            b4 = -1;
                                                                        }
                                                                        if (b4 != 0) {
                                                                            i6 = 2;
                                                                        } else {
                                                                            i6 = 2;
                                                                        }
                                                                    } else {
                                                                        i6 = Integer.MIN_VALUE;
                                                                    }
                                                                    zzaljVar = new zzalj(strZza7, f4, f7, 0, i5, f6, f5, 1, f14, i6);
                                                                    r13 = r12;
                                                                } catch (NumberFormatException unused11) {
                                                                    zzdt.zzf("TtmlParser", r16.concat(strZza8));
                                                                    r11 = r16;
                                                                    zzaljVar = null;
                                                                    r13 = r11;
                                                                }
                                                            }
                                                        }
                                                        if (zzaljVar != null) {
                                                            map = map4;
                                                            map.put(zzaljVar.zza, zzaljVar);
                                                            r14 = r13;
                                                        } else {
                                                            map = map4;
                                                            r14 = r13;
                                                        }
                                                    } else {
                                                        r11 = r33;
                                                        zzdt.zzf("TtmlParser", "Ignoring region without an extent");
                                                    }
                                                } else {
                                                    str = str14;
                                                    str4 = str13;
                                                    strGroup5 = strGroup5;
                                                    str2 = str11;
                                                    map5 = map8;
                                                    r11 = r33;
                                                    str8 = str8;
                                                    str5 = str9;
                                                    map6 = map11;
                                                    zzdt.zzf("TtmlParser", "Ignoring region without an origin");
                                                }
                                                zzaljVar = null;
                                                r13 = r11;
                                                if (zzaljVar != null) {
                                                    map = map4;
                                                    map.put(zzaljVar.zza, zzaljVar);
                                                    r14 = r13;
                                                } else {
                                                    map = map4;
                                                    r14 = r13;
                                                }
                                            }
                                            zzaljVar = null;
                                            map6 = map11;
                                            r13 = r33;
                                            if (zzaljVar != null) {
                                                map = map4;
                                                map.put(zzaljVar.zza, zzaljVar);
                                                r14 = r13;
                                            } else {
                                                map = map4;
                                                r14 = r13;
                                            }
                                        } else if (zzeo.zzc(xmlPullParserNewPullParser, str13)) {
                                            while (true) {
                                                xmlPullParserNewPullParser.next();
                                                if (zzeo.zzc(xmlPullParserNewPullParser, str11)) {
                                                    str6 = str3;
                                                    String strZza10 = zzeo.zza(xmlPullParserNewPullParser, str6);
                                                    if (strZza10 != null) {
                                                        map7 = map10;
                                                        map7.put(strZza10, xmlPullParserNewPullParser.nextText());
                                                    } else {
                                                        map7 = map10;
                                                    }
                                                } else {
                                                    map7 = map10;
                                                    str6 = str3;
                                                }
                                                if (zzeo.zzb(xmlPullParserNewPullParser, str13)) {
                                                    str = str6;
                                                    str4 = str13;
                                                    strGroup5 = strGroup5;
                                                    str2 = str11;
                                                    map5 = map8;
                                                    map = map4;
                                                    r14 = r33;
                                                    str8 = str8;
                                                    str5 = str9;
                                                    map6 = map7;
                                                } else {
                                                    str3 = str6;
                                                    map10 = map7;
                                                }
                                            }
                                        }
                                        if (zzeo.zzb(xmlPullParserNewPullParser, TtmlNode.TAG_HEAD)) {
                                            str9 = str5;
                                            zzalhVar = zzalhVar3;
                                            zzalgVar = zzalgVar5;
                                            arrayDeque = arrayDeque3;
                                            r10 = r14;
                                        } else {
                                            str13 = str4;
                                            str9 = str5;
                                            map4 = map;
                                            r33 = r14;
                                            zzalgVar5 = zzalgVar5;
                                            strGroup5 = strGroup5;
                                            str3 = str;
                                            str11 = str2;
                                            map10 = map6;
                                            str8 = str8;
                                            map8 = map5;
                                        }
                                    }
                                    str4 = str13;
                                    strGroup5 = strGroup5;
                                    str2 = str11;
                                    map5 = map8;
                                    map = map4;
                                    r14 = r33;
                                    str8 = str8;
                                    str5 = str9;
                                    map6 = map10;
                                    str = str3;
                                    if (zzeo.zzb(xmlPullParserNewPullParser, TtmlNode.TAG_HEAD)) {
                                        str9 = str5;
                                        zzalhVar = zzalhVar3;
                                        zzalgVar = zzalgVar5;
                                        arrayDeque = arrayDeque3;
                                        r10 = r14;
                                    } else {
                                        str13 = str4;
                                        str9 = str5;
                                        map4 = map;
                                        r33 = r14;
                                        zzalgVar5 = zzalgVar5;
                                        strGroup5 = strGroup5;
                                        str3 = str;
                                        str11 = str2;
                                        map10 = map6;
                                        str8 = str8;
                                        map8 = map5;
                                    }
                                }
                            } else {
                                zzalg zzalgVar6 = zzalgVar5;
                                Object obj2 = TtmlNode.TAG_REGION;
                                str2 = str11;
                                map5 = map8;
                                map = map4;
                                ?? r17 = r31;
                                str8 = str8;
                                String str15 = str9;
                                map6 = map10;
                                str = str3;
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    zzall zzallVarZzf2 = zzf(xmlPullParserNewPullParser, null);
                                    String str16 = "";
                                    int i23 = 0;
                                    long jZzc = C16907C.TIME_UNSET;
                                    long jZzc2 = C16907C.TIME_UNSET;
                                    long jZzc3 = C16907C.TIME_UNSET;
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    while (i23 < attributeCount) {
                                        try {
                                            String attributeName = xmlPullParserNewPullParser.getAttributeName(i23);
                                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i23);
                                            switch (attributeName.hashCode()) {
                                                case -934795532:
                                                    obj = obj2;
                                                    b3 = attributeName.equals(obj) ? (byte) 4 : (byte) -1;
                                                    break;
                                                case 99841:
                                                    if (attributeName.equals("dur")) {
                                                        obj = obj2;
                                                        b3 = 2;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (attributeName.equals(TtmlNode.END)) {
                                                        obj = obj2;
                                                        b3 = 1;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 93616297:
                                                    if (attributeName.equals("begin")) {
                                                        obj = obj2;
                                                        b3 = 0;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 109780401:
                                                    if (attributeName.equals(TtmlNode.TAG_STYLE)) {
                                                        obj = obj2;
                                                        b3 = 3;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 1292595405:
                                                    if (attributeName.equals("backgroundImage")) {
                                                        obj = obj2;
                                                        b3 = 5;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                default:
                                                    obj = obj2;
                                                    break;
                                            }
                                            if (b3 == 0) {
                                                zzalgVar = zzalgVar6;
                                                jZzc2 = zzc(attributeValue6, zzalgVar);
                                            } else if (b3 == 1) {
                                                zzalgVar = zzalgVar6;
                                                jZzc = zzc(attributeValue6, zzalgVar);
                                            } else if (b3 != 2) {
                                                if (b3 == 3) {
                                                    String[] strArrZzg2 = zzg(attributeValue6);
                                                    if (strArrZzg2.length > 0) {
                                                        strArr = strArrZzg2;
                                                    }
                                                } else if (b3 != 4) {
                                                    if (b3 == 5 && attributeValue6.startsWith("#")) {
                                                        strSubstring = attributeValue6.substring(1);
                                                    }
                                                } else if (map.containsKey(attributeValue6)) {
                                                    str16 = attributeValue6;
                                                }
                                                zzalgVar = zzalgVar6;
                                            } else {
                                                zzalgVar = zzalgVar6;
                                                jZzc3 = zzc(attributeValue6, zzalgVar);
                                            }
                                            try {
                                                i23++;
                                                obj2 = obj;
                                                zzalgVar6 = zzalgVar;
                                            } catch (zzake e3) {
                                                e = e3;
                                                str9 = str15;
                                                zzalhVar = zzalhVar3;
                                                arrayDeque = arrayDeque3;
                                                zzakeVar = e;
                                                zzdt.zzg("TtmlParser", "Suppressing parser error", zzakeVar);
                                                zzalhVar2 = zzalhVar;
                                                map2 = map6;
                                                map3 = map5;
                                                r7 = r17;
                                                i8 = 1;
                                                xmlPullParserNewPullParser.next();
                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                arrayDeque2 = arrayDeque;
                                                map10 = map2;
                                                map9 = map;
                                                r3 = r7;
                                                str9 = str9;
                                                str10 = str;
                                                str12 = str12;
                                                str11 = str2;
                                                i7 = 1;
                                                String str17 = str8;
                                                map8 = map3;
                                                str8 = str17;
                                            }
                                        } catch (zzake e4) {
                                            e = e4;
                                            zzalgVar = zzalgVar6;
                                        }
                                    }
                                    zzalgVar = zzalgVar6;
                                    try {
                                        try {
                                            if (zzalfVar3 != null) {
                                                zzalfVar = zzalfVar3;
                                                long j7 = zzalfVar.zzd;
                                                if (j7 != C16907C.TIME_UNSET) {
                                                    j3 = jZzc2 != C16907C.TIME_UNSET ? jZzc2 + j7 : -9223372036854775807L;
                                                    if (jZzc != C16907C.TIME_UNSET) {
                                                        jZzc += j7;
                                                        zzalfVar2 = zzalfVar;
                                                    } else {
                                                        zzalfVar2 = zzalfVar;
                                                        j4 = C16907C.TIME_UNSET;
                                                        jZzc = C16907C.TIME_UNSET;
                                                    }
                                                    if (jZzc == j4) {
                                                        str9 = str15;
                                                        zzalhVar = zzalhVar3;
                                                        j5 = jZzc;
                                                    } else if (jZzc3 != j4) {
                                                        str9 = str15;
                                                        zzalhVar = zzalhVar3;
                                                        j5 = j3 + jZzc3;
                                                    } else {
                                                        if (zzalfVar2 != null) {
                                                            str9 = str15;
                                                            zzalhVar = zzalhVar3;
                                                            try {
                                                                j6 = zzalfVar2.zze;
                                                                if (j6 != j4) {
                                                                    j5 = j6;
                                                                }
                                                            } catch (zzake e5) {
                                                                zzakeVar = e5;
                                                                arrayDeque = arrayDeque3;
                                                                zzdt.zzg("TtmlParser", "Suppressing parser error", zzakeVar);
                                                                zzalhVar2 = zzalhVar;
                                                                map2 = map6;
                                                                map3 = map5;
                                                                r7 = r17;
                                                                i8 = 1;
                                                            }
                                                        } else {
                                                            str9 = str15;
                                                            zzalhVar = zzalhVar3;
                                                        }
                                                        j5 = j4;
                                                    }
                                                    zzalfVarZzb = zzalf.zzb(xmlPullParserNewPullParser.getName(), j3, j5, zzallVarZzf2, strArr, str16, strSubstring, zzalfVar2);
                                                    arrayDeque = arrayDeque3;
                                                    arrayDeque.push(zzalfVarZzb);
                                                    r10 = r17;
                                                    if (zzalfVar != null) {
                                                        zzalfVar.zzf(zzalfVarZzb);
                                                        r10 = r17;
                                                    }
                                                } else {
                                                    zzalfVar2 = zzalfVar;
                                                    j3 = jZzc2;
                                                }
                                            } else {
                                                zzalfVar = zzalfVar3;
                                                j3 = jZzc2;
                                                zzalfVar2 = null;
                                            }
                                            arrayDeque.push(zzalfVarZzb);
                                            r10 = r17;
                                            if (zzalfVar != null) {
                                                zzalfVar.zzf(zzalfVarZzb);
                                                r10 = r17;
                                            }
                                        } catch (zzake e6) {
                                            e = e6;
                                            zzakeVar = e;
                                            zzdt.zzg("TtmlParser", "Suppressing parser error", zzakeVar);
                                            zzalhVar2 = zzalhVar;
                                            map2 = map6;
                                            map3 = map5;
                                            r7 = r17;
                                            i8 = 1;
                                        }
                                        zzalfVarZzb = zzalf.zzb(xmlPullParserNewPullParser.getName(), j3, j5, zzallVarZzf2, strArr, str16, strSubstring, zzalfVar2);
                                        arrayDeque = arrayDeque3;
                                    } catch (zzake e7) {
                                        e = e7;
                                        arrayDeque = arrayDeque3;
                                        zzakeVar = e;
                                        zzdt.zzg("TtmlParser", "Suppressing parser error", zzakeVar);
                                        zzalhVar2 = zzalhVar;
                                        map2 = map6;
                                        map3 = map5;
                                        r7 = r17;
                                        i8 = 1;
                                        xmlPullParserNewPullParser.next();
                                        eventType = xmlPullParserNewPullParser.getEventType();
                                        arrayDeque2 = arrayDeque;
                                        map10 = map2;
                                        map9 = map;
                                        r3 = r7;
                                        str9 = str9;
                                        str10 = str;
                                        str12 = str12;
                                        str11 = str2;
                                        i7 = 1;
                                        String str18 = str8;
                                        map8 = map3;
                                        str8 = str18;
                                    }
                                    j4 = C16907C.TIME_UNSET;
                                    if (jZzc == j4) {
                                        str9 = str15;
                                        zzalhVar = zzalhVar3;
                                        j5 = jZzc;
                                    } else if (jZzc3 != j4) {
                                        str9 = str15;
                                        zzalhVar = zzalhVar3;
                                        j5 = j3 + jZzc3;
                                    } else {
                                        if (zzalfVar2 != null) {
                                            str9 = str15;
                                            zzalhVar = zzalhVar3;
                                            j6 = zzalfVar2.zze;
                                            if (j6 != j4) {
                                                j5 = j6;
                                            }
                                        } else {
                                            str9 = str15;
                                            zzalhVar = zzalhVar3;
                                        }
                                        j5 = j4;
                                    }
                                } catch (zzake e8) {
                                    e = e8;
                                    str9 = str15;
                                    zzalhVar = zzalhVar3;
                                    zzalgVar = zzalgVar6;
                                }
                            }
                            zzalhVar2 = zzalhVar;
                            i9 = i9;
                            map2 = map6;
                            map3 = map5;
                            r9 = r10;
                        } else {
                            zzdt.zze("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            zzalgVar = zzalgVar5;
                            zzalhVar2 = zzalhVar3;
                            str2 = str11;
                            map3 = map8;
                            arrayDeque = arrayDeque3;
                            map = map4;
                            r7 = r31;
                            str8 = str8;
                            map2 = map10;
                            str = str3;
                        }
                        i8 = 1;
                    } else {
                        HashMap map12 = map10;
                        str9 = str9;
                        str = str10;
                        str2 = str11;
                        str12 = str12;
                        HashMap map13 = map8;
                        map = map9;
                        arrayDeque = arrayDeque3;
                        ?? r18 = r3;
                        str8 = str8;
                        if (eventType == 4) {
                            if (zzalfVar3 == null) {
                                throw null;
                            }
                            zzalfVar3.zzf(zzalf.zzc(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                                zzalf zzalfVar4 = (zzalf) arrayDeque.peek();
                                if (zzalfVar4 == null) {
                                    throw null;
                                }
                                map2 = map12;
                                map3 = map13;
                                zzalmVar = new zzalm(zzalfVar4, map3, map, map2);
                            } else {
                                map2 = map12;
                                map3 = map13;
                            }
                            arrayDeque.pop();
                            zzalgVar = zzalgVar2;
                            r9 = r18;
                        }
                        map2 = map12;
                        map3 = map13;
                        r8 = r18;
                        r7 = r8;
                        zzalgVar = zzalgVar2;
                    }
                    r7 = r9;
                } else {
                    str9 = str9;
                    str = str10;
                    str2 = str11;
                    str12 = str12;
                    map = map9;
                    map2 = map10;
                    ?? r19 = r3;
                    arrayDeque = arrayDeque2;
                    HashMap map14 = map8;
                    str8 = str8;
                    map3 = map14;
                    if (eventType == 2) {
                        i8++;
                        zzalgVar = zzalgVar2;
                        r7 = r19;
                    } else {
                        r8 = r19;
                        if (eventType == 3) {
                            i8--;
                            r7 = r19;
                        } else {
                            r7 = r8;
                        }
                        zzalgVar = zzalgVar2;
                    }
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                arrayDeque2 = arrayDeque;
                map10 = map2;
                map9 = map;
                r3 = r7;
                str9 = str9;
                str10 = str;
                str12 = str12;
                str11 = str2;
                i7 = 1;
                String str19 = str8;
                map8 = map3;
                str8 = str19;
            }
            if (zzalmVar != null) {
                return zzalmVar;
            }
            throw null;
        } catch (IOException e9) {
            throw new IllegalStateException("Unexpected error when reading input.", e9);
        } catch (XmlPullParserException e10) {
            throw new IllegalStateException("Unable to decode source", e10);
        }
    }
}
