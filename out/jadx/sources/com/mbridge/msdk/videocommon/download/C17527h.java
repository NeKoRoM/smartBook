package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C17527h {

    /* JADX INFO: renamed from: a */
    private AtomicBoolean f127214a;

    /* JADX INFO: renamed from: b */
    private AtomicBoolean f127215b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.h$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        private static final C17527h f127216a = new C17527h();
    }

    private C17527h() {
    }

    /* JADX INFO: renamed from: a */
    public static C17527h m115971a() {
        return a.f127216a;
    }

    /* JADX INFO: renamed from: a */
    public final int m115972a(String str, int i3) {
        try {
            return C16491ah.m112977a().m112986a(str, i3);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoRefactorManager", "getRewardVideoCampaignRequestTimeout error: " + e3.getMessage());
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m115973a(int i3) {
        if (MBridgeConstans.DEBUG) {
            C16489af.m112969c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i3 + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
        }
        if (i3 != 94 && i3 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f127214a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f127214a = new AtomicBoolean(C16491ah.m112977a().m112988a("r_v_r_f_l", false));
        } catch (Exception e3) {
            this.f127214a = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e3.getMessage());
            }
        }
        return this.f127214a.get();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m115974b(int i3) {
        if (MBridgeConstans.DEBUG) {
            C16489af.m112969c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i3 + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
        }
        if (i3 != 94 && i3 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f127215b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f127215b = new AtomicBoolean(C16491ah.m112977a().m112988a("r_v_r_f_c_r", false));
        } catch (Exception e3) {
            this.f127215b = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e3.getMessage());
            }
        }
        return this.f127215b.get();
    }
}
