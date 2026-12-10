package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.p123tN.YFl;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.vc */
/* JADX INFO: loaded from: classes10.dex */
public class C6097vc extends C6078Ne {
    private aIu YFl;

    public C6097vc(Context context, int i3, int i4, int i5, JSONObject jSONObject) {
        super(context);
        YFl(context, i3, i4, i5, jSONObject);
    }

    private void YFl(Context context, int i3, int i4, int i5, JSONObject jSONObject) {
        aIu aiu = new aIu(context, YFl.m57347tN(context), i3, i4, i5, jSONObject);
        this.YFl = aiu;
        addView(aiu);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.YFl.setLayoutParams(layoutParams);
    }

    public aIu getShakeView() {
        return this.YFl;
    }

    public void setShakeText(String str) {
        if (this.YFl == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.YFl.setShakeText("");
        } else {
            this.YFl.setShakeText(str);
        }
    }
}
