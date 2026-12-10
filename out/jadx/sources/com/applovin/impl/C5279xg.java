package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.xg */
/* JADX INFO: loaded from: classes10.dex */
public class C5279xg {

    /* JADX INFO: renamed from: a */
    private final Activity f60436a;

    /* JADX INFO: renamed from: b */
    private final int f60437b;

    /* JADX INFO: renamed from: c */
    private final int f60438c;

    /* JADX INFO: renamed from: d */
    private final boolean f60439d;

    /* JADX INFO: renamed from: e */
    private final boolean f60440e;

    public C5279xg(Activity activity) {
        this.f60436a = activity;
        int iM54257c = AbstractC5325yp.m54257c(activity);
        this.f60438c = iM54257c;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.f60439d = zIsTablet;
        this.f60437b = m53848a(iM54257c, zIsTablet);
        this.f60440e = zIsTablet && 2 == m53849a(activity);
    }

    /* JADX INFO: renamed from: a */
    private int m53848a(int i3, boolean z2) {
        if (z2 && this.f60440e) {
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 1) {
                return 9;
            }
            if (i3 == 2) {
                return 8;
            }
            return i3 == 3 ? 1 : -1;
        }
        if (i3 == 0) {
            return 1;
        }
        if (i3 == 1) {
            return 0;
        }
        if (i3 == 2) {
            return 9;
        }
        return i3 == 3 ? 8 : -1;
    }

    /* JADX INFO: renamed from: a */
    private static int m53849a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    /* JADX INFO: renamed from: a */
    private void m53850a(int i3) {
        try {
            this.f60436a.setRequestedOrientation(i3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53851a(AbstractC4963b.c cVar) {
        if (cVar != AbstractC4963b.c.ACTIVITY_PORTRAIT) {
            if (cVar == AbstractC4963b.c.ACTIVITY_LANDSCAPE) {
                if (this.f60439d && this.f60440e) {
                    int i3 = this.f60438c;
                    if (i3 == 0 || i3 == 2) {
                        m53850a(i3 != 2 ? 0 : 8);
                        return;
                    } else {
                        m53850a(0);
                        return;
                    }
                }
                int i4 = this.f60438c;
                if (i4 == 1 || i4 == 3) {
                    m53850a(i4 == 1 ? 0 : 8);
                    return;
                } else {
                    m53850a(0);
                    return;
                }
            }
            return;
        }
        if (!this.f60439d || !this.f60440e) {
            int i5 = this.f60438c;
            if (i5 == 0 || i5 == 2) {
                m53850a(i5 != 0 ? 9 : 1);
                return;
            } else {
                m53850a(1);
                return;
            }
        }
        int i6 = this.f60438c;
        if (i6 != 1 && i6 != 3) {
            m53850a(1);
        } else if (i6 == 1) {
            m53850a(9);
        } else {
            m53850a(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53852a(AbstractC4963b abstractC4963b) {
        int i3;
        if (!abstractC4963b.m51700F0() || (i3 = this.f60437b) == -1) {
            m53851a(abstractC4963b.m51759f0());
        } else {
            m53850a(i3);
        }
    }
}
