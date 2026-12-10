package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CachedSettingsIo {

    /* JADX INFO: renamed from: a */
    private final File f89874a;

    public CachedSettingsIo(FileStore fileStore) {
        this.f89874a = fileStore.m83593g("com.crashlytics.settings.json");
    }

    /* JADX INFO: renamed from: a */
    private File m83626a() {
        return this.f89874a;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m83627b() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        Logger.m82701f().m82702b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileM83626a = m83626a();
                if (fileM83626a.exists()) {
                    fileInputStream = new FileInputStream(fileM83626a);
                    try {
                        jSONObject = new JSONObject(CommonUtils.m82751A(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e3) {
                        e = e3;
                        Logger.m82701f().m82705e("Failed to fetch cached settings", e);
                        CommonUtils.m82757f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    Logger.m82701f().m82708i("Settings file does not exist.");
                    jSONObject = null;
                }
                CommonUtils.m82757f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m82757f(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.m82757f(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m83628c(long j3, JSONObject jSONObject) throws Throwable {
        Logger.m82701f().m82708i("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter = null;
            try {
                try {
                    jSONObject.put("expires_at", j3);
                    FileWriter fileWriter2 = new FileWriter(m83626a());
                    try {
                        fileWriter2.write(jSONObject.toString());
                        fileWriter2.flush();
                        CommonUtils.m82757f(fileWriter2, "Failed to close settings writer.");
                    } catch (Exception e3) {
                        e = e3;
                        fileWriter = fileWriter2;
                        Logger.m82701f().m82705e("Failed to cache settings", e);
                        CommonUtils.m82757f(fileWriter, "Failed to close settings writer.");
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        CommonUtils.m82757f(fileWriter, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
    }
}
