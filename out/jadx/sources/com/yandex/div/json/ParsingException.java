package com.yandex.div.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.util.JsonNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B=\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/json/ParsingException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/yandex/div/json/ParsingExceptionReason;", "reason", "", PglCryptUtils.KEY_MESSAGE, "", "cause", "Lcom/yandex/div/internal/util/JsonNode;", "source", "jsonSummary", "<init>", "(Lcom/yandex/div/json/ParsingExceptionReason;Ljava/lang/String;Ljava/lang/Throwable;Lcom/yandex/div/internal/util/JsonNode;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/ParsingExceptionReason;", "()Lcom/yandex/div/json/ParsingExceptionReason;", "c", "Lcom/yandex/div/internal/util/JsonNode;", "()Lcom/yandex/div/internal/util/JsonNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class ParsingException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParsingExceptionReason reason;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final JsonNode source;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String jsonSummary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParsingException(ParsingExceptionReason reason, String message, Throwable th, JsonNode jsonNode, String str) {
        super(message, th);
        Intrinsics.m151744j(reason, "reason");
        Intrinsics.m151744j(message, "message");
        this.reason = reason;
        this.source = jsonNode;
        this.jsonSummary = str;
    }

    public /* synthetic */ ParsingException(ParsingExceptionReason parsingExceptionReason, String str, Throwable th, JsonNode jsonNode, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingExceptionReason, str, (i3 & 4) != 0 ? null : th, (i3 & 8) != 0 ? null : jsonNode, (i3 & 16) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getJsonSummary() {
        return this.jsonSummary;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public ParsingExceptionReason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public JsonNode getSource() {
        return this.source;
    }
}
