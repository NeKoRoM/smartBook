package com.bytedance.sdk.component.YFl;

import com.bytedance.component.sdk.annotation.MainThread;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes11.dex */
class DSW implements C5962Ne.YFl {
    private final InterfaceC5961GA DSW;
    private final boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private final aIu f64026Sg;
    private final qsH YFl;

    /* JADX INFO: renamed from: nc */
    private final com.bytedance.sdk.component.YFl.YFl f64027nc;
    private final boolean qsH;

    /* JADX INFO: renamed from: tN */
    private final Map<String, AbstractC5963Sg> f64028tN = new HashMap();
    private final Map<String, AlY.InterfaceC5957Sg> AlY = new HashMap();

    /* JADX INFO: renamed from: wN */
    private final List<rkt> f64030wN = new ArrayList();

    /* JADX INFO: renamed from: vc */
    private final Set<AlY> f64029vc = new HashSet();

    /* JADX INFO: loaded from: classes12.dex */
    static final class YFl {

        /* JADX INFO: renamed from: Sg */
        String f64034Sg;
        boolean YFl;

        private YFl(boolean z2, String str) {
            this.YFl = z2;
            this.f64034Sg = str;
        }
    }

    DSW(C5969nc c5969nc, com.bytedance.sdk.component.YFl.YFl yFl, wXo wxo) {
        this.f64027nc = yFl;
        this.YFl = c5969nc.AlY;
        aIu aiu = new aIu(wxo, c5969nc.YoT, c5969nc.f64052GA);
        this.f64026Sg = aiu;
        aiu.YFl(this);
        aiu.YFl(c5969nc.rkt);
        this.DSW = c5969nc.NjR;
        this.qsH = c5969nc.qsH;
        this.NjR = c5969nc.f64051EH;
    }

    /* JADX INFO: renamed from: Sg */
    private VOe m56865Sg(String str, AbstractC5963Sg abstractC5963Sg) {
        return this.NjR ? VOe.PRIVATE : this.f64026Sg.YFl(this.qsH, str, abstractC5963Sg);
    }

    @MainThread
    private YFl YFl(final rkt rktVar, final AlY alY, C5973vc c5973vc) throws Exception {
        this.f64029vc.add(alY);
        alY.YFl(YFl(rktVar.f64064wN, alY), c5973vc, new AlY.YFl() { // from class: com.bytedance.sdk.component.YFl.DSW.1
            @Override // com.bytedance.sdk.component.YFl.AlY.YFl
            public void YFl(Object obj) {
                if (DSW.this.f64027nc == null) {
                    return;
                }
                DSW.this.f64027nc.m56874Sg(C5966bZ.YFl(DSW.this.YFl.YFl(obj)), rktVar);
                DSW.this.f64029vc.remove(alY);
            }

            @Override // com.bytedance.sdk.component.YFl.AlY.YFl
            public void YFl(Throwable th) {
                if (DSW.this.f64027nc == null) {
                    return;
                }
                DSW.this.f64027nc.m56874Sg(C5966bZ.YFl(th), rktVar);
                DSW.this.f64029vc.remove(alY);
            }
        });
        return new YFl(false, C5966bZ.YFl());
    }

    @MainThread
    private YFl YFl(final rkt rktVar, AbstractC5972tN abstractC5972tN, VOe vOe) throws Exception {
        new C5970qO(rktVar.AlY, vOe, new C5970qO.YFl() { // from class: com.bytedance.sdk.component.YFl.DSW.2
        });
        return new YFl(false, C5966bZ.YFl());
    }

    @MainThread
    private YFl YFl(rkt rktVar, AbstractC5974wN abstractC5974wN, C5973vc c5973vc) throws Exception {
        return new YFl(true, C5966bZ.YFl(this.YFl.YFl(abstractC5974wN.YFl(YFl(rktVar.f64064wN, (AbstractC5963Sg) abstractC5974wN), c5973vc))));
    }

    private Object YFl(String str, AbstractC5963Sg abstractC5963Sg) throws JSONException {
        return this.YFl.YFl(str, YFl(abstractC5963Sg)[0]);
    }

    private static Type[] YFl(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }

    @MainThread
    YFl YFl(rkt rktVar, C5973vc c5973vc) throws Exception {
        AbstractC5963Sg abstractC5963Sg = this.f64028tN.get(rktVar.AlY);
        if (abstractC5963Sg != null) {
            try {
                VOe vOeM56865Sg = m56865Sg(c5973vc.f64069Sg, abstractC5963Sg);
                c5973vc.AlY = vOeM56865Sg;
                if (vOeM56865Sg == null) {
                    rktVar.toString();
                    throw new Wwa(-1);
                }
                if (abstractC5963Sg instanceof AbstractC5974wN) {
                    rktVar.toString();
                    return YFl(rktVar, (AbstractC5974wN) abstractC5963Sg, c5973vc);
                }
                if (abstractC5963Sg instanceof AbstractC5972tN) {
                    rktVar.toString();
                    return YFl(rktVar, (AbstractC5972tN) abstractC5963Sg, vOeM56865Sg);
                }
            } catch (wXo.YFl unused) {
                rktVar.toString();
                this.f64030wN.add(rktVar);
                return new YFl(false, C5966bZ.YFl());
            }
        }
        AlY.InterfaceC5957Sg interfaceC5957Sg = this.AlY.get(rktVar.AlY);
        if (interfaceC5957Sg == null) {
            rktVar.toString();
            return null;
        }
        AlY alYYFl = interfaceC5957Sg.YFl();
        alYYFl.YFl(rktVar.AlY);
        VOe vOeM56865Sg2 = m56865Sg(c5973vc.f64069Sg, alYYFl);
        c5973vc.AlY = vOeM56865Sg2;
        if (vOeM56865Sg2 != null) {
            rktVar.toString();
            return YFl(rktVar, alYYFl, c5973vc);
        }
        rktVar.toString();
        alYYFl.AlY();
        throw new Wwa(-1);
    }

    void YFl() {
        Iterator<AlY> it = this.f64029vc.iterator();
        while (it.hasNext()) {
            it.next().m56864wN();
        }
        this.f64029vc.clear();
        this.f64028tN.clear();
        this.AlY.clear();
        this.f64026Sg.m56876Sg(this);
    }

    void YFl(String str, AlY.InterfaceC5957Sg interfaceC5957Sg) {
        this.AlY.put(str, interfaceC5957Sg);
    }

    void YFl(String str, AbstractC5974wN<?, ?> abstractC5974wN) {
        abstractC5974wN.YFl(str);
        this.f64028tN.put(str, abstractC5974wN);
    }
}
