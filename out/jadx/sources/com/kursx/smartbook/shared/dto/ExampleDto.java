package com.kursx.smartbook.shared.dto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/ExampleDto;", "", "", "source", "", "Lcom/kursx/smartbook/shared/dto/TranslationDto;", "translations", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getTranslations", "()Ljava/util/List;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExampleDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List translations;

    public ExampleDto(String source, List translations) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(translations, "translations");
        this.source = source;
        this.translations = translations;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSource() {
        return this.source;
    }
}
