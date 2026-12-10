package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class zza implements RemoteModelFileMover {

    /* JADX INFO: renamed from: c */
    private static final GmsLogger f93276c = new GmsLogger("CustomModelFileMover", "");

    /* JADX INFO: renamed from: a */
    private final String f93277a;

    /* JADX INFO: renamed from: b */
    private final ModelFileHelper f93278b;

    public zza(MlKitContext mlKitContext, String str) {
        this.f93277a = str;
        this.f93278b = new ModelFileHelper(mlKitContext);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m87713b(File file, File file2) {
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        if (file.renameTo(file2)) {
            f93276c.m74616d("CustomModelFileMover", String.format("Moved file from %s to %s successfully", absolutePath, absolutePath2));
            file2.setExecutable(false);
            file2.setWritable(false);
            return true;
        }
        GmsLogger gmsLogger = f93276c;
        gmsLogger.m74616d("CustomModelFileMover", String.format("Move file to %s failed, remove the temp file %s.", absolutePath2, absolutePath));
        if (!file.delete()) {
            gmsLogger.m74616d("CustomModelFileMover", "Failed to delete the temp file: ".concat(String.valueOf(absolutePath)));
        }
        return false;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
    /* JADX INFO: renamed from: a */
    public final File mo87714a(File file) throws MlKitException {
        File file2;
        ModelFileHelper modelFileHelper = this.f93278b;
        String str = this.f93277a;
        ModelType modelType = ModelType.CUSTOM;
        File fileM87812e = modelFileHelper.m87812e(str, modelType);
        File file3 = new File(new File(fileM87812e, String.valueOf(this.f93278b.m87811d(fileM87812e) + 1)), "model.tflite");
        File parentFile = file3.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            ((File) Preconditions.checkNotNull(parentFile)).mkdirs();
        }
        File file4 = null;
        if (!m87713b(file, file3)) {
            return null;
        }
        File fileM87814g = this.f93278b.m87814g(this.f93277a, modelType, "labels.txt");
        if (fileM87814g.exists()) {
            file2 = new File(parentFile, "labels.txt");
            if (!m87713b(fileM87814g, file2)) {
                return null;
            }
        } else {
            file2 = null;
        }
        File fileM87814g2 = this.f93278b.m87814g(this.f93277a, modelType, "manifest.json");
        if (fileM87814g2.exists()) {
            File file5 = new File(parentFile, "manifest.json");
            if (!m87713b(fileM87814g2, file5)) {
                return null;
            }
            file4 = file5;
        }
        return (file2 == null && file4 == null) ? file3 : parentFile;
    }
}
