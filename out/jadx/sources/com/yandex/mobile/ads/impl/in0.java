package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes11.dex */
final class in0 implements InterfaceC22317qg {

    /* JADX INFO: renamed from: a */
    public final yf0<InterfaceC22317qg> f153867a;

    /* JADX INFO: renamed from: b */
    private final int f153868b;

    private in0(int i3, yf0<InterfaceC22317qg> yf0Var) {
        this.f153868b = i3;
        this.f153867a = yf0Var;
    }

    /* JADX INFO: renamed from: a */
    public static in0 m137548a(int i3, ca1 ca1Var) {
        String str;
        InterfaceC22317qg tv1Var;
        String str2;
        yf0.C22831a c22831a = new yf0.C22831a();
        int iM134765e = ca1Var.m134765e();
        int i4 = -2;
        while (ca1Var.m134753a() > 8) {
            int iM134773k = ca1Var.m134773k();
            int iM134763d = ca1Var.m134763d() + ca1Var.m134773k();
            ca1Var.m134764d(iM134763d);
            if (iM134773k == 1414744396) {
                tv1Var = m137548a(ca1Var.m134773k(), ca1Var);
            } else if (iM134773k != 1718776947) {
                if (iM134773k == 1751742049) {
                    tv1Var = C22445sg.m140714a(ca1Var);
                } else if (iM134773k != 1752331379) {
                    tv1Var = iM134773k != 1852994675 ? null : uv1.m141792a(ca1Var);
                } else {
                    tv1Var = C22499tg.m141075a(ca1Var);
                }
            } else if (i4 == 2) {
                ca1Var.m134768f(4);
                int iM134773k2 = ca1Var.m134773k();
                int iM134773k3 = ca1Var.m134773k();
                ca1Var.m134768f(4);
                int iM134773k4 = ca1Var.m134773k();
                switch (iM134773k4) {
                    case 808802372:
                    case 877677894:
                    case 1145656883:
                    case 1145656920:
                    case 1482049860:
                    case 1684633208:
                    case 2021026148:
                        str2 = MimeTypes.VIDEO_MP4V;
                        break;
                    case 826496577:
                    case 828601953:
                    case 875967048:
                        str2 = "video/avc";
                        break;
                    case 842289229:
                        str2 = "video/mp42";
                        break;
                    case 859066445:
                        str2 = "video/mp43";
                        break;
                    case 1196444237:
                    case 1735420525:
                        str2 = "video/mjpeg";
                        break;
                    default:
                        str2 = null;
                        break;
                }
                if (str2 == null) {
                    hn0.m137068a("Ignoring track with unsupported compression ", iM134773k4, "StreamFormatChunk");
                } else {
                    k80.C21912a c21912a = new k80.C21912a();
                    c21912a.m138047o(iM134773k2).m138038f(iM134773k3).m138037e(str2);
                    tv1Var = new tv1(c21912a.m138026a());
                }
            } else {
                if (i4 == 1) {
                    int iM134777o = ca1Var.m134777o();
                    if (iM134777o == 1) {
                        str = MimeTypes.AUDIO_RAW;
                    } else if (iM134777o == 85) {
                        str = MimeTypes.AUDIO_MPEG;
                    } else if (iM134777o == 255) {
                        str = MimeTypes.AUDIO_AAC;
                    } else if (iM134777o != 8192) {
                        str = iM134777o != 8193 ? null : MimeTypes.AUDIO_DTS;
                    } else {
                        str = MimeTypes.AUDIO_AC3;
                    }
                    if (str == null) {
                        hn0.m137068a("Ignoring track with unsupported format tag ", iM134777o, "StreamFormatChunk");
                    } else {
                        int iM134777o2 = ca1Var.m134777o();
                        int iM134773k5 = ca1Var.m134773k();
                        ca1Var.m134768f(6);
                        int iM141306b = u12.m141306b(ca1Var.m134788z());
                        int iM134777o3 = ca1Var.m134777o();
                        byte[] bArr = new byte[iM134777o3];
                        ca1Var.m134758a(bArr, 0, iM134777o3);
                        k80.C21912a c21912a2 = new k80.C21912a();
                        c21912a2.m138037e(str).m138032c(iM134777o2).m138044l(iM134773k5);
                        if (MimeTypes.AUDIO_RAW.equals(str) && iM141306b != 0) {
                            c21912a2.m138041i(iM141306b);
                        }
                        if (MimeTypes.AUDIO_AAC.equals(str) && iM134777o3 > 0) {
                            c21912a2.m138024a(yf0.m143217a(bArr));
                        }
                        tv1Var = new tv1(c21912a2.m138026a());
                    }
                } else {
                    oo0.m139506d("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + u12.m141319d(i4));
                }
            }
            if (tv1Var != null) {
                if (tv1Var.getType() == 1752331379) {
                    C22499tg c22499tg = (C22499tg) tv1Var;
                    int i5 = c22499tg.f158763a;
                    if (i5 == 1935960438) {
                        i4 = 2;
                    } else if (i5 == 1935963489) {
                        i4 = 1;
                    } else if (i5 != 1937012852) {
                        oo0.m139506d("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(c22499tg.f158763a));
                        i4 = -1;
                    } else {
                        i4 = 3;
                    }
                }
                c22831a.m142412b(tv1Var);
            }
            ca1Var.m134766e(iM134763d);
            ca1Var.m134764d(iM134765e);
        }
        return new in0(i3, c22831a.m143227a());
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC22317qg> T m137549a(Class<T> cls) {
        a12<InterfaceC22317qg> a12VarListIterator = this.f153867a.listIterator(0);
        while (a12VarListIterator.hasNext()) {
            T t2 = (T) a12VarListIterator.next();
            if (t2.getClass() == cls) {
                return t2;
            }
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22317qg
    public final int getType() {
        return this.f153868b;
    }
}
