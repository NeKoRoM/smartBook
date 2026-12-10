package com.p346my.target;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;

/* JADX INFO: renamed from: com.my.target.v5 */
/* JADX INFO: loaded from: classes14.dex */
public class C18073v5 {

    /* JADX INFO: renamed from: a */
    public final boolean f129321a;

    /* JADX INFO: renamed from: b */
    public final String f129322b;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C18073v5(String str, String str2) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1910759310:
                if (str.equals("vpaidInit")) {
                    b3 = 0;
                }
                break;
            case -1886160473:
                if (str.equals("playVideo")) {
                    b3 = 1;
                }
                break;
            case -1289167206:
                if (str.equals("expand")) {
                    b3 = 2;
                }
                break;
            case -934437708:
                if (str.equals("resize")) {
                    b3 = 3;
                }
                break;
            case -733616544:
                if (str.equals("createCalendarEvent")) {
                    b3 = 4;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    b3 = 5;
                }
                break;
            case 94756344:
                if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                    b3 = 6;
                }
                break;
            case 133423073:
                if (str.equals("setOrientationProperties")) {
                    b3 = 7;
                }
                break;
            case 459238621:
                if (str.equals("storePicture")) {
                    b3 = 8;
                }
                break;
            case 624734601:
                if (str.equals("setResizeProperties")) {
                    b3 = 9;
                }
                break;
            case 892543864:
                if (str.equals("vpaidEvent")) {
                    b3 = 10;
                }
                break;
            case 1797992422:
                if (str.equals("playheadEvent")) {
                    b3 = Ascii.f52493VT;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                this.f129321a = false;
                break;
            case 1:
            case 2:
                this.f129321a = MRAIDCommunicatorUtil.PLACEMENT_INLINE.equals(str2);
                break;
            case 3:
            case 4:
            case 5:
            case 8:
                this.f129321a = true;
                break;
            default:
                this.f129321a = false;
                str = "";
                break;
        }
        this.f129322b = str;
    }

    public String toString() {
        return this.f129322b;
    }
}
