package com.kursx.smartbook.server.reverso;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoLanguages;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Set;", "fromLanguages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "toLanguages", "c", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReversoLanguages implements LanguagesSupport {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Set f114920d = SetsKt.m151246i("ar", "nl", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "pl", "en", "es", "pt", "ro", "fr", "ru", "iw", "sv", "it", "tr", "ja", "uk", "ko", "zh", "cs", "hu", "da", "fa", "el", "sl", "hi", "th");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set fromLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set toLanguages;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoLanguages$Companion;", "", "<init>", "()V", "", "", "languages", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m106457a() {
            return ReversoLanguages.f114920d;
        }
    }

    public ReversoLanguages() {
        Set set = f114920d;
        this.fromLanguages = set;
        this.toLanguages = set;
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return getFromLanguages().contains(direction.getFrom()) && getToLanguages().contains(direction.getTo());
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getToLanguages() {
        return this.toLanguages;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public Set getFromLanguages() {
        return this.fromLanguages;
    }
}
