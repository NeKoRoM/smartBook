package com.bytedance.sdk.openadsdk.core.YoT.YFl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.Sg */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC6650Sg {
    protected double AlY;

    /* JADX INFO: renamed from: Sg */
    protected final Context f66381Sg;
    public int YFl;

    /* JADX INFO: renamed from: tN */
    protected int f66382tN;

    /* JADX INFO: renamed from: vc */
    public YFl f66383vc;

    /* JADX INFO: renamed from: wN */
    public int f66384wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.Sg$YFl */
    /* JADX INFO: loaded from: classes2.dex */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        public int f66385Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public boolean f66386tN;
    }

    public AbstractC6650Sg(Context context, int i3, int i4) {
        this.f66382tN = 0;
        this.AlY = 0.0d;
        if (i4 > 0 && i3 > 0) {
            this.AlY = ((double) i3) / ((double) i4);
        }
        float fM60096wN = C6957GS.m60096wN(context);
        if (fM60096wN != 0.0f && i3 > 0) {
            this.f66382tN = (int) (i3 / fM60096wN);
        }
        this.f66381Sg = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: Sg */
    protected String m59021Sg(String str, List<C6649tN> list) {
        String strAlY;
        int i3 = this.YFl;
        if (i3 >= 5) {
            return null;
        }
        this.YFl = i3 + 1;
        if (str == null) {
            return null;
        }
        try {
            C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
            c5915SgM56734tN.m56729Sg(str);
            C5913Sg c5913SgYFl = c5915SgM56734tN.YFl();
            strAlY = c5913SgYFl.AlY();
            try {
                c5913SgYFl.YFl();
            } catch (Exception e3) {
                e = e3;
                YFl(e, 0);
                if (!list.isEmpty()) {
                    C6649tN.m59002Sg(list, com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.WRAPPER_TIMEOUT, -1L, null);
                }
            }
        } catch (Exception e4) {
            e = e4;
            strAlY = null;
        }
        return strAlY;
    }

    public abstract com.bytedance.sdk.openadsdk.core.YoT.YFl YFl(String str, List<C6649tN> list);

    protected void YFl(Exception exc, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i3);
            C6897tN.YFl().YFl("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    protected boolean YFl(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }
}
