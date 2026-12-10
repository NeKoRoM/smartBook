package com.group_ib.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.json.mediationsdk.metadata.C13781a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.b0 */
/* JADX INFO: loaded from: classes8.dex */
public final class HandlerC12513b0 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: c */
    public b f94173c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f94174d;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f94175f;

    /* JADX INFO: renamed from: g */
    public final C12568m1[] f94176g;

    /* JADX INFO: renamed from: h */
    public boolean f94177h;

    /* JADX INFO: renamed from: i */
    public boolean f94178i;

    /* JADX INFO: renamed from: j */
    public boolean f94179j;

    /* JADX INFO: renamed from: com.group_ib.sdk.b0$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum a {
        Unknown,
        /* JADX INFO: Fake field, exist only in values array */
        Absent,
        /* JADX INFO: Fake field, exist only in values array */
        PinRequired,
        /* JADX INFO: Fake field, exist only in values array */
        PukRequired,
        /* JADX INFO: Fake field, exist only in values array */
        NetworkLocked,
        Ready,
        /* JADX INFO: Fake field, exist only in values array */
        NotReady,
        /* JADX INFO: Fake field, exist only in values array */
        PermDisabled,
        /* JADX INFO: Fake field, exist only in values array */
        CardIdError,
        /* JADX INFO: Fake field, exist only in values array */
        CardRestricted
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.b0$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final HandlerC12513b0 f94183a;

        public b(HandlerC12513b0 handlerC12513b0) {
            this.f94183a = handlerC12513b0;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Bundle extras;
            if (!"android.intent.action.SIM_STATE_CHANGED".equals(intent.getAction()) || (extras = intent.getExtras()) == null || !"LOADED".equals(extras.getString("ss")) || isInitialStickyBroadcast()) {
                return;
            }
            this.f94183a.sendEmptyMessage(1024);
        }
    }

    public HandlerC12513b0(MobileSdkService mobileSdkService) {
        super(mobileSdkService);
        this.f94173c = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f94174d = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.f94175f = linkedHashMap2;
        this.f94176g = new C12568m1[]{new C12568m1(), new C12568m1()};
        this.f94177h = false;
        this.f94178i = false;
        this.f94179j = false;
        int i3 = Build.VERSION.SDK_INT;
        linkedHashMap2.put("IMEI", i3 < 26 ? "getDeviceId" : "getImei");
        linkedHashMap2.put("DeviceSoftVersion", "getDeviceSoftwareVersion");
        linkedHashMap2.put("HasICCCard", "hasIccCard");
        linkedHashMap2.put("NetworkCounty", "getNetworkCountryIso");
        linkedHashMap.put("NetworkOperatorID", "getNetworkOperator");
        linkedHashMap.put("SubscriberID", "getSubscriberId");
        linkedHashMap.put("SIMSerialNumber", "getSimSerialNumber");
        linkedHashMap.put("SIMOperatorID", "getSimOperator");
        linkedHashMap.put("PhoneType", "getCurrentPhoneType");
        linkedHashMap.put("GroupIDLevel", "getGroupIdLevel1");
        if (i3 >= 26) {
            linkedHashMap2.put("MobileEquipID", "getMeid");
            linkedHashMap.put("DataEnabled", "isDataEnabled");
        }
        linkedHashMap.put("MMSUserAgentURL", "getMmsUAProfUrl");
        linkedHashMap.put("MMSUserAgent", "getMmsUserAgent");
        if (i3 >= 29) {
            linkedHashMap2.put("TypeAllocationCode", "getTypeAllocationCode");
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        b bVar = this.f94173c;
        if (bVar != null) {
            this.f94289b.unregisterReceiver(bVar);
        }
        removeMessages(1024);
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (this.f94178i) {
            this.f94179j = false;
        } else {
            boolean zM89048e = C12548i0.m89048e(this.f94289b, "android.permission.READ_PHONE_STATE");
            this.f94179j = zM89048e;
            this.f94178i = zM89048e;
        }
        if (this.f94179j) {
            sendEmptyMessage(C13781a.f101803n);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C12568m1 m88989b(TelephonyManager telephonyManager, int i3, int i4) {
        a aVar;
        try {
            a aVar2 = a.Unknown;
            Class<?> cls = Class.forName(telephonyManager.getClass().getName());
            Class<?>[] clsArr = {Integer.TYPE};
            Object[] objArr = {Integer.valueOf(i3)};
            try {
                Object objInvoke = cls.getMethod("getSimState", clsArr).invoke(telephonyManager, objArr);
                if (objInvoke != null) {
                    try {
                        aVar = a.values()[Integer.parseInt(objInvoke.toString())];
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        aVar = a.Unknown;
                    }
                    aVar2 = aVar;
                }
            } catch (Exception unused2) {
                C12572n1.m89100n("TelephonyProvider", "failed to invoke method SIMState");
            }
            if (aVar2 == a.Unknown) {
                return null;
            }
            C12568m1 c12568m1 = new C12568m1();
            c12568m1.put("SIMState", aVar2.name());
            for (Map.Entry entry : this.f94175f.entrySet()) {
                try {
                    Object objInvoke2 = cls.getMethod((String) entry.getValue(), clsArr).invoke(telephonyManager, objArr);
                    if (objInvoke2 != null) {
                        c12568m1.put(entry.getKey(), objInvoke2.toString());
                    }
                } catch (Exception unused3) {
                    C12572n1.m89100n("TelephonyProvider", "failed to invoke method " + ((String) entry.getKey()));
                }
            }
            if (aVar2 == a.Ready && i4 > 0) {
                objArr[0] = Integer.valueOf(i4);
                for (Map.Entry entry2 : this.f94174d.entrySet()) {
                    try {
                        Object objInvoke3 = cls.getMethod((String) entry2.getValue(), clsArr).invoke(telephonyManager, objArr);
                        if (objInvoke3 != null) {
                            c12568m1.put(entry2.getKey(), objInvoke3.toString());
                        }
                    } catch (Exception unused4) {
                        C12572n1.m89100n("TelephonyProvider", "failed to invoke method " + ((String) entry2.getKey()));
                    }
                }
            }
            return c12568m1;
        } catch (Exception e3) {
            if (!this.f94177h) {
                C12572n1.m89095i("TelephonyProvider", "failed to collect telephony parameters", e3);
                this.f94177h = true;
                return null;
            }
            C12572n1.m89094h("TelephonyProvider", "failed to collect telephony parameters: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C12568m1 m88990c(TelephonyManager telephonyManager, SubscriptionManager subscriptionManager, int i3) {
        SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i3) : null;
        C12568m1 c12568m1M88989b = m88989b(telephonyManager, i3, activeSubscriptionInfoForSimSlotIndex != null ? activeSubscriptionInfoForSimSlotIndex.getSubscriptionId() : -1);
        if (c12568m1M88989b != null && activeSubscriptionInfoForSimSlotIndex != null) {
            c12568m1M88989b.put("SubscriptionID", Integer.valueOf(activeSubscriptionInfoForSimSlotIndex.getSubscriptionId()));
            c12568m1M88989b.put("InRoaming", Boolean.valueOf(subscriptionManager.isNetworkRoaming(activeSubscriptionInfoForSimSlotIndex.getSubscriptionId())));
            c12568m1M88989b.put("SIMOperatorName", activeSubscriptionInfoForSimSlotIndex.getDisplayName());
            c12568m1M88989b.put("SIMCountry", activeSubscriptionInfoForSimSlotIndex.getCountryIso());
            c12568m1M88989b.put("NetworkOperatorName", activeSubscriptionInfoForSimSlotIndex.getCarrierName());
            if (Build.VERSION.SDK_INT >= 28) {
                c12568m1M88989b.put("SIMEmbedded", Boolean.valueOf(activeSubscriptionInfoForSimSlotIndex.isEmbedded()));
            }
        }
        return c12568m1M88989b;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m88991d(int i3, C12568m1 c12568m1) {
        C12568m1 c12568m1M89069b;
        if (c12568m1 == null || (c12568m1M89069b = this.f94176g[i3].m89069b(c12568m1)) == null) {
            return null;
        }
        this.f94176g[i3].putAll(c12568m1M89069b);
        return c12568m1M89069b.m89070c(3);
    }

    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        JSONObject jSONObjectM88991d;
        JSONObject jSONObjectM88991d2;
        a aVar;
        try {
            if (message.what == 1024) {
                if (this.f94178i) {
                    this.f94179j = false;
                } else {
                    boolean zM89048e = C12548i0.m89048e(this.f94289b, "android.permission.READ_PHONE_STATE");
                    this.f94179j = zM89048e;
                    this.f94178i = zM89048e;
                }
            }
            if (!this.f94178i) {
                C12572n1.m89100n("TelephonyProvider", "READ_PHONE_STATE permission NOT granted");
                return;
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.f94289b.getSystemService("phone");
            if (telephonyManager == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 22) {
                SubscriptionManager subscriptionManagerM89171a = AbstractC12608w1.m89171a(this.f94289b.getSystemService("telephony_subscription_service"));
                jSONObjectM88991d = m88991d(0, m88990c(telephonyManager, subscriptionManagerM89171a, 0));
                jSONObjectM88991d2 = m88991d(1, m88990c(telephonyManager, subscriptionManagerM89171a, 1));
            } else {
                C12568m1 c12568m1 = new C12568m1();
                try {
                    try {
                        aVar = a.values()[Integer.parseInt(String.valueOf(telephonyManager.getSimState()))];
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        aVar = a.Unknown;
                    }
                    c12568m1.put("SIMState", aVar);
                    c12568m1.put("DeviceSoftVersion", telephonyManager.getDeviceSoftwareVersion());
                    c12568m1.put("HasICCCard", Boolean.valueOf(telephonyManager.hasIccCard()));
                    c12568m1.put("NetworkCounty", telephonyManager.getNetworkCountryIso());
                    c12568m1.put("NetworkOperatorID", telephonyManager.getNetworkOperator());
                    c12568m1.put("NetworkOperatorName", telephonyManager.getNetworkOperatorName());
                    c12568m1.put("InRoaming", Boolean.valueOf(telephonyManager.isNetworkRoaming()));
                    c12568m1.put("SIMOperatorID", telephonyManager.getSimOperator());
                    c12568m1.put("SIMOperatorName", telephonyManager.getSimOperatorName());
                    c12568m1.put("SIMCountry", telephonyManager.getSimCountryIso());
                    c12568m1.put("PhoneType", Integer.valueOf(telephonyManager.getPhoneType()));
                    try {
                        c12568m1.put("IMEI", telephonyManager.getDeviceId());
                    } catch (Exception e3) {
                        C12572n1.m89100n("TelephonyProvider", "get imei failed, " + e3.getMessage());
                    }
                    try {
                        c12568m1.put("SubscriberID", telephonyManager.getSubscriberId());
                    } catch (Exception e4) {
                        C12572n1.m89100n("TelephonyProvider", "get subscriber ID failed, " + e4.getMessage());
                    }
                    try {
                        c12568m1.put("SIMSerialNumber", telephonyManager.getSimSerialNumber());
                    } catch (Exception e5) {
                        C12572n1.m89100n("TelephonyProvider", "get sim serial failed, " + e5.getMessage());
                    }
                    try {
                        c12568m1.put("GroupIDLevel", telephonyManager.getGroupIdLevel1());
                    } catch (Exception e6) {
                        C12572n1.m89100n("TelephonyProvider", "get Group Identifier Level1 failed, " + e6.getMessage());
                    }
                    c12568m1.put("MMSUserAgentURL", telephonyManager.getMmsUAProfUrl());
                    c12568m1.put("MMSUserAgent", telephonyManager.getMmsUserAgent());
                } catch (Exception e7) {
                    if (this.f94177h) {
                        C12572n1.m89094h("TelephonyProvider", "failed to collect telephony parameters: " + e7.getMessage());
                    } else {
                        C12572n1.m89095i("TelephonyProvider", "failed to collect telephony parameters", e7);
                        this.f94177h = true;
                    }
                    c12568m1 = null;
                }
                jSONObjectM88991d = m88991d(0, c12568m1);
                jSONObjectM88991d2 = m88991d(1, m88989b(telephonyManager, 1, -1));
            }
            if (jSONObjectM88991d != null || jSONObjectM88991d2 != null) {
                if (C12572n1.m89096j(5)) {
                    if (jSONObjectM88991d != null) {
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Sim 1 parameters changed:");
                            sb.append('\n');
                            Iterator<String> itKeys = jSONObjectM88991d.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                sb.append('\t');
                                sb.append(next);
                                sb.append(": ");
                                sb.append(jSONObjectM88991d.get(next));
                                sb.append('\n');
                            }
                            C12572n1.m89100n("TelephonyProvider", sb.toString());
                        } catch (Exception unused2) {
                        }
                    }
                    if (jSONObjectM88991d2 != null) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Sim 2 parameters changed:");
                            sb2.append('\n');
                            Iterator<String> itKeys2 = jSONObjectM88991d2.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                sb2.append('\t');
                                sb2.append(next2);
                                sb2.append(": ");
                                sb2.append(jSONObjectM88991d2.get(next2));
                                sb2.append('\n');
                            }
                            C12572n1.m89100n("TelephonyProvider", sb2.toString());
                        } catch (Exception unused3) {
                        }
                    }
                }
                JSONArray jSONArray = new JSONArray();
                if (jSONObjectM88991d != null) {
                    jSONArray.put(jSONObjectM88991d);
                }
                if (jSONObjectM88991d2 != null) {
                    jSONArray.put(jSONObjectM88991d2);
                }
                this.f94289b.m88962F(jSONArray);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        sendEmptyMessage(1);
        this.f94173c = new b(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        this.f94289b.registerReceiver(this.f94173c, intentFilter);
    }
}
