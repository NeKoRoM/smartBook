package com.google.mlkit.common.sdkinternal.model;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzmu;
import com.google.android.gms.internal.mlkit_common.zzna;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.internal.mlkit_common.zzss;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.internal.model.ModelUtils;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
@KeepForSdk
public class RemoteModelFileManager {

    /* JADX INFO: renamed from: h */
    private static final GmsLogger f93418h = new GmsLogger("RemoteModelFileManager", "");

    /* JADX INFO: renamed from: a */
    private final MlKitContext f93419a;

    /* JADX INFO: renamed from: b */
    private final String f93420b;

    /* JADX INFO: renamed from: c */
    private final ModelType f93421c;

    /* JADX INFO: renamed from: d */
    private final ModelValidator f93422d;

    /* JADX INFO: renamed from: e */
    private final RemoteModelFileMover f93423e;

    /* JADX INFO: renamed from: f */
    private final SharedPrefManager f93424f;

    /* JADX INFO: renamed from: g */
    private final ModelFileHelper f93425g;

    public RemoteModelFileManager(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, ModelFileHelper modelFileHelper, RemoteModelFileMover remoteModelFileMover) {
        this.f93419a = mlKitContext;
        ModelType modelTypeM87727d = remoteModel.m87727d();
        this.f93421c = modelTypeM87727d;
        this.f93420b = modelTypeM87727d == ModelType.TRANSLATE ? remoteModel.mo87726c() : remoteModel.mo87728e();
        this.f93422d = modelValidator;
        this.f93424f = SharedPrefManager.m87776f(mlKitContext);
        this.f93425g = modelFileHelper;
        this.f93423e = remoteModelFileMover;
    }

    /* JADX INFO: renamed from: a */
    public File m87847a(boolean z2) {
        return this.f93425g.m87813f(this.f93420b, this.f93421c, z2);
    }

    /* JADX INFO: renamed from: b */
    public synchronized File m87848b(ParcelFileDescriptor parcelFileDescriptor, String str, RemoteModel remoteModel) {
        File file;
        MlKitException mlKitException;
        ModelValidator modelValidator;
        try {
            file = new File(this.f93425g.m87816i(this.f93420b, this.f93421c), "to_be_validated_model.tmp");
            ModelValidator.ValidationResult validationResultM87819a = null;
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i3 = autoCloseInputStream.read(bArr);
                            if (i3 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i3);
                            try {
                                autoCloseInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        autoCloseInputStream.close();
                        boolean zM87711b = ModelUtils.m87711b(file, str);
                        if (zM87711b && (modelValidator = this.f93422d) != null) {
                            validationResultM87819a = modelValidator.m87819a(file, remoteModel);
                            if (validationResultM87819a.m87820a().equals(ModelValidator.ValidationResult.ErrorCode.TFLITE_VERSION_INCOMPATIBLE)) {
                                String strM87739a = CommonUtils.m87739a(this.f93419a.m87754b());
                                this.f93424f.m87788m(remoteModel, str, strM87739a);
                                String strValueOf = String.valueOf(str);
                                GmsLogger gmsLogger = f93418h;
                                gmsLogger.m74616d("RemoteModelFileManager", "Model is not compatible. Model hash: ".concat(strValueOf));
                                gmsLogger.m74616d("RemoteModelFileManager", "The current app version is: ".concat(String.valueOf(strM87739a)));
                            }
                        }
                        if (zM87711b && (validationResultM87819a == null || validationResultM87819a.m87821b())) {
                        }
                        if (zM87711b) {
                            mlKitException = new MlKitException("Model is not compatible with TFLite run time", 100);
                        } else {
                            f93418h.m74616d("RemoteModelFileManager", "Hash does not match with expected: ".concat(String.valueOf(str)));
                            zzss.zzb("common").zzf(zzsk.zzg(), remoteModel, zzmu.MODEL_HASH_MISMATCH, true, this.f93421c, zzna.SUCCEEDED);
                            mlKitException = new MlKitException("Hash does not match with expected", 102);
                        }
                        if (file.delete()) {
                            throw mlKitException;
                        }
                        f93418h.m74616d("RemoteModelFileManager", "Failed to delete the temp file: ".concat(String.valueOf(file.getAbsolutePath())));
                        throw mlKitException;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    autoCloseInputStream.close();
                    throw th4;
                }
            } catch (IOException e3) {
                f93418h.m74618e("RemoteModelFileManager", "Failed to copy downloaded model file to private folder: ".concat(e3.toString()));
                return null;
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return this.f93423e.mo87714a(file);
    }
}
