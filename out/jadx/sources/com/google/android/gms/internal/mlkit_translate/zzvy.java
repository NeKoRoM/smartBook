package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.XmlRes;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class zzvy {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f81151a = 0;
    public static final long zza;
    private static final ExecutorService zzb;

    @Nullable
    private static zzvy zzc;
    private final Context zzd;
    private final Executor zze;
    private final zzub zzf;
    private final zzvr zzg;

    @Nullable
    private volatile zzw zzh;

    @Nullable
    private volatile zzw zzi;
    private final Map zzj;
    private final zzwd zzk;
    private final zzwb zzl;

    static {
        Executors.newSingleThreadExecutor();
        zzb = Executors.newSingleThreadExecutor();
        zza = TimeUnit.HOURS.toSeconds(12L);
    }

    private zzvy(Context context, zzub zzubVar, zzwb zzwbVar, zzua zzuaVar) {
        ExecutorService executorService = zzb;
        this.zzj = new TreeMap();
        this.zzd = context.getApplicationContext();
        this.zzf = zzubVar;
        this.zze = executorService;
        this.zzl = zzwbVar;
        this.zzg = new zzvr(context, zzuaVar.zzb(), zzuaVar.zza(), "firebase", 5L, 5L, zzwbVar);
        this.zzk = new zzwd(context);
    }

    public static synchronized zzvy zze(Context context) {
        try {
            if (zzc == null) {
                zzc = new zzvy(context, zzub.zzb(context), new zzwb(context), zzui.zza);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzw zzj(JSONObject jSONObject) throws JSONException {
        String string;
        zzvu zzvuVar = new zzvu(jSONObject);
        zzv zzvVar = new zzv();
        Iterator<String> itKeys = zzvuVar.zza.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                String string2 = jSONObject.getString(next);
                if (string2 == null) {
                    string = null;
                } else if (string2.isEmpty()) {
                    string = "";
                } else {
                    string = new JSONObject("{ \"value\": " + string2 + " }").getString("value");
                }
                zzvVar.zza(next, string);
            } catch (JSONException e3) {
                Log.e("MLKit RemoteConfigRestC", "Getting JSON string value for remote config key " + next + " failed", e3);
                throw e3;
            }
        }
        return zzvVar.zzb();
    }

    public final Task zza(final long j3) {
        final Date date = new Date(System.currentTimeMillis());
        final zzud zzudVar = new zzud();
        zzudVar.zzg();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final boolean z2 = true;
        this.zze.execute(new Runnable(date, j3, zzudVar, z2, taskCompletionSource) { // from class: com.google.android.gms.internal.mlkit_translate.zzvw
            public final /* synthetic */ Date zzb;
            public final /* synthetic */ long zzc;
            public final /* synthetic */ zzud zzd;
            public final /* synthetic */ TaskCompletionSource zze;

            {
                this.zze = taskCompletionSource;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzh(this.zzb, this.zzc, this.zzd, true, this.zze);
            }
        });
        return taskCompletionSource.getTask().onSuccessTask(this.zze, new SuccessContinuation() { // from class: com.google.android.gms.internal.mlkit_translate.zzvv
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                this.zza.zzg();
                return Tasks.forResult(null);
            }
        });
    }

    public final String zzf(@NonNull String str) {
        String str2;
        zzw zzwVar = this.zzh;
        if (zzwVar != null && zzwVar.containsKey(str)) {
            return (String) zzwVar.get(str);
        }
        synchronized (this.zzj) {
            str2 = (String) this.zzj.get(str);
        }
        return str2;
    }

    public final void zzg() {
        zzud zzudVar = new zzud();
        zzudVar.zzg();
        this.zzh = this.zzi;
        zzudVar.zze();
        this.zzl.zzb(zzudVar);
    }

    final /* synthetic */ void zzh(Date date, long j3, zzud zzudVar, boolean z2, TaskCompletionSource taskCompletionSource) {
        Pair pairCreate;
        zzw zzwVarZzb;
        try {
            try {
                zzvq zzvqVarZza = this.zzk.zza(zzudVar);
                if (zzvqVarZza == null) {
                    pairCreate = null;
                } else {
                    JSONObject jSONObjectZzc = zzvqVarZza.zzc();
                    try {
                        zzw zzwVarZzj = zzj(jSONObjectZzc);
                        this.zzi = zzwVarZzj;
                        zzg();
                        zzudVar.zzh();
                        pairCreate = Pair.create(zzwVarZzj, zzvqVarZza.zzb());
                    } catch (JSONException e3) {
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                        Log.e("MLKit RemoteConfigRestC", "Saved remote config setting has invalid format: ".concat(String.valueOf(jSONObjectZzc)), e3);
                        pairCreate = null;
                    }
                }
                if (pairCreate == null) {
                    zzwVarZzb = null;
                } else {
                    zzwVarZzb = (zzw) pairCreate.first;
                    if (date.after(new Date(((Date) pairCreate.second).getTime() + TimeUnit.SECONDS.toMillis(j3)))) {
                        Log.i("MLKit RemoteConfigRestC", "Saved remote config is past its expiration time.");
                        zzwVarZzb = null;
                    }
                }
                if (zzwVarZzb == null) {
                    try {
                        Log.d("MLKit RemoteConfigRestC", "Getting installation id...");
                        this.zzf.zzd();
                        Log.d("MLKit RemoteConfigRestC", "Got installation id. Checking temporary token for expiry...");
                        String strZzc = this.zzf.zzc();
                        Log.d("MLKit RemoteConfigRestC", "Got valid temporary auth token. Fetching remote config...");
                        zzvx zzvxVar = new zzvx(this, strZzc, date, zzudVar);
                        if (zzwh.zza(zzvxVar)) {
                            zzwVarZzb = zzvxVar.zzb();
                            Log.d("MLKit RemoteConfigRestC", "writeAndSetFetchedConfig: ".concat(String.valueOf(zzwVarZzb)));
                            this.zzk.zzb(zzvxVar.zzc(), zzudVar);
                            this.zzi = zzwVarZzb;
                        } else {
                            zzudVar.zzd(zzsi.RPC_EXPONENTIAL_BACKOFF_FAILED);
                            zzwVarZzb = null;
                        }
                    } catch (IOException e4) {
                        zzudVar.zzd(zzsi.UNKNOWN_ERROR);
                        Log.e("MLKit RemoteConfigRestC", "Initializing installation id failed", e4);
                    }
                }
                if (zzwVarZzb == null) {
                    Log.e("MLKit RemoteConfigRestC", "Remote config was null!");
                } else {
                    Log.d("MLKit RemoteConfigRestC", "Got remote config.");
                }
                taskCompletionSource.setResult(null);
            } finally {
                zzudVar.zze();
                this.zzl.zzc(zzudVar);
            }
        } catch (zzwa e5) {
            e = e5;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            taskCompletionSource.setException(e);
        } catch (InterruptedException e6) {
            e = e6;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            taskCompletionSource.setException(e);
        } catch (RuntimeException e7) {
            e = e7;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            taskCompletionSource.setException(e);
        }
    }

    public final void zzi(@XmlRes int i3) {
        Map map = this.zzj;
        Map mapZza = zzvs.zza(this.zzd, i3);
        synchronized (map) {
            this.zzj.putAll(mapZza);
        }
    }
}
