package com.google.firebase.crashlytics.internal;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class DevelopmentPlatformProvider {

    /* JADX INFO: renamed from: a */
    private final Context f89107a;

    /* JADX INFO: renamed from: b */
    private DevelopmentPlatform f89108b = null;

    /* JADX INFO: loaded from: classes11.dex */
    private class DevelopmentPlatform {

        /* JADX INFO: renamed from: a */
        private final String f89109a;

        /* JADX INFO: renamed from: b */
        private final String f89110b;

        private DevelopmentPlatform() {
            int iM82767p = CommonUtils.m82767p(DevelopmentPlatformProvider.this.f89107a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iM82767p == 0) {
                if (!DevelopmentPlatformProvider.this.m82694c("flutter_assets/NOTICES.Z")) {
                    this.f89109a = null;
                    this.f89110b = null;
                    return;
                } else {
                    this.f89109a = "Flutter";
                    this.f89110b = null;
                    Logger.m82701f().m82708i("Development platform is: Flutter");
                    return;
                }
            }
            this.f89109a = "Unity";
            String string = DevelopmentPlatformProvider.this.f89107a.getResources().getString(iM82767p);
            this.f89110b = string;
            Logger.m82701f().m82708i("Unity Editor version is: " + string);
        }
    }

    public DevelopmentPlatformProvider(Context context) {
        this.f89107a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m82694c(String str) {
        if (this.f89107a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f89107a.getAssets().open(str);
            if (inputStreamOpen == null) {
                return true;
            }
            inputStreamOpen.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private DevelopmentPlatform m82695f() {
        if (this.f89108b == null) {
            this.f89108b = new DevelopmentPlatform();
        }
        return this.f89108b;
    }

    /* JADX INFO: renamed from: d */
    public String m82696d() {
        return m82695f().f89109a;
    }

    /* JADX INFO: renamed from: e */
    public String m82697e() {
        return m82695f().f89110b;
    }
}
