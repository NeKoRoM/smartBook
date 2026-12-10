package com.kursx.smartbook.store;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class StoreVideoFragment_MembersInjector implements MembersInjector<StoreVideoFragment> {
    /* JADX INFO: renamed from: a */
    public static void m109534a(StoreVideoFragment storeVideoFragment, Backends backends) {
        storeVideoFragment.backends = backends;
    }

    /* JADX INFO: renamed from: b */
    public static void m109535b(StoreVideoFragment storeVideoFragment, DeviceIds deviceIds) {
        storeVideoFragment.deviceIds = deviceIds;
    }

    /* JADX INFO: renamed from: c */
    public static void m109536c(StoreVideoFragment storeVideoFragment, DirectoriesManager directoriesManager) {
        storeVideoFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m109537d(StoreVideoFragment storeVideoFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        storeVideoFragment.remoteConfig = firebaseRemoteConfig;
    }
}
