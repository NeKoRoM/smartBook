package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.RequiresOptIn;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0017"}, m150671d2 = {"Landroidx/core/os/BuildCompat;", "", "<init>", "()V", "", "codename", "buildCodename", "", "a", "(Ljava/lang/String;Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "I", "R_EXTENSION_INT", "S_EXTENSION_INT", "T_EXTENSION_INT", "e", "AD_SERVICES_EXTENSION_INT", "Api30Impl", "PrereleaseSdkCheck", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BuildCompat {

    /* JADX INFO: renamed from: a */
    public static final BuildCompat f35674a = new BuildCompat();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final int R_EXTENSION_INT;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final int S_EXTENSION_INT;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final int T_EXTENSION_INT;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final int AD_SERVICES_EXTENSION_INT;

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/core/os/BuildCompat$Api30Impl;", "", "<init>", "()V", "", "extension", "a", "(I)I", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Api30Impl {

        /* JADX INFO: renamed from: a */
        public static final Api30Impl f35679a = new Api30Impl();

        private Api30Impl() {
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public final int m27413a(int extension) {
            return SdkExtensions.getExtensionVersion(extension);
        }
    }

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m150671d2 = {"Landroidx/core/os/BuildCompat$PrereleaseSdkCheck;", "", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention
    public @interface PrereleaseSdkCheck {
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        R_EXTENSION_INT = i3 >= 30 ? Api30Impl.f35679a.m27413a(30) : 0;
        S_EXTENSION_INT = i3 >= 30 ? Api30Impl.f35679a.m27413a(31) : 0;
        T_EXTENSION_INT = i3 >= 30 ? Api30Impl.f35679a.m27413a(33) : 0;
        AD_SERVICES_EXTENSION_INT = i3 >= 30 ? Api30Impl.f35679a.m27413a(1000000) : 0;
    }

    private BuildCompat() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m27409a(String codename, String buildCodename) {
        Intrinsics.m151744j(codename, "codename");
        Intrinsics.m151744j(buildCodename, "buildCodename");
        if (Intrinsics.m151739e("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        Intrinsics.m151743i(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        Intrinsics.m151743i(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m27410b() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33) {
            if (i3 >= 32) {
                String CODENAME = Build.VERSION.CODENAME;
                Intrinsics.m151743i(CODENAME, "CODENAME");
                if (m27409a("Tiramisu", CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m27411c() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 34) {
            if (i3 >= 33) {
                String CODENAME = Build.VERSION.CODENAME;
                Intrinsics.m151743i(CODENAME, "CODENAME");
                if (m27409a("UpsideDownCake", CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m27412d() {
        if (Build.VERSION.SDK_INT >= 34) {
            String CODENAME = Build.VERSION.CODENAME;
            Intrinsics.m151743i(CODENAME, "CODENAME");
            if (m27409a("VanillaIceCream", CODENAME)) {
                return true;
            }
        }
        return false;
    }
}
