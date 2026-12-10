package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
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

/* JADX INFO: loaded from: classes9.dex */
public final class zzug {
    private static final Object zza;
    private final Context zzb;

    static {
        Component.m82445e(zzug.class).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: com.google.android.gms.internal.mlkit_translate.zzuf
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzug((Context) componentContainer.mo82471a(Context.class));
            }
        }).m82467d();
        zza = new Object();
    }

    public zzug(Context context) {
        this.zzb = context;
    }

    @Nullable
    public final zzuh zza(zzud zzudVar) {
        zzuh zzuhVar;
        synchronized (zza) {
            try {
                File fileZzb = zzb(zzudVar);
                zzuhVar = null;
                try {
                    String str = new String(new AtomicFile(fileZzb).m27648d(), Charset.forName(C16907C.UTF8_NAME));
                    try {
                        zzcb zzcbVarZzb = zzcg.zzb(str);
                        if (zzcbVarZzb instanceof zzce) {
                            zzce zzceVarZzb = zzcbVarZzb.zzb();
                            try {
                                zztw zztwVar = new zztw(zzceVarZzb.zzd("fid").zze());
                                String strZze = zzceVarZzb.zzd("refreshToken").zze();
                                String strZze2 = zzceVarZzb.zzd("temporaryToken").zze();
                                long jZzc = zzceVarZzb.zzd("temporaryTokenExpiryTimestamp").zzc();
                                Log.d("MLKitInstallationIdSaver", "fid: " + zztwVar.toString());
                                Log.d("MLKitInstallationIdSaver", "refresh_token: " + strZze);
                                Log.d("MLKitInstallationIdSaver", "temporary_token: " + strZze2);
                                Log.d("MLKitInstallationIdSaver", "temporary token expiry: " + jZzc);
                                zzuhVar = new zzuh(zztwVar, strZze, strZze2, jZzc);
                            } catch (ClassCastException | IllegalStateException | NullPointerException e3) {
                                zzudVar.zzc(zzsi.FILE_READ_RETURNED_INVALID_DATA);
                                Log.e("MLKitInstallationIdSaver", "Error traversing installation info JSON object:\nraw json:\n" + str + "\nparsed json:\n" + zzceVarZzb.toString(), e3);
                            }
                        } else {
                            Log.e("MLKitInstallationIdSaver", "Error parsing installation info JSON element:\n".concat(String.valueOf(zzcbVarZzb)));
                            zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                        }
                    } catch (zzci e4) {
                        Log.e("MLKitInstallationIdSaver", "Error parsing installation info JSON object:\n".concat(str), e4);
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                    }
                } catch (IOException e5) {
                    if (!fileZzb.exists()) {
                        Log.i("MLKitInstallationIdSaver", "Installation id file not yet present: " + fileZzb.toString());
                        return null;
                    }
                    zzudVar.zzc(zzsi.FILE_READ_FAILED);
                    Log.w("MLKitInstallationIdSaver", "Error reading installation id file: " + fileZzb.toString(), e5);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzuhVar;
    }

    @VisibleForTesting
    final File zzb(zzud zzudVar) {
        File noBackupFilesDir = ContextCompat.getNoBackupFilesDir(this.zzb);
        if (noBackupFilesDir == null || !noBackupFilesDir.isDirectory()) {
            Log.w("MLKitInstallationIdSaver", "noBackupFilesDir doesn't exist, using regular files directory instead");
            noBackupFilesDir = this.zzb.getFilesDir();
            if (noBackupFilesDir != null && !noBackupFilesDir.isDirectory()) {
                try {
                    if (!noBackupFilesDir.mkdirs()) {
                        Log.w("MLKitInstallationIdSaver", "mkdirs failed: " + noBackupFilesDir.toString());
                        zzudVar.zzd(zzsi.DIRECTORY_CREATION_FAILED);
                    }
                } catch (SecurityException e3) {
                    Log.w("MLKitInstallationIdSaver", "mkdirs threw an exception: ".concat(noBackupFilesDir.toString()), e3);
                    zzudVar.zzd(zzsi.DIRECTORY_CREATION_FAILED);
                }
            }
        }
        return new File(noBackupFilesDir, "com.google.mlkit.InstallationId");
    }

    public final void zzc(zzuh zzuhVar, zzud zzudVar) {
        File fileZzb;
        String str = String.format("{\n \"fid\": \"%s\",\n \"refreshToken\": \"%s\",\n \"temporaryToken\": \"%s\",\n \"temporaryTokenExpiryTimestamp\": \"%d\"\n}\n", zzuhVar.zzb().zza(), zzuhVar.zzc(), zzuhVar.zzd(), Long.valueOf(zzuhVar.zza()));
        synchronized (zza) {
            try {
                try {
                    fileZzb = zzb(zzudVar);
                    try {
                        Log.i("MLKitInstallationIdSaver", "Creating installation id: " + fileZzb.toString());
                        AtomicFile atomicFile = new AtomicFile(fileZzb);
                        FileOutputStream fileOutputStreamM27649f = atomicFile.m27649f();
                        try {
                            PrintWriter printWriter = new PrintWriter(fileOutputStreamM27649f);
                            printWriter.println(str);
                            printWriter.flush();
                            atomicFile.m27646b(fileOutputStreamM27649f);
                            Log.d("MLKitInstallationIdSaver", "Succeeded writing installation id: " + fileZzb.toString() + ":\n" + str);
                        } catch (Throwable th) {
                            atomicFile.m27645a(fileOutputStreamM27649f);
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        zzudVar.zzc(zzsi.FILE_WRITE_FAILED);
                        Log.e("MLKitInstallationIdSaver", "Error writing to installation id file " + String.valueOf(fileZzb), e);
                    }
                } catch (IOException e4) {
                    e = e4;
                    fileZzb = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
