package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ActivityCompat extends ContextCompat {

    /* JADX INFO: renamed from: a */
    private static PermissionCompatDelegate f35103a;

    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26355a(Activity activity) {
            activity.finishAfterTransition();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26356b(Activity activity) {
            activity.postponeEnterTransition();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m26357c(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m26358d(Activity activity, android.app.SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m26359e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api22Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Uri m26360a(Activity activity) {
            return activity.getReferrer();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api23Impl {
        /* JADX INFO: Access modifiers changed from: package-private */
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m26361a(Object obj) {
            ((android.app.SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26362b(Activity activity, String[] strArr, int i3) {
            activity.requestPermissions(strArr, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m26363c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T m26364a(Activity activity, int i3) {
            return (T) activity.requireViewById(i3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Display m26365a(ContextWrapper contextWrapper) {
            return contextWrapper.getDisplay();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26366b(@NonNull Activity activity, @Nullable LocusIdCompat locusIdCompat, @Nullable Bundle bundle) {
            activity.setLocusContext(locusIdCompat == null ? null : locusIdCompat.m26921b(), bundle);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26367a(@NonNull Activity activity) {
            return activity.isLaunchedFromBubble();
        }

        @DoNotInline
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: b */
        static boolean m26368b(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api32Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26369a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface PermissionCompatDelegate {
        /* JADX INFO: renamed from: a */
        boolean m26370a(Activity activity, String[] strArr, int i3);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RestrictTo
    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int i3);
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class SharedElementCallback21Impl extends android.app.SharedElementCallback {

        /* JADX INFO: renamed from: a */
        private final SharedElementCallback f35107a;

        SharedElementCallback21Impl(SharedElementCallback sharedElementCallback) {
            this.f35107a = sharedElementCallback;
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f35107a.m26863b(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f35107a.m26864c(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List list, Map map) {
            this.f35107a.m26865d(list, map);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List list) {
            this.f35107a.m26866e(list);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List list, List list2, List list3) {
            this.f35107a.m26867f(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List list, List list2, List list3) {
            this.f35107a.m26868g(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List list, List list2, final android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f35107a.m26869h(list, list2, new SharedElementCallback.OnSharedElementsReadyListener() { // from class: androidx.core.app.b
                @Override // androidx.core.app.SharedElementCallback.OnSharedElementsReadyListener
                /* JADX INFO: renamed from: a */
                public final void mo26870a() {
                    ActivityCompat.Api23Impl.m26361a(onSharedElementsReadyListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26342b(Activity activity) {
        activity.finishAffinity();
    }

    /* JADX INFO: renamed from: c */
    public static void m26343c(Activity activity) {
        Api21Impl.m26355a(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m26344d(Activity activity) {
        if (activity.isFinishing() || ActivityRecreator.m26392i(activity)) {
            return;
        }
        activity.recreate();
    }

    /* JADX INFO: renamed from: e */
    public static void m26345e(Activity activity) {
        Api21Impl.m26356b(activity);
    }

    /* JADX INFO: renamed from: f */
    public static void m26346f(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    ActivityCompat.m26344d(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static void m26347g(final Activity activity, String[] strArr, final int i3) {
        PermissionCompatDelegate permissionCompatDelegate = f35103a;
        if (permissionCompatDelegate == null || !permissionCompatDelegate.m26370a(activity, strArr, i3)) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (TextUtils.isEmpty(strArr[i4])) {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i4], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i4));
                }
            }
            int size = hashSet.size();
            final String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
            if (size > 0) {
                if (size == strArr.length) {
                    return;
                }
                int i5 = 0;
                for (int i6 = 0; i6 < strArr.length; i6++) {
                    if (!hashSet.contains(Integer.valueOf(i6))) {
                        strArr2[i5] = strArr[i6];
                        i5++;
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof RequestPermissionsRequestCodeValidator) {
                    ((RequestPermissionsRequestCodeValidator) activity).validateRequestPermissionsRequestCode(i3);
                }
                Api23Impl.m26362b(activity, strArr, i3);
            } else if (activity instanceof OnRequestPermissionsResultCallback) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.ActivityCompat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int[] iArr = new int[strArr2.length];
                        PackageManager packageManager = activity.getPackageManager();
                        String packageName = activity.getPackageName();
                        int length = strArr2.length;
                        for (int i7 = 0; i7 < length; i7++) {
                            iArr[i7] = packageManager.checkPermission(strArr2[i7], packageName);
                        }
                        ((OnRequestPermissionsResultCallback) activity).onRequestPermissionsResult(i3, strArr2, iArr);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static View m26348h(Activity activity, int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) Api28Impl.m26364a(activity, i3);
        }
        View viewFindViewById = activity.findViewById(i3);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    /* JADX INFO: renamed from: i */
    public static void m26349i(Activity activity, SharedElementCallback sharedElementCallback) {
        Api21Impl.m26357c(activity, sharedElementCallback != null ? new SharedElementCallback21Impl(sharedElementCallback) : null);
    }

    /* JADX INFO: renamed from: j */
    public static void m26350j(Activity activity, SharedElementCallback sharedElementCallback) {
        Api21Impl.m26358d(activity, sharedElementCallback != null ? new SharedElementCallback21Impl(sharedElementCallback) : null);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m26351k(Activity activity, String str) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i3 >= 32) {
            return Api32Impl.m26369a(activity, str);
        }
        if (i3 == 31) {
            return Api31Impl.m26368b(activity, str);
        }
        if (i3 >= 23) {
            return Api23Impl.m26363c(activity, str);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static void m26352l(Activity activity, Intent intent, int i3, Bundle bundle) {
        activity.startActivityForResult(intent, i3, bundle);
    }

    /* JADX INFO: renamed from: m */
    public static void m26353m(Activity activity, IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) {
        activity.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6, bundle);
    }

    /* JADX INFO: renamed from: n */
    public static void m26354n(Activity activity) {
        Api21Impl.m26359e(activity);
    }
}
