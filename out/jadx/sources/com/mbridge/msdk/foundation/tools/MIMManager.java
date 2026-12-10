package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16386j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p244e.C16299b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.net.URLEncoder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class MIMManager {

    /* JADX INFO: renamed from: a */
    private static volatile String f123450a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f123451b;

    /* JADX INFO: renamed from: c */
    private int f123452c;

    /* JADX INFO: renamed from: d */
    private CopyOnWriteArrayList<CampaignEx> f123453d;

    /* JADX INFO: renamed from: e */
    private Context f123454e;

    /* JADX INFO: renamed from: f */
    private volatile Boolean f123455f;

    /* JADX INFO: renamed from: g */
    private CampaignEx f123456g;

    /* JADX INFO: renamed from: h */
    private volatile C16482b f123457h;

    /* JADX INFO: renamed from: i */
    private volatile MiOverseaMiniCardBroadcasterReceiver f123458i;

    /* JADX INFO: loaded from: classes6.dex */
    public static class MiOverseaMiniCardBroadcasterReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN=").equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                int intExtra = intent.getIntExtra("errorCode", 0);
                int intExtra2 = intExtra < 0 ? intent.getIntExtra("reason", 0) : -1;
                C16489af.m112967b("MIMManager", stringExtra + " " + intExtra + " " + intExtra2);
                if (intExtra == 1 || intExtra == 2 || intExtra == 3 || intExtra == 4 || intExtra == 7) {
                    try {
                        C16456c c16456c = new C16456c();
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a(C14170v8.h.f104159W, URLEncoder.encode("m_mini_card", C13832nb.f102272N));
                        CampaignEx campaignExM112863a = C16481a.f123475a.m112863a(stringExtra);
                        if (campaignExM112863a != null) {
                            c16458e.m112758a("rid", campaignExM112863a.getRequestId());
                            c16458e.m112758a("rid_n", campaignExM112863a.getRequestIdNotice());
                            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignExM112863a.getCampaignUnitId());
                            c16458e.m112758a("u_stid", AbstractC16310a.f122711b.get(campaignExM112863a.getCampaignUnitId()));
                            c16456c.m112684a(campaignExM112863a);
                        }
                        c16458e.m112758a(NotificationCompat.CATEGORY_EVENT, String.valueOf(intExtra));
                        c16458e.m112758a("pkg_name", stringExtra);
                        if (intExtra2 != -1) {
                            c16458e.m112758a("reasonCode", String.valueOf(intExtra2));
                        }
                        c16456c.m112686a("m_mini_card", c16458e);
                        C16457d.m112733a().m112743a("m_mini_card", c16456c);
                    } catch (Exception e3) {
                        C16489af.m112967b("MIMManager", e3.getMessage());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.MIMManager$a */
    /* JADX INFO: loaded from: classes13.dex */
    static final class C16481a {

        /* JADX INFO: renamed from: a */
        private static final MIMManager f123475a = new MIMManager();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.MIMManager$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static class C16482b extends BroadcastReceiver {
        private C16482b() {
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0086 A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:13:0x0033, B:16:0x003a, B:18:0x004b, B:21:0x0052, B:24:0x005d, B:38:0x0086, B:39:0x008d, B:31:0x006f, B:35:0x0078, B:36:0x007e), top: B:44:0x0033 }] */
        @Override // android.content.BroadcastReceiver
        public final void onReceive(final Context context, Intent intent) {
            final CampaignEx campaignExM112863a;
            Runnable runnable;
            Runnable runnable2;
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || action.equals(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN=")) || action.equals(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN=")) || !action.equals(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"))) {
                return;
            }
            try {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return;
                }
                final int i3 = extras.getInt("statusCode", -1);
                String string = extras.getString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "");
                if (i3 == -1 || TextUtils.isEmpty(string) || (campaignExM112863a = C16481a.f123475a.m112863a(string)) == null) {
                    return;
                }
                final MIMManager mIMManager = C16481a.f123475a;
                if (i3 == 3001) {
                    runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            String[] strArrM112385u;
                            try {
                                Context context2 = context;
                                CampaignEx campaignEx = campaignExM112863a;
                                if (campaignEx != null) {
                                    try {
                                        C16386j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                                        if (nativeVideoTracking == null || (strArrM112385u = nativeVideoTracking.m112385u()) == null) {
                                            return;
                                        }
                                        for (String str : strArrM112385u) {
                                            C16185a.m111527a(context2, campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                                        }
                                        return;
                                    } catch (Exception e3) {
                                        C16489af.m112967b("MIMManager", e3.getMessage());
                                        return;
                                    }
                                    C16489af.m112967b("MIMManager", e.getMessage());
                                }
                            } catch (Exception e4) {
                                C16489af.m112967b("MIMManager", e4.getMessage());
                            }
                        }
                    };
                } else {
                    if (i3 != 3002) {
                        if (i3 != 3008) {
                            runnable2 = null;
                        } else {
                            runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String[] strArrM112388w;
                                    try {
                                        try {
                                            Context context2 = context;
                                            CampaignEx campaignEx = campaignExM112863a;
                                            if (campaignEx != null) {
                                                try {
                                                    C16386j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                                                    if (nativeVideoTracking != null && (strArrM112388w = nativeVideoTracking.m112388w()) != null) {
                                                        for (String str : strArrM112388w) {
                                                            C16185a.m111527a(context2, campaignEx, campaignEx.getCampaignUnitId(), str, false, false);
                                                        }
                                                    }
                                                } catch (Exception e3) {
                                                    C16489af.m112967b("MIMManager", e3.getMessage());
                                                }
                                            }
                                        } catch (Exception e4) {
                                            C16489af.m112967b("MIMManager", e4.getMessage());
                                        }
                                    } finally {
                                        if (MIMManager.this.f123453d != null && MIMManager.this.f123453d.contains(campaignExM112863a)) {
                                            MIMManager.this.f123453d.remove(campaignExM112863a);
                                        }
                                    }
                                }
                            };
                        }
                        if (runnable2 != null) {
                            C16416a.m112553b().execute(runnable2);
                        }
                        final MIMManager mIMManager2 = C16481a.f123475a;
                        final String str = "dm_page_status";
                        final CampaignEx campaignExM112875b = C16481a.f123475a.m112875b();
                        C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.5
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (context == null || TextUtils.isEmpty(str) || campaignExM112875b == null) {
                                        return;
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(C14170v8.h.f104159W, "2000100");
                                    jSONObject.put("network_type", C16485ab.m112914m(context));
                                    jSONObject.put("rid", campaignExM112875b.getRequestId());
                                    jSONObject.put("rid_n", campaignExM112875b.getRequestIdNotice());
                                    if (!TextUtils.isEmpty(campaignExM112875b.getCampaignUnitId())) {
                                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, campaignExM112875b.getCampaignUnitId());
                                        String str2 = AbstractC16310a.f122711b.get(campaignExM112875b.getCampaignUnitId());
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        jSONObject.put("u_stid", str2);
                                    }
                                    jSONObject.put(BidResponsedEx.KEY_CID, campaignExM112875b.getId());
                                    jSONObject.put("status", str);
                                    jSONObject.put("code", i3);
                                    C16457d.m112733a().m112748a(jSONObject);
                                } catch (Throwable th) {
                                    C16489af.m112967b("MIMManager", th.getMessage());
                                }
                            }
                        });
                    }
                    runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            String[] strArrM112387v;
                            try {
                                Context context2 = context;
                                CampaignEx campaignEx = campaignExM112863a;
                                if (campaignEx != null) {
                                    try {
                                        C16386j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                                        if (nativeVideoTracking == null || (strArrM112387v = nativeVideoTracking.m112387v()) == null) {
                                            return;
                                        }
                                        for (String str2 : strArrM112387v) {
                                            C16185a.m111527a(context2, campaignEx, campaignEx.getCampaignUnitId(), str2, false, false);
                                        }
                                        return;
                                    } catch (Exception e3) {
                                        C16489af.m112967b("MIMManager", e3.getMessage());
                                        return;
                                    }
                                    C16489af.m112967b("MIMManager", e.getMessage());
                                }
                            } catch (Exception e4) {
                                C16489af.m112967b("MIMManager", e4.getMessage());
                            }
                        }
                    };
                }
                runnable2 = runnable;
                if (runnable2 != null) {
                    C16416a.m112553b().execute(runnable2);
                }
                final MIMManager mIMManager3 = C16481a.f123475a;
                final String str2 = "dm_page_status";
                final CampaignEx campaignExM112875b2 = C16481a.f123475a.m112875b();
                C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (context == null || TextUtils.isEmpty(str2) || campaignExM112875b2 == null) {
                                return;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(C14170v8.h.f104159W, "2000100");
                            jSONObject.put("network_type", C16485ab.m112914m(context));
                            jSONObject.put("rid", campaignExM112875b2.getRequestId());
                            jSONObject.put("rid_n", campaignExM112875b2.getRequestIdNotice());
                            if (!TextUtils.isEmpty(campaignExM112875b2.getCampaignUnitId())) {
                                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, campaignExM112875b2.getCampaignUnitId());
                                String str3 = AbstractC16310a.f122711b.get(campaignExM112875b2.getCampaignUnitId());
                                if (str3 == null) {
                                    str3 = "";
                                }
                                jSONObject.put("u_stid", str3);
                            }
                            jSONObject.put(BidResponsedEx.KEY_CID, campaignExM112875b2.getId());
                            jSONObject.put("status", str2);
                            jSONObject.put("code", i3);
                            C16457d.m112733a().m112748a(jSONObject);
                        } catch (Throwable th) {
                            C16489af.m112967b("MIMManager", th.getMessage());
                        }
                    }
                });
            } catch (Exception e3) {
                C16489af.m112967b("MIMManager", e3.getMessage());
            }
        }
    }

    private MIMManager() {
        this.f123452c = 0;
        this.f123453d = new CopyOnWriteArrayList<>();
        this.f123451b = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public CampaignEx m112863a(String str) {
        try {
            CampaignEx campaignEx = this.f123456g;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.f123456g;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f123453d;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            for (CampaignEx campaignEx2 : this.f123453d) {
                if (campaignEx2 != null && TextUtils.equals(campaignEx2.getPackageName(), str)) {
                    return campaignEx2;
                }
            }
            return null;
        } catch (Exception e3) {
            C16489af.m112967b("MIMManager", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static MIMManager m112865a() {
        return C16481a.f123475a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public Boolean m112872g() {
        Cursor cursorQuery;
        Context contextM111984c = C16315c.m112030m().m111984c();
        Boolean boolValueOf = null;
        if (contextM111984c != null) {
            try {
                if (contextM111984c.getContentResolver() != null) {
                    try {
                        cursorQuery = contextM111984c.getContentResolver().query(Uri.parse(C16528z.m113184a("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), null, null, null, null);
                    } catch (Exception unused) {
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null") && (string.equalsIgnoreCase("false") || string.equalsIgnoreCase(C13781a.f101796g))) {
                                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Exception e3) {
                                C16489af.m112964a("MIMManager", e3.getMessage());
                            }
                            try {
                                f123450a = cursorQuery.getString(cursorQuery.getColumnIndex("detailStyle"));
                            } catch (Exception e4) {
                                C16489af.m112964a("MIMManager", e4.getMessage());
                            }
                        }
                        try {
                            cursorQuery.close();
                        } catch (Exception e5) {
                            C16489af.m112964a("MIMManager", e5.getMessage());
                        }
                    }
                }
            } catch (Exception e6) {
                C16489af.m112967b("MIMManager", e6.getMessage());
            }
        }
        return boolValueOf;
    }

    /* JADX INFO: renamed from: a */
    public final void m112873a(final Context context) {
        this.f123454e = context;
        C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MIMManager.this.f123451b.compareAndSet(false, true)) {
                    try {
                        MIMManager mIMManager = MIMManager.this;
                        mIMManager.f123455f = mIMManager.m112872g();
                    } catch (Exception e3) {
                        C16489af.m112964a("MIMManager", e3.getMessage());
                    }
                    if (MIMManager.this.f123455f == null || !MIMManager.this.f123455f.booleanValue() || context == null) {
                        return;
                    }
                    try {
                        MIMManager.this.f123457h = new C16482b();
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                        intentFilter.addAction(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                        intentFilter.addAction(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                        context.registerReceiver(MIMManager.this.f123457h, intentFilter);
                    } catch (Exception e4) {
                        C16489af.m112964a("MIMManager", e4.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m112874a(CampaignEx campaignEx) {
        try {
            if (this.f123455f != null && campaignEx != null && this.f123455f.booleanValue()) {
                this.f123456g = campaignEx;
                this.f123453d.add(campaignEx);
            }
            if (C16299b.m111873b() && campaignEx != null && campaignEx.getDeepLinkURL().startsWith("mimarket")) {
                if (this.f123458i == null) {
                    try {
                        if (this.f123458i == null) {
                            this.f123458i = new MiOverseaMiniCardBroadcasterReceiver();
                        }
                        IntentFilter intentFilter = new IntentFilter(C16528z.m113184a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN="));
                        Context contextM111984c = C16315c.m112030m().m111984c();
                        if (contextM111984c != null) {
                            contextM111984c.registerReceiver(this.f123458i, intentFilter);
                        }
                    } catch (Exception e3) {
                        C16489af.m112964a("MIMManager", e3.getMessage());
                    }
                }
                this.f123456g = campaignEx;
                this.f123453d.add(campaignEx);
            }
        } catch (Exception e4) {
            C16489af.m112967b("MIMManager", e4.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    final CampaignEx m112875b() {
        return this.f123456g;
    }

    /* JADX INFO: renamed from: b */
    public final void m112876b(CampaignEx campaignEx) {
        try {
            if (this.f123455f == null || campaignEx == null || !this.f123455f.booleanValue()) {
                return;
            }
            this.f123456g = null;
            try {
                this.f123453d.remove(campaignEx);
            } catch (Exception e3) {
                C16489af.m112964a("MIMManager", e3.getMessage());
            }
        } catch (Exception e4) {
            C16489af.m112967b("MIMManager", e4.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m112877c() {
        try {
            return f123450a == null ? "" : String.format("[%s]", f123450a);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public final Boolean m112878d() {
        return this.f123455f;
    }

    /* JADX INFO: renamed from: e */
    public final void m112879e() {
        this.f123452c++;
    }

    /* JADX INFO: renamed from: f */
    public final void m112880f() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        int i3 = this.f123452c - 1;
        this.f123452c = i3;
        if (i3 <= 0) {
            Context context = this.f123454e;
            if (context != null) {
                try {
                    try {
                        if (this.f123457h != null) {
                            context.unregisterReceiver(this.f123457h);
                        }
                        if (this.f123458i != null) {
                            context.unregisterReceiver(this.f123458i);
                        }
                        this.f123456g = null;
                        copyOnWriteArrayList = this.f123453d;
                        if (copyOnWriteArrayList != null) {
                            copyOnWriteArrayList.clear();
                        }
                    } catch (Exception e3) {
                        C16489af.m112964a("MIMManager", e3.getMessage());
                        this.f123456g = null;
                        copyOnWriteArrayList = this.f123453d;
                        if (copyOnWriteArrayList != null) {
                        }
                        this.f123453d = null;
                        this.f123457h = null;
                        this.f123454e = null;
                    }
                    this.f123453d = null;
                    this.f123457h = null;
                    this.f123454e = null;
                } catch (Throwable th) {
                    this.f123456g = null;
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f123453d;
                    if (copyOnWriteArrayList2 != null) {
                        copyOnWriteArrayList2.clear();
                    }
                    this.f123453d = null;
                    this.f123457h = null;
                    this.f123454e = null;
                    throw th;
                }
            }
            try {
                try {
                    if (this.f123458i != null) {
                        Context contextM111984c = C16315c.m112030m().m111984c();
                        if (contextM111984c != null) {
                            contextM111984c.unregisterReceiver(this.f123458i);
                        }
                        this.f123456g = null;
                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = this.f123453d;
                        if (copyOnWriteArrayList3 != null) {
                            copyOnWriteArrayList3.clear();
                        }
                        this.f123453d = null;
                        this.f123458i = null;
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    C16489af.m112964a("MIMManager", e4.getMessage());
                    return;
                }
            } catch (Throwable th2) {
                C16489af.m112967b("MIMManager", th2.getMessage());
            }
            C16489af.m112967b("MIMManager", th2.getMessage());
        }
    }
}
