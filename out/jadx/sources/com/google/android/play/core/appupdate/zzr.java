package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.install.InstallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class zzr {

    /* JADX INFO: renamed from: e */
    private static final com.google.android.play.core.appupdate.internal.zzm f85611e = new com.google.android.play.core.appupdate.internal.zzm("AppUpdateService");

    /* JADX INFO: renamed from: f */
    private static final Intent f85612f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a */
    com.google.android.play.core.appupdate.internal.zzx f85613a;

    /* JADX INFO: renamed from: b */
    private final String f85614b;

    /* JADX INFO: renamed from: c */
    private final Context f85615c;

    /* JADX INFO: renamed from: d */
    private final zzt f85616d;

    zzr(Context context, zzt zztVar) {
        this.f85614b = context.getPackageName();
        this.f85615c = context;
        this.f85616d = zztVar;
        if (com.google.android.play.core.appupdate.internal.zzab.m78927a(context)) {
            this.f85613a = new com.google.android.play.core.appupdate.internal.zzx(com.google.android.play.core.appupdate.internal.zzz.m78977a(context), f85611e, "AppUpdateService", f85612f, zzl.f85599a, null);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* bridge */ /* synthetic */ Bundle m78989b(zzr zzrVar, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(m78994h());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(zzrVar.f85615c.getPackageManager().getPackageInfo(zzrVar.f85615c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            f85611e.m78947b("The current version of the app could not be retrieved", new Object[0]);
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    static /* bridge */ /* synthetic */ AppUpdateInfo m78991e(zzr zzrVar, Bundle bundle, String str) {
        int i3 = bundle.getInt("version.code", -1);
        int i4 = bundle.getInt("update.availability");
        int i5 = bundle.getInt("install.status", 0);
        Integer numValueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i6 = bundle.getInt("in.app.update.priority", 0);
        long j3 = bundle.getLong("bytes.downloaded");
        long j4 = bundle.getLong("total.bytes.to.download");
        long j5 = bundle.getLong("additional.size.required");
        long jM78999a = zzrVar.f85616d.m78999a();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap map = new HashMap();
        map.put("blocking.destructive.intent", m78996j(bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        map.put("nonblocking.destructive.intent", m78996j(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        map.put("blocking.intent", m78996j(bundle.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        map.put("nonblocking.intent", m78996j(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return AppUpdateInfo.m78903g(str, i3, i4, i5, numValueOf, i6, j3, j4, j5, jM78999a, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static Bundle m78994h() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapM78939a = com.google.android.play.core.appupdate.internal.zzi.m78939a("app_update");
        bundle2.putInt("playcore_version_code", ((Integer) mapM78939a.get("java")).intValue());
        if (mapM78939a.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) mapM78939a.get("native")).intValue());
        }
        if (mapM78939a.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapM78939a.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    private static Task m78995i() {
        f85611e.m78947b("onError(%d)", -9);
        return Tasks.forException(new InstallException(-9));
    }

    /* JADX INFO: renamed from: j */
    private static HashSet m78996j(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: d */
    public final Task m78997d(String str) {
        if (this.f85613a == null) {
            return m78995i();
        }
        f85611e.m78949d("requestUpdateInfo(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f85613a.m78974s(new zzm(this, taskCompletionSource, str, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
