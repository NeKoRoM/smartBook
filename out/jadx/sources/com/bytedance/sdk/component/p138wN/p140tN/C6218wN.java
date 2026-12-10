package com.bytedance.sdk.component.p138wN.p140tN;

import android.content.Context;
import com.bytedance.sdk.component.p138wN.AlY;
import com.bytedance.sdk.component.p138wN.InterfaceC6190GA;
import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import com.bytedance.sdk.component.p138wN.InterfaceC6198lG;
import com.bytedance.sdk.component.p138wN.InterfaceC6200qO;
import com.bytedance.sdk.component.p138wN.InterfaceC6201tN;
import com.bytedance.sdk.component.p138wN.Wwa;
import com.bytedance.sdk.component.p138wN.YoT;
import com.bytedance.sdk.component.p138wN.wXo;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.wN */
/* JADX INFO: loaded from: classes10.dex */
public class C6218wN implements InterfaceC6190GA {
    private Wwa AlY;
    private InterfaceC6198lG DSW;
    private wXo NjR;

    /* JADX INFO: renamed from: Sg */
    private ExecutorService f64900Sg;
    private YoT YFl;
    private InterfaceC6191Sg qsH;

    /* JADX INFO: renamed from: tN */
    private AlY f64901tN;

    /* JADX INFO: renamed from: vc */
    private InterfaceC6201tN f64902vc;

    /* JADX INFO: renamed from: wN */
    private InterfaceC6200qO f64903wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.wN$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public static class YFl {
        private Wwa AlY;
        private InterfaceC6198lG DSW;
        private wXo NjR;

        /* JADX INFO: renamed from: Sg */
        private ExecutorService f64904Sg;
        private YoT YFl;
        private InterfaceC6191Sg qsH;

        /* JADX INFO: renamed from: tN */
        private AlY f64905tN;

        /* JADX INFO: renamed from: vc */
        private InterfaceC6201tN f64906vc;

        /* JADX INFO: renamed from: wN */
        private InterfaceC6200qO f64907wN;

        public YFl YFl(AlY alY) {
            this.f64905tN = alY;
            return this;
        }

        public YFl YFl(InterfaceC6191Sg interfaceC6191Sg) {
            this.qsH = interfaceC6191Sg;
            return this;
        }

        public YFl YFl(wXo wxo) {
            this.NjR = wxo;
            return this;
        }

        public C6218wN YFl() {
            return new C6218wN(this);
        }
    }

    private C6218wN(YFl yFl) {
        this.YFl = yFl.YFl;
        this.f64900Sg = yFl.f64904Sg;
        this.f64901tN = yFl.f64905tN;
        this.AlY = yFl.AlY;
        this.f64903wN = yFl.f64907wN;
        this.f64902vc = yFl.f64906vc;
        this.qsH = yFl.qsH;
        this.DSW = yFl.DSW;
        this.NjR = yFl.NjR;
    }

    public static C6218wN YFl(Context context) {
        return new YFl().YFl();
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    public AlY AlY() {
        return this.f64901tN;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    public InterfaceC6201tN DSW() {
        return this.f64902vc;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    public InterfaceC6191Sg NjR() {
        return this.qsH;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    /* JADX INFO: renamed from: Sg */
    public ExecutorService mo57709Sg() {
        return this.f64900Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    public YoT YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    public InterfaceC6198lG qsH() {
        return this.DSW;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    /* JADX INFO: renamed from: tN */
    public wXo mo57710tN() {
        return this.NjR;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    /* JADX INFO: renamed from: vc */
    public InterfaceC6200qO mo57711vc() {
        return this.f64903wN;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6190GA
    /* JADX INFO: renamed from: wN */
    public Wwa mo57712wN() {
        return this.AlY;
    }
}
