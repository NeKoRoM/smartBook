package io.ktor.http.content;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.HttpStatusCode;
import kotlin.Metadata;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/http/content/VersionCheckResult;", "", "Lio/ktor/http/HttpStatusCode;", "statusCode", "<init>", "(Ljava/lang/String;ILio/ktor/http/HttpStatusCode;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/HttpStatusCode;", "getStatusCode", "()Lio/ktor/http/HttpStatusCode;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class VersionCheckResult {

    /* JADX INFO: renamed from: c */
    public static final VersionCheckResult f168345c;

    /* JADX INFO: renamed from: d */
    public static final VersionCheckResult f168346d;

    /* JADX INFO: renamed from: f */
    public static final VersionCheckResult f168347f;

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ VersionCheckResult[] f168348g;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpStatusCode statusCode;

    static {
        HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
        f168345c = new VersionCheckResult("OK", 0, companion.m147103A());
        f168346d = new VersionCheckResult("NOT_MODIFIED", 1, companion.m147154z());
        f168347f = new VersionCheckResult("PRECONDITION_FAILED", 2, companion.m147108F());
        f168348g = m147490a();
    }

    private VersionCheckResult(String str, int i3, HttpStatusCode httpStatusCode) {
        super(str, i3);
        this.statusCode = httpStatusCode;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ VersionCheckResult[] m147490a() {
        return new VersionCheckResult[]{f168345c, f168346d, f168347f};
    }

    public static VersionCheckResult valueOf(String str) {
        return (VersionCheckResult) Enum.valueOf(VersionCheckResult.class, str);
    }

    public static VersionCheckResult[] values() {
        return (VersionCheckResult[]) f168348g.clone();
    }
}
