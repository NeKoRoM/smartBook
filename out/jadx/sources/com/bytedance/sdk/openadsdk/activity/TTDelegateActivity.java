package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.UZM;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.google.android.gms.drive.DriveFile;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TTDelegateActivity extends TTBaseActivity {

    /* JADX INFO: renamed from: tN */
    private static final Map<String, com.bytedance.sdk.openadsdk.core.tN.AlY.YFl> f65382tN = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: Sg */
    private UZM f65383Sg;
    private Intent YFl;

    /* JADX INFO: renamed from: Sg */
    private void m58122Sg() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public static void YFl(Wwa wwa, String str) {
        YFl(wwa, str, null);
    }

    public static void YFl(Wwa wwa, String str, com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFl) {
        if (wwa == null) {
            return;
        }
        Intent intent = new Intent(C6707lG.YFl(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        intent.putExtra("type", 6);
        intent.putExtra("ext_info", wwa.uGS());
        intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.YFl.YFl(wwa.mo59282UT()));
        intent.putExtra("creative_info", wwa.mo59336ni().toString());
        intent.putExtra("closed_listener_key", str);
        if (yFl != null) {
            if (C6863Sg.m59812tN()) {
                NjR.m58904Sg().YFl(str, yFl);
            } else {
                f65382tN.put(str, yFl);
            }
        }
        if (C6707lG.YFl() != null) {
            C6707lG.YFl().startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str) {
        Map<String, com.bytedance.sdk.openadsdk.core.tN.AlY.YFl> map = f65382tN;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (YoT.AlY()) {
            map.size();
        }
    }

    private void YFl(String str, String str2, final String str3, String str4) {
        if (str2 != null && str != null && this.f65383Sg == null) {
            C6947tN c6947tN = new C6947tN(this, str, com.bytedance.sdk.openadsdk.tool.YFl.YFl(str2), str4, "other");
            this.f65383Sg = c6947tN;
            c6947tN.YFl(str3);
            this.f65383Sg.YFl(new UZM.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.UZM.YFl
                public void YFl() {
                    if (!((C6947tN) TTDelegateActivity.this.f65383Sg).m60040tN()) {
                        TTDelegateActivity.this.YFl(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((C6947tN) TTDelegateActivity.this.f65383Sg).YFl(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.UZM.YFl
                public void YFl(int i3, String str5) {
                    com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFlM58926wN;
                    if (TTDelegateActivity.f65382tN != null && TTDelegateActivity.f65382tN.size() > 0 && !TextUtils.isEmpty(str3) && !C6863Sg.m59812tN()) {
                        com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFl = (com.bytedance.sdk.openadsdk.core.tN.AlY.YFl) TTDelegateActivity.f65382tN.get(str3);
                        if (yFl != null) {
                            yFl.YFl();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (yFlM58926wN = NjR.m58904Sg().m58926wN(str3)) != null) {
                        yFlM58926wN.YFl();
                        NjR.m58904Sg().m58925vc(str3);
                    }
                    TTDelegateActivity.this.YFl(str3);
                    TTDelegateActivity.this.finish();
                }
            });
        }
        UZM uzm = this.f65383Sg;
        if (uzm != null) {
            uzm.YFl();
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m58123tN() {
        int intExtra = this.YFl.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            YFl(this.YFl.getStringExtra("ext_info"), this.YFl.getStringExtra("filter_words"), this.YFl.getStringExtra("closed_listener_key"), this.YFl.getStringExtra("creative_info"));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!pDU.m59525wN()) {
            finish();
            return;
        }
        m58122Sg();
        this.YFl = getIntent();
        if (C6707lG.YFl() == null) {
            C6707lG.m59191Sg(this);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        UZM uzm = this.f65383Sg;
        if (uzm != null) {
            uzm.mo58966Sg();
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (C6707lG.YFl() == null) {
            C6707lG.m59191Sg(this);
        }
        setIntent(intent);
        this.YFl = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        UZM uzm = this.f65383Sg;
        if ((uzm == null || ((C6947tN) uzm).YFl == null || !((C6947tN) uzm).YFl.isShowing()) && this.YFl != null) {
            m58123tN();
        }
    }
}
