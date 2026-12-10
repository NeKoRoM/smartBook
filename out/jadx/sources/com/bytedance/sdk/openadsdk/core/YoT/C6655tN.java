package com.bytedance.sdk.openadsdk.core.YoT;

import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C6655tN {
    protected com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg AlY;
    protected List<C6649tN> DSW;

    /* JADX INFO: renamed from: Sg */
    protected int f66397Sg;
    protected int YFl;
    private Wwa YoT;

    /* JADX INFO: renamed from: nc */
    private String f66399nc;
    protected String qsH;

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl f66400tN;

    /* JADX INFO: renamed from: vc */
    protected List<C6649tN> f66401vc;

    /* JADX INFO: renamed from: wN */
    protected String f66402wN;

    /* JADX INFO: renamed from: eT */
    private final AtomicBoolean f66398eT = new AtomicBoolean(false);
    protected String NjR = "endcard_click";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.tN$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.values().length];
            YFl = iArr;
            try {
                iArr[com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C6655tN(int i3, int i4, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg, String str, List<C6649tN> list, List<C6649tN> list2, String str2) {
        this.f66401vc = new ArrayList();
        this.DSW = new ArrayList();
        this.YFl = i3;
        this.f66397Sg = i4;
        this.f66400tN = enumC28302YFl;
        this.AlY = enumC6659Sg;
        this.f66402wN = str;
        this.f66401vc = list;
        this.DSW = list2;
        this.qsH = str2;
    }

    /* JADX INFO: renamed from: Sg */
    public static C6655tN m59031Sg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            arrayList.add(new C6649tN.YFl(jSONArrayOptJSONArray.optString(i3)).YFl());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
            arrayList2.add(new C6649tN.YFl(jSONArrayOptJSONArray2.optString(i4)).YFl());
        }
        return new C6655tN(iOptInt, iOptInt2, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.valueOf(strOptString), com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    public static float YFl(int i3, int i4, int i5, int i6, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl) {
        if (i4 == 0 || i6 == 0) {
            return 0.0f;
        }
        float f3 = i3;
        float f4 = i5;
        return YFl(enumC6659Sg, enumC28302YFl) / ((Math.abs((f3 / i4) - (f4 / i6)) + Math.abs((f3 - f4) / f3)) + 1.0f);
    }

    private static float YFl(com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl) {
        int i3 = AnonymousClass1.YFl[enumC6659Sg.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return i3 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.JAVASCRIPT.equals(enumC28302YFl)) {
            return 1.0f;
        }
        return com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.IMAGE.equals(enumC28302YFl) ? 0.8f : 0.0f;
    }

    public String AlY() {
        int i3 = AnonymousClass1.YFl[this.AlY.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                return this.f66402wN;
            }
            if (i3 != 3) {
                return null;
            }
            return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.YFl + "\" height=\"" + this.f66397Sg + "\" src=\"" + this.f66402wN + "\"></iframe>";
        }
        com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl = this.f66400tN;
        if (enumC28302YFl == com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.f66402wN + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        }
        if (enumC28302YFl != com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.JAVASCRIPT) {
            return null;
        }
        return "<script src=\"" + this.f66402wN + "\"></script>";
    }

    /* JADX INFO: renamed from: Sg */
    public int m59032Sg() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59033Sg(long j3) {
        if (this.f66398eT.compareAndSet(false, true)) {
            C6649tN.m59002Sg(this.DSW, null, j3, this.f66399nc);
        }
    }

    public JSONObject YFl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.YFl);
        jSONObject.put("height", this.f66397Sg);
        jSONObject.put("creativeType", this.f66400tN.toString());
        jSONObject.put("resourceType", this.AlY.toString());
        jSONObject.put("contentUrl", this.f66402wN);
        jSONObject.put("clickThroughUri", this.qsH);
        jSONObject.put("clickTrackers", C6649tN.YFl(this.f66401vc));
        jSONObject.put("creativeViewTrackers", C6649tN.YFl(this.DSW));
        return jSONObject;
    }

    public void YFl(long j3) {
        C6649tN.YFl(this.f66401vc, null, j3, this.f66399nc, new C6649tN.Sg(this.NjR, this.YoT));
    }

    public void YFl(Wwa wwa) {
        this.YoT = wwa;
    }

    public void YFl(String str) {
        this.f66399nc = str;
    }

    /* JADX INFO: renamed from: tN */
    public int m59034tN() {
        return this.f66397Sg;
    }

    /* JADX INFO: renamed from: vc */
    public String m59035vc() {
        return this.f66402wN;
    }

    /* JADX INFO: renamed from: wN */
    public String m59036wN() {
        if (this.AlY == com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.STATIC_RESOURCE && this.f66400tN == com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.IMAGE) {
            return this.f66402wN;
        }
        return null;
    }
}
