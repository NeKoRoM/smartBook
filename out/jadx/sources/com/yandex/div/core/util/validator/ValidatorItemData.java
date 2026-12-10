package com.yandex.div.core.util.validator;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/util/validator/ValidatorItemData;", "", "Lcom/yandex/div/core/util/validator/BaseValidator;", "validator", "", "variableName", "labelId", "<init>", "(Lcom/yandex/div/core/util/validator/BaseValidator;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/yandex/div/core/util/validator/BaseValidator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/util/validator/BaseValidator;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ValidatorItemData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BaseValidator validator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String variableName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String labelId;

    public ValidatorItemData(BaseValidator validator, String variableName, String labelId) {
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(variableName, "variableName");
        Intrinsics.m151744j(labelId, "labelId");
        this.validator = validator;
        this.variableName = variableName;
        this.labelId = labelId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLabelId() {
        return this.labelId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BaseValidator getValidator() {
        return this.validator;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVariableName() {
        return this.variableName;
    }
}
