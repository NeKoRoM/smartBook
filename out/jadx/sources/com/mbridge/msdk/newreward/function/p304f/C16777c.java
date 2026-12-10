package com.mbridge.msdk.newreward.function.p304f;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.p244e.C16299b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.c */
/* JADX INFO: loaded from: classes11.dex */
public class C16777c {

    /* JADX INFO: renamed from: a */
    private static volatile C16777c f124930a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124931a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124931a = iArr;
            try {
                iArr[EnumC16730f.REQ_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124931a[EnumC16730f.REQ_CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124931a[EnumC16730f.REQ_MORE_OFFER_CAMPAIGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private C16777c() {
    }

    /* JADX INFO: renamed from: a */
    public static C16777c m114175a() {
        if (f124930a == null) {
            synchronized (C16777c.class) {
                try {
                    if (f124930a == null) {
                        f124930a = new C16777c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124930a;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC16775a> AbstractC16775a m114176a(Object obj, EnumC16730f enumC16730f) {
        int i3 = AnonymousClass1.f124931a[enumC16730f.ordinal()];
        if (i3 == 1) {
            C16778d c16778d = new C16778d();
            C16726b c16726b = (C16726b) obj;
            if (!(c16726b.m113993b() instanceof Map)) {
                return c16778d;
            }
            Map map = (Map) c16726b.m113993b();
            c16778d.m114177a(((Integer) map.get("mb_ad_type")).intValue());
            c16778d.m114178a((String) map.get("mb_ad_unit_id"));
            return c16778d;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return null;
            }
            C16776b c16776b = new C16776b();
            if (!(obj instanceof Map)) {
                return c16776b;
            }
            c16776b.m114173a((CampaignEx) ((Map) obj).get("campaign"));
            return c16776b;
        }
        Map map2 = (Map) obj;
        C16673e c16673e = (C16673e) map2.get("adapter_model");
        MBridgeOffsetManager mBridgeOffsetManager = (MBridgeOffsetManager) ((C16727c) map2.get("command_manager")).m113994a((Object) null, EnumC16730f.CREATE_OFFSET);
        if (mBridgeOffsetManager == null) {
            c16673e.m113683a(0);
        } else {
            c16673e.m113683a(mBridgeOffsetManager.getOffset());
        }
        C16779e c16779e = new C16779e(c16673e.m113738h(), c16673e.m113658C(), c16673e.m113663H(), !TextUtils.isEmpty(c16673e.m113665J()), c16673e.m113665J());
        c16779e.m114184a(c16673e.m113667L());
        c16779e.m114197e(c16673e.m113662G());
        c16779e.m114192c(c16673e.m113668M());
        c16779e.m114189b(c16673e.m113669N());
        c16779e.m114187a(c16673e.m113751n());
        if (C16299b.m111872a()) {
            c16673e.m113663H();
            C16315c.m112030m().m111984c();
            TextUtils.isEmpty("");
            c16779e.m114193c("");
        }
        String strM113024a = C16494ak.m113024a(C16315c.m112030m().m111984c(), c16673e.m113663H());
        if (TextUtils.isEmpty(strM113024a)) {
            strM113024a = "";
        }
        c16779e.m114185a(strM113024a);
        c16779e.m114190b("");
        c16779e.m114195d(TextUtils.isEmpty(MBridgeGlobalCommon.SESSION_ID) ? "" : MBridgeGlobalCommon.SESSION_ID);
        Object obj2 = map2.get("params_ext_map_key");
        if (obj2 instanceof Map) {
            c16779e.m114186a((Map<String, String>) obj2);
        }
        return c16779e;
    }
}
