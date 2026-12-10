package com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl implements com.bytedance.sdk.component.p129vc.YFl.AlY.YFl {
    private byte AlY;
    private long DSW;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6144Sg f64654Sg;
    protected JSONObject YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private String f64655eT;

    /* JADX INFO: renamed from: nc */
    private byte f64656nc;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    private byte f64657tN;

    /* JADX INFO: renamed from: vc */
    private long f64658vc;

    /* JADX INFO: renamed from: wN */
    private long f64659wN;

    private YFl() {
    }

    public YFl(String str, InterfaceC6144Sg interfaceC6144Sg) {
        this.NjR = str;
        this.f64654Sg = interfaceC6144Sg;
    }

    public YFl(String str, JSONObject jSONObject) {
        this.NjR = str;
        this.YFl = jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public static com.bytedance.sdk.component.p129vc.YFl.AlY.YFl m57540tN(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            int iOptInt2 = jSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
            YFl yFl = new YFl();
            yFl.YFl((byte) iOptInt);
            yFl.mo57526Sg((byte) iOptInt2);
            yFl.YFl(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            yFl.YFl(jSONObject.optString("localId"));
            yFl.mo57529Sg(jSONObject.optString("genTime"));
            yFl.YFl(jSONObject.optInt("channel"));
            return yFl;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public byte AlY() {
        return this.f64657tN;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public synchronized JSONObject DSW() {
        InterfaceC6144Sg interfaceC6144Sg;
        try {
            if (this.YFl == null && (interfaceC6144Sg = this.f64654Sg) != null) {
                this.YFl = interfaceC6144Sg.YFl(m57541eT());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public long NjR() {
        return this.f64658vc;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: Sg */
    public byte mo57525Sg() {
        return this.f64656nc;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57526Sg(byte b3) {
        this.AlY = b3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57528Sg(long j3) {
        this.f64658vc = j3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57529Sg(String str) {
        this.qsH = str;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public InterfaceC6144Sg YFl() {
        return this.f64654Sg;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public void YFl(byte b3) {
        this.f64657tN = b3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public void YFl(int i3) {
        this.YoT = i3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public void YFl(long j3) {
        this.f64659wN = j3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public void YFl(String str) {
        this.NjR = str;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public void YFl(JSONObject jSONObject) {
        this.YFl = jSONObject;
    }

    public String YoT() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: eT */
    public String m57541eT() {
        return this.f64655eT;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: nc */
    public int mo57531nc() {
        return this.YoT;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    public long qsH() {
        return this.f64659wN;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: tN */
    public String mo57532tN() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: tN */
    public void m57542tN(byte b3) {
        this.f64656nc = b3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: tN */
    public void mo57533tN(long j3) {
        this.DSW = j3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: vc */
    public String mo57534vc() {
        if (TextUtils.isEmpty(this.NjR)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.NjR);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, DSW());
            jSONObject.put("genTime", YoT());
            jSONObject.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, (int) this.AlY);
            jSONObject.put("type", (int) this.f64657tN);
            jSONObject.put("channel", this.YoT);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.AlY.YFl
    /* JADX INFO: renamed from: wN */
    public byte mo57535wN() {
        return this.AlY;
    }
}
