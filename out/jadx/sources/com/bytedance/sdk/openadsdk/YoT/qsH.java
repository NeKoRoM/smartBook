package com.bytedance.sdk.openadsdk.YoT;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes14.dex */
public class qsH {
    private final AudioManager YFl;

    /* JADX INFO: renamed from: Sg */
    private int f65316Sg = -1;

    /* JADX INFO: renamed from: tN */
    private boolean f65317tN = false;

    public qsH(Context context) {
        this.YFl = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    private void YFl(int i3, int i4, int i5) {
        try {
            this.YFl.setStreamVolume(i3, i4, i5);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58044Sg() {
        if (!this.f65317tN) {
            return false;
        }
        this.f65317tN = false;
        return true;
    }

    public int YFl() {
        return this.f65316Sg;
    }

    public void YFl(int i3) {
        this.f65316Sg = i3;
    }

    public void YFl(boolean z2) {
        YFl(z2, false);
    }

    public void YFl(boolean z2, boolean z3) {
        if (this.YFl == null) {
            return;
        }
        int i3 = 0;
        if (z2) {
            int iDSW = DeviceUtils.DSW();
            if (iDSW != 0) {
                this.f65316Sg = iDSW;
            } else if (!z3) {
                return;
            }
            YFl(3, 0, 0);
            this.f65317tN = true;
            return;
        }
        int iNjR = this.f65316Sg;
        if (iNjR != 0) {
            if (iNjR == -1) {
                if (!z3) {
                    return;
                } else {
                    iNjR = DeviceUtils.NjR() / 15;
                }
            }
            this.f65316Sg = -1;
            YFl(3, iNjR, i3);
            this.f65317tN = true;
        }
        iNjR = DeviceUtils.NjR() / 15;
        i3 = 1;
        this.f65316Sg = -1;
        YFl(3, iNjR, i3);
        this.f65317tN = true;
    }
}
