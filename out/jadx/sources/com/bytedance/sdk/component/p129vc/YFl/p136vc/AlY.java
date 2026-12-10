package com.bytedance.sdk.component.p129vc.YFl.p136vc;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AlY {
    private String DSW;

    /* JADX INFO: renamed from: Sg */
    private final String f64780Sg;
    private final String YFl;

    /* JADX INFO: renamed from: eT */
    private boolean f64781eT;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    private final boolean f64783tN;

    /* JADX INFO: renamed from: vc */
    private final String f64784vc;

    /* JADX INFO: renamed from: wN */
    private final int f64785wN;
    private int AlY = -1;
    private int NjR = 0;

    /* JADX INFO: renamed from: nc */
    private String f64782nc = null;

    AlY(String str, String str2, boolean z2, int i3, String str3) {
        this.YFl = str;
        this.f64780Sg = str2;
        this.f64783tN = z2;
        this.f64785wN = i3;
        this.f64784vc = str3;
    }

    public int AlY() {
        return this.AlY;
    }

    public String DSW() {
        return this.DSW;
    }

    public String NjR() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: Sg */
    public String m57675Sg() {
        return this.f64780Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57676Sg(int i3) {
        this.NjR = i3;
        if (i3 == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.DSW)) {
            this.DSW = String.valueOf(this.NjR);
            return;
        }
        this.DSW += StringUtils.COMMA + this.NjR;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57677Sg(String str) {
        this.qsH = str;
    }

    public Runnable YFl(String str, Map<String, String> map) {
        return YFl.YFl().YFl(this, str, map);
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.AlY = i3;
    }

    public void YFl(String str) {
        this.DSW = str;
    }

    public void YFl(boolean z2) {
        this.f64781eT = z2;
    }

    /* JADX INFO: renamed from: eT */
    public boolean m57678eT() {
        return this.AlY == -1;
    }

    /* JADX INFO: renamed from: nc */
    public boolean m57679nc() {
        return this.f64781eT;
    }

    public int qsH() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: tN */
    public void m57680tN(String str) {
        this.f64782nc = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.qsH)) {
            this.qsH = String.valueOf(this.f64782nc);
            return;
        }
        this.qsH += StringUtils.COMMA + this.f64782nc;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m57681tN() {
        return this.f64783tN;
    }

    /* JADX INFO: renamed from: vc */
    public String m57682vc() {
        return this.f64784vc;
    }

    /* JADX INFO: renamed from: wN */
    public int m57683wN() {
        return this.f64785wN;
    }
}
