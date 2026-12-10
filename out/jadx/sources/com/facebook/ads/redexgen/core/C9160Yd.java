package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9160Yd implements InterfaceC7809CH {
    public static String[] A01 = {"fkpDs3QrEIUPB2JazraUrlgdIiJXkDMl", "", "3HlyBddE8XVn9YWwOLwH4VSFJFUcfjL0", "3K9dx3znN2rHUAZqPmMaGO8Kk3HVHL", "ARHsMRyctUah9fFmcWsHvoxDV4Rlay", "5EW0ieNDx7VK4pqGb6z6bT1osScjQsM9", "btk6csKYz9h0JxqDm", "WpS6SBH9FSKJVaJoG3rUFILpStpx8zmr"};
    public final /* synthetic */ C9159Yc A00;

    public C9160Yd(C9159Yc c9159Yc) {
        this.A00 = c9159Yc;
    }

    public /* synthetic */ C9160Yd(C9159Yc c9159Yc, C9161Ye c9161Ye) {
        this(c9159Yc);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void A4O(int i3, int i4, InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        this.A00.A0K(i3, i4, interfaceC7790By);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void A5t(int i3) throws C7670A0 {
        this.A00.A0I(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void A65(int i3, double d3) throws C7670A0 {
        this.A00.A0J(i3, d3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final int A7G(int i3) {
        switch (i3) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                if (A01[2].charAt(31) != '0') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[0] = "hOx4RvbcQ4rmRQD7lsU8LCRsUvEPJOMI";
                strArr[5] = "NE0o9u3qbPEpEKxTGS4cMUcBICbCHbMr";
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 2274716:
                return 3;
            case 160:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void A9I(int i3, long j3) throws C7670A0 {
        this.A00.A0L(i3, j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final boolean A9V(int i3) {
        return i3 == 357149030 || i3 == 524531317 || i3 == 475249515 || i3 == 374648427;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void AGv(int i3, long j3, long j4) throws C7670A0 {
        this.A00.A0M(i3, j3, j4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7809CH
    public final void AH4(int i3, String str) throws C7670A0 {
        this.A00.A0N(i3, str);
    }
}
