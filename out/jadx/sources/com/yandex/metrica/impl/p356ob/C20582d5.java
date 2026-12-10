package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d5 */
/* JADX INFO: loaded from: classes5.dex */
public class C20582d5 extends AbstractC20636f5<AbstractC20987s5> {

    /* JADX INFO: renamed from: a */
    private final C20448Y5 f147172a;

    /* JADX INFO: renamed from: b */
    private final Map<EnumC20767k1, AbstractC20273R5<AbstractC20987s5>> f147173b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C20174N5 f147174c;

    public C20582d5(C20635f4 c20635f4) {
        C20448Y5 c20448y5 = new C20448Y5(c20635f4);
        this.f147172a = c20448y5;
        this.f147174c = new C20174N5(c20448y5);
        this.f147173b = m131920a();
    }

    /* JADX INFO: renamed from: a */
    private HashMap<EnumC20767k1, AbstractC20273R5<AbstractC20987s5>> m131920a() {
        HashMap<EnumC20767k1, AbstractC20273R5<AbstractC20987s5>> map = new HashMap<>();
        map.put(EnumC20767k1.EVENT_TYPE_ACTIVATION, new C20149M5(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_START, new C20527b6(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_REGULAR, new C20373V5(this.f147172a));
        C20323T5 c20323t5 = new C20323T5(this.f147172a);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_SEND_REFERRER, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_STATBOX, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_CUSTOM_EVENT, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_APP_OPEN, new C20423X5(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_PURGE_BUFFER, new C20348U5(this.f147172a));
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        C20448Y5 c20448y5 = this.f147172a;
        map.put(enumC20767k1, new C20499a6(c20448y5, c20448y5.m131638l()));
        EnumC20767k1 enumC20767k2 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        C20448Y5 c20448y6 = this.f147172a;
        map.put(enumC20767k2, new C20499a6(c20448y6, c20448y6.m131638l()));
        map.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, new C20249Q5(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new C20249Q5(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF, new C20224P5(this.f147172a));
        EnumC20767k1 enumC20767k3 = EnumC20767k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        C20448Y5 c20448y7 = this.f147172a;
        map.put(enumC20767k3, new C20499a6(c20448y7, c20448y7.m131638l()));
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new C20583d6(this.f147172a));
        C20555c6 c20555c6 = new C20555c6(this.f147172a);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED, c20555c6);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, c20555c6);
        map.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, c20555c6);
        map.put(EnumC20767k1.EVENT_TYPE_ANR, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_IDENTITY, new C20298S5(this.f147172a));
        map.put(EnumC20767k1.EVENT_TYPE_SET_USER_INFO, new C20473Z5(this.f147172a));
        EnumC20767k1 enumC20767k4 = EnumC20767k1.EVENT_TYPE_REPORT_USER_INFO;
        C20448Y5 c20448y8 = this.f147172a;
        map.put(enumC20767k4, new C20499a6(c20448y8, c20448y8.m131641o()));
        EnumC20767k1 enumC20767k5 = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        C20448Y5 c20448y9 = this.f147172a;
        map.put(enumC20767k5, new C20499a6(c20448y9, c20448y9.m131630d()));
        EnumC20767k1 enumC20767k6 = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        C20448Y5 c20448y10 = this.f147172a;
        map.put(enumC20767k6, new C20499a6(c20448y10, c20448y10.m131629c()));
        map.put(EnumC20767k1.EVENT_TYPE_SEND_USER_PROFILE, c20323t5);
        EnumC20767k1 enumC20767k7 = EnumC20767k1.EVENT_TYPE_SET_USER_PROFILE_ID;
        C20448Y5 c20448y11 = this.f147172a;
        map.put(enumC20767k7, new C20499a6(c20448y11, c20448y11.m131649w()));
        map.put(EnumC20767k1.EVENT_TYPE_SEND_REVENUE_EVENT, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_SEND_AD_REVENUE_EVENT, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_IDENTITY_LIGHT, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_CLEANUP, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_VIEW_TREE, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_RAW_VIEW_TREE, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_SEND_ECOMMERCE_EVENT, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_STATBOX_EXP, c20323t5);
        map.put(EnumC20767k1.EVENT_TYPE_WEBVIEW_SYNC, c20323t5);
        return map;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20636f5
    /* JADX INFO: renamed from: a */
    public C20554c5 mo131855a(int i3) {
        LinkedList linkedList = new LinkedList();
        EnumC20767k1 enumC20767k1M132435a = EnumC20767k1.m132435a(i3);
        C20174N5 c20174n5 = this.f147174c;
        if (c20174n5 != null) {
            c20174n5.m130811a(enumC20767k1M132435a, linkedList);
        }
        AbstractC20273R5<AbstractC20987s5> abstractC20273R5 = this.f147173b.get(enumC20767k1M132435a);
        if (abstractC20273R5 != null) {
            abstractC20273R5.mo130776a(linkedList);
        }
        return new C20554c5(linkedList);
    }

    /* JADX INFO: renamed from: a */
    public void m131921a(EnumC20767k1 enumC20767k1, AbstractC20273R5<AbstractC20987s5> abstractC20273R5) {
        this.f147173b.put(enumC20767k1, abstractC20273R5);
    }

    /* JADX INFO: renamed from: b */
    public C20448Y5 m131922b() {
        return this.f147172a;
    }
}
