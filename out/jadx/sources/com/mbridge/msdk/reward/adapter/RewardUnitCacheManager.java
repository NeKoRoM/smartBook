package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class RewardUnitCacheManager implements NoProGuard {
    private static final String TAG = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, C17519c> rewardUnitSettings;

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.RewardUnitCacheManager$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C17044a {

        /* JADX INFO: renamed from: a */
        private static final RewardUnitCacheManager f125000a = new RewardUnitCacheManager();
    }

    private RewardUnitCacheManager() {
        this.rewardUnitSettings = new ConcurrentHashMap<>();
    }

    public static RewardUnitCacheManager getInstance() {
        return C17044a.f125000a;
    }

    public final void add(String str, String str2, C17519c c17519c) {
        try {
            String str3 = str + "_" + str2;
            if (c17519c != null && this.rewardUnitSettings.containsKey(str3)) {
                this.rewardUnitSettings.remove(str3);
            }
            this.rewardUnitSettings.put(str3, c17519c);
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
    }

    public final C17519c get(String str, String str2) {
        try {
            try {
                return this.rewardUnitSettings.remove(str + "_" + str2);
            } catch (Exception e3) {
                C16489af.m112967b(TAG, e3.getMessage());
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
