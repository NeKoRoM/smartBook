package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.DriveFile;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
@SafeParcelable.Class(creator = "SafeBrowsingDataCreator")
@SafeParcelable.Reserved({1})
public class SafeBrowsingData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SafeBrowsingData> CREATOR = new zzj();
    private static final String zza = "SafeBrowsingData";

    @Nullable
    @SafeParcelable.Field(getter = "getMetadata", m74627id = 2)
    private String zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getListsDataHolder", m74627id = 3)
    private DataHolder zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getFileDescriptor", m74627id = 4)
    private ParcelFileDescriptor zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getLastUpdateTimeMs", m74627id = 5)
    private long zze;

    @Nullable
    @SafeParcelable.Field(getter = "getState", m74627id = 6)
    private byte[] zzf;
    private byte[] zzg;
    private File zzh;

    public SafeBrowsingData() {
        this(null, null, null, 0L, null);
    }

    public SafeBrowsingData(long j3, @NonNull byte[] bArr) {
        this(null, null, null, j3, bArr);
    }

    public SafeBrowsingData(@NonNull String str) {
        this(str, null, null, 0L, null);
    }

    public SafeBrowsingData(@NonNull String str, @NonNull DataHolder dataHolder) {
        this(str, dataHolder, null, 0L, null);
    }

    @SafeParcelable.Constructor
    public SafeBrowsingData(@Nullable @SafeParcelable.Param(m74628id = 2) String str, @Nullable @SafeParcelable.Param(m74628id = 3) DataHolder dataHolder, @Nullable @SafeParcelable.Param(m74628id = 4) ParcelFileDescriptor parcelFileDescriptor, @Nullable @SafeParcelable.Param(m74628id = 5) long j3, @Nullable @SafeParcelable.Param(m74628id = 6) byte[] bArr) {
        this.zzb = str;
        this.zzc = dataHolder;
        this.zzd = parcelFileDescriptor;
        this.zze = j3;
        this.zzf = bArr;
    }

    private static final void zza(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    @Nullable
    public ParcelFileDescriptor getFileDescriptor() {
        return this.zzd;
    }

    public long getLastUpdateTimeMs() {
        return this.zze;
    }

    @Nullable
    public DataHolder getListsDataHolder() {
        return this.zzc;
    }

    @Nullable
    public String getMetadata() {
        return this.zzb;
    }

    @Nullable
    public byte[] getSerializedLists() {
        ParcelFileDescriptor parcelFileDescriptor = this.zzd;
        if (parcelFileDescriptor == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
        try {
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.read(bArr);
            return bArr;
        } catch (IOException unused) {
            return null;
        } finally {
            zza(dataInputStream);
            this.zzd = null;
        }
    }

    @Nullable
    public byte[] getState() {
        return this.zzf;
    }

    public void setSerializedLists(@NonNull byte[] bArr) {
        this.zzg = bArr;
    }

    public void setTempDir(@NonNull File file) {
        if (file != null) {
            this.zzh = file;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i3) throws Throwable {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        File file = null;
        if (this.zzd != null || this.zzg == null) {
            zzj.zza(this, parcel, i3);
        } else {
            File file2 = this.zzh;
            if (file2 == null) {
                fileOutputStream = null;
            } else {
                try {
                    fileCreateTempFile = File.createTempFile("xlb", ".tmp", file2);
                    try {
                        fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        this.zzd = ParcelFileDescriptor.open(fileCreateTempFile, DriveFile.MODE_READ_ONLY);
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                    } catch (IOException unused) {
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        file = fileCreateTempFile;
                        if (file != null) {
                            file.delete();
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    fileCreateTempFile = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (fileOutputStream != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                try {
                    dataOutputStream.writeInt(this.zzg.length);
                    dataOutputStream.write(this.zzg);
                    zza(dataOutputStream);
                    zzj.zza(this, parcel, i3 | 1);
                } catch (IOException unused3) {
                    zza(dataOutputStream);
                    zzj.zza(this, parcel, i3);
                } catch (Throwable th3) {
                    zza(dataOutputStream);
                    throw th3;
                }
            } else {
                zzj.zza(this, parcel, i3);
            }
        }
        this.zzd = null;
    }
}
