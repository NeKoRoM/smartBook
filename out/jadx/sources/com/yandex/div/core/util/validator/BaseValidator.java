package com.yandex.div.core.util.validator;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/util/validator/BaseValidator;", "", "", "allowEmpty", "<init>", "(Z)V", "", "input", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "a", "Z", "()Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class BaseValidator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean allowEmpty;

    public BaseValidator(boolean z2) {
        this.allowEmpty = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAllowEmpty() {
        return this.allowEmpty;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo120909b(String input);
}
