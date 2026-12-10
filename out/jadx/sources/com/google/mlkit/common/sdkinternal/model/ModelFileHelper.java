package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.json.C14244x8;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class ModelFileHelper {

    /* JADX INFO: renamed from: b */
    private static final GmsLogger f93387b = new GmsLogger("ModelFileHelper", "");

    /* JADX INFO: renamed from: c */
    public static final String f93388c = String.format("com.google.mlkit.%s.models", "translate");

    /* JADX INFO: renamed from: d */
    public static final String f93389d = String.format("com.google.mlkit.%s.models", "custom");

    /* JADX INFO: renamed from: e */
    static final String f93390e = String.format("com.google.mlkit.%s.models", "base");

    /* JADX INFO: renamed from: a */
    private final MlKitContext f93391a;

    public ModelFileHelper(MlKitContext mlKitContext) {
        this.f93391a = mlKitContext;
    }

    /* JADX INFO: renamed from: k */
    private final File m87807k(String str, ModelType modelType, boolean z2) throws MlKitException {
        File fileM87813f = m87813f(str, modelType, z2);
        if (!fileM87813f.exists()) {
            f93387b.m74616d("ModelFileHelper", "model folder does not exist, creating one: ".concat(String.valueOf(fileM87813f.getAbsolutePath())));
            if (!fileM87813f.mkdirs()) {
                throw new MlKitException("Failed to create model folder: ".concat(String.valueOf(fileM87813f)), 13);
            }
        } else if (!fileM87813f.isDirectory()) {
            throw new MlKitException("Can not create model folder, since an existing file has the same name: ".concat(String.valueOf(fileM87813f)), 6);
        }
        return fileM87813f;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m87808a(ModelType modelType, String str) {
        m87809b(m87813f(str, modelType, false));
        m87809b(m87813f(str, modelType, true));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0032 A[RETURN] */
    /* JADX INFO: renamed from: b */
    public boolean m87809b(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            boolean z2 = true;
            for (File file2 : (File[]) Preconditions.checkNotNull(file.listFiles())) {
                z2 = z2 && m87809b(file2);
            }
            if (z2) {
                if (file.delete()) {
                    return true;
                }
            }
        } else if (file.delete()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m87810c(String str, ModelType modelType) throws MlKitException {
        File fileM87807k = m87807k(str, modelType, true);
        if (m87809b(fileM87807k)) {
            return;
        }
        f93387b.m74618e("ModelFileHelper", "Failed to delete the temp labels file directory: ".concat(String.valueOf(fileM87807k != null ? fileM87807k.getAbsolutePath() : null)));
    }

    /* JADX INFO: renamed from: d */
    public int m87811d(File file) {
        File[] fileArrListFiles = file.listFiles();
        int iMax = -1;
        if (fileArrListFiles != null && (fileArrListFiles.length) != 0) {
            for (File file2 : fileArrListFiles) {
                try {
                    iMax = Math.max(iMax, Integer.parseInt(file2.getName()));
                } catch (NumberFormatException unused) {
                    f93387b.m74616d("ModelFileHelper", "Contains non-integer file name ".concat(String.valueOf(file2.getName())));
                }
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: e */
    public File m87812e(String str, ModelType modelType) {
        return m87807k(str, modelType, false);
    }

    /* JADX INFO: renamed from: f */
    public File m87813f(String str, ModelType modelType, boolean z2) {
        String str2;
        ModelType modelType2 = ModelType.UNKNOWN;
        int iOrdinal = modelType.ordinal();
        if (iOrdinal == 1) {
            str2 = f93390e;
        } else if (iOrdinal == 2) {
            str2 = f93388c;
        } else {
            if (iOrdinal != 4) {
                throw new IllegalArgumentException("Unknown model type " + modelType.name() + ". Cannot find a dir to store the downloaded model.");
            }
            str2 = f93389d;
        }
        File file = new File(this.f93391a.m87754b().getNoBackupFilesDir(), str2);
        if (z2) {
            file = new File(file, C14244x8.f104551D);
        }
        return new File(file, str);
    }

    /* JADX INFO: renamed from: g */
    public File m87814g(String str, ModelType modelType, String str2) throws MlKitException {
        File fileM87807k = m87807k(str, modelType, true);
        if (fileM87807k.exists() && fileM87807k.isFile() && !fileM87807k.delete()) {
            throw new MlKitException("Failed to delete the temp labels file: ".concat(String.valueOf(fileM87807k.getAbsolutePath())), 13);
        }
        if (!fileM87807k.exists()) {
            f93387b.m74616d("ModelFileHelper", "Temp labels folder does not exist, creating one: ".concat(String.valueOf(fileM87807k.getAbsolutePath())));
            if (!fileM87807k.mkdirs()) {
                throw new MlKitException("Failed to create a directory to hold the AutoML model's labels file.", 13);
            }
        }
        return new File(fileM87807k, str2);
    }

    /* JADX INFO: renamed from: h */
    public boolean m87815h(String str, ModelType modelType) {
        String strM87817j;
        if (modelType == ModelType.UNKNOWN || (strM87817j = m87817j(str, modelType)) == null) {
            return false;
        }
        File file = new File(strM87817j);
        if (!file.exists()) {
            return false;
        }
        File file2 = new File(file, "model.tflite");
        f93387b.m74620i("ModelFileHelper", "Model file path: ".concat(String.valueOf(file2.getAbsolutePath())));
        return file2.exists();
    }

    /* JADX INFO: renamed from: i */
    public final File m87816i(String str, ModelType modelType) {
        return m87807k(str, modelType, true);
    }

    /* JADX INFO: renamed from: j */
    public final String m87817j(String str, ModelType modelType) {
        File fileM87812e = m87812e(str, modelType);
        int iM87811d = m87811d(fileM87812e);
        if (iM87811d == -1) {
            return null;
        }
        return fileM87812e.getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iM87811d;
    }
}
