package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: com.applovin.impl.ql */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC4880ql {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4880ql f57579a = new a();

    /* JADX INFO: renamed from: com.applovin.impl.ql$a */
    class a implements InterfaceC4880ql {
        a() {
        }

        @Override // com.applovin.impl.InterfaceC4880ql
        /* JADX INFO: renamed from: a */
        public boolean mo50880a(C4318e9 c4318e9) {
            String str = c4318e9.f54146m;
            return MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.applovin.impl.InterfaceC4880ql
        /* JADX INFO: renamed from: b */
        public InterfaceC4800ol mo50881b(C4318e9 c4318e9) {
            String str = c4318e9.f54146m;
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
                        return new C4464i7(c4318e9.f54148o);
                    case 1:
                        return new C4510jh();
                    case 2:
                        return new C4831pf();
                    case 3:
                        return new C5327yr();
                    case 4:
                        return new C4592lp(c4318e9.f54148o);
                    case 5:
                        return new C5283xk(c4318e9.f54148o);
                    case 6:
                    case 8:
                        return new C5302y2(str, c4318e9.f54132E, 16000L);
                    case 7:
                        return new C4428h8();
                    case 9:
                        return new C5339z2(c4318e9.f54132E, c4318e9.f54148o);
                    case 10:
                        return new C4514jl();
                    case 11:
                        return new C4371fp();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo50880a(C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    InterfaceC4800ol mo50881b(C4318e9 c4318e9);
}
