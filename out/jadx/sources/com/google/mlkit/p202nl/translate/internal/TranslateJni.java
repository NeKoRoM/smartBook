package com.google.mlkit.p202nl.translate.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelResource;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class TranslateJni extends ModelResource {

    /* JADX INFO: renamed from: j */
    private static boolean f93526j;

    /* JADX INFO: renamed from: d */
    private final zzae f93527d;

    /* JADX INFO: renamed from: e */
    private final zzs f93528e;

    /* JADX INFO: renamed from: f */
    private final ModelFileHelper f93529f;

    /* JADX INFO: renamed from: g */
    private final String f93530g;

    /* JADX INFO: renamed from: h */
    private final String f93531h;

    /* JADX INFO: renamed from: i */
    private long f93532i;

    public TranslateJni(zzae zzaeVar, zzs zzsVar, ModelFileHelper modelFileHelper, String str, String str2) {
        this.f93527d = zzaeVar;
        this.f93528e = zzsVar;
        this.f93529f = modelFileHelper;
        this.f93530g = str;
        this.f93531h = str2;
    }

    /* JADX INFO: renamed from: l */
    public static void m87892l() throws MlKitException {
        if (f93526j) {
            return;
        }
        try {
            System.loadLibrary("translate_jni");
            f93526j = true;
        } catch (UnsatisfiedLinkError e3) {
            throw new MlKitException("Couldn't load translate native code library.", 12, e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private final File m87893m(String str) {
        return this.f93529f.m87813f(str, ModelType.TRANSLATE, false);
    }

    private native void nativeDestroy(long j3);

    private native long nativeInit(String str, String str2, String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) throws zzk;

    @UsedByNative("translate_jni.cc")
    private static Exception newLoadingException(int i3) {
        return new zzk(i3, null);
    }

    @UsedByNative("translate_jni.cc")
    private static Exception newTranslateException(int i3) {
        return new zzm(i3, null);
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    /* JADX INFO: renamed from: c */
    public final void mo87764c() throws Exception {
        zzt zztVarZzj;
        String str;
        Exception exc;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Preconditions.checkState(this.f93532i == 0);
            m87892l();
            String str2 = this.f93530g;
            String str3 = this.f93531h;
            int i3 = zzac.f93558b;
            if (str2.equals(str3)) {
                zztVarZzj = zzt.zzi(str2);
            } else {
                zztVarZzj = (str2.equals("en") || str3.equals("en")) ? zzt.zzj(str2, str3) : zzt.zzk(str2, "en", str3);
            }
            zzn zznVar = null;
            if (zztVarZzj.size() < 2) {
                exc = null;
            } else {
                String absolutePath = m87893m(zzac.m87909c((String) zztVarZzj.get(0), (String) zztVarZzj.get(1))).getAbsolutePath();
                zzo zzoVar = new zzo(this, zznVar);
                zzoVar.m87944a(absolutePath, (String) zztVarZzj.get(0), (String) zztVarZzj.get(1));
                zzo zzoVar2 = new zzo(this, zznVar);
                if (zztVarZzj.size() > 2) {
                    String absolutePath2 = m87893m(zzac.m87909c((String) zztVarZzj.get(1), (String) zztVarZzj.get(2))).getAbsolutePath();
                    zzoVar2.m87944a(absolutePath2, (String) zztVarZzj.get(1), (String) zztVarZzj.get(2));
                    str = absolutePath2;
                } else {
                    str = null;
                }
                try {
                    exc = null;
                    long jNativeInit = nativeInit(this.f93530g, this.f93531h, absolutePath, str, zzoVar.f93617a, zzoVar2.f93617a, zzoVar.f93618b, zzoVar2.f93618b, zzoVar.f93619c, zzoVar2.f93619c);
                    this.f93532i = jNativeInit;
                    Preconditions.checkState(jNativeInit != 0);
                } catch (zzk e3) {
                    if (e3.m87941a() != 1 && e3.m87941a() != 8) {
                        throw new MlKitException("Error loading translation model", 2, e3);
                    }
                    throw new MlKitException("Translation model files not found. Make sure to call downloadModelIfNeeded and if that fails, delete the models and retry.", 5, e3);
                }
            }
            this.f93528e.m87965q(jElapsedRealtime, exc);
        } catch (Exception e4) {
            this.f93528e.m87965q(jElapsedRealtime, e4);
            throw e4;
        }
    }

    @Override // com.google.mlkit.common.sdkinternal.ModelResource
    /* JADX INFO: renamed from: e */
    public final void mo87766e() {
        long j3 = this.f93532i;
        if (j3 == 0) {
            return;
        }
        nativeDestroy(j3);
        this.f93532i = 0L;
    }

    /* JADX INFO: renamed from: k */
    public final String m87894k(String str) throws MlKitException {
        if (this.f93530g.equals(this.f93531h)) {
            return str;
        }
        try {
            long j3 = this.f93532i;
            Charset charset = StandardCharsets.UTF_8;
            return new String(nativeTranslate(j3, str.getBytes(charset)), charset);
        } catch (zzm e3) {
            throw new MlKitException("Error translating", 2, e3);
        }
    }

    @NonNull
    @VisibleForTesting
    public native byte[] nativeTranslate(long j3, @NonNull byte[] bArr) throws zzm;
}
