package com.bytedance.sdk.component.p138wN.p140tN;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.p138wN.AlY;
import com.bytedance.sdk.component.p138wN.InterfaceC6190GA;
import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import com.bytedance.sdk.component.p138wN.InterfaceC6198lG;
import com.bytedance.sdk.component.p138wN.InterfaceC6200qO;
import com.bytedance.sdk.component.p138wN.InterfaceC6201tN;
import com.bytedance.sdk.component.p138wN.Wwa;
import com.bytedance.sdk.component.p138wN.YFl.C6195Sg;
import com.bytedance.sdk.component.p138wN.YFl.C6196tN;
import com.bytedance.sdk.component.p138wN.YoT;
import com.bytedance.sdk.component.p138wN.p139Sg.C6192Sg;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl.C6207Sg;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg.C6206wN;
import com.bytedance.sdk.component.p138wN.wXo;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C6217vc {
    private YoT DSW;
    private InterfaceC6198lG NjR;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6190GA f64896Sg;
    private ExecutorService qsH;

    /* JADX INFO: renamed from: vc */
    private AlY f64898vc;
    private Map<String, List<C6214tN>> YFl = new ConcurrentHashMap();

    /* JADX INFO: renamed from: tN */
    private Map<String, Wwa> f64897tN = new HashMap();
    private Map<String, InterfaceC6200qO> AlY = new HashMap();

    /* JADX INFO: renamed from: wN */
    private Map<String, InterfaceC6201tN> f64899wN = new HashMap();

    public C6217vc(Context context, InterfaceC6190GA interfaceC6190GA) {
        this.f64896Sg = (InterfaceC6190GA) qsH.YFl(interfaceC6190GA);
        YFl.YFl(context, interfaceC6190GA.NjR());
    }

    private Wwa AlY(InterfaceC6191Sg interfaceC6191Sg) {
        Wwa wwaMo57712wN = this.f64896Sg.mo57712wN();
        return wwaMo57712wN != null ? com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg.YFl.YFl(wwaMo57712wN) : com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg.YFl.YFl(interfaceC6191Sg.mo57717Sg());
    }

    private AlY NjR() {
        AlY AlY = this.f64896Sg.AlY();
        return AlY == null ? C6192Sg.YFl() : AlY;
    }

    private InterfaceC6198lG YoT() {
        InterfaceC6198lG interfaceC6198lGQsH = this.f64896Sg.qsH();
        return interfaceC6198lGQsH == null ? new DSW() : interfaceC6198lGQsH;
    }

    /* JADX INFO: renamed from: eT */
    private ExecutorService m57794eT() {
        ExecutorService executorServiceMo57709Sg = this.f64896Sg.mo57709Sg();
        return executorServiceMo57709Sg != null ? executorServiceMo57709Sg : C6196tN.YFl();
    }

    /* JADX INFO: renamed from: nc */
    private YoT m57795nc() {
        YoT yoTYFl = this.f64896Sg.YFl();
        return yoTYFl != null ? yoTYFl : C6195Sg.YFl();
    }

    /* JADX INFO: renamed from: vc */
    private InterfaceC6201tN m57796vc(InterfaceC6191Sg interfaceC6191Sg) {
        InterfaceC6201tN interfaceC6201tNDSW = this.f64896Sg.DSW();
        return interfaceC6201tNDSW != null ? interfaceC6201tNDSW : new C6207Sg(interfaceC6191Sg.mo57720wN(), interfaceC6191Sg.YFl(), m57802vc());
    }

    /* JADX INFO: renamed from: wN */
    private InterfaceC6200qO m57797wN(InterfaceC6191Sg interfaceC6191Sg) {
        InterfaceC6200qO interfaceC6200qOMo57711vc = this.f64896Sg.mo57711vc();
        return interfaceC6200qOMo57711vc != null ? interfaceC6200qOMo57711vc : C6206wN.YFl(interfaceC6191Sg.mo57717Sg());
    }

    public AlY AlY() {
        if (this.f64898vc == null) {
            this.f64898vc = NjR();
        }
        return this.f64898vc;
    }

    public Map<String, List<C6214tN>> DSW() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC6200qO m57798Sg(InterfaceC6191Sg interfaceC6191Sg) {
        if (interfaceC6191Sg == null) {
            interfaceC6191Sg = YFl.DSW();
        }
        String string = interfaceC6191Sg.mo57720wN().toString();
        InterfaceC6200qO interfaceC6200qO = this.AlY.get(string);
        if (interfaceC6200qO != null) {
            return interfaceC6200qO;
        }
        InterfaceC6200qO interfaceC6200qOM57797wN = m57797wN(interfaceC6191Sg);
        this.AlY.put(string, interfaceC6200qOM57797wN);
        return interfaceC6200qOM57797wN;
    }

    /* JADX INFO: renamed from: Sg */
    public Collection<InterfaceC6200qO> m57799Sg() {
        return this.AlY.values();
    }

    public Wwa YFl(InterfaceC6191Sg interfaceC6191Sg) {
        if (interfaceC6191Sg == null) {
            interfaceC6191Sg = YFl.DSW();
        }
        String string = interfaceC6191Sg.mo57720wN().toString();
        Wwa wwa = this.f64897tN.get(string);
        if (wwa != null) {
            return wwa;
        }
        Wwa wwaAlY = AlY(interfaceC6191Sg);
        this.f64897tN.put(string, wwaAlY);
        return wwaAlY;
    }

    public com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl YFl(C6214tN c6214tN) {
        ImageView.ScaleType scaleTypeAlY = c6214tN.AlY();
        if (scaleTypeAlY == null) {
            scaleTypeAlY = com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl.YFl;
        }
        ImageView.ScaleType scaleType = scaleTypeAlY;
        Bitmap.Config configM57777eT = c6214tN.m57777eT();
        if (configM57777eT == null) {
            configM57777eT = com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl.f64819Sg;
        }
        return new com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl(c6214tN.mo57713Sg(), c6214tN.mo57714tN(), scaleType, configM57777eT, c6214tN.DSW(), c6214tN.qsH());
    }

    public InterfaceC6201tN YFl(String str) {
        return m57800tN(YFl.YFl(new File(str)));
    }

    public Collection<Wwa> YFl() {
        return this.f64897tN.values();
    }

    public InterfaceC6198lG qsH() {
        if (this.NjR == null) {
            this.NjR = YoT();
        }
        return this.NjR;
    }

    /* JADX INFO: renamed from: tN */
    public InterfaceC6201tN m57800tN(InterfaceC6191Sg interfaceC6191Sg) {
        if (interfaceC6191Sg == null) {
            interfaceC6191Sg = YFl.DSW();
        }
        String string = interfaceC6191Sg.mo57720wN().toString();
        InterfaceC6201tN interfaceC6201tN = this.f64899wN.get(string);
        if (interfaceC6201tN != null) {
            return interfaceC6201tN;
        }
        InterfaceC6201tN interfaceC6201tNM57796vc = m57796vc(interfaceC6191Sg);
        this.f64899wN.put(string, interfaceC6201tNM57796vc);
        return interfaceC6201tNM57796vc;
    }

    /* JADX INFO: renamed from: tN */
    public Collection<InterfaceC6201tN> m57801tN() {
        return this.f64899wN.values();
    }

    /* JADX INFO: renamed from: vc */
    public ExecutorService m57802vc() {
        ExecutorService executorServiceYFl;
        wXo wxoMo57710tN = this.f64896Sg.mo57710tN();
        if (wxoMo57710tN != null && (executorServiceYFl = wxoMo57710tN.YFl()) != null) {
            return executorServiceYFl;
        }
        if (this.qsH == null) {
            this.qsH = m57794eT();
        }
        return this.qsH;
    }

    /* JADX INFO: renamed from: wN */
    public YoT m57803wN() {
        if (this.DSW == null) {
            this.DSW = m57795nc();
        }
        return this.DSW;
    }
}
