package androidx.room.util;

import androidx.annotation.RestrictTo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Ljava/lang/StringBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/StringBuilder;", "builder", "", "count", "", "a", "(Ljava/lang/StringBuilder;I)V", "", "", "[Ljava/lang/String;", "getEMPTY_STRING_ARRAY$annotations", "()V", "EMPTY_STRING_ARRAY", "room-runtime_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
@JvmName
public final class StringUtil {

    /* JADX INFO: renamed from: a */
    public static final String[] f47339a = new String[0];

    /* JADX INFO: renamed from: a */
    public static final void m40630a(StringBuilder builder, int i3) {
        Intrinsics.m151744j(builder, "builder");
        for (int i4 = 0; i4 < i3; i4++) {
            builder.append("?");
            if (i4 < i3 - 1) {
                builder.append(StringUtils.COMMA);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final StringBuilder m40631b() {
        return new StringBuilder();
    }
}
