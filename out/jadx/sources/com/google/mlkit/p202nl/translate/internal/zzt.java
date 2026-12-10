package com.google.mlkit.p202nl.translate.internal;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_translate.zzce;
import com.google.android.gms.internal.mlkit_translate.zzcg;
import com.google.android.gms.internal.mlkit_translate.zzci;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.p202nl.translate.R;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
public final class zzt {

    /* JADX INFO: renamed from: b */
    private static final int f93626b = R.raw.f93514a;

    /* JADX INFO: renamed from: a */
    private final zzs f93627a;

    public zzt(zzs zzsVar) {
        this.f93627a = zzsVar;
    }

    /* JADX INFO: renamed from: b */
    private static final ModelInfo m87975b(String str, String str2, String str3) {
        int i3 = TranslateRemoteModel.f93517h;
        return new ModelInfo(TranslateRemoteModel.m87876g(str), Uri.parse(String.format(str3, "v5", "r29", str)), str2, ModelType.TRANSLATE);
    }

    /* JADX INFO: renamed from: a */
    public final List m87976a(Context context, TranslateRemoteModel translateRemoteModel) throws MlKitException {
        String strM87908b = zzac.m87908b(translateRemoteModel.m87877f());
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(f93626b);
            try {
                String next = new Scanner(inputStreamOpenRawResource).useDelimiter("\\A").next();
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
                try {
                    zzce zzceVarZzb = zzcg.zzb(next).zzb();
                    zzce zzceVarZzc = zzceVarZzb.zzc("PKG_HIGH");
                    zzce zzceVarZzc2 = zzceVarZzb.zzc("PKG_LOW");
                    if (!zzceVarZzc.zzg(strM87908b) && !zzceVarZzc2.zzg(strM87908b)) {
                        this.f93627a.m87969u();
                        throw new MlKitException("Could not locate the model metadata.", 13);
                    }
                    try {
                        String strZze = (zzceVarZzc.zzg(strM87908b) ? zzceVarZzc.zza(strM87908b) : zzceVarZzc2.zza(strM87908b)).zzb().zzd("HASH").zze();
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(m87975b(strM87908b, strZze, "https://redirector.gvt1.com/edgedl/translate/offline/%s/high/%s/%s.zip"));
                        arrayList.add(m87975b(strM87908b, strZze, "https://dl.google.com/translate/offline/%s/high/%s/%s.zip"));
                        return arrayList;
                    } catch (ClassCastException e3) {
                        e = e3;
                        this.f93627a.m87967s();
                        throw new MlKitException("Could not locate model's hash.", 13, e);
                    } catch (IllegalStateException e4) {
                        e = e4;
                        this.f93627a.m87967s();
                        throw new MlKitException("Could not locate model's hash.", 13, e);
                    } catch (NullPointerException e5) {
                        e = e5;
                        this.f93627a.m87967s();
                        throw new MlKitException("Could not locate model's hash.", 13, e);
                    }
                } catch (zzci e6) {
                    this.f93627a.m87968t();
                    throw new MlKitException("Translate metadata could not be parsed.", 13, e6);
                }
            } catch (Throwable th) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException e7) {
            this.f93627a.m87966r();
            throw new MlKitException("Translate metadata could not be located.", 13, e7);
        }
    }
}
