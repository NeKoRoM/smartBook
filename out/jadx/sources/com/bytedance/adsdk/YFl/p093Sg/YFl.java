package com.bytedance.adsdk.YFl.p093Sg;

import com.bytedance.adsdk.YFl.YFl.C5826Sg;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AlY;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.C5816Sg;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.C5817nc;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.C5818tN;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.C5820wN;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.DSW;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.NjR;
import com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.qsH;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.C5821Sg;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private static final com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl YFl;
    private Deque<com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl> AlY = new LinkedList();

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl f63408Sg;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl f63409tN;

    /* JADX INFO: renamed from: wN */
    private String f63410wN;

    static {
        int i3 = 8;
        AbstractC5819vc[] abstractC5819vcArr = {new C5817nc(), new AlY(), new NjR(), new C5816Sg(), new C5820wN(), new com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.YFl(), new DSW(), new C5818tN(), new qsH()};
        final com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl = new com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl() { // from class: com.bytedance.adsdk.YFl.Sg.YFl.1
            @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl
            public int YFl(String str, int i4, Deque<com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl> deque) {
                return i4;
            }
        };
        while (i3 >= 0) {
            final AbstractC5819vc abstractC5819vc = abstractC5819vcArr[i3];
            i3--;
            yFl = new com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl() { // from class: com.bytedance.adsdk.YFl.Sg.YFl.2
                @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl
                public int YFl(String str, int i4, Deque<com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl> deque) {
                    return abstractC5819vc.YFl(str, i4, deque, yFl);
                }
            };
        }
        YFl = yFl;
    }

    private YFl(String str, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        this.f63408Sg = yFl;
        this.f63410wN = str;
        try {
            YFl();
        } catch (Exception e3) {
            throw new C5826Sg(str, e3);
        }
    }

    public static YFl YFl(String str) {
        return new YFl(str, YFl);
    }

    private void YFl() {
        int length = this.f63410wN.length();
        int i3 = 0;
        while (i3 < length) {
            int iYFl = this.f63408Sg.YFl(this.f63410wN, i3, this.AlY);
            if (iYFl == i3) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.f63410wN.substring(0, i3));
            }
            i3 = iYFl;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl yFlPollFirst = this.AlY.pollFirst();
            if (yFlPollFirst == null) {
                this.f63409tN = C5821Sg.YFl(arrayList, this.f63410wN, i3);
                this.AlY = null;
                return;
            }
            arrayList.add(0, yFlPollFirst);
        }
    }

    public <T> T YFl(Map<String, JSONObject> map) {
        return (T) this.f63409tN.YFl(map);
    }

    public <T> T YFl(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) YFl(map);
    }
}
