package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
public final class AppOpsManagerCompat {

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T m26407a(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m26408b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOp(str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m26409c(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static String m26410d(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26411a(@Nullable AppOpsManager appOpsManager, @NonNull String str, int i3, @NonNull String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i3, str2);
        }

        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String m26412b(@NonNull Context context) {
            return context.getOpPackageName();
        }

        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: c */
        static AppOpsManager m26413c(@NonNull Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m26404a(Context context, int i3, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m26405b(context, str, str2);
        }
        AppOpsManager appOpsManagerM26413c = Api29Impl.m26413c(context);
        int iM26411a = Api29Impl.m26411a(appOpsManagerM26413c, str, Binder.getCallingUid(), str2);
        return iM26411a != 0 ? iM26411a : Api29Impl.m26411a(appOpsManagerM26413c, str, i3, Api29Impl.m26412b(context));
    }

    /* JADX INFO: renamed from: b */
    public static int m26405b(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m26409c((AppOpsManager) Api23Impl.m26407a(context, AppOpsManager.class), str, str2);
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static String m26406c(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m26410d(str);
        }
        return null;
    }
}
