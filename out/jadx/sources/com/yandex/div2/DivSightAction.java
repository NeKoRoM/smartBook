package com.yandex.div2;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivSightAction;", "", "Lcom/yandex/div2/DivDownloadCallbacks;", "a", "()Lcom/yandex/div2/DivDownloadCallbacks;", "downloadCallbacks", "Lcom/yandex/div/json/expressions/Expression;", "", "isEnabled", "()Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "logId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "logLimit", "Lorg/json/JSONObject;", "getPayload", "()Lorg/json/JSONObject;", "payload", "Landroid/net/Uri;", "f", "referer", "Lcom/yandex/div2/DivActionTyped;", "e", "()Lcom/yandex/div2/DivActionTyped;", "typed", "getUrl", "url", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivSightAction {
    /* JADX INFO: renamed from: a */
    DivDownloadCallbacks getDownloadCallbacks();

    /* JADX INFO: renamed from: b */
    Expression getLogId();

    /* JADX INFO: renamed from: d */
    Expression getLogLimit();

    /* JADX INFO: renamed from: e */
    DivActionTyped getTyped();

    /* JADX INFO: renamed from: f */
    Expression getReferer();

    JSONObject getPayload();

    Expression getUrl();

    /* JADX INFO: renamed from: isEnabled */
    Expression getIsEnabled();
}
