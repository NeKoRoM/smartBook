package com.bytedance.sdk.component.p129vc.YFl;

import android.content.Context;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6151tN;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.C6179Sg;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.YFl;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class qsH {

    /* JADX INFO: renamed from: GA */
    private static qsH f64767GA;

    /* JADX INFO: renamed from: nc */
    private static volatile YFl f64768nc;
    private volatile com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl AlY;
    private volatile InterfaceC6170wN DSW;

    /* JADX INFO: renamed from: EH */
    private long f64769EH;
    private volatile InterfaceC6178wN NjR;

    /* JADX INFO: renamed from: Sg */
    private volatile com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl f64770Sg;
    private volatile Context YFl;
    private volatile Map<Integer, InterfaceC6151tN> YoT;

    /* JADX INFO: renamed from: eT */
    private volatile InterfaceC6151tN f64771eT;
    private final AtomicBoolean pDU = new AtomicBoolean(false);
    private volatile boolean qsH;

    /* JADX INFO: renamed from: tN */
    private volatile com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl f64772tN;

    /* JADX INFO: renamed from: vc */
    private volatile com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl f64773vc;

    /* JADX INFO: renamed from: wN */
    private volatile com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl f64774wN;

    private qsH() {
    }

    public static synchronized qsH DSW() {
        try {
            if (f64767GA == null) {
                f64767GA = new qsH();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f64767GA;
    }

    /* JADX INFO: renamed from: wN */
    public static YFl m57650wN() {
        if (f64768nc == null) {
            synchronized (qsH.class) {
                try {
                    if (f64768nc == null) {
                        f64768nc = new C6179Sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64768nc;
    }

    public InterfaceC6170wN AlY() {
        return this.DSW;
    }

    public void AlY(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        this.AlY = yFl;
    }

    /* JADX INFO: renamed from: EH */
    public com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl m57651EH() {
        return this.f64774wN;
    }

    /* JADX INFO: renamed from: GA */
    public com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl m57652GA() {
        return this.f64772tN;
    }

    public void NjR() {
        AlY.YFl.m57549Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57653Sg(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        this.f64770Sg = yFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57654Sg(boolean z2) {
        this.qsH = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m57655Sg() {
        return this.qsH;
    }

    public void YFl(long j3) {
        this.f64769EH = j3;
    }

    public void YFl(Context context) {
        this.YFl = context;
    }

    public void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        this.f64773vc = yFl;
    }

    public void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl) {
        if (yFl == null) {
            return;
        }
        yFl.YFl(System.currentTimeMillis());
        AlY.YFl.YFl(yFl, yFl.AlY());
    }

    public void YFl(InterfaceC6151tN interfaceC6151tN) {
        this.f64771eT = interfaceC6151tN;
    }

    public void YFl(InterfaceC6170wN interfaceC6170wN) {
        this.DSW = interfaceC6170wN;
    }

    public void YFl(InterfaceC6178wN interfaceC6178wN) {
        this.NjR = interfaceC6178wN;
    }

    public void YFl(String str, List<String> list, boolean z2, Map<String, String> map, int i3, String str2) {
        com.bytedance.sdk.component.p129vc.YFl.p136vc.YFl.YFl().YFl(str, list, z2, map, i3, str2);
    }

    public void YFl(String str, boolean z2) {
        com.bytedance.sdk.component.p129vc.YFl.p136vc.YFl.YFl().YFl(str, z2);
    }

    public void YFl(boolean z2) {
        this.pDU.set(z2);
    }

    public boolean YFl() {
        return this.pDU.get();
    }

    public com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl YoT() {
        return this.f64770Sg;
    }

    /* JADX INFO: renamed from: eT */
    public void m57656eT() {
        AlY.YFl.m57550tN();
    }

    /* JADX INFO: renamed from: lG */
    public long m57657lG() {
        return this.f64769EH * 86400000;
    }

    /* JADX INFO: renamed from: nc */
    public com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl m57658nc() {
        return this.f64773vc;
    }

    public com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl pDU() {
        return this.AlY;
    }

    public InterfaceC6151tN qsH() {
        return this.f64771eT;
    }

    public InterfaceC6178wN rkt() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: tN */
    public Map<Integer, InterfaceC6151tN> m57659tN() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: tN */
    public void m57660tN(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        this.f64772tN = yFl;
    }

    /* JADX INFO: renamed from: vc */
    public Context m57661vc() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: wN */
    public void m57662wN(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl) {
        this.f64774wN = yFl;
    }
}
