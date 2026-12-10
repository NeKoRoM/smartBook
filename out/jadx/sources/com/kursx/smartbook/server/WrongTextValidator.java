package com.kursx.smartbook.server;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/server/WrongTextValidator;", "Lcom/kursx/smartbook/server/NonTranslatableWordValidator;", "<init>", "()V", "", "text", "from", "to", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "[Ljava/lang/String;", "regects", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WrongTextValidator implements NonTranslatableWordValidator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String[] regects = {"\\u0000", C14170v8.i.f104244c, "’", "‘"};

    @Override // com.kursx.smartbook.server.NonTranslatableWordValidator
    /* JADX INFO: renamed from: a */
    public boolean mo106049a(String text, String from, String to) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        return new Regex("%([0-1][0-9a-fA-F])|(7f)").m157911i(text) || ArraysKt.m150978h0(this.regects, text);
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
