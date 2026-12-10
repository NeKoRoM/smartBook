package io.ktor.http.auth;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0003\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\r"}, m150671d2 = {"", "", "a", "Ljava/util/Set;", "TOKEN_EXTRA", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "TOKEN68_EXTRA", "Lkotlin/text/Regex;", "c", "Lkotlin/text/Regex;", "token68Pattern", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "escapeRegex", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpAuthHeaderKt {

    /* JADX INFO: renamed from: a */
    private static final Set f168058a = SetsKt.m151246i('!', '#', '$', '%', '&', '\'', '*', '+', '-', '.', '^', '_', '`', '|', '~');

    /* JADX INFO: renamed from: b */
    private static final Set f168059b = SetsKt.m151246i('-', '.', '_', '~', '+', '/');

    /* JADX INFO: renamed from: c */
    private static final Regex f168060c = new Regex("[a-zA-Z0-9\\-._~+/]+=*");

    /* JADX INFO: renamed from: d */
    private static final Regex f168061d = new Regex("\\\\.");
}
