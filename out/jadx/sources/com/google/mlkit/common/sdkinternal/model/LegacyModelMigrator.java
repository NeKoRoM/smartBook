package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@KeepForSdk
public abstract class LegacyModelMigrator {

    /* JADX INFO: renamed from: a */
    protected final ModelFileHelper f93383a;

    /* JADX INFO: renamed from: c */
    private final Context f93385c;

    /* JADX INFO: renamed from: b */
    private final TaskCompletionSource f93384b = new TaskCompletionSource();

    /* JADX INFO: renamed from: d */
    private final Executor f93386d = MLTaskExecutor.m87743f();

    protected LegacyModelMigrator(Context context, ModelFileHelper modelFileHelper) {
        this.f93385c = context;
        this.f93383a = modelFileHelper;
    }

    /* JADX INFO: renamed from: a */
    protected static void m87798a(File file) {
        File[] fileArrListFiles = file.listFiles();
        if ((fileArrListFiles == null || fileArrListFiles.length == 0) && !file.delete()) {
            Log.e("MlKitLegacyMigration", "Error deleting model directory ".concat(String.valueOf(file)));
        }
    }

    /* JADX INFO: renamed from: e */
    protected static boolean m87799e(String str) {
        String[] strArrSplit = str.split("\\+", -1);
        if (strArrSplit.length != 2) {
            return false;
        }
        try {
            Base64Utils.decodeUrlSafeNoPadding(strArrSplit[0]);
            Base64Utils.decodeUrlSafeNoPadding(strArrSplit[1]);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m87800g(File file, File file2) {
        if (file.exists()) {
            if (!file2.exists() && !file.renameTo(file2)) {
                Log.e("MlKitLegacyMigration", "Error moving model file " + String.valueOf(file) + " to " + String.valueOf(file2));
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            Log.e("MlKitLegacyMigration", "Error deleting model file ".concat(String.valueOf(file)));
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract String mo87801b();

    /* JADX INFO: renamed from: c */
    public File m87802c() {
        Context context = this.f93385c;
        return new File(context.getNoBackupFilesDir(), mo87801b());
    }

    /* JADX INFO: renamed from: d */
    public Task m87803d() {
        return this.f93384b.getTask();
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo87804f(File file);

    /* JADX INFO: renamed from: h */
    public void m87805h() {
        this.f93386d.execute(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.model.zza
            @Override // java.lang.Runnable
            public final void run() {
                this.f93428b.m87806i();
            }
        });
    }

    /* JADX INFO: renamed from: i */
    final /* synthetic */ void m87806i() {
        File fileM87802c = m87802c();
        File[] fileArrListFiles = fileM87802c.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                mo87804f(file);
            }
            m87798a(fileM87802c);
        }
        this.f93384b.setResult(null);
    }
}
