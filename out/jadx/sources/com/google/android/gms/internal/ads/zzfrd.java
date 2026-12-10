package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class zzfrd {
    private final zzayb zza;
    private final File zzb;
    private final File zzc;
    private final File zzd;
    private byte[] zze;

    public zzfrd(@NonNull zzayb zzaybVar, @NonNull File file, @NonNull File file2, @NonNull File file3) {
        this.zza = zzaybVar;
        this.zzb = file;
        this.zzc = file3;
        this.zzd = file2;
    }

    public final zzayb zza() {
        return this.zza;
    }

    public final File zzb() {
        return this.zzc;
    }

    public final File zzc() {
        return this.zzb;
    }

    public final boolean zzd(long j3) {
        return this.zza.zzb() - (System.currentTimeMillis() / 1000) < 3600;
    }

    public final byte[] zze() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrZzA;
        FileInputStream fileInputStream2 = null;
        if (this.zze == null) {
            try {
                fileInputStream = new FileInputStream(this.zzd);
                try {
                    ArrayList arrayList = new ArrayList();
                    int iMin = 256;
                    while (true) {
                        byte[] bArr = new byte[iMin];
                        int i3 = 0;
                        while (i3 < iMin) {
                            int i4 = fileInputStream.read(bArr, i3, iMin - i3);
                            if (i4 == -1) {
                                break;
                            }
                            i3 += i4;
                        }
                        zzgxp zzgxpVarZzv = i3 == 0 ? null : zzgxp.zzv(bArr, 0, i3);
                        if (zzgxpVarZzv == null) {
                            break;
                        }
                        arrayList.add(zzgxpVarZzv);
                        iMin = Math.min(iMin + iMin, Segment.SIZE);
                    }
                    bArrZzA = zzgxp.zzu(arrayList).zzA();
                    IOUtils.closeQuietly(fileInputStream);
                } catch (IOException unused) {
                    IOUtils.closeQuietly(fileInputStream);
                    bArrZzA = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    IOUtils.closeQuietly(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.zze = bArrZzA;
        }
        byte[] bArr2 = this.zze;
        if (bArr2 == null) {
            return null;
        }
        return Arrays.copyOf(bArr2, bArr2.length);
    }
}
