package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Ne */
/* JADX INFO: loaded from: classes6.dex */
public class C6626Ne {
    private static final AtomicInteger AlY;

    /* JADX INFO: renamed from: Sg */
    private static final AtomicInteger f66239Sg;
    private static final AtomicInteger YFl;

    /* JADX INFO: renamed from: tN */
    private static final AtomicInteger f66240tN;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        YFl = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        f66239Sg = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        f66240tN = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        AlY = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    /* JADX INFO: renamed from: Sg */
    private static void m58901Sg() {
        final int i3 = YFl.get();
        final int i4 = f66239Sg.get();
        final int i5 = f66240tN.get();
        final int i6 = AlY.get();
        C6897tN.YFl("crypt_v4_statistics", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.Ne.1
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i3);
                    jSONObject.put("encrypt_fail_count", i4);
                    jSONObject.put("decrypt_success_count", i5);
                    jSONObject.put("decrypt_fail_count", i6);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("crypt_v4_statistics").m59842Sg(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static synchronized void m58902Sg(boolean z2) {
        try {
            if (z2) {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(YFl.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(f66239Sg.incrementAndGet()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void YFl() {
        try {
            long jYFl = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "upload_time_key", 0L);
            if (jYFl <= 0 || System.currentTimeMillis() - jYFl < 86400000) {
                if (jYFl <= 0 || jYFl > System.currentTimeMillis()) {
                    com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            m58901Sg();
            synchronized (C6626Ne.class) {
                YFl.set(0);
                f66239Sg.set(0);
                f66240tN.set(0);
                AlY.set(0);
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file");
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(final int i3, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i4) {
        C6897tN.YFl("crypt_v4_fail", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.Ne.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i3);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i4);
                    if (i4 == 6) {
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("crypt_v4_fail").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(JSONObject jSONObject) {
        m58902Sg(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }

    public static synchronized void YFl(boolean z2) {
        try {
            if (z2) {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(f66240tN.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(f66240tN.incrementAndGet()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
