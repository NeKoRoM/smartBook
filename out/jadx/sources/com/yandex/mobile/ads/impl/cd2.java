package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
final class cd2 {

    /* JADX INFO: renamed from: a */
    private static final String[] f150940a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    private static final String[] f150941b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    private static final String[] f150942c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    private static yf0<yw0.C22862a> m134876a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        int i3 = yf0.f161414d;
        yf0.C22831a c22831a = new yf0.C22831a();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (bd2.m134356c(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strM134354a = bd2.m134354a(xmlPullParser, strConcat3);
                String strM134354a2 = bd2.m134354a(xmlPullParser, strConcat4);
                String strM134354a3 = bd2.m134354a(xmlPullParser, strConcat5);
                String strM134354a4 = bd2.m134354a(xmlPullParser, strConcat6);
                if (strM134354a == null || strM134354a2 == null) {
                    return yf0.m143224h();
                }
                c22831a.m142412b(new yw0.C22862a(strM134354a, strM134354a3 != null ? Long.parseLong(strM134354a3) : 0L, strM134354a4 != null ? Long.parseLong(strM134354a4) : 0L));
            }
        } while (!bd2.m134355b(xmlPullParser, strConcat2));
        return c22831a.m143227a();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static yw0 m134877a(String str) throws IOException {
        try {
            return m134878b(str);
        } catch (ga1 | NumberFormatException | XmlPullParserException unused) {
            oo0.m139506d("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static yw0 m134878b(String str) throws XmlPullParserException, IOException {
        long j3;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!bd2.m134356c(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ga1.m136630a("Couldn't find xmp metadata", (Exception) null);
        }
        yf0<yw0.C22862a> yf0VarM143224h = yf0.m143224h();
        long j4 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (bd2.m134356c(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = f150940a;
                int i3 = 0;
                for (int i4 = 0; i4 < 4; i4++) {
                    String strM134354a = bd2.m134354a(xmlPullParserNewPullParser, strArr[i4]);
                    if (strM134354a != null) {
                        if (Integer.parseInt(strM134354a) != 1) {
                            break loop0;
                        }
                        String[] strArr2 = f150941b;
                        int i5 = 0;
                        while (true) {
                            if (i5 < 4) {
                                String strM134354a2 = bd2.m134354a(xmlPullParserNewPullParser, strArr2[i5]);
                                if (strM134354a2 != null) {
                                    j3 = Long.parseLong(strM134354a2);
                                    if (j3 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i5++;
                            }
                            j3 = -9223372036854775807L;
                            break;
                        }
                        String[] strArr3 = f150942c;
                        while (true) {
                            if (i3 >= 2) {
                                yf0VarM143224h = yf0.m143224h();
                                break;
                            }
                            String strM134354a3 = bd2.m134354a(xmlPullParserNewPullParser, strArr3[i3]);
                            if (strM134354a3 != null) {
                                yf0VarM143224h = yf0.m143218a(new yw0.C22862a("image/jpeg", 0L, 0L), new yw0.C22862a(MimeTypes.VIDEO_MP4, Long.parseLong(strM134354a3), 0L));
                                break;
                            }
                            i3++;
                        }
                        j4 = j3;
                    }
                }
                return null;
            }
            if (bd2.m134356c(xmlPullParserNewPullParser, "Container:Directory")) {
                yf0VarM143224h = m134876a(xmlPullParserNewPullParser, "Container", "Item");
            } else if (bd2.m134356c(xmlPullParserNewPullParser, "GContainer:Directory")) {
                yf0VarM143224h = m134876a(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!bd2.m134355b(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (yf0VarM143224h.isEmpty()) {
            return null;
        }
        return new yw0(j4, yf0VarM143224h);
    }
}
