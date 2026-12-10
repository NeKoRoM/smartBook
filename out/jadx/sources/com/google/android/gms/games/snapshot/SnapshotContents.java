package com.google.android.gms.games.snapshot;

import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.drive.Contents;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface SnapshotContents extends Parcelable {
    @NonNull
    ParcelFileDescriptor getParcelFileDescriptor();

    boolean isClosed();

    boolean modifyBytes(int i3, @NonNull byte[] bArr, int i4, int i5);

    @NonNull
    byte[] readFully() throws IOException;

    boolean writeBytes(@NonNull byte[] bArr);

    @NonNull
    Contents zza();

    void zzb();
}
