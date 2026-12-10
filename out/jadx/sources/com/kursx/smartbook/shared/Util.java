package com.kursx.smartbook.shared;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import androidx.view.result.ActivityResultLauncher;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u0015*\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Util;", "", "<init>", "()V", "", "", "e", "()Ljava/util/Collection;", "", "f", "()Ljava/util/List;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "url", "", "j", "(Landroid/content/Context;Landroid/net/Uri;)V", "Landroid/app/Activity;", "Landroidx/activity/result/ActivityResultLauncher;", "requestPermission", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Landroidx/activity/result/ActivityResultLauncher;)Z", "", "requestCode", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/Integer;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "i", "(Landroid/content/Context;Ljava/lang/String;)Z", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "uri", "h", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "text", "c", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "g", "(Landroid/view/View;)V", "Landroid/widget/EditText;", "m", "(Landroid/widget/EditText;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Util {

    /* JADX INFO: renamed from: a */
    public static final Util f118038a = new Util();

    private Util() {
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m108585l(Util util, Context context, Uri uri, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        util.m108596k(context, uri, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m108586n(EditText editText) {
        Object systemService = editText.getContext().getSystemService("input_method");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m108587b(Activity activity, ActivityResultLauncher requestPermission) {
        Intrinsics.m151744j(activity, "<this>");
        Intrinsics.m151744j(requestPermission, "requestPermission");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33 || i3 < 23 || activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        requestPermission.m420a("android.permission.READ_EXTERNAL_STORAGE");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m108588c(Context context, String text) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(text, "text");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("sb", text));
        Toast.makeText(context, R.string.f117797l0, 0).show();
    }

    /* JADX INFO: renamed from: d */
    public final String m108589d() {
        return "e";
    }

    /* JADX INFO: renamed from: e */
    public final Collection m108590e() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 26) {
            StringBuilder sb = new StringBuilder();
            try {
                Process processStart = new ProcessBuilder(new String[0]).command("mount").redirectErrorStream(true).start();
                processStart.waitFor(1L, TimeUnit.SECONDS);
                InputStream inputStream = processStart.getInputStream();
                byte[] bArr = new byte[1024];
                while (inputStream.read(bArr) != -1) {
                    sb.append(new String(bArr, Charsets.UTF_8));
                }
                inputStream.close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            for (String str : new Regex("\n").m157915n(string, 0)) {
                Locale US = Locale.US;
                Intrinsics.m151743i(US, "US");
                String lowerCase = str.toLowerCase(US);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                if (!StringsKt.m158007W(lowerCase, "asec", false, 2, null) && new Regex("(?i).*vold.*(vfat|ntfs|exfat|fat32|ext3|ext4).*rw.*").m157911i(str)) {
                    for (String str2 : StringsKt.m157995O0(str, new String[]{" "}, false, 0, 6, null)) {
                        if (StringsKt.m157971R(str2, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 2, null)) {
                            Locale US2 = Locale.US;
                            Intrinsics.m151743i(US2, "US");
                            String lowerCase2 = str2.toLowerCase(US2);
                            Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
                            if (!StringsKt.m158007W(lowerCase2, "vold", false, 2, null)) {
                                arrayList.add(str2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List m108591f() {
        ArrayList arrayList = new ArrayList();
        String str = System.getenv("EXTERNAL_STORAGE");
        String str2 = System.getenv("SECONDARY_STORAGE");
        String str3 = System.getenv("EMULATED_STORAGE_TARGET");
        if (!TextUtils.isEmpty(str3)) {
            String[] strArrSplit = Pattern.compile(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).split(Environment.getExternalStorageDirectory().getAbsolutePath());
            String str4 = strArrSplit[strArrSplit.length - 1];
            try {
                Integer.valueOf(str4);
                Intrinsics.m151741g(str4);
            } catch (NumberFormatException unused) {
                str4 = "";
            }
            if (TextUtils.isEmpty(str4)) {
                if (!TextUtils.isEmpty(str3)) {
                    Intrinsics.m151741g(str3);
                    arrayList.add(str3);
                }
            } else if (!TextUtils.isEmpty(str3)) {
                Intrinsics.m151741g(str3);
                arrayList.add(str3 + File.separator + str4);
            }
        } else if (TextUtils.isEmpty(str)) {
            arrayList.add("/storage/sdcard0");
        } else {
            Intrinsics.m151741g(str);
            arrayList.add(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.m151741g(str2);
            String pathSeparator = File.pathSeparator;
            Intrinsics.m151743i(pathSeparator, "pathSeparator");
            arrayList.addAll(new Regex(pathSeparator).m157915n(str2, 0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m108592g(View view) {
        Intrinsics.m151744j(view, "view");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m108593h(Context context, String packageName, String uri) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(packageName, "packageName");
        Intrinsics.m151744j(uri, "uri");
        boolean z2 = true;
        if (Build.VERSION.SDK_INT < 30) {
            try {
                ContextExtensionsKt.m101030b(context, packageName, 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(uri), null, null, null, null);
            if (cursorQuery == null) {
                z2 = false;
            }
            if (cursorQuery == null) {
                return z2;
            }
            cursorQuery.close();
            Unit unit = Unit.f175455a;
            return z2;
        } catch (NullPointerException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m108594i(Context context, String app2) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(app2, "app");
        try {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + app2 + "&referrer=utm_source%3Dsmartbook"));
                intent.addFlags(DriveFile.MODE_READ_ONLY);
                context.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException unused) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + app2 + "&referrer=utm_source%3Dsmartbook"));
                intent2.addFlags(DriveFile.MODE_READ_ONLY);
                context.startActivity(intent2);
                return true;
            }
        } catch (ActivityNotFoundException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m108595j(Context context, Uri url) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", url);
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.f117594P, 1).show();
        } catch (SecurityException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "SecurityException";
            }
            Toast.makeText(context, message, 1).show();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m108596k(Context context, Uri url, Integer requestCode) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", url);
            if (requestCode == null) {
                context.startActivity(intent);
                return;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.startActivityForResult(intent, requestCode.intValue());
            }
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.f117594P, 1).show();
        } catch (SecurityException unused2) {
            Toast.makeText(context, R.string.f117594P, 1).show();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m108597m(final EditText view) {
        Intrinsics.m151744j(view, "view");
        view.postDelayed(new Runnable() { // from class: com.kursx.smartbook.shared.h1
            @Override // java.lang.Runnable
            public final void run() {
                Util.m108586n(view);
            }
        }, 300L);
    }
}
