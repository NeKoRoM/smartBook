package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.wXo;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver YFl;
    private int AlY = 0;

    /* JADX INFO: renamed from: Sg */
    private final LruCache<String, Wwa> f67206Sg;

    /* JADX INFO: renamed from: tN */
    private YFl f67207tN;

    private IPMiBroadcastReceiver() {
        int i3 = 10;
        int iYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("ip_data_config", "ip_ad_cache_count", 10);
        if (iYFl > 0 && iYFl <= 200) {
            i3 = iYFl;
        }
        this.f67206Sg = new LruCache<>(i3);
    }

    public static IPMiBroadcastReceiver YFl(Context context) {
        int iYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("ip_data_config", "ip_link_listener", 0);
        YoT.YFl("IPMiBroadcastReceiver", "open =", Integer.valueOf(iYFl));
        if (iYFl == 0) {
            return null;
        }
        if (YFl == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (YFl == null) {
                        YFl = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT < 34 || Sco.m60116nc(context) < 34) {
                            context.registerReceiver(YFl, intentFilter);
                        } else {
                            context.registerReceiver(YFl, intentFilter, 2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public static void YFl(final Context context, Wwa wwa) {
        wXo wxoAXS;
        if (YFl == null && wwa != null && (wxoAXS = wwa.AXS()) != null && wxoAXS.YFl()) {
            pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.YFl(C6707lG.YFl(context));
                    } catch (Throwable th) {
                        YoT.YFl("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }

    public Wwa YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f67206Sg.get(str);
    }

    public void YFl() {
        this.f67207tN = null;
    }

    public void YFl(YFl yFl) {
        this.f67207tN = yFl;
    }

    public void YFl(String str, Wwa wwa) {
        if (TextUtils.isEmpty(str) || wwa == null || this.f67206Sg.get(str) != null) {
            return;
        }
        this.f67206Sg.put(str, wwa);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            C6979mn.m60181tN(new qsH("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0007, B:5:0x0011, B:15:0x0028, B:26:0x004b, B:29:0x005d, B:30:0x0060, B:32:0x009c, B:20:0x003c, B:18:0x0033), top: B:36:0x0007, inners: #1 }] */
                /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                public void run() {
                    final int i3;
                    final int intExtra;
                    final int intExtra2;
                    String stringExtra;
                    YFl yFl;
                    Wwa wwaYFl;
                    try {
                        final int intExtra3 = intent.getIntExtra("errorCode", 0);
                        if (intExtra3 < 0) {
                            int intExtra4 = intent.getIntExtra("reason", 0);
                            if (intExtra3 == -4 && intExtra4 == -1) {
                                return;
                            } else {
                                i3 = intExtra4;
                            }
                        } else {
                            i3 = 0;
                        }
                        if (intExtra3 == 5) {
                            intExtra = intent.getIntExtra("status", 0);
                            if (intExtra == -2) {
                                try {
                                    intExtra2 = intent.getIntExtra(NotificationCompat.CATEGORY_PROGRESS, 0);
                                } catch (Throwable unused) {
                                    IPMiBroadcastReceiver.this.AlY = 1;
                                    intExtra2 = 0;
                                }
                                if (intExtra2 < 100) {
                                    return;
                                }
                            }
                            stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                            yFl = IPMiBroadcastReceiver.this.f67207tN;
                            if (intExtra3 > 0 && yFl != null) {
                                yFl.YFl(stringExtra, intExtra3);
                            }
                            wwaYFl = IPMiBroadcastReceiver.this.YFl(stringExtra);
                            YoT.YFl("IPMiBroadcastReceiver", "err_code=", Integer.valueOf(intExtra3), " reason=", Integer.valueOf(i3), " status=", Integer.valueOf(intExtra), " progress=", Integer.valueOf(intExtra2));
                            if (wwaYFl != null) {
                                C6247tN.YFl(System.currentTimeMillis(), wwaYFl, Sco.YFl(wwaYFl), "ip_listener_log", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                                    public JSONObject YFl() {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            JSONObject jSONObject2 = new JSONObject();
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("ip_error_code", intExtra3);
                                            int i4 = intExtra3;
                                            if (i4 > 0) {
                                                if (i4 == 5) {
                                                    jSONObject3.put("ip_status", intExtra);
                                                    jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.AlY);
                                                }
                                                if (intExtra == -2) {
                                                    jSONObject3.put("ip_progress", intExtra2);
                                                }
                                            }
                                            if (intExtra3 < 0) {
                                                jSONObject3.put("ip_reason", i3);
                                            }
                                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                                            jSONObject.put("ad_extra_data", jSONObject2);
                                        } catch (Throwable th) {
                                            YoT.YFl("IPMiBroadcastReceiver", th.getMessage());
                                        }
                                        return jSONObject;
                                    }
                                });
                            }
                        }
                        intExtra = 0;
                        intExtra2 = 0;
                        stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                        yFl = IPMiBroadcastReceiver.this.f67207tN;
                        if (intExtra3 > 0) {
                            yFl.YFl(stringExtra, intExtra3);
                        }
                        wwaYFl = IPMiBroadcastReceiver.this.YFl(stringExtra);
                        YoT.YFl("IPMiBroadcastReceiver", "err_code=", Integer.valueOf(intExtra3), " reason=", Integer.valueOf(i3), " status=", Integer.valueOf(intExtra), " progress=", Integer.valueOf(intExtra2));
                        if (wwaYFl != null) {
                            C6247tN.YFl(System.currentTimeMillis(), wwaYFl, Sco.YFl(wwaYFl), "ip_listener_log", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                                public JSONObject YFl() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ip_error_code", intExtra3);
                                        int i4 = intExtra3;
                                        if (i4 > 0) {
                                            if (i4 == 5) {
                                                jSONObject3.put("ip_status", intExtra);
                                                jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.AlY);
                                            }
                                            if (intExtra == -2) {
                                                jSONObject3.put("ip_progress", intExtra2);
                                            }
                                        }
                                        if (intExtra3 < 0) {
                                            jSONObject3.put("ip_reason", i3);
                                        }
                                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                                        jSONObject.put("ad_extra_data", jSONObject2);
                                    } catch (Throwable th) {
                                        YoT.YFl("IPMiBroadcastReceiver", th.getMessage());
                                    }
                                    return jSONObject;
                                }
                            });
                        }
                    } catch (Throwable th) {
                        YoT.YFl("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
