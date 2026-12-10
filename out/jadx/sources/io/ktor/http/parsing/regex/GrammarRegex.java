package io.ktor.http.parsing.regex;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lio/ktor/http/parsing/regex/GrammarRegex;", "", "", "regexRaw", "", "groupsCountRaw", "", "group", "<init>", "(Ljava/lang/String;IZ)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "regex", "I", "()I", "groupsCount", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class GrammarRegex {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String regex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int groupsCount;

    public GrammarRegex(String regexRaw, int i3, boolean z2) {
        Intrinsics.m151744j(regexRaw, "regexRaw");
        if (z2) {
            regexRaw = '(' + regexRaw + ')';
        }
        this.regex = regexRaw;
        this.groupsCount = z2 ? i3 + 1 : i3;
    }

    public /* synthetic */ GrammarRegex(String str, int i3, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getGroupsCount() {
        return this.groupsCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }
}
