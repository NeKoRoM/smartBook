package com.kursx.smartbook.server.languages;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/server/languages/DefaultLanguagesSupport;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "getFromLanguages", "()Ljava/util/Set;", "fromLanguages", "c", "toLanguages", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DefaultLanguagesSupport implements LanguagesSupport {

    /* JADX INFO: renamed from: a */
    public static final DefaultLanguagesSupport f114849a = new DefaultLanguagesSupport();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Set fromLanguages;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Set toLanguages;

    static {
        LanguageStorage.Companion companion = LanguageStorage.INSTANCE;
        fromLanguages = companion.m108350a();
        toLanguages = companion.m108350a();
    }

    private DefaultLanguagesSupport() {
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return true;
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b */
    public Set getToLanguages() {
        return toLanguages;
    }
}
