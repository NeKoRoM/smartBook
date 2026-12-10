package com.kursx.smartbook.server;

import com.kursx.smartbook.shared.StringResource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/server/DirectionValidator;", "Lcom/kursx/smartbook/server/NonTranslatableWordValidator;", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/shared/StringResource;)V", "", "text", "from", "to", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/kursx/smartbook/shared/StringResource;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DirectionValidator implements NonTranslatableWordValidator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final StringResource stringResource;

    public DirectionValidator(StringResource stringResource) {
        Intrinsics.m151744j(stringResource, "stringResource");
        this.stringResource = stringResource;
    }

    @Override // com.kursx.smartbook.server.NonTranslatableWordValidator
    /* JADX INFO: renamed from: a */
    public boolean mo106049a(String text, String from, String to) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        return Intrinsics.m151739e(from, to);
    }

    @Override // com.kursx.smartbook.server.NonTranslatableWordValidator
    /* JADX INFO: renamed from: b */
    public String mo106050b(String text, String from, String to) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        return this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117496E0, new Object[0]);
    }
}
