package com.google.mlkit.p202nl.translate.internal;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.LegacyModelMigrator;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends LegacyModelMigrator {
    public zzp(Context context, ModelFileHelper modelFileHelper) {
        super(context, modelFileHelper);
    }

    /* JADX INFO: renamed from: j */
    private final void m87945j(File file) {
        String name = file.getName();
        try {
            if (zzac.m87910d(name).length == 2 && file.isDirectory()) {
                try {
                    File fileM87812e = this.f93383a.m87812e(name, ModelType.TRANSLATE);
                    zzt zztVarM87907a = zzac.m87907a(name);
                    int size = zztVarM87907a.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        String str = (String) zztVarM87907a.get(i3);
                        LegacyModelMigrator.m87800g(new File(file, str), new File(fileM87812e, str));
                    }
                    LegacyModelMigrator.m87798a(file);
                } catch (MlKitException e3) {
                    Log.e("TranslateMigrator", "Error creating model directory for ".concat(String.valueOf(name)), e3);
                }
            }
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.mlkit.common.sdkinternal.model.LegacyModelMigrator
    /* JADX INFO: renamed from: b */
    protected final String mo87801b() {
        return "com.google.firebase.ml.translate.models";
    }

    @Override // com.google.mlkit.common.sdkinternal.model.LegacyModelMigrator
    /* JADX INFO: renamed from: f */
    protected final void mo87804f(File file) {
        File[] fileArrListFiles;
        if (LegacyModelMigrator.m87799e(file.getName()) && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m87945j(file2);
            }
            LegacyModelMigrator.m87798a(file);
        }
    }
}
