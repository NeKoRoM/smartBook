package androidx.compose.material3.internal;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.core.os.ConfigurationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {"Landroidx/compose/material3/internal/Strings;", "string", "", "a", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "", "", "formatArgs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I[Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Strings_androidKt {
    /* JADX INFO: renamed from: a */
    public static final String m13855a(int i3, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-907677715, i4, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:30)");
        }
        composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
        String string = ((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())).getResources().getString(i3);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m13856b(int i3, Object[] objArr, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1427268608, i4, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:38)");
        }
        String strM13855a = m13855a(i3, composer, i4 & 14);
        Locale localeM27442d = ConfigurationCompat.m27427a((Configuration) composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f())).m27442d(0);
        if (localeM27442d == null) {
            localeM27442d = Locale.getDefault();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str = String.format(localeM27442d, strM13855a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(locale, format, *args)");
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return str;
    }
}
