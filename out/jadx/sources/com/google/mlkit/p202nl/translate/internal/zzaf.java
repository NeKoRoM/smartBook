package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaf implements RemoteModelFileMover {

    /* JADX INFO: renamed from: c */
    private static final GmsLogger f93564c = new GmsLogger("TranslateModelMover", "");

    /* JADX INFO: renamed from: a */
    private final MlKitContext f93565a;

    /* JADX INFO: renamed from: b */
    private final String f93566b;

    zzaf(MlKitContext mlKitContext, String str) {
        this.f93565a = mlKitContext;
        this.f93566b = str;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
    /* JADX INFO: renamed from: a */
    public final File mo87714a(File file) {
        File fileM87919b = m87919b();
        if (file.renameTo(fileM87919b)) {
            f93564c.m74616d("TranslateModelMover", "Rename to serving model successfully");
            fileM87919b.setExecutable(false);
            fileM87919b.setWritable(false);
            return fileM87919b;
        }
        GmsLogger gmsLogger = f93564c;
        gmsLogger.m74616d("TranslateModelMover", "Rename to serving model failed, remove the temp file.");
        if (file.delete()) {
            return null;
        }
        gmsLogger.m74616d("TranslateModelMover", "Failed to delete the temp file: ".concat(String.valueOf(file.getAbsolutePath())));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final File m87919b() {
        ModelFileHelper modelFileHelper = new ModelFileHelper(this.f93565a);
        File fileM87812e = modelFileHelper.m87812e(this.f93566b, ModelType.TRANSLATE);
        return new File(fileM87812e, String.valueOf(modelFileHelper.m87811d(fileM87812e) + 1));
    }
}
