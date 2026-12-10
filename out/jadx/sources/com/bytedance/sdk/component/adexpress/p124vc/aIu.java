package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class aIu extends C6093qO {
    private TextView YFl;

    public aIu(Context context, View view, int i3, int i4, int i5, JSONObject jSONObject) {
        super(context, view, i3, i4, i5, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6093qO
    protected void YFl(Context context, View view) {
        addView(view);
        this.YFl = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.p124vc.C6093qO
    public void setShakeText(String str) {
        if (this.YFl == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.YFl.setText(str);
            return;
        }
        try {
            this.YFl.setText(C6133qO.m57502Sg(this.YFl.getContext(), "tt_splash_default_click_shake"));
        } catch (Exception e3) {
            YoT.YFl("shakeClickView", e3.getMessage());
        }
    }
}
