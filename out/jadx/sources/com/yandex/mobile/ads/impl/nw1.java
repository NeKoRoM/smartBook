package com.yandex.mobile.ads.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
public interface nw1 {

    /* JADX INFO: renamed from: a */
    public static final nw1 f156048a = new C22150a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nw1$a */
    /* JADX INFO: loaded from: classes14.dex */
    final class C22150a implements nw1 {
        C22150a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public final lw1 m139260a(k80 k80Var) {
            String str = k80Var.f154455m;
            if (str != null) {
                byte b3 = -1;
                switch (str.hashCode()) {
                    case -1351681404:
                        if (str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                            b3 = 0;
                        }
                        break;
                    case -1248334819:
                        if (str.equals(MimeTypes.APPLICATION_PGS)) {
                            b3 = 1;
                        }
                        break;
                    case -1026075066:
                        if (str.equals(MimeTypes.APPLICATION_MP4VTT)) {
                            b3 = 2;
                        }
                        break;
                    case -1004728940:
                        if (str.equals(MimeTypes.TEXT_VTT)) {
                            b3 = 3;
                        }
                        break;
                    case 691401887:
                        if (str.equals(MimeTypes.APPLICATION_TX3G)) {
                            b3 = 4;
                        }
                        break;
                    case 822864842:
                        if (str.equals(MimeTypes.TEXT_SSA)) {
                            b3 = 5;
                        }
                        break;
                    case 930165504:
                        if (str.equals(MimeTypes.APPLICATION_MP4CEA608)) {
                            b3 = 6;
                        }
                        break;
                    case 1201784583:
                        if (str.equals("text/x-exoplayer-cues")) {
                            b3 = 7;
                        }
                        break;
                    case 1566015601:
                        if (str.equals(MimeTypes.APPLICATION_CEA608)) {
                            b3 = 8;
                        }
                        break;
                    case 1566016562:
                        if (str.equals(MimeTypes.APPLICATION_CEA708)) {
                            b3 = 9;
                        }
                        break;
                    case 1668750253:
                        if (str.equals(MimeTypes.APPLICATION_SUBRIP)) {
                            b3 = 10;
                        }
                        break;
                    case 1693976202:
                        if (str.equals(MimeTypes.APPLICATION_TTML)) {
                            b3 = Ascii.f52493VT;
                        }
                        break;
                }
                switch (b3) {
                    case 0:
                        return new i10(k80Var.f154457o);
                    case 1:
                        return new ya1();
                    case 2:
                        return new bx0();
                    case 3:
                        return new bc2();
                    case 4:
                        return new o02(k80Var.f154457o);
                    case 5:
                        return new ev1(k80Var.f154457o);
                    case 6:
                    case 8:
                        return new C22566ul(str, k80Var.f154441E);
                    case 7:
                        return new q30();
                    case 9:
                        return new C22633vl(k80Var.f154441E, k80Var.f154457o);
                    case 10:
                        return new iw1();
                    case 11:
                        return new i02();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m139261b(k80 k80Var) {
            String str = k80Var.f154455m;
            return MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str);
        }
    }
}
