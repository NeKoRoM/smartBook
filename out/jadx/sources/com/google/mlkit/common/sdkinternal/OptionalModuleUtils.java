package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzah;
import com.google.android.gms.internal.mlkit_common.zzai;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Tasks;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
@KeepForSdk
public class OptionalModuleUtils {

    /* JADX INFO: renamed from: A */
    private static final zzai f93340A;

    /* JADX INFO: renamed from: B */
    private static final zzai f93341B;

    /* JADX INFO: renamed from: a */
    public static final Feature[] f93342a = new Feature[0];

    /* JADX INFO: renamed from: b */
    public static final Feature f93343b;

    /* JADX INFO: renamed from: c */
    public static final Feature f93344c;

    /* JADX INFO: renamed from: d */
    public static final Feature f93345d;

    /* JADX INFO: renamed from: e */
    public static final Feature f93346e;

    /* JADX INFO: renamed from: f */
    public static final Feature f93347f;

    /* JADX INFO: renamed from: g */
    public static final Feature f93348g;

    /* JADX INFO: renamed from: h */
    public static final Feature f93349h;

    /* JADX INFO: renamed from: i */
    public static final Feature f93350i;

    /* JADX INFO: renamed from: j */
    public static final Feature f93351j;

    /* JADX INFO: renamed from: k */
    public static final Feature f93352k;

    /* JADX INFO: renamed from: l */
    public static final Feature f93353l;

    /* JADX INFO: renamed from: m */
    public static final Feature f93354m;

    /* JADX INFO: renamed from: n */
    public static final Feature f93355n;

    /* JADX INFO: renamed from: o */
    public static final Feature f93356o;

    /* JADX INFO: renamed from: p */
    public static final Feature f93357p;

    /* JADX INFO: renamed from: q */
    public static final Feature f93358q;

    /* JADX INFO: renamed from: r */
    public static final Feature f93359r;

    /* JADX INFO: renamed from: s */
    public static final Feature f93360s;

    /* JADX INFO: renamed from: t */
    public static final Feature f93361t;

    /* JADX INFO: renamed from: u */
    public static final Feature f93362u;

    /* JADX INFO: renamed from: v */
    public static final Feature f93363v;

    /* JADX INFO: renamed from: w */
    public static final Feature f93364w;

    /* JADX INFO: renamed from: x */
    public static final Feature f93365x;

    /* JADX INFO: renamed from: y */
    public static final Feature f93366y;

    /* JADX INFO: renamed from: z */
    public static final Feature f93367z;

    static {
        Feature feature = new Feature("vision.barcode", 1L);
        f93343b = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1L);
        f93344c = feature2;
        Feature feature3 = new Feature("vision.face", 1L);
        f93345d = feature3;
        Feature feature4 = new Feature("vision.ica", 1L);
        f93346e = feature4;
        Feature feature5 = new Feature("vision.ocr", 1L);
        f93347f = feature5;
        f93348g = new Feature("mlkit.ocr.chinese", 1L);
        f93349h = new Feature("mlkit.ocr.common", 1L);
        f93350i = new Feature("mlkit.ocr.devanagari", 1L);
        f93351j = new Feature("mlkit.ocr.japanese", 1L);
        f93352k = new Feature("mlkit.ocr.korean", 1L);
        Feature feature6 = new Feature("mlkit.langid", 1L);
        f93353l = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1L);
        f93354m = feature7;
        Feature feature8 = new Feature("tflite_dynamite", 1L);
        f93355n = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1L);
        f93356o = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1L);
        f93357p = feature10;
        f93358q = new Feature("mlkit.image.caption", 1L);
        f93359r = new Feature("mlkit.docscan.detect", 1L);
        f93360s = new Feature("mlkit.docscan.crop", 1L);
        f93361t = new Feature("mlkit.docscan.enhance", 1L);
        f93362u = new Feature("mlkit.docscan.ui", 1L);
        f93363v = new Feature("mlkit.docscan.stain", 1L);
        f93364w = new Feature("mlkit.docscan.shadow", 1L);
        f93365x = new Feature("mlkit.quality.aesthetic", 1L);
        f93366y = new Feature("mlkit.quality.technical", 1L);
        f93367z = new Feature("mlkit.segmentation.subject", 1L);
        zzah zzahVar = new zzah();
        zzahVar.zza("barcode", feature);
        zzahVar.zza("custom_ica", feature2);
        zzahVar.zza("face", feature3);
        zzahVar.zza("ica", feature4);
        zzahVar.zza("ocr", feature5);
        zzahVar.zza("langid", feature6);
        zzahVar.zza("nlclassifier", feature7);
        zzahVar.zza("tflite_dynamite", feature8);
        zzahVar.zza("barcode_ui", feature9);
        zzahVar.zza("smart_reply", feature10);
        f93340A = zzahVar.zzb();
        zzah zzahVar2 = new zzah();
        zzahVar2.zza("com.google.android.gms.vision.barcode", feature);
        zzahVar2.zza("com.google.android.gms.vision.custom.ica", feature2);
        zzahVar2.zza("com.google.android.gms.vision.face", feature3);
        zzahVar2.zza("com.google.android.gms.vision.ica", feature4);
        zzahVar2.zza("com.google.android.gms.vision.ocr", feature5);
        zzahVar2.zza("com.google.android.gms.mlkit.langid", feature6);
        zzahVar2.zza("com.google.android.gms.mlkit.nlclassifier", feature7);
        zzahVar2.zza("com.google.android.gms.tflite_dynamite", feature8);
        zzahVar2.zza("com.google.android.gms.mlkit_smartreply", feature10);
        f93341B = zzahVar2.zzb();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m87771a(Context context, List list) throws Throwable {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            return m87772b(context, m87775e(f93341B, list));
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, (String) it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m87772b(Context context, final Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) Tasks.await(ModuleInstall.getClient(context).areModulesAvailable(new OptionalModuleApi() { // from class: com.google.mlkit.common.sdkinternal.zzq
                @Override // com.google.android.gms.common.api.OptionalModuleApi
                public final Feature[] getOptionalFeatures() {
                    Feature[] featureArr2 = OptionalModuleUtils.f93342a;
                    return featureArr;
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.google.mlkit.common.sdkinternal.zzr
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).areModulesAvailable();
        } catch (InterruptedException | ExecutionException e3) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m87773c(Context context, List list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            m87774d(context, m87775e(f93340A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(StringUtils.COMMA, list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: d */
    public static void m87774d(Context context, final Feature[] featureArr) {
        ModuleInstall.getClient(context).installModules(ModuleInstallRequest.newBuilder().addApi(new OptionalModuleApi() { // from class: com.google.mlkit.common.sdkinternal.zzo
            @Override // com.google.android.gms.common.api.OptionalModuleApi
            public final Feature[] getOptionalFeatures() {
                Feature[] featureArr2 = OptionalModuleUtils.f93342a;
                return featureArr;
            }
        }).build()).addOnFailureListener(new OnFailureListener() { // from class: com.google.mlkit.common.sdkinternal.zzp
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private static Feature[] m87775e(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            featureArr[i3] = (Feature) Preconditions.checkNotNull((Feature) map.get(list.get(i3)));
        }
        return featureArr;
    }
}
