package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.util.AtomicFile;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzwd {
    private static final Object zza;
    private final Context zzb;

    static {
        Component.m82445e(zzwd.class).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: com.google.android.gms.internal.mlkit_translate.zzwc
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzwd((Context) componentContainer.mo82471a(Context.class));
            }
        }).m82467d();
        zza = new Object();
    }

    public zzwd(Context context) {
        this.zzb = context;
    }

    private final File zzc() {
        File noBackupFilesDir = ContextCompat.getNoBackupFilesDir(this.zzb);
        if (noBackupFilesDir == null || !noBackupFilesDir.isDirectory()) {
            Log.w("MLKitRemoteConfigSaver", "noBackupFilesDir doesn't exist, using regular files directory instead");
            noBackupFilesDir = this.zzb.getFilesDir();
            if (noBackupFilesDir != null && !noBackupFilesDir.isDirectory()) {
                try {
                    if (!noBackupFilesDir.mkdirs()) {
                        Log.w("MLKitRemoteConfigSaver", "mkdirs failed: " + noBackupFilesDir.toString());
                    }
                } catch (SecurityException e3) {
                    Log.w("MLKitRemoteConfigSaver", "mkdirs threw an exception: ".concat(noBackupFilesDir.toString()), e3);
                }
            }
        }
        return new File(noBackupFilesDir, "com.google.mlkit.RemoteConfig");
    }

    @Nullable
    public final zzvq zza(zzud zzudVar) {
        zzvq zzvqVar;
        synchronized (zza) {
            File fileZzc = zzc();
            zzvqVar = null;
            try {
                String str = new String(new AtomicFile(fileZzc).m27648d(), Charset.forName(C16907C.UTF8_NAME));
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    try {
                        zzvqVar = new zzvq(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"));
                    } catch (JSONException e3) {
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_INVALID_DATA);
                        Log.e("MLKitRemoteConfigSaver", "Error parsing remote config settings JSON object:\n".concat(jSONObject.toString()), e3);
                    }
                } catch (JSONException e4) {
                    zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                    Log.e("MLKitRemoteConfigSaver", "Error parsing remote config settings JSON string:\n".concat(str), e4);
                }
            } catch (IOException e5) {
                if (!fileZzc.exists()) {
                    Log.i("MLKitRemoteConfigSaver", "remote config settings file not yet present: " + fileZzc.toString());
                    return null;
                }
                zzudVar.zzc(zzsi.FILE_READ_FAILED);
                Log.w("MLKitRemoteConfigSaver", "Error reading remote config settings file: " + fileZzc.toString(), e5);
                return null;
            }
        }
        return zzvqVar;
    }

    public final void zzb(zzvq zzvqVar, zzud zzudVar) {
        File fileZzc;
        String string = zzvqVar.toString();
        synchronized (zza) {
            try {
                try {
                    fileZzc = zzc();
                    try {
                        Log.i("MLKitRemoteConfigSaver", "Creating remote config settings: " + fileZzc.toString());
                        AtomicFile atomicFile = new AtomicFile(fileZzc);
                        FileOutputStream fileOutputStreamM27649f = atomicFile.m27649f();
                        try {
                            PrintWriter printWriter = new PrintWriter(fileOutputStreamM27649f);
                            printWriter.println(string);
                            printWriter.flush();
                            atomicFile.m27646b(fileOutputStreamM27649f);
                            Log.d("MLKitRemoteConfigSaver", "Succeeded writing remote config settings: " + fileZzc.toString() + ":\n" + string);
                        } catch (Throwable th) {
                            atomicFile.m27645a(fileOutputStreamM27649f);
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        zzudVar.zzc(zzsi.FILE_WRITE_FAILED);
                        Log.e("MLKitRemoteConfigSaver", "Error writing to remote config settings file " + String.valueOf(fileZzc), e);
                    }
                } catch (IOException e4) {
                    e = e4;
                    fileZzc = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
