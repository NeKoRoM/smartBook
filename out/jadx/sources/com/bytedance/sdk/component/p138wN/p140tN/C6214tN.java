package com.bytedance.sdk.component.p138wN.p140tN;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.p138wN.AlY.C6186tN;
import com.bytedance.sdk.component.p138wN.DSW;
import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.p138wN.NjR;
import com.bytedance.sdk.component.p138wN.aIu;
import com.bytedance.sdk.component.p138wN.pDU;
import com.bytedance.sdk.component.p138wN.qsH;
import com.bytedance.sdk.component.p138wN.rkt;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C6214tN implements NjR {
    private String AlY;
    private ExecutorService Cfr;
    private Bitmap.Config DSW;

    /* JADX INFO: renamed from: EH */
    private boolean f64863EH;

    /* JADX INFO: renamed from: GA */
    private volatile boolean f64864GA;

    /* JADX INFO: renamed from: Ga */
    private int f64865Ga;

    /* JADX INFO: renamed from: Ne */
    private int f64866Ne;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private String f64867Sg;
    private InterfaceC6191Sg UZM;
    private C6217vc VOe;
    private Queue<com.bytedance.sdk.component.p138wN.AlY.NjR> Wwa;
    Future<?> YFl;

    /* JADX INFO: renamed from: YI */
    private int f64868YI;
    private WeakReference<ImageView> YoT;
    private boolean aIu;

    /* JADX INFO: renamed from: bZ */
    private com.bytedance.sdk.component.p138wN.p140tN.YFl f64869bZ;
    private boolean dXO;

    /* JADX INFO: renamed from: eT */
    private int f64870eT;

    /* JADX INFO: renamed from: hQ */
    private boolean f64871hQ;

    /* JADX INFO: renamed from: lG */
    private int f64872lG;

    /* JADX INFO: renamed from: nc */
    private qsH f64873nc;
    private boolean pDU;

    /* JADX INFO: renamed from: pq */
    private pDU f64874pq;

    /* JADX INFO: renamed from: qO */
    private final Handler f64875qO;
    private int qsH;
    private aIu rkt;

    /* JADX INFO: renamed from: tN */
    private String f64876tN;

    /* JADX INFO: renamed from: vc */
    private ImageView.ScaleType f64877vc;

    /* JADX INFO: renamed from: wN */
    private rkt f64878wN;
    private DSW wXo;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.tN$Sg */
    /* JADX INFO: loaded from: classes9.dex */
    public static class Sg implements InterfaceC6199nc {
        private String AlY;
        private int DSW;

        /* JADX INFO: renamed from: EH */
        private InterfaceC6191Sg f64879EH;

        /* JADX INFO: renamed from: GA */
        private boolean f64880GA;

        /* JADX INFO: renamed from: Ne */
        private boolean f64881Ne;

        /* JADX INFO: renamed from: Sg */
        private ImageView f64882Sg;
        private pDU VOe;
        private int Wwa;
        private rkt YFl;
        private boolean YoT;
        private boolean aIu;

        /* JADX INFO: renamed from: eT */
        private aIu f64883eT;

        /* JADX INFO: renamed from: lG */
        private qsH f64884lG;
        private String pDU;

        /* JADX INFO: renamed from: qO */
        private int f64886qO;
        private int qsH;
        private C6217vc rkt;

        /* JADX INFO: renamed from: tN */
        private String f64887tN;

        /* JADX INFO: renamed from: vc */
        private Bitmap.Config f64888vc;

        /* JADX INFO: renamed from: wN */
        private ImageView.ScaleType f64889wN;
        private ExecutorService wXo;
        private int NjR = 1;

        /* JADX INFO: renamed from: nc */
        private int f64885nc = 5;

        public Sg(C6217vc c6217vc) {
            this.rkt = c6217vc;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc AlY(int i3) {
            this.Wwa = i3;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        /* JADX INFO: renamed from: Sg */
        public InterfaceC6199nc mo57736Sg(int i3) {
            this.qsH = i3;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        /* JADX INFO: renamed from: Sg */
        public InterfaceC6199nc mo57737Sg(String str) {
            this.pDU = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public NjR YFl(ImageView imageView) {
            this.f64882Sg = imageView;
            return new C6214tN(this).m57768bZ();
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public NjR YFl(rkt rktVar) {
            this.YFl = rktVar;
            return new C6214tN(this).m57768bZ();
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public NjR YFl(rkt rktVar, int i3) {
            this.f64885nc = i3;
            return YFl(rktVar);
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(int i3) {
            this.DSW = i3;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(Bitmap.Config config) {
            this.f64888vc = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(ImageView.ScaleType scaleType) {
            this.f64889wN = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(aIu aiu) {
            this.f64883eT = aiu;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(qsH qsh) {
            this.f64884lG = qsh;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(String str) {
            this.f64887tN = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        public InterfaceC6199nc YFl(boolean z2) {
            this.f64880GA = z2;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        /* JADX INFO: renamed from: tN */
        public InterfaceC6199nc mo57738tN(int i3) {
            this.NjR = i3;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public InterfaceC6199nc m57792tN(String str) {
            this.AlY = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.p138wN.InterfaceC6199nc
        /* JADX INFO: renamed from: wN */
        public InterfaceC6199nc mo57739wN(int i3) {
            this.f64886qO = i3;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.tN$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    private class YFl implements rkt {

        /* JADX INFO: renamed from: Sg */
        private rkt f64890Sg;

        public YFl(rkt rktVar) {
            this.f64890Sg = rktVar;
        }

        private boolean YFl(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(C6214tN.this.f64876tN)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(final int i3, final String str, final Throwable th) {
            if (C6214tN.this.f64872lG == 5) {
                C6214tN.this.f64875qO.post(new Runnable() { // from class: com.bytedance.sdk.component.wN.tN.tN.YFl.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (YFl.this.f64890Sg != null) {
                            YFl.this.f64890Sg.YFl(i3, str, th);
                        }
                    }
                });
                return;
            }
            rkt rktVar = this.f64890Sg;
            if (rktVar != null) {
                rktVar.YFl(i3, str, th);
            }
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(final InterfaceC6197eT interfaceC6197eT) {
            Bitmap bitmapYFl;
            final ImageView imageView = (ImageView) C6214tN.this.YoT.get();
            if (imageView != null && C6214tN.this.f64870eT != 3 && YFl(imageView) && (interfaceC6197eT.mo57732Sg() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) interfaceC6197eT.mo57732Sg();
                C6214tN.this.f64875qO.post(new Runnable() { // from class: com.bytedance.sdk.component.wN.tN.tN.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (C6214tN.this.f64873nc != null && (interfaceC6197eT.mo57732Sg() instanceof Bitmap) && (bitmapYFl = C6214tN.this.f64873nc.YFl((Bitmap) interfaceC6197eT.mo57732Sg())) != null) {
                    interfaceC6197eT.YFl(bitmapYFl);
                }
            } catch (Throwable unused) {
            }
            if (C6214tN.this.f64872lG == 5) {
                C6214tN.this.f64875qO.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.wN.tN.tN.YFl.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (YFl.this.f64890Sg != null) {
                            YFl.this.f64890Sg.YFl(interfaceC6197eT);
                        }
                    }
                });
                return;
            }
            rkt rktVar = this.f64890Sg;
            if (rktVar != null) {
                rktVar.YFl(interfaceC6197eT);
            }
        }
    }

    private C6214tN(Sg sg) {
        this.Wwa = new LinkedBlockingQueue();
        this.f64875qO = new Handler(Looper.getMainLooper());
        this.aIu = true;
        this.f64867Sg = sg.AlY;
        this.f64878wN = new YFl(sg.YFl);
        this.YoT = new WeakReference<>(sg.f64882Sg);
        this.f64877vc = sg.f64889wN;
        this.DSW = sg.f64888vc;
        this.qsH = sg.DSW;
        this.NjR = sg.qsH;
        this.f64870eT = sg.NjR;
        this.f64872lG = sg.f64885nc;
        this.rkt = sg.f64883eT;
        this.UZM = YFl(sg);
        if (!TextUtils.isEmpty(sg.f64887tN)) {
            m57776Sg(sg.f64887tN);
            YFl(sg.f64887tN);
        }
        this.pDU = sg.YoT;
        this.f64863EH = sg.f64880GA;
        this.VOe = sg.rkt;
        this.f64873nc = sg.f64884lG;
        this.f64865Ga = sg.f64886qO;
        this.f64868YI = sg.Wwa;
        this.Cfr = sg.wXo;
        this.dXO = sg.aIu;
        this.f64871hQ = sg.f64881Ne;
        this.f64874pq = sg.VOe;
        this.Wwa.add(new C6186tN());
    }

    private InterfaceC6191Sg YFl(Sg sg) {
        if (sg.f64879EH != null) {
            return sg.f64879EH;
        }
        return !TextUtils.isEmpty(sg.pDU) ? com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl.YFl(new File(sg.pDU)) : com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl.DSW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3, String str, Throwable th) {
        new com.bytedance.sdk.component.p138wN.AlY.qsH(i3, str, th).YFl(this);
        this.Wwa.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bZ */
    public NjR m57768bZ() {
        try {
            C6217vc c6217vc = this.VOe;
            if (c6217vc == null) {
                rkt rktVar = this.f64878wN;
                if (rktVar != null) {
                    rktVar.YFl(1005, "not init !", null);
                }
                return this;
            }
            ExecutorService executorServiceM57802vc = this.Cfr == null ? c6217vc.m57802vc() : null;
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.wN.tN.tN.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.p138wN.AlY.NjR njR;
                    while (!C6214tN.this.f64864GA && (njR = (com.bytedance.sdk.component.p138wN.AlY.NjR) C6214tN.this.Wwa.poll()) != null) {
                        try {
                            if (C6214tN.this.rkt != null) {
                                C6214tN.this.rkt.YFl(njR.YFl(), C6214tN.this);
                            }
                            njR.YFl(C6214tN.this);
                            if (C6214tN.this.rkt != null) {
                                C6214tN.this.rkt.mo57731Sg(njR.YFl(), C6214tN.this);
                            }
                        } catch (Throwable th) {
                            C6214tN.this.YFl(2000, th.getMessage(), th);
                            if (C6214tN.this.rkt != null) {
                                C6214tN.this.rkt.mo57731Sg("exception", C6214tN.this);
                                return;
                            }
                            return;
                        }
                    }
                    if (C6214tN.this.f64864GA) {
                        C6214tN.this.YFl(1003, "canceled", null);
                    }
                }
            };
            if (this.f64871hQ) {
                runnable.run();
            } else {
                ExecutorService executorService = this.Cfr;
                if (executorService != null) {
                    this.YFl = executorService.submit(runnable);
                } else if (executorServiceM57802vc != null) {
                    this.YFl = executorServiceM57802vc.submit(runnable);
                }
            }
            return this;
        } catch (Exception e3) {
            Log.e("ImageRequest", e3.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    public ImageView.ScaleType AlY() {
        return this.f64877vc;
    }

    public int DSW() {
        return this.f64868YI;
    }

    /* JADX INFO: renamed from: EH */
    public boolean m57773EH() {
        return this.aIu;
    }

    /* JADX INFO: renamed from: GA */
    public boolean m57774GA() {
        return this.pDU;
    }

    /* JADX INFO: renamed from: Ne */
    public pDU m57775Ne() {
        return this.f64874pq;
    }

    public rkt NjR() {
        return this.f64878wN;
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    /* JADX INFO: renamed from: Sg */
    public int mo57713Sg() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57776Sg(String str) {
        WeakReference<ImageView> weakReference = this.YoT;
        if (weakReference != null && weakReference.get() != null) {
            this.YoT.get().setTag(1094453505, str);
        }
        this.f64876tN = str;
    }

    public String VOe() {
        return mo57716wN() + YoT();
    }

    public com.bytedance.sdk.component.p138wN.p140tN.YFl Wwa() {
        return this.f64869bZ;
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    public String YFl() {
        return this.f64867Sg;
    }

    public void YFl(int i3) {
        this.f64866Ne = i3;
    }

    public void YFl(DSW dsw) {
        this.wXo = dsw;
    }

    public void YFl(com.bytedance.sdk.component.p138wN.p140tN.YFl yFl) {
        this.f64869bZ = yFl;
    }

    public void YFl(String str) {
        this.AlY = str;
    }

    public void YFl(boolean z2) {
        this.aIu = z2;
    }

    public boolean YFl(com.bytedance.sdk.component.p138wN.AlY.NjR njR) {
        if (this.f64864GA) {
            return false;
        }
        return this.Wwa.add(njR);
    }

    public int YoT() {
        return this.f64870eT;
    }

    public InterfaceC6191Sg aIu() {
        return this.UZM;
    }

    /* JADX INFO: renamed from: eT */
    public Bitmap.Config m57777eT() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: lG */
    public int m57778lG() {
        return this.f64866Ne;
    }

    /* JADX INFO: renamed from: nc */
    public String m57779nc() {
        return this.AlY;
    }

    public boolean pDU() {
        return this.f64863EH;
    }

    /* JADX INFO: renamed from: qO */
    public C6217vc m57780qO() {
        return this.VOe;
    }

    public int qsH() {
        return this.f64865Ga;
    }

    public DSW rkt() {
        return this.wXo;
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    /* JADX INFO: renamed from: tN */
    public int mo57714tN() {
        return this.NjR;
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    /* JADX INFO: renamed from: vc */
    public Bitmap.Config mo57715vc() {
        return this.DSW;
    }

    @Override // com.bytedance.sdk.component.p138wN.NjR
    /* JADX INFO: renamed from: wN */
    public String mo57716wN() {
        return this.f64876tN;
    }

    public boolean wXo() {
        return this.dXO;
    }
}
