package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzazl extends Thread {
    private boolean zza;
    private boolean zzb;
    private final Object zzc;
    private final zzazc zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;

    public zzazl() {
        zzazc zzazcVar = new zzazc();
        this.zza = false;
        this.zzb = false;
        this.zzd = zzazcVar;
        this.zzc = new Object();
        this.zzf = ((Long) zzbee.zzd.zze()).intValue();
        this.zzg = ((Long) zzbee.zza.zze()).intValue();
        this.zzh = ((Long) zzbee.zze.zze()).intValue();
        this.zzi = ((Long) zzbee.zzc.zze()).intValue();
        this.zzj = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzab)).intValue();
        this.zzk = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzac)).intValue();
        this.zzl = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzad)).intValue();
        this.zze = ((Long) zzbee.zzf.zze()).intValue();
        this.zzm = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaf);
        this.zzn = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzag)).booleanValue();
        this.zzo = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzah)).booleanValue();
        ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzai)).booleanValue();
        setName("ContentFetchTask");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00ed */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00de A[EXC_TOP_SPLITTER, LOOP:1: B:66:0x00de->B:73:0x00de, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                Context contextZzb = com.google.android.gms.ads.internal.zzv.zzb().zzb();
                try {
                    if (contextZzb != null) {
                        ActivityManager activityManager = (ActivityManager) contextZzb.getSystemService("activity");
                        KeyguardManager keyguardManager = (KeyguardManager) contextZzb.getSystemService("keyguard");
                        if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (Process.myPid() == next.pid) {
                                        if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) contextZzb.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                            Activity activityZza = com.google.android.gms.ads.internal.zzv.zzb().zza();
                                            if (activityZza == null) {
                                                com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchThread: no activity. Sleeping.");
                                                zze();
                                            } else {
                                                View viewFindViewById = null;
                                                try {
                                                    if (activityZza.getWindow() != null && activityZza.getWindow().getDecorView() != null) {
                                                        viewFindViewById = activityZza.getWindow().getDecorView().findViewById(R.id.content);
                                                    }
                                                } catch (Exception e3) {
                                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "ContentFetchTask.extractContent");
                                                    com.google.android.gms.ads.internal.util.client.zzm.zze("Failed getting root view of activity. Content not extracted.");
                                                }
                                                if (viewFindViewById != null) {
                                                    viewFindViewById.post(new zzazh(this, viewFindViewById));
                                                }
                                            }
                                        }
                                        Thread.sleep(this.zze * 1000);
                                    }
                                }
                            }
                        }
                        synchronized (this.zzc) {
                            while (this.zzb) {
                                try {
                                    com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchTask: waiting");
                                    this.zzc.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                    com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchTask: sleeping");
                    zze();
                    Thread.sleep(this.zze * 1000);
                } catch (InterruptedException e4) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in ContentFetchTask", e4);
                } catch (Exception e5) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in ContentFetchTask", e5);
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e5, "ContentFetchTask.run");
                }
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "ContentFetchTask.isInForeground");
            }
            synchronized (this.zzc) {
                while (this.zzb) {
                    com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchTask: waiting");
                    this.zzc.wait();
                }
            }
        }
    }

    @VisibleForTesting
    final zzazk zza(@Nullable View view, zzazb zzazbVar) {
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            if ((view instanceof TextView) && !(view instanceof EditText)) {
                CharSequence text = ((TextView) view).getText();
                if (!TextUtils.isEmpty(text)) {
                    zzazbVar.zzh(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
                    return new zzazk(this, 1, 0);
                }
            } else if ((view instanceof WebView) && !(view instanceof zzcfk)) {
                WebView webView = (WebView) view;
                if (PlatformVersion.isAtLeastKitKat()) {
                    zzazbVar.zzf();
                    webView.post(new zzazj(this, zzazbVar, webView, globalVisibleRect));
                    return new zzazk(this, 0, 1);
                }
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    zzazk zzazkVarZza = zza(viewGroup.getChildAt(i5), zzazbVar);
                    i3 += zzazkVarZza.zza;
                    i4 += zzazkVarZza.zzb;
                }
                return new zzazk(this, i3, i4);
            }
        }
        return new zzazk(this, 0, 0);
    }

    @VisibleForTesting
    final void zzb(View view) {
        try {
            zzazb zzazbVar = new zzazb(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);
            Context contextZzb = com.google.android.gms.ads.internal.zzv.zzb().zzb();
            if (contextZzb != null && !TextUtils.isEmpty(this.zzm)) {
                String str = (String) view.getTag(contextZzb.getResources().getIdentifier((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzae), "id", contextZzb.getPackageName()));
                if (str != null && str.equals(this.zzm)) {
                    return;
                }
            }
            zzazk zzazkVarZza = zza(view, zzazbVar);
            zzazbVar.zzj();
            if (zzazkVarZza.zza == 0 && zzazkVarZza.zzb == 0) {
                return;
            }
            int i3 = zzazkVarZza.zzb;
            if (i3 != 0) {
                if (i3 == 0) {
                }
                this.zzd.zza(zzazbVar);
            } else if (zzazbVar.zzb() == 0) {
                return;
            }
            if (this.zzd.zzc(zzazbVar)) {
                return;
            }
            this.zzd.zza(zzazbVar);
        } catch (Exception e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception in fetchContentOnUIThread", e3);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "ContentFetchTask.fetchContent");
        }
    }

    @VisibleForTesting
    final void zzc(zzazb zzazbVar, WebView webView, String str, boolean z2) {
        zzazbVar.zze();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (this.zzn || TextUtils.isEmpty(webView.getTitle())) {
                    zzazbVar.zzi(strOptString, z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    zzazbVar.zzi(webView.getTitle() + "\n" + strOptString, z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzazbVar.zzl()) {
                this.zzd.zzb(zzazbVar);
            }
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.client.zzm.zze("Json string may be malformed.");
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzm.zzf("Failed to get webview content.", th);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "ContentFetchTask.processWebViewContent");
        }
    }

    public final void zzd() {
        synchronized (this.zzc) {
            try {
                if (this.zza) {
                    com.google.android.gms.ads.internal.util.client.zzm.zze("Content hash thread already started, quitting...");
                } else {
                    this.zza = true;
                    start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zze() {
        synchronized (this.zzc) {
            this.zzb = true;
            com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchThread: paused, pause = true");
        }
    }
}
