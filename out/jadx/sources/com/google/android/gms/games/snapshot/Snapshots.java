package com.google.android.gms.games.snapshot;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.games.zzfp;

/* JADX INFO: loaded from: classes9.dex */
@zzfp
@Deprecated
public interface Snapshots {

    @zzfp
    public static final int DISPLAY_LIMIT_NONE = -1;

    @NonNull
    @zzfp
    public static final String EXTRA_SNAPSHOT_METADATA = "com.google.android.gms.games.SNAPSHOT_METADATA";

    @NonNull
    @zzfp
    public static final String EXTRA_SNAPSHOT_NEW = "com.google.android.gms.games.SNAPSHOT_NEW";

    @zzfp
    public static final int RESOLUTION_POLICY_HIGHEST_PROGRESS = 4;

    @zzfp
    public static final int RESOLUTION_POLICY_LAST_KNOWN_GOOD = 2;

    @zzfp
    public static final int RESOLUTION_POLICY_LONGEST_PLAYTIME = 1;

    @zzfp
    public static final int RESOLUTION_POLICY_MANUAL = -1;

    @zzfp
    public static final int RESOLUTION_POLICY_MOST_RECENTLY_MODIFIED = 3;

    /* JADX INFO: loaded from: classes5.dex */
    @zzfp
    @Deprecated
    public interface CommitSnapshotResult extends Result {
        @NonNull
        @zzfp
        SnapshotMetadata getSnapshotMetadata();
    }

    /* JADX INFO: loaded from: classes13.dex */
    @zzfp
    @Deprecated
    public interface DeleteSnapshotResult extends Result {
        @NonNull
        @zzfp
        String getSnapshotId();
    }

    /* JADX INFO: loaded from: classes4.dex */
    @zzfp
    @Deprecated
    public interface LoadSnapshotsResult extends Result, Releasable {
        @NonNull
        @zzfp
        SnapshotMetadataBuffer getSnapshots();
    }

    /* JADX INFO: loaded from: classes12.dex */
    @zzfp
    @Deprecated
    public interface OpenSnapshotResult extends Result {
        @NonNull
        @zzfp
        String getConflictId();

        @NonNull
        @zzfp
        Snapshot getConflictingSnapshot();

        @NonNull
        @zzfp
        SnapshotContents getResolutionSnapshotContents();

        @NonNull
        @zzfp
        Snapshot getSnapshot();
    }

    @NonNull
    @zzfp
    PendingResult<CommitSnapshotResult> commitAndClose(@NonNull GoogleApiClient googleApiClient, @NonNull Snapshot snapshot, @NonNull SnapshotMetadataChange snapshotMetadataChange);

    @NonNull
    @zzfp
    PendingResult<DeleteSnapshotResult> delete(@NonNull GoogleApiClient googleApiClient, @NonNull SnapshotMetadata snapshotMetadata);

    @zzfp
    void discardAndClose(@NonNull GoogleApiClient googleApiClient, @NonNull Snapshot snapshot);

    @zzfp
    int getMaxCoverImageSize(@NonNull GoogleApiClient googleApiClient);

    @zzfp
    int getMaxDataSize(@NonNull GoogleApiClient googleApiClient);

    @NonNull
    @zzfp
    Intent getSelectSnapshotIntent(@NonNull GoogleApiClient googleApiClient, @NonNull String str, boolean z2, boolean z3, int i3);

    @NonNull
    @zzfp
    SnapshotMetadata getSnapshotFromBundle(@NonNull Bundle bundle);

    @NonNull
    @zzfp
    PendingResult<LoadSnapshotsResult> load(@NonNull GoogleApiClient googleApiClient, boolean z2);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> open(@NonNull GoogleApiClient googleApiClient, @NonNull SnapshotMetadata snapshotMetadata);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> open(@NonNull GoogleApiClient googleApiClient, @NonNull SnapshotMetadata snapshotMetadata, int i3);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> open(@NonNull GoogleApiClient googleApiClient, @NonNull String str, boolean z2);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> open(@NonNull GoogleApiClient googleApiClient, @NonNull String str, boolean z2, int i3);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> resolveConflict(@NonNull GoogleApiClient googleApiClient, @NonNull String str, @NonNull Snapshot snapshot);

    @NonNull
    @zzfp
    PendingResult<OpenSnapshotResult> resolveConflict(@NonNull GoogleApiClient googleApiClient, @NonNull String str, @NonNull String str2, @NonNull SnapshotMetadataChange snapshotMetadataChange, @NonNull SnapshotContents snapshotContents);
}
