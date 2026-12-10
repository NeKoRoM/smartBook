package com.yandex.div.core.util.validator;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/util/validator/RegexValidator;", "Lcom/yandex/div/core/util/validator/BaseValidator;", "Lkotlin/text/Regex;", "regex", "", "allowEmpty", "<init>", "(Lkotlin/text/Regex;Z)V", "", "input", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "Lkotlin/text/Regex;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RegexValidator extends BaseValidator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Regex regex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegexValidator(Regex regex, boolean z2) {
        super(z2);
        Intrinsics.m151744j(regex, "regex");
        this.regex = regex;
    }

    @Override // com.yandex.div.core.util.validator.BaseValidator
    /* JADX INFO: renamed from: b */
    public boolean mo120909b(String input) {
        Intrinsics.m151744j(input, "input");
        return (getAllowEmpty() && input.length() == 0) || this.regex.m157911i(input);
    }
}
