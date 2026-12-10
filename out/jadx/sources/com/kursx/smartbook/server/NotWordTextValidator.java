package com.kursx.smartbook.server;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/NotWordTextValidator;", "Lcom/kursx/smartbook/server/NonTranslatableWordValidator;", "<init>", "()V", "", "text", "from", "to", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NotWordTextValidator implements NonTranslatableWordValidator {
    @Override // com.kursx.smartbook.server.NonTranslatableWordValidator
    /* JADX INFO: renamed from: a */
    public boolean mo106049a(String text, String from, String to) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        if (!Intrinsics.m151739e(from, "en")) {
            return false;
        }
        if (text.length() != 1 || Intrinsics.m151739e(text, "i") || Intrinsics.m151739e(text, "a")) {
            return Intrinsics.m151739e(to, "uk") && Intrinsics.m151739e(text, "the");
        }
        return true;
    }

    @Override // com.kursx.smartbook.server.NonTranslatableWordValidator
    /* JADX INFO: renamed from: b */
    public String mo106050b(String text, String from, String to) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        return text;
    }
}
