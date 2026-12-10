package com.bytedance.sdk.openadsdk.p178lG.YFl;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.AlY;
import com.bytedance.sdk.component.utils.YoT;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.lG.YFl.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6855Sg {
    private Bitmap AlY;

    /* JADX INFO: renamed from: Sg */
    private byte[] f67161Sg;
    int YFl;

    /* JADX INFO: renamed from: tN */
    private Bitmap f67162tN;

    /* JADX INFO: renamed from: vc */
    private Map<String, String> f67163vc;

    /* JADX INFO: renamed from: wN */
    private List<Object> f67164wN;

    public C6855Sg(Bitmap bitmap, Bitmap bitmap2, int i3) {
        this.f67161Sg = null;
        this.f67164wN = null;
        this.f67163vc = null;
        this.AlY = bitmap2;
        this.f67162tN = bitmap;
        this.YFl = i3;
    }

    public C6855Sg(byte[] bArr, int i3) {
        this.f67162tN = null;
        this.AlY = null;
        this.f67164wN = null;
        this.f67163vc = null;
        this.f67161Sg = bArr;
        this.YFl = i3;
    }

    public boolean AlY() {
        if (this.f67162tN != null) {
            return true;
        }
        byte[] bArr = this.f67161Sg;
        return bArr != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: Sg */
    public Bitmap m59794Sg() {
        return this.AlY;
    }

    public Bitmap YFl() {
        return this.f67162tN;
    }

    /* JADX INFO: renamed from: tN */
    public byte[] m59795tN() {
        try {
            if (this.f67161Sg == null) {
                this.f67161Sg = AlY.YFl(this.f67162tN);
            }
        } catch (OutOfMemoryError e3) {
            YoT.YFl("GifRequestResult", e3.getMessage());
        }
        return this.f67161Sg;
    }
}
