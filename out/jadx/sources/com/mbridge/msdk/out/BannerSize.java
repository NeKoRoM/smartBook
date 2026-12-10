package com.mbridge.msdk.out;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16485ab;

/* JADX INFO: loaded from: classes3.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i3, int i4, int i5) {
        if (i3 == 1) {
            this.height = 90;
            this.width = 320;
            return;
        }
        if (i3 == 2) {
            this.height = IronSourceConstants.INTERSTITIAL_DAILY_CAPPED;
            this.width = 300;
            return;
        }
        if (i3 == 3) {
            setSmartMode();
            return;
        }
        if (i3 == 4) {
            this.height = 50;
            this.width = 320;
        } else {
            if (i3 != 5) {
                return;
            }
            this.height = i5;
            this.width = i4;
        }
    }

    private void setSmartMode() {
        if (C16485ab.m112904h(C16315c.m112030m().m111984c()) < 720) {
            this.height = 50;
            this.width = 320;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
