package com.bytedance.sdk.component.YFl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class YFl {
    DSW DSW;

    /* JADX INFO: renamed from: Sg */
    protected InterfaceC5961GA f64039Sg;
    protected Context YFl;

    /* JADX INFO: renamed from: tN */
    protected qsH f64040tN;

    /* JADX INFO: renamed from: wN */
    protected String f64042wN;
    protected Handler AlY = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vc */
    protected volatile boolean f64041vc = false;
    private final Map<String, DSW> qsH = new HashMap();

    protected YFl() {
    }

    /* JADX INFO: renamed from: Sg */
    private DSW m56873Sg(String str) {
        return (TextUtils.equals(str, this.f64042wN) || TextUtils.isEmpty(str)) ? this.DSW : this.qsH.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public rkt YFl(JSONObject jSONObject) {
        String strOptString;
        if (this.f64041vc) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (YFl() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt("params");
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    strValueOf = objOpt instanceof String ? (String) objOpt : String.valueOf(objOpt);
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            return rkt.YFl().YFl(string2).m56885Sg(string).m56886tN(strOptString3).AlY(strOptString).m56888wN(strOptString2).m56887vc(jSONObject.optString("namespace")).DSW(jSONObject.optString("__iframe_url")).YFl();
        } catch (JSONException unused2) {
            return rkt.YFl(strOptString2, -1);
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected void mo56870Sg() {
        this.DSW.YFl();
        Iterator<DSW> it = this.qsH.values().iterator();
        while (it.hasNext()) {
            it.next().YFl();
        }
        this.AlY.removeCallbacksAndMessages(null);
        this.f64041vc = true;
    }

    /* JADX INFO: renamed from: Sg */
    protected abstract void mo56871Sg(C5969nc c5969nc);

    /* JADX INFO: renamed from: Sg */
    final void m56874Sg(String str, rkt rktVar) {
        JSONObject jSONObject;
        if (this.f64041vc || TextUtils.isEmpty(rktVar.f64063vc)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            NjR.YFl(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        YFl(C5960EH.YFl().YFl("__msg_type", "callback").YFl("__callback_id", rktVar.f64063vc).YFl("__params", jSONObject).m56868Sg(), rktVar);
    }

    protected abstract Context YFl(C5969nc c5969nc);

    protected abstract String YFl();

    final void YFl(C5969nc c5969nc, wXo wxo) {
        this.YFl = YFl(c5969nc);
        this.f64040tN = c5969nc.AlY;
        this.f64039Sg = c5969nc.NjR;
        this.DSW = new DSW(c5969nc, this, wxo);
        this.f64042wN = c5969nc.f64054eT;
        mo56871Sg(c5969nc);
    }

    @MainThread
    protected final void YFl(rkt rktVar) {
        String strYFl;
        if (this.f64041vc || (strYFl = YFl()) == null) {
            return;
        }
        DSW dswM56873Sg = m56873Sg(rktVar.DSW);
        if (dswM56873Sg == null) {
            rktVar.toString();
            if (this.f64039Sg != null) {
                YFl();
            }
            m56874Sg(C5966bZ.YFl(new Wwa(-4, "Namespace " + rktVar.DSW + " unknown.")), rktVar);
            return;
        }
        C5973vc c5973vc = new C5973vc();
        c5973vc.f64069Sg = strYFl;
        c5973vc.YFl = this.YFl;
        c5973vc.f64070tN = dswM56873Sg;
        try {
            DSW.YFl YFl = dswM56873Sg.YFl(rktVar, c5973vc);
            if (YFl != null) {
                if (YFl.YFl) {
                    m56874Sg(YFl.f64034Sg, rktVar);
                }
                if (this.f64039Sg != null) {
                    YFl();
                    return;
                }
                return;
            }
            rktVar.toString();
            if (this.f64039Sg != null) {
                YFl();
            }
            m56874Sg(C5966bZ.YFl(new Wwa(-2, "Function " + rktVar.AlY + " is not registered.")), rktVar);
        } catch (Exception e3) {
            rktVar.toString();
            m56874Sg(C5966bZ.YFl(e3), rktVar);
        }
    }

    @AnyThread
    protected abstract void YFl(String str);

    protected void YFl(String str, rkt rktVar) {
        YFl(str);
    }

    protected void invokeMethod(final String str) {
        if (this.f64041vc) {
            return;
        }
        this.AlY.post(new Runnable() { // from class: com.bytedance.sdk.component.YFl.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                rkt rktVarYFl;
                if (YFl.this.f64041vc) {
                    return;
                }
                try {
                    rktVarYFl = YFl.this.YFl(new JSONObject(str));
                } catch (Exception unused) {
                    rktVarYFl = null;
                }
                if (!rkt.YFl(rktVarYFl)) {
                    YFl.this.YFl(rktVarYFl);
                    return;
                }
                Objects.toString(rktVarYFl);
                if (rktVarYFl != null) {
                    YFl.this.m56874Sg(C5966bZ.YFl(new Wwa(rktVarYFl.YFl, "Failed to parse invocation.")), rktVarYFl);
                }
            }
        });
    }
}
