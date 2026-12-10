package com.group_ib.sdk;

import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.safetynet.HarmfulAppsData;
import com.google.android.gms.safetynet.SafetyNet;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.p0 */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerC12579p0 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f94370j = 0;

    /* JADX INFO: renamed from: c */
    public C12583q0 f94371c;

    /* JADX INFO: renamed from: d */
    public PackageManager f94372d;

    /* JADX INFO: renamed from: f */
    public C12563l0 f94373f;

    /* JADX INFO: renamed from: g */
    public a f94374g;

    /* JADX INFO: renamed from: h */
    public boolean f94375h;

    /* JADX INFO: renamed from: i */
    public boolean f94376i;

    /* JADX INFO: renamed from: com.group_ib.sdk.p0$a */
    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public HandlerC12579p0 f94377a;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            String action = intent.getAction();
            if (data == null || action == null) {
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_ADDED")) {
                HandlerC12579p0.m89115c(this.f94377a, data.getEncodedSchemeSpecificPart());
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                HandlerC12579p0 handlerC12579p0 = this.f94377a;
                String encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart();
                synchronized (handlerC12579p0) {
                    if (encodedSchemeSpecificPart != null) {
                        try {
                            if (handlerC12579p0.f94373f != null && handlerC12579p0.f94371c != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                handlerC12579p0.f94373f.m89064b(jCurrentTimeMillis, encodedSchemeSpecificPart);
                                C12583q0 c12583q0 = handlerC12579p0.f94371c;
                                if (c12583q0.f94398d == null) {
                                    c12583q0.f94398d = new HashMap();
                                }
                                c12583q0.f94398d.put(encodedSchemeSpecificPart, Long.valueOf(jCurrentTimeMillis));
                                handlerC12579p0.sendEmptyMessage(4096);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.p0$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static class b implements OnCompleteListener<SafetyNetApi.HarmfulAppsResponse> {

        /* JADX INFO: renamed from: a */
        public final HandlerC12579p0 f94378a;

        public b(HandlerC12579p0 handlerC12579p0) {
            this.f94378a = handlerC12579p0;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<SafetyNetApi.HarmfulAppsResponse> task) {
            List<HarmfulAppsData> harmfulAppsList;
            PackageInfo packageInfo;
            HandlerC12579p0 handlerC12579p0 = this.f94378a;
            synchronized (handlerC12579p0) {
                try {
                    handlerC12579p0.f94375h = false;
                    if (task.isSuccessful()) {
                        C12572n1.m89100n("PackageProvider", "SafetyNet: harmful apps request finished successfully");
                        SafetyNetApi.HarmfulAppsResponse result = task.getResult();
                        if (result != null && (harmfulAppsList = result.getHarmfulAppsList()) != null && !harmfulAppsList.isEmpty()) {
                            for (HarmfulAppsData harmfulAppsData : harmfulAppsList) {
                                C12572n1.m89098l("PackageProvider", "SafetyNet: '" + harmfulAppsData.apkPackageName + "' considered harmful");
                                C12583q0 c12583q0 = handlerC12579p0.f94371c;
                                PackageManager packageManager = handlerC12579p0.f94372d;
                                c12583q0.getClass();
                                try {
                                    String str = harmfulAppsData.apkPackageName;
                                    C12543h0 c12543h0M89123a = (C12543h0) c12583q0.f94395a.get(str);
                                    if (c12543h0M89123a == null && (packageInfo = packageManager.getPackageInfo(str, 4290)) != null) {
                                        c12543h0M89123a = c12583q0.m89123a(packageInfo, packageManager);
                                    }
                                    if (c12543h0M89123a != null && !c12543h0M89123a.f94276f) {
                                        c12543h0M89123a.f94276f = true;
                                        c12543h0M89123a.f94275e = true;
                                    }
                                } catch (Exception e3) {
                                    C12572n1.m89095i("PackageSet", "Failed to mark harmful: " + harmfulAppsData.apkPackageName, e3);
                                }
                            }
                            handlerC12579p0.sendEmptyMessage(Segment.SIZE);
                        }
                    } else {
                        C12572n1.m89100n("PackageProvider", "SafetyNet: harmful apps request finished with failure (may be disabled or unavailable)");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public HandlerC12579p0(MobileSdkService mobileSdkService) {
        super(mobileSdkService.m88968P(), mobileSdkService);
        this.f94371c = null;
        this.f94372d = null;
        this.f94373f = null;
        this.f94374g = null;
        this.f94375h = false;
        this.f94376i = true;
    }

    /* JADX INFO: renamed from: b */
    public static HashSet m89114b(MobileSdkService mobileSdkService) {
        HashSet hashSet = new HashSet();
        PackageManager packageManager = mobileSdkService.getPackageManager();
        if (packageManager == null) {
            return hashSet;
        }
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
        List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 30 ? packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN", (Uri) null).addCategory("android.intent.category.LAUNCHER"), 0) : null;
        char[] cArr = C12548i0.f94288a;
        if (installedPackages != null && !installedPackages.isEmpty()) {
            for (PackageInfo packageInfo : installedPackages) {
                if ((packageInfo.applicationInfo.flags & TsExtractor.TS_STREAM_TYPE_AC3) == 0) {
                    hashSet.add(packageInfo.packageName);
                }
            }
        }
        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if ((activityInfo.applicationInfo.flags & TsExtractor.TS_STREAM_TYPE_AC3) == 0) {
                    hashSet.add(activityInfo.packageName);
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public static void m89115c(HandlerC12579p0 handlerC12579p0, String str) {
        synchronized (handlerC12579p0) {
            if (str != null) {
                try {
                    if (handlerC12579p0.f94373f != null && handlerC12579p0.f94371c != null) {
                        try {
                            PackageManager packageManager = handlerC12579p0.f94289b.getPackageManager();
                            PackageInfo packageInfo = packageManager != null ? packageManager.getPackageInfo(str, 4290) : null;
                            if (packageInfo != null) {
                                C12563l0 c12563l0 = handlerC12579p0.f94373f;
                                long j3 = packageInfo.lastUpdateTime;
                                BufferedWriter bufferedWriter = c12563l0.f94307d;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.write("I," + str + StringUtils.COMMA + j3 + '\n');
                                        c12563l0.f94307d.flush();
                                    } catch (Exception e3) {
                                        C12572n1.m89095i("PackageDb", "failed to update packages cache", e3);
                                    }
                                }
                                C12572n1.m89100n("PackageDb", "Package added/updated: " + str + " at " + j3);
                                handlerC12579p0.f94371c.m89123a(packageInfo, handlerC12579p0.f94372d);
                                handlerC12579p0.m89119g();
                                handlerC12579p0.sendEmptyMessage(C13781a.f101803n);
                            }
                        } catch (Exception e4) {
                            C12572n1.m89095i("PackageProvider", "Failed to add package info for newly added package", e4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        a aVar = this.f94374g;
        if (aVar != null) {
            this.f94289b.unregisterReceiver(aVar);
            this.f94374g = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final List m89116d() {
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.f94289b.getSystemService("device_policy");
        ArrayList arrayList = null;
        List<ComponentName> activeAdmins = devicePolicyManager != null ? devicePolicyManager.getActiveAdmins() : null;
        if (activeAdmins == null || activeAdmins.isEmpty()) {
            return activeAdmins;
        }
        for (ComponentName componentName : activeAdmins) {
            if (componentName != null) {
                String packageName = componentName.getPackageName();
                if (packageName == null) {
                    activeAdmins.remove(componentName);
                } else if (!packageName.startsWith("com.google.android.")) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(componentName);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List m89117e() {
        ActivityInfo activityInfo;
        String str;
        List<ResolveInfo> listQueryBroadcastReceivers = this.f94372d.queryBroadcastReceivers(new Intent("android.app.action.DEVICE_ADMIN_ENABLED"), 32896);
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
            return listQueryBroadcastReceivers;
        }
        ArrayList arrayList = null;
        for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && (str = activityInfo.packageName) != null && !str.startsWith("com.google.android.")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x013f A[Catch: Exception -> 0x010b, TryCatch #4 {Exception -> 0x010b, blocks: (B:65:0x0101, B:68:0x0108, B:72:0x012f, B:74:0x013f, B:75:0x0147, B:77:0x014d, B:83:0x018c, B:84:0x0194, B:71:0x010e, B:79:0x0169), top: B:156:0x0101, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x014d A[Catch: Exception -> 0x010b, TRY_LEAVE, TryCatch #4 {Exception -> 0x010b, blocks: (B:65:0x0101, B:68:0x0108, B:72:0x012f, B:74:0x013f, B:75:0x0147, B:77:0x014d, B:83:0x018c, B:84:0x0194, B:71:0x010e, B:79:0x0169), top: B:156:0x0101, inners: #3 }] */
    /* JADX INFO: renamed from: f */
    public final C12583q0 m89118f() {
        ArrayList<PackageInfo> arrayList;
        String strM89063a;
        int i3;
        JSONObject jSONObjectPut;
        String str;
        long jLongValue;
        BufferedWriter bufferedWriter;
        byte b3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C12583q0 c12583q0 = new C12583q0();
        MobileSdkService mobileSdkService = this.f94289b;
        Set<String> setM89174b = C12610x.m89174b(mobileSdkService);
        PackageManager packageManager = mobileSdkService.getPackageManager();
        if (packageManager != null) {
            char[] cArr = C12548i0.f94288a;
            if (setM89174b.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(setM89174b.size());
                for (String str2 : setM89174b) {
                    try {
                        arrayList.add(packageManager.getPackageInfo(str2, 4290));
                    } catch (Exception e3) {
                        C12572n1.m89095i("PackageProvider", "Failed to collect info for package " + str2, e3);
                    }
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return c12583q0;
        }
        if (this.f94373f == null) {
            this.f94373f = new C12563l0(this.f94289b);
        }
        C12563l0 c12563l0 = this.f94373f;
        c12563l0.getClass();
        HashMap map = new HashMap();
        try {
            strM89063a = c12563l0.m89063a();
            if (strM89063a != null) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(strM89063a));
                    i3 = 0;
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split(StringUtils.COMMA);
                            if (strArrSplit.length == 3) {
                                String str3 = strArrSplit[0];
                                int iHashCode = str3.hashCode();
                                if (iHashCode != 68) {
                                    if (iHashCode == 73 && str3.equals("I")) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                } else if (str3.equals("D")) {
                                    b3 = 1;
                                } else {
                                    b3 = -1;
                                }
                                if (b3 == 0) {
                                    try {
                                        map.put(strArrSplit[1].trim(), Long.valueOf(strArrSplit[2]));
                                    } catch (Exception e4) {
                                        C12572n1.m89095i("PackageDb", "failed to parse package db", e4);
                                    }
                                } else if (b3 == 1) {
                                    map.remove(strArrSplit[1].trim());
                                    i3++;
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                        e = e5;
                        C12572n1.m89095i("PackageDb", "failed to read packages cache", e);
                    }
                    bufferedReader.close();
                } catch (Exception e6) {
                    e = e6;
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
        } catch (Exception e7) {
            e = e7;
            strM89063a = null;
        }
        if (strM89063a == null || i3 >= 1) {
            c12563l0.f94306c = c12563l0.f94305b + File.separator + System.currentTimeMillis() + ".db";
            c12563l0.f94307d = new BufferedWriter(new FileWriter(c12563l0.f94306c, true));
            if (i3 >= 1) {
                for (Map.Entry entry : map.entrySet()) {
                    str = (String) entry.getKey();
                    jLongValue = ((Long) entry.getValue()).longValue();
                    bufferedWriter = c12563l0.f94307d;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.write("I," + str + StringUtils.COMMA + jLongValue + '\n');
                            c12563l0.f94307d.flush();
                        } catch (Exception e8) {
                            C12572n1.m89095i("PackageDb", "failed to update packages cache", e8);
                        }
                    }
                }
                c12563l0.f94307d.flush();
                new File(strM89063a).delete();
            }
        } else {
            try {
                if (map.isEmpty()) {
                    c12563l0.f94306c = c12563l0.f94305b + File.separator + System.currentTimeMillis() + ".db";
                } else {
                    c12563l0.f94306c = strM89063a;
                }
                c12563l0.f94307d = new BufferedWriter(new FileWriter(c12563l0.f94306c, true));
                if (i3 >= 1) {
                    while (r12.hasNext()) {
                        str = (String) entry.getKey();
                        jLongValue = ((Long) entry.getValue()).longValue();
                        bufferedWriter = c12563l0.f94307d;
                        if (bufferedWriter != null) {
                            bufferedWriter.write("I," + str + StringUtils.COMMA + jLongValue + '\n');
                            c12563l0.f94307d.flush();
                        }
                    }
                    c12563l0.f94307d.flush();
                    new File(strM89063a).delete();
                }
            } catch (Exception e9) {
                C12572n1.m89095i("PackageDb", "failed to write packages cache", e9);
            }
        }
        if (map.isEmpty()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (c12583q0.f94398d == null) {
                c12583q0.f94398d = new HashMap();
            }
            c12583q0.f94398d.put("*", Long.valueOf(jCurrentTimeMillis2));
        }
        TreeMap treeMap = new TreeMap();
        for (PackageInfo packageInfo : arrayList) {
            if (packageInfo.signatures != null) {
                treeMap.put(Long.valueOf(packageInfo.firstInstallTime), packageInfo);
                try {
                    Long l2 = (Long) map.remove(packageInfo.packageName);
                    if (l2 == null || l2.longValue() < packageInfo.lastUpdateTime) {
                        C12563l0 c12563l1 = this.f94373f;
                        String str4 = packageInfo.packageName;
                        long j3 = packageInfo.lastUpdateTime;
                        BufferedWriter bufferedWriter2 = c12563l1.f94307d;
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.write("I," + str4 + StringUtils.COMMA + j3 + '\n');
                                c12563l1.f94307d.flush();
                            } catch (Exception e10) {
                                C12572n1.m89095i("PackageDb", "failed to update packages cache", e10);
                            }
                        }
                        C12572n1.m89100n("PackageDb", "Package added/updated: " + str4 + " at " + j3);
                        c12583q0.m89123a(packageInfo, this.f94372d);
                    }
                } catch (Exception e11) {
                    C12572n1.m89095i("PackageProvider", "Failed to collect info for " + packageInfo.packageName, e11);
                }
            }
        }
        if (!treeMap.isEmpty()) {
            MobileSdkService mobileSdkService2 = this.f94289b;
            if (treeMap.isEmpty()) {
                jSONObjectPut = null;
            } else {
                try {
                    JSONArray jSONArray = new JSONArray();
                    int i4 = 0;
                    for (PackageInfo packageInfo2 : treeMap.values()) {
                        jSONArray.put(new JSONObject().put("installed", packageInfo2.firstInstallTime).put("name", packageInfo2.packageName));
                        i4++;
                        if (i4 >= 5) {
                            break;
                        }
                    }
                    jSONObjectPut = new JSONObject().put("version", "1.0.0").put("data", jSONArray);
                } catch (Exception e12) {
                    C12572n1.m89092f("OldestUserApps", "toJson", e12);
                    jSONObjectPut = null;
                }
            }
            synchronized (mobileSdkService2.f94154p) {
                mobileSdkService2.f94137K = jSONObjectPut;
            }
        }
        c12583q0.m89128f(m89117e(), this.f94372d);
        c12583q0.m89126d(m89116d(), this.f94372d);
        for (Map.Entry entry2 : map.entrySet()) {
            this.f94373f.m89064b(jCurrentTimeMillis, (String) entry2.getKey());
            String str5 = (String) entry2.getKey();
            if (c12583q0.f94398d == null) {
                c12583q0.f94398d = new HashMap();
            }
            c12583q0.f94398d.put(str5, Long.valueOf(jCurrentTimeMillis));
        }
        return c12583q0;
    }

    /* JADX INFO: renamed from: g */
    public final void m89119g() {
        String str;
        String str2;
        boolean z2;
        GoogleApiAvailability googleApiAvailability;
        if (this.f94376i) {
            if (C12610x.m89177e()) {
                MobileSdkService mobileSdkService = this.f94289b;
                synchronized (C12610x.class) {
                    try {
                        if (!C12610x.f94491m) {
                            if (C12610x.m89177e() && (googleApiAvailability = GoogleApiAvailability.getInstance()) != null) {
                                C12610x.f94492n = googleApiAvailability.isGooglePlayServicesAvailable(mobileSdkService) == 0;
                            }
                            C12610x.f94491m = true;
                        }
                        z2 = C12610x.f94492n;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z2) {
                    if (this.f94375h) {
                        return;
                    }
                    this.f94375h = true;
                    C12572n1.m89100n("PackageProvider", "SafetyNet: harmful apps request initiated");
                    SafetyNet.getClient(this.f94289b).listHarmfulApps().addOnCompleteListener(new b(this));
                    return;
                }
                str = "PackageProvider";
                str2 = "SafetyNet: Google API is not available, harmful apps request disabled";
            } else {
                str = "PackageProvider";
                str2 = "SafetyNet: client library in not linked to the app, harmful apps request disabled";
            }
            C12572n1.m89098l(str, str2);
            this.f94376i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d A[Catch: all -> 0x0027, Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044), top: B:48:0x0006, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059 A[Catch: all -> 0x0027, Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044), top: B:48:0x0006, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x005e A[Catch: all -> 0x0027, Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044), top: B:48:0x0006, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0066 A[Catch: all -> 0x0027, Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044), top: B:48:0x0006, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:40:0x007c, B:42:0x0080, B:43:0x0088, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044, B:38:0x0073), top: B:48:0x0006, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #1 {all -> 0x0027, blocks: (B:5:0x0006, B:29:0x004d, B:31:0x0059, B:33:0x005e, B:35:0x0066, B:36:0x006d, B:40:0x007c, B:42:0x0080, B:43:0x0088, B:13:0x0016, B:23:0x003c, B:20:0x002b, B:24:0x0040, B:26:0x0044, B:38:0x0073), top: B:48:0x0006, inners: #0 }] */
    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        boolean zM89126d;
        String str;
        C12583q0 c12583q0M89124b = null;
        try {
            try {
                int i3 = message.what;
                if (i3 != 1) {
                    if (i3 == 2048 || i3 == 4096) {
                        if (this.f94371c.m89128f(m89117e(), this.f94372d)) {
                            str = "List of admin enabled packages has changed";
                            zM89126d = true;
                            C12572n1.m89098l("PackageProvider", str);
                        }
                    } else if (i3 == 16384) {
                        zM89126d = this.f94371c.m89126d(m89116d(), this.f94372d);
                        if (zM89126d) {
                            str = "List of admin active packages has changed";
                            C12572n1.m89098l("PackageProvider", str);
                        }
                        if (c12583q0M89124b != null || c12583q0M89124b.f94399e) {
                            sendEmptyMessageDelayed(Http2.INITIAL_MAX_FRAME_SIZE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                        } else {
                            sendEmptyMessageDelayed(1024, 10000L);
                        }
                    }
                    if (zM89126d) {
                        C12583q0 c12583q0 = this.f94371c;
                        String str2 = C12610x.f94479a;
                        c12583q0M89124b = c12583q0.m89124b();
                        if (message.what == 1) {
                            m89119g();
                        }
                        if (c12583q0M89124b != null) {
                            if (c12583q0M89124b.f94395a.size() != 0) {
                                C12572n1.m89100n("PackageProvider", "Package data has changed");
                            }
                            this.f94289b.m88974x(c12583q0M89124b);
                        }
                    }
                    if (c12583q0M89124b != null) {
                        sendEmptyMessageDelayed(Http2.INITIAL_MAX_FRAME_SIZE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    } else {
                        sendEmptyMessageDelayed(Http2.INITIAL_MAX_FRAME_SIZE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    }
                } else if (this.f94371c == null) {
                    this.f94371c = m89118f();
                }
                zM89126d = true;
                if (zM89126d) {
                    C12583q0 c12583q1 = this.f94371c;
                    String str3 = C12610x.f94479a;
                    c12583q0M89124b = c12583q1.m89124b();
                    if (message.what == 1) {
                        m89119g();
                    }
                    if (c12583q0M89124b != null) {
                        if (c12583q0M89124b.f94395a.size() != 0) {
                            C12572n1.m89100n("PackageProvider", "Package data has changed");
                        }
                        this.f94289b.m88974x(c12583q0M89124b);
                    }
                }
            } catch (Exception e3) {
                C12572n1.m89095i("PackageProvider", "Failed to collect packages info", e3);
            }
            if (c12583q0M89124b != null) {
                sendEmptyMessageDelayed(Http2.INITIAL_MAX_FRAME_SIZE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            } else {
                sendEmptyMessageDelayed(Http2.INITIAL_MAX_FRAME_SIZE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        this.f94372d = this.f94289b.getPackageManager();
        a aVar = new a();
        aVar.f94377a = this;
        this.f94374g = aVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        this.f94289b.registerReceiver(this.f94374g, intentFilter);
        sendEmptyMessage(1);
    }
}
