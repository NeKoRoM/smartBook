package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.platforminfo.KotlinDetector;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m82298e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m82299f(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m82300g(Context context) {
        int i3 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (i3 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return (i3 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
        }
        return "auto";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ String m82301h(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m82302i(installerPackageName) : "";
    }

    /* JADX INFO: renamed from: i */
    private static String m82302i(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DefaultUserAgentPublisher.m86370b());
        arrayList.add(DefaultHeartBeatController.m85038g());
        arrayList.add(LibraryVersionComponent.m86378b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(LibraryVersionComponent.m86378b("fire-core", "21.0.0"));
        arrayList.add(LibraryVersionComponent.m86378b("device-name", m82302i(Build.PRODUCT)));
        arrayList.add(LibraryVersionComponent.m86378b("device-model", m82302i(Build.DEVICE)));
        arrayList.add(LibraryVersionComponent.m86378b("device-brand", m82302i(Build.BRAND)));
        arrayList.add(LibraryVersionComponent.m86379c("android-target-sdk", new LibraryVersionComponent.VersionExtractor() { // from class: com.google.firebase.c
            @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
            /* JADX INFO: renamed from: a */
            public final String mo82440a(Object obj) {
                return FirebaseCommonRegistrar.m82298e((Context) obj);
            }
        }));
        arrayList.add(LibraryVersionComponent.m86379c("android-min-sdk", new LibraryVersionComponent.VersionExtractor() { // from class: com.google.firebase.d
            @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
            /* JADX INFO: renamed from: a */
            public final String mo82440a(Object obj) {
                return FirebaseCommonRegistrar.m82299f((Context) obj);
            }
        }));
        arrayList.add(LibraryVersionComponent.m86379c("android-platform", new LibraryVersionComponent.VersionExtractor() { // from class: com.google.firebase.e
            @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
            /* JADX INFO: renamed from: a */
            public final String mo82440a(Object obj) {
                return FirebaseCommonRegistrar.m82300g((Context) obj);
            }
        }));
        arrayList.add(LibraryVersionComponent.m86379c("android-installer", new LibraryVersionComponent.VersionExtractor() { // from class: com.google.firebase.f
            @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
            /* JADX INFO: renamed from: a */
            public final String mo82440a(Object obj) {
                return FirebaseCommonRegistrar.m82301h((Context) obj);
            }
        }));
        String strM86375a = KotlinDetector.m86375a();
        if (strM86375a != null) {
            arrayList.add(LibraryVersionComponent.m86378b("kotlin", strM86375a));
        }
        return arrayList;
    }
}
